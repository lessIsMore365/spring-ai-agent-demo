package org.example.springaiagentdemo.framework.advisor.logging;

import org.example.springaiagentdemo.framework.advisor.api.MyAdvisor;
import org.example.springaiagentdemo.framework.advisor.api.MyAdvisorChain;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;

public class MyLoggingAdvisor implements MyAdvisor {

    @Override
    public ChatClientResponse advise(
            ChatClientRequest request,
            MyAdvisorChain chain) {

        System.out.println("Logging Before");

        ChatClientResponse response =
                chain.next(request);

        System.out.println("Logging After");

        return response;

    }

}