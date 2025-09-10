package com.hexagonal.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for User domain entity.
 */
class UserTest {

    @Test
    void shouldCreateUserWithValidData() {
        // Given
        UserId id = UserId.generate();
        Email email = new Email("test@example.com");
        String firstName = "John";
        String lastName = "Doe";
        UserStatus status = UserStatus.ACTIVE;

        // When
        User user = new User(id, email, firstName, lastName, status);

        // Then
        assertNotNull(user);
        assertEquals(id, user.getId());
        assertEquals(email, user.getEmail());
        assertEquals(firstName, user.getFirstName());
        assertEquals(lastName, user.getLastName());
        assertEquals(status, user.getStatus());
        assertEquals("John Doe", user.getFullName());
    }

    @Test
    void shouldThrowExceptionWhenFirstNameIsEmpty() {
        // Given
        UserId id = UserId.generate();
        Email email = new Email("test@example.com");
        String firstName = "";
        String lastName = "Doe";
        UserStatus status = UserStatus.ACTIVE;

        // When & Then
        assertThrows(IllegalArgumentException.class, () -> 
            new User(id, email, firstName, lastName, status));
    }

    @Test
    void shouldActivateInactiveUser() {
        // Given
        User inactiveUser = new User(
            UserId.generate(),
            new Email("test@example.com"),
            "John",
            "Doe",
            UserStatus.INACTIVE
        );

        // When
        User activatedUser = inactiveUser.activate();

        // Then
        assertEquals(UserStatus.ACTIVE, activatedUser.getStatus());
        assertEquals(UserStatus.INACTIVE, inactiveUser.getStatus()); // Original unchanged
    }

    @Test
    void shouldThrowExceptionWhenActivatingActiveUser() {
        // Given
        User activeUser = new User(
            UserId.generate(),
            new Email("test@example.com"),
            "John",
            "Doe",
            UserStatus.ACTIVE
        );

        // When & Then
        assertThrows(IllegalStateException.class, activeUser::activate);
    }

    @Test
    void shouldDeactivateActiveUser() {
        // Given
        User activeUser = new User(
            UserId.generate(),
            new Email("test@example.com"),
            "John",
            "Doe",
            UserStatus.ACTIVE
        );

        // When
        User deactivatedUser = activeUser.deactivate();

        // Then
        assertEquals(UserStatus.INACTIVE, deactivatedUser.getStatus());
        assertEquals(UserStatus.ACTIVE, activeUser.getStatus()); // Original unchanged
    }
}