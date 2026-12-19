//package org.example.springaiagentdemo.runner;
//
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.ai.document.Document;
//import org.springframework.ai.vectorstore.SearchRequest;
//import org.springframework.ai.vectorstore.VectorStore;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@Component
//public class VectorStoreDemo implements CommandLineRunner {
//
//    private final VectorStore vectorStore;
//
//    private final ChatClient chatClient;
//
//    public VectorStoreDemo(VectorStore vectorStore,ChatClient chatClient) {
//        this.vectorStore = vectorStore;
//        this.chatClient=chatClient;
//    }
//
//    @Override
//    public void run(String... args) {
//
//        // 1. 准备业务文档
//        List<Document> documents = List.of(
//
//                new Document(
//                        "用户购买产品后，可以享受一年免费保修服务。",
//                        Map.of("category", "售后政策", "type", "保修")
//                ),
//
//                new Document(
//                        "产品出现无法开机的情况时，首先检查电源连接，"
//                                + "如果仍然无法开机，可以联系售后维修。",
//                        Map.of("category", "故障处理", "type", "维修")
//                ),
//
//                new Document(
//                        "产品支持七天无理由退货，退货时需要保证商品及包装完好。",
//                        Map.of("category", "售后政策", "type", "退货")
//                ),
//
//                new Document(
//                        "产品购买超过一年后，如果出现故障，"
//                                + "可以联系售后进行付费维修。",
//                        Map.of("category", "售后政策", "type", "维修")
//                ),
//
//                new Document(
//                        "产品正常使用期间，建议定期清理散热孔，"
//                                + "避免灰尘堆积导致设备过热。",
//                        Map.of("category", "使用指南", "type", "维护")
//                )
//        );
//
//        // 2. 将文档写入向量数据库
//        vectorStore.add(documents);
//
//        System.out.println("文档写入完成！");
//
//
//        // 3. 用户提出问题
//        String question =
//                "我的产品买了三个月，现在突然无法开机怎么办？";
//
//        // 4. 发起相似度检索
//        SearchRequest request = SearchRequest.builder()
//                .query("我的产品买了三个月，现在突然无法开机怎么办？")
//                .topK(3)
//                .build();
//
//        List<Document> results =
//                vectorStore.similaritySearch(request);
//
//        // 4. 输出检索结果
//        System.out.println("\n========== 检索结果 ==========");
//
//        for (Document document : results) {
//
//            System.out.println("内容：" + document.getText());
//
//            System.out.println("元数据：" + document.getMetadata());
//
//            System.out.println("-----------------------------");
//        }
//
//
//        // 5. 将检索结果转换成上下文文本
//        String context = results.stream()
//                .map(Document::getText)
//                .collect(Collectors.joining("\n"));
//
//        // 6. 构造 Prompt
//        String prompt = """
//                你是一个专业的企业售后客服。
//
//                请根据下面提供的企业知识库内容回答用户问题。
//
//                企业知识库：
//                %s
//
//                用户问题：
//                %s
//
//                回答要求：
//                1. 优先依据知识库内容回答。
//                2. 不要编造企业没有提供的售后政策。
//                3. 如果知识库没有相关信息，请明确说明。
//                4. 回答要清晰、具体。
//                """.formatted(context, question);
//
//        // 7. 调用大模型生成答案
//        String answer = chatClient.prompt()
//                .user(prompt)
//                .call()
//                .content();
//
//        System.out.println("\n========== AI 最终回答 ==========");
//        System.out.println(answer);
//
//
//
//
//    }
//}
