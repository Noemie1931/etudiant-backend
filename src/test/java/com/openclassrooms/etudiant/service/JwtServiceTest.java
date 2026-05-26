package com.openclassrooms.etudiant.service;

import com.openclassrooms.etudiant.entities.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
public class JwtServiceTest {

    @Autowired
    private JwtService jwtService;

    private User user;

    @BeforeEach
    public void setUp() {
        user = new User();
        user.setLogin("test.user");
        user.setPassword("password");
        user.setFirstName("Test");
        user.setLastName("User");
    }

    @Test
    public void test_generateToken_returns_token() {
        String token = jwtService.generateToken(user);
        assertThat(token).isNotNull();
        assertThat(token).isNotEmpty();
    }

    @Test
    public void test_extractUsername_returns_login() {
        String token = jwtService.generateToken(user);
        String username = jwtService.extractUsername(token);
        assertThat(username).isEqualTo("test.user");
    }

    @Test
    public void test_isTokenValid_returns_true() {
        String token = jwtService.generateToken(user);
        boolean valid = jwtService.isTokenValid(token, user);
        assertThat(valid).isTrue();
    }

    @Test
    public void test_isTokenValid_wrong_user_returns_false() {
        String token = jwtService.generateToken(user);
        User otherUser = new User();
        otherUser.setLogin("other.user");
        boolean valid = jwtService.isTokenValid(token, otherUser);
        assertThat(valid).isFalse();
    }
}