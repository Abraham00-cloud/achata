package com.AAA.Achata.user.model;

import com.AAA.Achata.chat.model.Chat;
import com.AAA.Achata.common.BaseAuditingEntity;
import com.AAA.Achata.message.model.Message;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User extends BaseAuditingEntity {
    @Id
    private String id;
    @Column(unique = true, nullable = false)
    private String username;
    @Column(unique = true ,nullable = false)
    private String email;
    private String imageUrl;
    private LocalDateTime lastSeen;
    @ManyToMany(mappedBy = "users")
    private List<Chat> chat;

    @OneToMany(mappedBy = "sender")
    private List<Message> sentMessages;

    @Transient
    public boolean isOnline() {
        if (lastSeen == null) {
            return false;
        }
        return lastSeen.isAfter(LocalDateTime.now().minusMinutes(5));
    }

}
