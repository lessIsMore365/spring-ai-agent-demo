package org.example.springaiagentdemo.memory;

import org.springframework.ai.chat.messages.Message;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryChatMemory implements  MyChatMemory{

    private final Map<String, List<Message>> conversations =
            new ConcurrentHashMap<>();
    @Override
    public List<Message> get(String conversationId) {
        return conversations.computeIfAbsent(
                conversationId,
                id -> new ArrayList<>()
        );
    }

    @Override
    public void add(String conversationId, Message message) {
        conversations
                .computeIfAbsent(
                        conversationId,
                        id -> new ArrayList<>()
                )
                .add(message);
    }

    @Override
    public void clear(String conversationId) {
        conversations.remove(conversationId);
    }
}
