package com.nimbus.user.user.service;

import com.nimbus.user.exception.UserAlreadyExistsException;
import com.nimbus.user.user.dto.UserRequest;
import com.nimbus.user.user.dto.UserResponse;
import com.nimbus.user.user.entity.User;
import com.nimbus.user.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse register(UserRequest userRequest) {
        if ( userRepository.findByEmail(userRequest.email()).isPresent()) {
            throw new UserAlreadyExistsException(userRequest.email());
        } else {
            User user = userRepository.save(buildUserEntity(userRequest));
            return new UserResponse(
                    user.getId().toString(),
                    user.getFirstName(),
                    user.getLastName(),
                    user.getEmail(),
                    user.getPhoneNumber(),
                    user.getCreatedAt());
        }
    }

    private User buildUserEntity(UserRequest userRequest) {
        User user = new User();
        user.setEmail(userRequest.email());
        user.setPassword(userRequest.password());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        user.setFirstName(userRequest.firstName());
        user.setLastName(userRequest.lastName());
        user.setPhoneNumber(userRequest.phoneNumber());
        return user;
    }
}
