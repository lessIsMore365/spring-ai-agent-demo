package org.example.springaiagentdemo;

import org.example.springaiagentdemo.service.KnowledgeFileService;
import org.junit.jupiter.api.Test;
import org.springframework.ai.document.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@SpringBootTest
class SpringAiAgentDemoApplicationTests {

    @Autowired
    private KnowledgeFileService knowledgeFileService;

    @Test
    void contextLoads() {
    }



    @Test
    void testKnowledgeFileService(){
        String fileId = "file-001";
        int oldVersion = 1;
        int newVersion = 2;

        List<Document> newChunks = List.of(
                new Document(
                        UUID.randomUUID().toString(),
                        "产品购买后，可以享受两年免费保修服务。",
                        Map.of(
                                "fileId", fileId,
                                "version", newVersion,
                                "chunkIndex", 1
                        )
                ),
                new Document(
                        UUID.randomUUID().toString(),
                        "产品支持七天无理由退货。",
                        Map.of(
                                "fileId", fileId,
                                "version", newVersion,
                                "chunkIndex", 2
                        )
                ),
                new Document(
                        UUID.randomUUID().toString(),
                        "超过两年保修期后，可以联系售后进行付费维修。",
                        Map.of(
                                "fileId", fileId,
                                "version", newVersion,
                                "chunkIndex", 3
                        )
                )
        );

        knowledgeFileService.updateFile(
                fileId,
                oldVersion,
                newVersion,
                newChunks
        );





    }

}
