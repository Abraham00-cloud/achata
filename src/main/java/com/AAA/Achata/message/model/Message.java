package com.AAA.Achata.message.model;

import com.AAA.Achata.chat.model.Chat;
import com.AAA.Achata.common.BaseAuditingEntity;
import com.AAA.Achata.user.model.User;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = "messages")
public class Message extends BaseAuditingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Enumerated(EnumType.STRING)
    private MessageState state;

    @ManyToOne
    @JoinColumn(name = "chat_id", nullable = false)
    private Chat chat;

    @ManyToOne
    @JoinColumn(name = "sender_id", nullable = false)
    private User sender;

    private String mediaUrl;

    @Transient
    public boolean isMine(String currentUserId) {
        return sender != null && sender.getId().equals(currentUserId);
    }

    @Transient
    public void markAsRead() {
        if (this.state != MessageState.READ )
            this.state = MessageState.READ;
    }
}
