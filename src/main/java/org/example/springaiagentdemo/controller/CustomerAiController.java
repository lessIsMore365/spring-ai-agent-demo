package org.example.springaiagentdemo.controller;

import org.example.springaiagentdemo.service.CustomerAiService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
public class CustomerAiController {

    private static final Logger log =
            LoggerFactory.getLogger(CustomerAiController.class);

    private final CustomerAiService customerAiService;

    public CustomerAiController(
            CustomerAiService customerAiService) {
        this.customerAiService = customerAiService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {

        long start = System.nanoTime();

        log.info("========== 收到 AI 客服请求 ==========");
        log.info("用户问题: {}", request.question());

        try {
            String answer = customerAiService.chat(request.question());

            log.info("AI 客服请求处理成功");
            log.info("最终回答: {}", answer);

            return new ChatResponse(answer);

        } catch (Exception e) {
            log.error("AI 客服请求处理失败", e);
            throw e;

        } finally {
            long cost = (System.nanoTime() - start) / 1_000_000;

            log.info("HTTP 请求处理结束，耗时: {} ms", cost);
            log.info("========== AI 客服请求结束 ==========");
        }
    }

    public record ChatRequest(String question) {
    }

    public record ChatResponse(String answer) {
    }
}