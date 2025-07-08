package com.example.demo.CreationTache.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/democontroller")
public class DemoController { //Sert pour tester que le token est bien accepté dans les requêtes sécurisées

    @GetMapping
    public ResponseEntity<String> sayHello(){
        return ResponseEntity.ok("Helloooooo");
    }
}
