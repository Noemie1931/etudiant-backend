package com.openclassrooms.etudiant.mapper;

import com.openclassrooms.etudiant.dto.StudentDTO;
import com.openclassrooms.etudiant.entities.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
public class StudentDtoMapperTest {

    @Autowired
    private StudentDtoMapper studentDtoMapper;

    @Test
    public void test_toDto() {
        Student student = new Student();
        student.setFirstName("Jean");
        student.setLastName("Dupont");
        student.setEmail("jean@email.com");

        StudentDTO dto = studentDtoMapper.toDto(student);

        assertThat(dto.getFirstName()).isEqualTo("Jean");
        assertThat(dto.getLastName()).isEqualTo("Dupont");
        assertThat(dto.getEmail()).isEqualTo("jean@email.com");
    }

    @Test
    public void test_toEntity() {
        StudentDTO dto = new StudentDTO();
        dto.setFirstName("Jean");
        dto.setLastName("Dupont");
        dto.setEmail("jean@email.com");

        Student student = studentDtoMapper.toEntity(dto);

        assertThat(student.getFirstName()).isEqualTo("Jean");
        assertThat(student.getLastName()).isEqualTo("Dupont");
        assertThat(student.getEmail()).isEqualTo("jean@email.com");
    }
}