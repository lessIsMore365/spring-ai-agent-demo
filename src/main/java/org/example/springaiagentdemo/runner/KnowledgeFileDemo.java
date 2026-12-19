//package org.example.springaiagentdemo.runner;
//
//import org.example.springaiagentdemo.service.KnowledgeFileService;
//import org.springframework.ai.document.Document;
//import org.springframework.ai.vectorstore.VectorStore;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//import java.util.Map;
//import java.util.UUID;
//
//@Component
//public class KnowledgeFileDemo implements CommandLineRunner {
//
//    private final VectorStore vectorStore;
//    private final KnowledgeFileService knowledgeFileService;
//
//    public KnowledgeFileDemo(
//            VectorStore vectorStore,
//            KnowledgeFileService knowledgeFileService) {
//        this.vectorStore = vectorStore;
//        this.knowledgeFileService = knowledgeFileService;
//    }
//
//    @Override
//    public void run(String... args) {
//
//        String fileId = "file-demo-001";
//
//        // 1. 模拟原来的 V1 文档
//        List<Document> oldChunks = List.of(
//                new Document(
//                        UUID.randomUUID().toString(),
//                        "产品购买后，可以享受一年免费保修服务。",
//                        Map.of(
//                                "fileId", fileId,
//                                "version", 1,
//                                "chunkIndex", 1
//                        )
//                ),
//                new Document(
//                        UUID.randomUUID().toString(),
//                        "产品支持七天无理由退货。",
//                        Map.of(
//                                "fileId", fileId,
//                                "version", 1,
//                                "chunkIndex", 2
//                        )
//                )
//        );
//
//        vectorStore.add(oldChunks);
//
//        System.out.println("V1 旧版本写入完成");
//
//        // 2. 模拟管理员上传新版本 V2
//        List<Document> newChunks = List.of(
//                new Document(
//                        UUID.randomUUID().toString(),
//                        "产品购买后，可以享受两年免费保修服务。",
//                        Map.of("chunkIndex", 1)
//                ),
//                new Document(
//                        UUID.randomUUID().toString(),
//                        "产品支持七天无理由退货。",
//                        Map.of("chunkIndex", 2)
//                ),
//                new Document(
//                        UUID.randomUUID().toString(),
//                        "超过两年保修期后，可以联系售后进行付费维修。",
//                        Map.of("chunkIndex", 3)
//                )
//        );
//
//        // 3. 执行文件更新
//        knowledgeFileService.updateFile(
//                fileId,
//                1,
//                2,
//                newChunks
//        );
//
//        System.out.println("V2 新版本更新完成");
//
//    }
//}
