package org.example.springaiagentdemo.framework.advisor;

import org.example.springaiagentdemo.framework.advisor.api.MyAdvisor;
import org.example.springaiagentdemo.framework.advisor.api.MyAdvisorChain;
import org.example.springaiagentdemo.framework.advisor.model.MyModelInvoker;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;

import java.util.List;

public class DefaultMyAdvisorChain implements MyAdvisorChain {

    private final List<MyAdvisor> advisors;

    private final MyModelInvoker modelInvoker;
    private final int index ;

    public DefaultMyAdvisorChain(
            List<MyAdvisor> advisors,
            MyModelInvoker modelInvoker) {

        this(
                advisors,
                modelInvoker,
                0
        );

    }

    private DefaultMyAdvisorChain(
            List<MyAdvisor> advisors,
            MyModelInvoker modelInvoker,
            int index) {

        this.advisors = advisors;
        this.modelInvoker = modelInvoker;
        this.index = index;

    }

    @Override
    public ChatClientResponse next(
            ChatClientRequest request) {

        if (index >= advisors.size()) {
            return modelInvoker.call(request);
        }

        MyAdvisor advisor =
                advisors.get(index);

        DefaultMyAdvisorChain nextChain =
                new DefaultMyAdvisorChain(
                        advisors,
                        modelInvoker,
                        index + 1
                );

        return advisor.advise(
                request,
                nextChain
        );

    }

}