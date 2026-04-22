package com.AAA.Achata.user.mapper;

import com.AAA.Achata.user.dto.UserResponse;
import com.AAA.Achata.user.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserMapper {
    public UserResponse toUserResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getImageUrl(),
                user.getLastSeen(),
                user.isOnline()
        );
    }
}
