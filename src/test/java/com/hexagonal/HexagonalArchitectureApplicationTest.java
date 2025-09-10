package com.hexagonal;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

/**
 * Integration test for the Spring Boot application.
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application-test.properties")
class HexagonalArchitectureApplicationTest {

    @Test
    void contextLoads() {
        // This test ensures that the Spring context loads successfully
        // with all the hexagonal architecture components properly wired
    }
}