package com.example.demo.CreationTache.controllers;
import com.example.demo.CreationTache.services.AuthenticationService;
import com.example.demo.CreationTache.controllers.AuthenticationRequest;
import com.example.demo.CreationTache.controllers.AuthenticationResponse;
import com.example.demo.CreationTache.controllers.RegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService service;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(//Reçoit les infos d’inscription (prénom, email…)
            @RequestBody RegisterRequest request
    ) {
        return ResponseEntity.ok(service.register(request));
    }

    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(//Reçoit email + password
            @RequestBody AuthenticationRequest request
    ) {
        return ResponseEntity.ok(service.authenticate(request));
    }

    // ✅ Méthode accessible uniquement aux utilisateurs avec le rôle "Manager"
    @GetMapping("/manager-data")
    @PreAuthorize("hasRole('Manager')")
    public ResponseEntity<String> managerOnlyEndpoint() {
        return ResponseEntity.ok("Hello Manager! You can see this.");
    }
}
