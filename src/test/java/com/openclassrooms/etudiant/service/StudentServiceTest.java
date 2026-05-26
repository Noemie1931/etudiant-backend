package com.openclassrooms.etudiant.service;

import com.openclassrooms.etudiant.entities.Student;
import com.openclassrooms.etudiant.repository.StudentRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
public class StudentServiceTest {

    private static final String FIRST_NAME = "Jean";
    private static final String LAST_NAME = "Dupont";
    private static final String EMAIL = "jean.dupont@email.com";

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    public void test_findAll_returns_list() {
        // GIVEN
        Student student = new Student();
        student.setFirstName(FIRST_NAME);
        student.setLastName(LAST_NAME);
        student.setEmail(EMAIL);
        when(studentRepository.findAll()).thenReturn(List.of(student));
        // WHEN
        List<Student> students = studentService.findAll();
        // THEN
        assertThat(students).hasSize(1);
        assertThat(students.get(0).getFirstName()).isEqualTo(FIRST_NAME);
    }

    @Test
    public void test_findById_returns_student() {
        // GIVEN
        Student student = new Student();
        student.setFirstName(FIRST_NAME);
        student.setLastName(LAST_NAME);
        student.setEmail(EMAIL);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        // WHEN
        Optional<Student> result = studentService.findById(1L);
        // THEN
        assertThat(result).isPresent();
        assertThat(result.get().getEmail()).isEqualTo(EMAIL);
    }

    @Test
    public void test_findById_not_found_returns_empty() {
        // GIVEN
        when(studentRepository.findById(any())).thenReturn(Optional.empty());
        // WHEN
        Optional<Student> result = studentService.findById(999L);
        // THEN
        assertThat(result).isEmpty();
    }

    @Test
    public void test_save_student() {
        // GIVEN
        Student student = new Student();
        student.setFirstName(FIRST_NAME);
        student.setLastName(LAST_NAME);
        student.setEmail(EMAIL);
        when(studentRepository.save(any())).thenReturn(student);
        // WHEN
        Student saved = studentService.save(student);
        // THEN
        assertThat(saved.getFirstName()).isEqualTo(FIRST_NAME);
        verify(studentRepository).save(student);
    }

    @Test
    public void test_delete_student() {
        // WHEN
        studentService.deleteById(1L);
        // THEN
        verify(studentRepository).deleteById(1L);
    }
}