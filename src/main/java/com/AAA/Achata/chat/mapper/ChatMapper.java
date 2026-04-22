package com.AAA.Achata.chat.mapper;

import com.AAA.Achata.chat.dto.ChatResponse;
import com.AAA.Achata.chat.model.Chat;
import com.AAA.Achata.message.model.Message;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;

@Service
public class ChatMapper {
    public ChatResponse toChatResponse(Chat chat, String currentUserId) {
        return new ChatResponse(
                chat.getId(),
                chat.getChatName(currentUserId),
                getLastMessageContent(chat),
                getLastMessageTime(chat),
                chat.isGroup(),
                chat.getChatImage(currentUserId),
                0
        );
    }

    private String getLastMessageContent(Chat chat) {
        if (chat.getMessages() == null || chat.getMessages().isEmpty()) {
            return "No messages yet";
        }

        return chat.getMessages().stream()
                .max(Comparator.comparing(Message::getCreatedAt))
                .map(Message::getContent)
                .orElse("No message yet");
    }

    private LocalDateTime getLastMessageTime(Chat chat) {
        if (chat.getMessages() == null || chat.getMessages().isEmpty()) {
            return null;
        }
        return chat.getMessages().stream()
                .max(Comparator.comparing(Message::getContent))
                .map(Message::getCreatedAt)
                .orElse(null);
    }
}
