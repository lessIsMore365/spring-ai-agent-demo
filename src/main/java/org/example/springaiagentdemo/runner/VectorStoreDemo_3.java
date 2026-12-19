//package org.example.springaiagentdemo.runner;
//
//import org.example.springaiagentdemo.advisor.MyLoggingAdvisor;
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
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
//public class VectorStoreDemo_3 implements CommandLineRunner {
//
//    private final VectorStore vectorStore;
//
//    private final ChatClient chatClient;
//
//    public VectorStoreDemo_3(VectorStore vectorStore, ChatClient chatClient) {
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
//
//        // 1. 日志 Advisor
//        MyLoggingAdvisor loggingAdvisor = new MyLoggingAdvisor();
//
//// 2. RAG Advisor
//        QuestionAnswerAdvisor ragAdvisor =
//                QuestionAnswerAdvisor.builder(vectorStore)
//                        .searchRequest(
//                                SearchRequest.builder()
//                                        .topK(3)
//                                        .build()
//                        )
//                        .build();
//
//
//        String answer = chatClient.prompt()
//                // 1. 定义 AI 的角色和行为规则
//                .system("""
//                你是一个专业的企业售后客服。
//
//                请根据企业知识库内容回答用户问题。
//
//                回答要求：
//                1. 优先依据知识库内容回答。
//                2. 不要编造企业没有提供的售后政策。
//                3. 如果知识库没有相关信息，请明确说明。
//                4. 回答要清晰、具体。
//                """)
//                .user(question)
//                .advisors(
//                        ragAdvisor
//                )
//                .call()
//                .content();
//
//
//
//
//
//        System.out.println("\n========== AI 最终回答 ==========");
//        System.out.println(answer);
//
//
//
//
//    }
//}
