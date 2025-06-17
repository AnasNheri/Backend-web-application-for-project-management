package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "project_leaders")
@PrimaryKeyJoinColumn(name = "user_id")
public class ProjectLeader extends User {

    // Attributs spécifiques au chef de projet (optionnel)
    private String department;

    // Getters and Setters
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
