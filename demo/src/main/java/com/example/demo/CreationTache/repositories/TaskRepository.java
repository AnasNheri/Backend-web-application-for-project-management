package com.example.demo.CreationTache.repositories;

import com.example.demo.CreationTache.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}