package com.example.demo.CreationTache.controllers;
import com.example.demo.CreationTache.entities.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest { //Représenter les données reçues pendant l'inscription
    private String firstname;
    private String lastname;
    private String email;
    private String password;
    private Role role;
}
