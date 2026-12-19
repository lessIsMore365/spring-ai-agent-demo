package org.example.springaiagentdemo.framework.advisor.memory;

import org.example.springaiagentdemo.framework.advisor.api.MyAdvisor;
import org.example.springaiagentdemo.framework.advisor.api.MyAdvisorChain;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;

public class MyMemoryAdvisor implements MyAdvisor {

    @Override
    public ChatClientResponse advise(
            ChatClientRequest request,
            MyAdvisorChain chain) {

        System.out.println("Memory Before");

        ChatClientResponse response =
                chain.next(request);

        System.out.println("Memory After");

        return response;

    }

}