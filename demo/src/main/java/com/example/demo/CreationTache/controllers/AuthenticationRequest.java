package com.example.demo.CreationTache.controllers;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationRequest { //Représenter les données reçues pendant le login

    private String email;

    private String password;
}
