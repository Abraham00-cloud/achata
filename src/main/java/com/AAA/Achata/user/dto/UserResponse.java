package com.AAA.Achata.user.dto;

import java.time.LocalDateTime;

public record UserResponse(
        String id,
        String username,
        String email,
        String imageUrl,
        LocalDateTime lastSeen,
        boolean isOnline

) {
}
