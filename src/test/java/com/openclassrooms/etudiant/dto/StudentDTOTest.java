package com.openclassrooms.etudiant.dto;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class StudentDTOTest {

    @Test
    public void test_student_dto_getters_setters() {
        StudentDTO dto = new StudentDTO();
        dto.setId(1L);
        dto.setFirstName("Jean");
        dto.setLastName("Dupont");
        dto.setEmail("jean@email.com");

        assertThat(dto.getId()).isEqualTo(1L);
        assertThat(dto.getFirstName()).isEqualTo("Jean");
        assertThat(dto.getLastName()).isEqualTo("Dupont");
        assertThat(dto.getEmail()).isEqualTo("jean@email.com");
    }
}