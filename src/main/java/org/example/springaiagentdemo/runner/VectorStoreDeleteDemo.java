//package org.example.springaiagentdemo.runner;
//
//import org.springframework.ai.document.Document;
//import org.springframework.ai.vectorstore.SearchRequest;
//import org.springframework.ai.vectorstore.VectorStore;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//import java.util.Map;
//import java.util.UUID;
//
//@Component
//public class VectorStoreDeleteDemo implements CommandLineRunner {
//
//    private final VectorStore vectorStore;
//
//    public VectorStoreDeleteDemo(VectorStore vectorStore) {
//        this.vectorStore = vectorStore;
//    }
//
//    @Override
//    public void run(String... args) {
//
//        String fileId = "file-001";
//
//        // 1. 模拟一个 PDF 文件解析后的三个切片
//        List<Document> documents = List.of(
//                new Document(
//                        UUID.randomUUID().toString(),
//                        "产品购买后，可以享受一年免费保修服务。",
//                        Map.of("fileId", fileId, "chunkIndex", 1,
//                                "category", "售后政策")
//                ),
//                new Document(
//                        UUID.randomUUID().toString(),
//                        "产品支持七天无理由退货。",
//                        Map.of("fileId", fileId, "chunkIndex", 2,
//                                "category", "售后政策")
//                ),
//                new Document(
//                        UUID.randomUUID().toString(),
//                        "超过保修期后，可以联系售后进行付费维修。",
//                        Map.of("fileId", fileId, "chunkIndex", 3,
//                                "category", "售后政策")
//                )
//        );
//
//        // 2. 写入向量数据库
//        vectorStore.add(documents);
//
//        System.out.println("========== 文件写入完成 ==========");
//
//        // 3. 根据 fileId 删除这个文件的所有切片
//        vectorStore.delete("fileId == '" + fileId + "'");
//
//        System.out.println("========== 文件删除完成 ==========");
//
//        // 4. 查询数据库，验证是否还有这个文件的切片
//        List<Document> results = vectorStore.similaritySearch(
//                SearchRequest.builder()
//                        .query("产品售后保修政策")
//                        .topK(10)
//                        .filterExpression("fileId == '" + fileId + "'")
//                        .build()
//        );
//
//        System.out.println("========== 删除后查询 ==========");
//        System.out.println("剩余文档数量：" + results.size());
//
//        results.forEach(System.out::println);
//    }
//}
