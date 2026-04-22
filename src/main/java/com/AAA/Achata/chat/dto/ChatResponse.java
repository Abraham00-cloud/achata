package com.AAA.Achata.chat.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ChatResponse(
        String id,
        String chatName,
        String lastMessage,
        LocalDateTime lastMessageTime,
        boolean isGroup,
        String imageUrl,
        int unreadCount
) {
}
