package com.alaaaljanadi.user_service.mapper;

import com.alaaaljanadi.user_service.dto.UserResponse;
import com.alaaaljanadi.user_service.entity.User;
import org.springframework.stereotype.Service;

@Service
public class UserMapper {

    public UserResponse toUserResponse(User user) {
        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setEmail(user.getEmail());
        userResponse.setRole(user.getRole());
        return userResponse;
    }
}
