package com.AAA.Achata.message.mapper;

import com.AAA.Achata.message.dto.MessageResponse;
import com.AAA.Achata.message.model.Message;
import org.springframework.stereotype.Service;

@Service
public class MessageMapper {
    public MessageResponse toMessageResponse(Message message, String currentUserId) {
        return new MessageResponse(
                message.getId(),
                message.getContent(),
                message.getState(),
                message.getCreatedAt(),
                message.getSender().getId(),
                message.isMine(currentUserId)
        );
    }
}
