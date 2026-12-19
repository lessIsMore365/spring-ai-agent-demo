package org.example.springaiagentdemo.framework;

import org.example.springaiagentdemo.framework.advisor.logging.MyLoggingAdvisor;
import org.example.springaiagentdemo.framework.advisor.memory.MyMemoryAdvisor;
import org.example.springaiagentdemo.framework.advisor.DefaultMyAdvisorChain;
import org.example.springaiagentdemo.framework.advisor.model.FakeModelInvoker;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.prompt.Prompt;

import java.util.List;

public class advisorTest {
    static void main() {
        DefaultMyAdvisorChain chain =
                new DefaultMyAdvisorChain(

                        List.of(
                                new MyLoggingAdvisor(),
                                new MyMemoryAdvisor()
                        ),

                        new FakeModelInvoker()
                );

        chain.next(

                ChatClientRequest.builder()
                        .prompt(new Prompt("你好"))
                        .build()

        );
    }
}
