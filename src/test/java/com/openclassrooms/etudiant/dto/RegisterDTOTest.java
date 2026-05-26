package com.openclassrooms.etudiant.dto;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class RegisterDTOTest {

    @Test
    public void test_register_dto_getters_setters() {
        RegisterDTO dto = new RegisterDTO();
        dto.setFirstName("John");
        dto.setLastName("Doe");
        dto.setLogin("john.doe");
        dto.setPassword("password");

        assertThat(dto.getFirstName()).isEqualTo("John");
        assertThat(dto.getLastName()).isEqualTo("Doe");
        assertThat(dto.getLogin()).isEqualTo("john.doe");
        assertThat(dto.getPassword()).isEqualTo("password");
    }
}