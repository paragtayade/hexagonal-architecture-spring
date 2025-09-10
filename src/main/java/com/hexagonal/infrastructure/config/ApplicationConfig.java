package com.hexagonal.infrastructure.config;

import com.hexagonal.application.port.input.UserUseCase;
import com.hexagonal.application.service.UserService;
import com.hexagonal.domain.port.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Spring configuration for application layer beans.
 * This configuration wires the hexagonal architecture components together.
 */
@Configuration
public class ApplicationConfig {
    
    /**
     * Creates the UserService bean implementing UserUseCase.
     * This is the core application service that orchestrates domain logic.
     */
    @Bean
    public UserUseCase userUseCase(UserRepository userRepository) {
        return new UserService(userRepository);
    }
}