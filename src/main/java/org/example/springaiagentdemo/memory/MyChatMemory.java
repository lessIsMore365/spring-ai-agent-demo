package org.example.springaiagentdemo.memory;

import org.springframework.ai.chat.messages.Message;

import java.util.List;

public interface MyChatMemory {

    /**
     * 获取某个会话的所有消息
     */
    List<Message> get(String conversationId);

    /**
     * 添加一条消息
     */
    void add(String conversationId, Message message);

    /**
     * 清空会话
     */
    void clear(String conversationId);
}