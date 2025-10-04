package com.example.consultant.repository;

import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.ChatMessageDeserializer;
import dev.langchain4j.data.message.ChatMessageSerializer;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class RedisChatMemoryStore implements ChatMemoryStore {

    private final StringRedisTemplate redisTemplate;

    @Override
    public List<ChatMessage> getMessages(Object memeryId) {
        String s = redisTemplate.opsForValue().get(memeryId.toString());
        return ChatMessageDeserializer.messagesFromJson(s);
    }


    @Override
    public void updateMessages(Object memeryId, List<ChatMessage> list) {
        // 更新会话消息
        String s = ChatMessageSerializer.messagesToJson(list);
        redisTemplate.opsForValue().set(memeryId.toString(), s, Duration.ofDays(1));

    }

    @Override
    public void deleteMessages(Object memeryId) {
        redisTemplate.delete(memeryId.toString());
    }
}
