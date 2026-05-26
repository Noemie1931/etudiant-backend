package com.openclassrooms.etudiant.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.openclassrooms.etudiant.dto.StudentDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void test_findAll_unauthorized() throws Exception {
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser
    public void test_findAll_authorized_returns_empty_list() throws Exception {
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    @WithMockUser
    public void test_create_student_returns_201() throws Exception {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setFirstName("Jean");
        studentDTO.setLastName("Dupont");
        studentDTO.setEmail("jean.create@email.com");

        mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(studentDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName").value("Jean"))
                .andExpect(jsonPath("$.lastName").value("Dupont"));
    }

    @Test
    @WithMockUser
    public void test_findById_not_found_returns_404() throws Exception {
        mockMvc.perform(get("/api/students/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser
    public void test_create_and_findById() throws Exception {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setFirstName("Marie");
        studentDTO.setLastName("Martin");
        studentDTO.setEmail("marie.martin@email.com");

        MvcResult result = mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(studentDTO)))
                .andExpect(status().isCreated())
                .andReturn();

        StudentDTO created = objectMapper.readValue(
                result.getResponse().getContentAsString(), StudentDTO.class);

        mockMvc.perform(get("/api/students/" + created.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Marie"));
    }

    @Test
    @WithMockUser
    public void test_create_and_update() throws Exception {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setFirstName("Pierre");
        studentDTO.setLastName("Durand");
        studentDTO.setEmail("pierre.durand@email.com");

        MvcResult result = mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(studentDTO)))
                .andExpect(status().isCreated())
                .andReturn();

        StudentDTO created = objectMapper.readValue(
                result.getResponse().getContentAsString(), StudentDTO.class);

        created.setFirstName("Pierre-Henri");
        mockMvc.perform(put("/api/students/" + created.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(created)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Pierre-Henri"));
    }

    @Test
    @WithMockUser
    public void test_create_and_delete() throws Exception {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setFirstName("Sophie");
        studentDTO.setLastName("Bernard");
        studentDTO.setEmail("sophie.bernard@email.com");

        MvcResult result = mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(studentDTO)))
                .andExpect(status().isCreated())
                .andReturn();

        StudentDTO created = objectMapper.readValue(
                result.getResponse().getContentAsString(), StudentDTO.class);

        mockMvc.perform(delete("/api/students/" + created.getId()))
                .andExpect(status().isNoContent());
    }
}