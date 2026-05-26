package com.openclassrooms.etudiant.entities;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class UserEntityTest {

    @Test
    public void test_user_getters_setters() {
        User user = new User();
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setLogin("john.doe");
        user.setPassword("password");

        assertThat(user.getFirstName()).isEqualTo("John");
        assertThat(user.getLastName()).isEqualTo("Doe");
        assertThat(user.getLogin()).isEqualTo("john.doe");
        assertThat(user.getPassword()).isEqualTo("password");
        assertThat(user.getUsername()).isEqualTo("john.doe");
    }

    @Test
    public void test_user_account_non_expired() {
        User user = new User();
        assertThat(user.isAccountNonExpired()).isTrue();
    }

    @Test
    public void test_user_account_non_locked() {
        User user = new User();
        assertThat(user.isAccountNonLocked()).isTrue();
    }

    @Test
    public void test_user_credentials_non_expired() {
        User user = new User();
        assertThat(user.isCredentialsNonExpired()).isTrue();
    }

    @Test
    public void test_user_is_enabled() {
        User user = new User();
        assertThat(user.isEnabled()).isTrue();
    }

    @Test
    public void test_user_authorities_empty() {
        User user = new User();
        assertThat(user.getAuthorities()).isEmpty();
    }
}