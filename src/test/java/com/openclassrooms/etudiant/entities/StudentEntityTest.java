package com.openclassrooms.etudiant.entities;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class StudentEntityTest {

    @Test
    public void test_student_getters_setters() {
        Student student = new Student();
        student.setFirstName("Jean");
        student.setLastName("Dupont");
        student.setEmail("jean.dupont@email.com");

        assertThat(student.getFirstName()).isEqualTo("Jean");
        assertThat(student.getLastName()).isEqualTo("Dupont");
        assertThat(student.getEmail()).isEqualTo("jean.dupont@email.com");
    }

    @Test
    public void test_student_constructor() {
        Student student = new Student(1L, "Jean", "Dupont", "jean@email.com", null, null);
        assertThat(student.getId()).isEqualTo(1L);
        assertThat(student.getFirstName()).isEqualTo("Jean");
    }
}