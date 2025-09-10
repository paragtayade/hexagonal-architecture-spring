package com.hexagonal.infrastructure.adapter.persistence;

import com.hexagonal.domain.model.Email;
import com.hexagonal.domain.model.User;
import com.hexagonal.domain.model.UserId;
import com.hexagonal.domain.model.UserStatus;
import jakarta.persistence.*;

/**
 * JPA Entity for User persistence.
 * This is an infrastructure concern and maps between domain objects and database.
 */
@Entity
@Table(name = "users")
public class UserEntity {
    
    @Id
    private String id;
    
    @Column(unique = true, nullable = false)
    private String email;
    
    @Column(nullable = false)
    private String firstName;
    
    @Column(nullable = false)
    private String lastName;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus status;

    // Default constructor for JPA
    public UserEntity() {}

    public UserEntity(String id, String email, String firstName, String lastName, UserStatus status) {
        this.id = id;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.status = status;
    }

    public static UserEntity from(User user) {
        return new UserEntity(
            user.getId().getValue(),
            user.getEmail().getValue(),
            user.getFirstName(),
            user.getLastName(),
            user.getStatus()
        );
    }

    public User toDomain() {
        return new User(
            UserId.from(id),
            new Email(email),
            firstName,
            lastName,
            status
        );
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }
}