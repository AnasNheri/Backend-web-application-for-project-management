package com.example.demo.CreationTache.controllers;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
public class UserRequestDTO {
    private String email;
    private String firstname;
    private String lastname;
    private String password;
    private String role;
    private List<Long> projectIds;
}

