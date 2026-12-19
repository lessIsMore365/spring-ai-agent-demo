package org.example.springaiagentdemo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class KnowledgeFileService {

    private static final Logger log =
            LoggerFactory.getLogger(KnowledgeFileService.class);

    private final VectorStore vectorStore;
    private final JdbcTemplate jdbcTemplate;

    public KnowledgeFileService(
            VectorStore vectorStore,
            JdbcTemplate jdbcTemplate) {
        this.vectorStore = vectorStore;
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * 更新知识库文件
     */
    public void updateFile(
            String fileId,
            int oldVersion,
            int newVersion,
            List<Document> newChunks) {

        if (newChunks == null || newChunks.isEmpty()) {
            throw new IllegalArgumentException("新版本切片不能为空");
        }

        if (newVersion <= oldVersion) {
            throw new IllegalArgumentException("新版本必须大于旧版本");
        }

        // 1. 生成本次更新的批次 ID
        String batchId = UUID.randomUUID().toString();

        log.info("开始更新文件，fileId={}, batchId={}", fileId, batchId);

        // 2. 为新切片统一添加 Metadata
        List<Document> batchDocuments =
                prepareDocuments(fileId, newVersion, batchId, newChunks);

        // 3. 写入新版本，并验证数量
        try {

            vectorStore.add(batchDocuments);

            long actualCount = countBatch(batchId);

            if (actualCount != batchDocuments.size()) {
                throw new IllegalStateException(
                        "写入数量不一致，预期："
                                + batchDocuments.size()
                                + "，实际：" + actualCount
                );
            }

            log.info(
                    "新版本写入验证成功，fileId={}, count={}",
                    fileId, actualCount
            );

        } catch (RuntimeException e) {

            log.error(
                    "新版本写入或验证失败，开始清理批次，batchId={}",
                    batchId, e
            );

            cleanupBatch(batchId, e);

            throw new IllegalStateException(
                    "知识库新版本写入失败，fileId=" + fileId,
                    e
            );
        }

        // 4. 新版本验证通过，删除旧版本
        try {

            vectorStore.delete(
                    "fileId == '" + fileId
                            + "' && version == " + oldVersion
            );

            log.info(
                    "旧版本清理成功，fileId={}, oldVersion={}",
                    fileId, oldVersion
            );

        } catch (RuntimeException e) {

            // 不在这里删除新批次。
            // 因为旧版本删除可能已经部分执行，保留新版本更安全。
            log.error(
                    "新版本已写入，但旧版本清理失败，"
                            + "需要后续检查，fileId={}, batchId={}",
                    fileId, batchId, e
            );

            throw new IllegalStateException(
                    "新版本已写入，但旧版本清理失败，batchId=" + batchId,
                    e
            );
        }
    }

    /**
     * 统一给新切片添加 Metadata，并生成新的 Document ID
     */
    private List<Document> prepareDocuments(
            String fileId,
            int version,
            String batchId,
            List<Document> chunks) {

        return chunks.stream()
                .map(chunk -> {

                    Map<String, Object> metadata =
                            new HashMap<>(chunk.getMetadata());

                    metadata.put("fileId", fileId);
                    metadata.put("version", version);
                    metadata.put("batchId", batchId);

                    return new Document(
                            UUID.randomUUID().toString(),
                            chunk.getText(),
                            metadata
                    );
                })
                .toList();
    }

    /**
     * 查询本次批次实际写入数量
     */
    private long countBatch(String batchId) {

        Long count = jdbcTemplate.queryForObject("""
                SELECT COUNT(*)
                FROM vector_store
                WHERE metadata->>'batchId' = ?
                """,
                Long.class,
                batchId
        );

        return count == null ? 0 : count;
    }

    /**
     * 清理本次批次已经写入的数据
     */
    private void cleanupBatch(String batchId, RuntimeException originalException) {

        try {

            vectorStore.delete(
                    "batchId == '" + batchId + "'"
            );

            log.info("批次清理成功，batchId={}", batchId);

        } catch (RuntimeException cleanupException) {

            log.error(
                    "批次清理失败，需要人工或后台重试，batchId={}",
                    batchId, cleanupException
            );

            // 保留清理异常，避免覆盖原始异常
            originalException.addSuppressed(cleanupException);
        }
    }
}
