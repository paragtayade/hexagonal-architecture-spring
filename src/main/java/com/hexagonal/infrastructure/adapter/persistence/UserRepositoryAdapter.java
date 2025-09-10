package com.hexagonal.infrastructure.adapter.persistence;

import com.hexagonal.domain.model.Email;
import com.hexagonal.domain.model.User;
import com.hexagonal.domain.model.UserId;
import com.hexagonal.domain.port.UserRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adapter that implements the UserRepository domain port using JPA.
 * This bridges the gap between the domain layer and infrastructure.
 */
@Component
public class UserRepositoryAdapter implements UserRepository {
    
    private final UserJpaRepository jpaRepository;

    public UserRepositoryAdapter(UserJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public User save(User user) {
        UserEntity entity = UserEntity.from(user);
        UserEntity savedEntity = jpaRepository.save(entity);
        return savedEntity.toDomain();
    }

    @Override
    public Optional<User> findById(UserId id) {
        return jpaRepository.findById(id.getValue())
            .map(UserEntity::toDomain);
    }

    @Override
    public Optional<User> findByEmail(Email email) {
        return jpaRepository.findByEmail(email.getValue())
            .map(UserEntity::toDomain);
    }

    @Override
    public List<User> findAll() {
        return jpaRepository.findAll().stream()
            .map(UserEntity::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public boolean deleteById(UserId id) {
        if (jpaRepository.existsById(id.getValue())) {
            jpaRepository.deleteById(id.getValue());
            return true;
        }
        return false;
    }

    @Override
    public boolean existsByEmail(Email email) {
        return jpaRepository.existsByEmail(email.getValue());
    }
}