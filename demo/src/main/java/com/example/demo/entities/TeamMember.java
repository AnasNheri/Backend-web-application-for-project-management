package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "team_members")
@PrimaryKeyJoinColumn(name = "user_id")
public class TeamMember extends User {

    // Attributs spécifiques au membre d’équipe (optionnel)
    private String role; // e.g. Développeur, Designer

    // Getters and Setters
    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
