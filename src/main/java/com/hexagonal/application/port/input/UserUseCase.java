package com.hexagonal.application.port.input;

import com.hexagonal.application.port.output.UserResponse;

import java.util.List;
import java.util.Optional;

/**
 * Input port defining user-related use cases.
 * This interface defines the contract for user operations from the application perspective.
 */
public interface UserUseCase {
    
    /**
     * Create a new user.
     * @param command the create user command
     * @return the created user response
     */
    UserResponse createUser(CreateUserCommand command);
    
    /**
     * Find a user by ID.
     * @param userId the user ID
     * @return the user response if found, empty otherwise
     */
    Optional<UserResponse> findUserById(String userId);
    
    /**
     * Find a user by email.
     * @param email the email address
     * @return the user response if found, empty otherwise
     */
    Optional<UserResponse> findUserByEmail(String email);
    
    /**
     * Get all users.
     * @return list of all user responses
     */
    List<UserResponse> getAllUsers();
    
    /**
     * Activate a user.
     * @param userId the user ID
     * @return the updated user response
     */
    UserResponse activateUser(String userId);
    
    /**
     * Deactivate a user.
     * @param userId the user ID
     * @return the updated user response
     */
    UserResponse deactivateUser(String userId);
    
    /**
     * Delete a user.
     * @param userId the user ID
     * @return true if user was deleted, false if not found
     */
    boolean deleteUser(String userId);
}