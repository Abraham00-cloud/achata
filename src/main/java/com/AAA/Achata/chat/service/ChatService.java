package com.AAA.Achata.chat.service;

import com.AAA.Achata.chat.dto.ChatResponse;
import com.AAA.Achata.chat.mapper.ChatMapper;
import com.AAA.Achata.chat.model.Chat;
import com.AAA.Achata.chat.repository.ChatRepository;
import com.AAA.Achata.user.model.User;
import com.AAA.Achata.user.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ChatService {
    private final ChatRepository chatRepository;
    private final UserService userService;
    private final ChatMapper chatMapper;


    @Transactional
    public ChatResponse getOrCreatePrivateChat(Jwt jwt, String recipientId) {
        User sender = userService.getCurrentUser(jwt);

        User recipient = userService.getUserById(recipientId);

        Chat chat = chatRepository.findPrivateChatBetweenUsers(sender, recipient)
                .orElseGet(() -> {
                    Chat newChat = Chat.builder()
                            .isGroup(false)
                            .users(List.of(sender, recipient))
                            .build();
                return chatRepository.save(newChat);
                });
        return chatMapper.toChatResponse(chat, sender.getId());
    }

    @Transactional
    public ChatResponse getOrCreateGroupChat(Jwt jwt, List<String> memberIds, String groupName) {
        User creator = userService.getCurrentUser(jwt);

        List<User> members = new ArrayList<>(memberIds.stream()
                .map(userService::getUserById)
                .toList());

        members.add(creator);

        Chat groupChat = Chat.builder()
                .isGroup(true)
                .chatName(groupName)
                .users(members)
                .build();
        Chat savedGroupChat = chatRepository.save(groupChat);

        return chatMapper.toChatResponse(savedGroupChat, creator.getId());
    }

    public Page<ChatResponse> getAllChatsByUser(Jwt jwt, Pageable pageable) {
        String currentUserId = jwt.getSubject();

        Page<Chat> chatPage = chatRepository.findAllByUsersIdOrderByCreatedAtDesc(currentUserId);

        List<ChatResponse> sortedList = chatPage.stream()
                .map(chat -> chatMapper.toChatResponse(chat, currentUserId))
                .sorted((chat1, chat2) -> {
                    LocalDateTime time1 = (chat1.lastMessageTime() != null) ? chat1.lastMessageTime() : LocalDateTime.MIN;
                    LocalDateTime time2 = (chat2.lastMessageTime() != null) ? chat2.lastMessageTime() : LocalDateTime.MIN;
                    return time2.compareTo(time1);
                } )
                .toList();
        return (Page<ChatResponse>) sortedList;
    }
}
