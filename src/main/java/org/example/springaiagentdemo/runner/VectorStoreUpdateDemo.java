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
//
//@Component
//public class VectorStoreUpdateDemo implements CommandLineRunner {
//
//    private final VectorStore vectorStore;
//
//    public VectorStoreUpdateDemo(VectorStore vectorStore) {
//        this.vectorStore = vectorStore;
//    }
//
//    @Override
//    public void run(String... args) {
//
//        String documentId = "550e8400-e29b-41d4-a716-446655440000";
//
//        // 1. 写入旧政策
//        Document oldDocument = new Document(
//                documentId,
//                "产品购买后，可以享受一年免费保修服务。",
//                Map.of("category", "售后政策")
//        );
//
//        vectorStore.add(List.of(oldDocument));
//
//        // 2. 使用相同 ID 写入新政策
//        Document newDocument = new Document(
//                documentId,
//                "产品购买后，可以享受两年免费保修服务。",
//                Map.of("category", "售后政策")
//        );
//
//        vectorStore.add(List.of(newDocument));
//
//        // 3. 查询旧政策
//        List<Document> oldResults = vectorStore.similaritySearch(
//                SearchRequest.builder()
//                        .query("产品一年免费保修")
//                        .topK(5)
//                        .build()
//        );
//
//        System.out.println("========== 查询旧政策 ==========");
//        oldResults.forEach(System.out::println);
//
//        // 4. 查询新政策
//        List<Document> newResults = vectorStore.similaritySearch(
//                SearchRequest.builder()
//                        .query("产品两年免费保修")
//                        .topK(5)
//                        .build()
//        );
//
//        System.out.println("========== 查询新政策 ==========");
//        newResults.forEach(System.out::println);
//    }
//}