package com.AAA.Achata.user.service;

import com.AAA.Achata.user.dto.UserResponse;
import com.AAA.Achata.user.mapper.UserMapper;
import com.AAA.Achata.user.model.User;
import com.AAA.Achata.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Transactional
    public void synchronizeUser(Jwt jwt) {
        String userSub = jwt.getSubject();
        String email = jwt.getClaimAsString("email");
        String username = jwt.getClaimAsString("preferred_username");
        String picture = jwt.getClaimAsString("picture");

        User user = userRepository.findById(userSub)
                .orElseGet(() -> User.builder()
                        .id(userSub)
                        .email(email)
                        .username(username)
                        .build());

        user.setImageUrl(picture);
        user.setLastSeen(LocalDateTime.now());

        userRepository.save(user);
    }

    public Page<UserResponse> searchUsers(String query, String currentUserId, Pageable pageable) {
        return userRepository.searchUsers(query, currentUserId, pageable)
                .map(userMapper::toUserResponse);
    }

    public UserResponse getUserProfile(String userId) {
        return userRepository.findById(userId)
                .map(userMapper::toUserResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "use not found"));
    }

    public User getUserById(String userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "use not found"));
    }

    public User getCurrentUser(Jwt jwt) {
        return getUserById(jwt.getSubject());
    }


}
