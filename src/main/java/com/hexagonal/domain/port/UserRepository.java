package com.hexagonal.domain.port;

import com.hexagonal.domain.model.Email;
import com.hexagonal.domain.model.User;
import com.hexagonal.domain.model.UserId;

import java.util.List;
import java.util.Optional;

/**
 * Repository port for User entity.
 * This is a domain port (interface) that defines the contract for user persistence.
 * The actual implementation will be provided by the infrastructure layer.
 */
public interface UserRepository {
    
    /**
     * Save a user to the repository.
     * @param user the user to save
     * @return the saved user
     */
    User save(User user);
    
    /**
     * Find a user by their ID.
     * @param id the user ID
     * @return the user if found, empty otherwise
     */
    Optional<User> findById(UserId id);
    
    /**
     * Find a user by their email address.
     * @param email the email address
     * @return the user if found, empty otherwise
     */
    Optional<User> findByEmail(Email email);
    
    /**
     * Find all users in the repository.
     * @return list of all users
     */
    List<User> findAll();
    
    /**
     * Delete a user by their ID.
     * @param id the user ID
     * @return true if user was deleted, false if not found
     */
    boolean deleteById(UserId id);
    
    /**
     * Check if a user exists with the given email.
     * @param email the email address
     * @return true if user exists, false otherwise
     */
    boolean existsByEmail(Email email);
}