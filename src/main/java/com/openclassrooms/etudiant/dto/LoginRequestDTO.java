package com.openclassrooms.etudiant.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class LoginRequestDTO {
    @JsonProperty("login")
    private String login;
   
    @JsonProperty("password")
    private String password;
}
