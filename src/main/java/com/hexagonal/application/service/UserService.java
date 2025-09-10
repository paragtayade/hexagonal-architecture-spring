package com.hexagonal.application.service;

import com.hexagonal.application.port.input.CreateUserCommand;
import com.hexagonal.application.port.input.UserUseCase;
import com.hexagonal.application.port.output.UserResponse;
import com.hexagonal.domain.model.Email;
import com.hexagonal.domain.model.User;
import com.hexagonal.domain.model.UserId;
import com.hexagonal.domain.model.UserStatus;
import com.hexagonal.domain.port.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Application service implementing user use cases.
 * This orchestrates domain objects and coordinates with infrastructure through ports.
 */
public class UserService implements UserUseCase {
    
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse createUser(CreateUserCommand command) {
        // Validate business rules
        Email email = new Email(command.getEmail());
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("User with email " + email.getValue() + " already exists");
        }

        // Create domain object
        User user = new User(
            UserId.generate(),
            email,
            command.getFirstName(),
            command.getLastName(),
            UserStatus.ACTIVE
        );

        // Save and return
        User savedUser = userRepository.save(user);
        return UserResponse.from(savedUser);
    }

    @Override
    public Optional<UserResponse> findUserById(String userId) {
        UserId id = UserId.from(userId);
        return userRepository.findById(id)
            .map(UserResponse::from);
    }

    @Override
    public Optional<UserResponse> findUserByEmail(String email) {
        Email emailValue = new Email(email);
        return userRepository.findByEmail(emailValue)
            .map(UserResponse::from);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
            .map(UserResponse::from)
            .collect(Collectors.toList());
    }

    @Override
    public UserResponse activateUser(String userId) {
        UserId id = UserId.from(userId);
        User user = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + userId));
        
        User activatedUser = user.activate();
        User savedUser = userRepository.save(activatedUser);
        return UserResponse.from(savedUser);
    }

    @Override
    public UserResponse deactivateUser(String userId) {
        UserId id = UserId.from(userId);
        User user = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + userId));
        
        User deactivatedUser = user.deactivate();
        User savedUser = userRepository.save(deactivatedUser);
        return UserResponse.from(savedUser);
    }

    @Override
    public boolean deleteUser(String userId) {
        UserId id = UserId.from(userId);
        return userRepository.deleteById(id);
    }
}