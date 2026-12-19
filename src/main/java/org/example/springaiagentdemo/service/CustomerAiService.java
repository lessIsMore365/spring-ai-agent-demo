package org.example.springaiagentdemo.service;

import org.example.springaiagentdemo.tools.CustomerServiceTools;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class CustomerAiService {

    private static final Logger log =
            LoggerFactory.getLogger(CustomerAiService.class);

    private final ChatClient chatClient;
    private final CustomerServiceTools customerServiceTools;

    public CustomerAiService(
            ChatClient.Builder builder,
            CustomerServiceTools customerServiceTools) {

        this.chatClient = builder.build();
        this.customerServiceTools = customerServiceTools;
    }

    public String chat(String question) {

        long start = System.nanoTime();

        log.info("[AI-Service] 开始处理用户问题");

        try {
            log.info("[AI-Service] 准备向模型发送请求");

            String answer = chatClient.prompt()
                    .system("""
                            你是一个电商企业的智能客服。

                            你可以使用工具查询企业订单和商品信息。

                            规则：
                            1. 用户询问具体订单时，必须调用订单查询工具。
                            2. 用户询问当前用户的订单时，调用当前用户订单查询工具。
                            3. 用户询问商品详情时，调用商品查询工具。
                            4. 必须根据工具返回的真实数据回答。
                            5. 不允许编造订单、商品和金额信息。
                            6. 如果查询不到数据，明确告诉用户。
                            """)
                    .user(question)
                    .tools(customerServiceTools)
                    .call()
                    .content();

            log.info("[AI-Service] 模型最终回答生成完成");

            return answer;

        } catch (Exception e) {
            log.error("[AI-Service] 模型调用失败", e);
            throw e;

        } finally {
            long cost = (System.nanoTime() - start) / 1_000_000;

            log.info("[AI-Service] 整个 AI 调用流程耗时: {} ms", cost);
        }
    }
}