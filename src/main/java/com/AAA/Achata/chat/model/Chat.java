package com.AAA.Achata.chat.model;

import com.AAA.Achata.common.BaseAuditingEntity;
import com.AAA.Achata.message.model.Message;
import com.AAA.Achata.user.model.User;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Chat extends BaseAuditingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    private String chatName;

    @ManyToMany
    @JoinTable(name = "chat_participants", joinColumns = @JoinColumn(name = "chat_id"),
    inverseJoinColumns = @JoinColumn(name = "user_id"))
    private List<User> users;

    @OneToMany(mappedBy = "chat")
    private List<Message> messages;

    private String groupImageUrl;


    public boolean isGroup;

    @Transient
    public String getChatName(String currentUserId) {
        if (this.isGroup()) {
            return chatName;
        }
        return users.stream()
                .filter(user -> !user.getId().equals(currentUserId))
                .map(User::getUsername)
                .findFirst()
                .orElse("Deleted user");
    }

    @Transient
    public String getChatImage(String currentUserId) {
        if (this.isGroup()) {
            return groupImageUrl;
        }

        return users.stream()
                .filter(user -> !user.getId().equals(currentUserId))
                .map(User::getImageUrl)
                .findFirst()
                .orElse("default-avatar.png");
    }



}
