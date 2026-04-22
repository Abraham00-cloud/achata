package com.AAA.Achata.chat.repository;

import com.AAA.Achata.chat.model.Chat;
import com.AAA.Achata.user.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ChatRepository extends JpaRepository<Chat, String> {

    @Query("""
            SELECT c FROM Chat c
            JOIN c.users u
            WHERE u IN (:user1, :user2)
            AND c.isGroup = false
            GROUP BY c
            HAVING COUNT(c) = 2
            """)
    Optional<Chat> findPrivateChatBetweenUsers(
            @Param("user1")User user1,
            @Param("user2")User user2
    );

    Page<Chat> findAllByUsersIdOrderByCreatedAtDesc(String userId);
}
