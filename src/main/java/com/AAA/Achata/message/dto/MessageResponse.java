package com.AAA.Achata.message.dto;

import com.AAA.Achata.message.model.MessageState;

import java.time.LocalDateTime;

public record MessageResponse(
        Long id,
        String content,
        MessageState state,
        LocalDateTime createdAt,
        String senderId,
        boolean isMine
) {
}
