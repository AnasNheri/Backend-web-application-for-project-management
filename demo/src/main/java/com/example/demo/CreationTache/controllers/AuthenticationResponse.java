package com.example.demo.CreationTache.controllers;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationResponse { //Retourner le token JWT après login ou inscription


    private String token;
}
