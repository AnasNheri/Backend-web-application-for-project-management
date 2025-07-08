package com.example.demo.CreationTache.repositories;
import com.example.demo.CreationTache.entities.Task;
import com.example.demo.CreationTache.entities.Project;
import com.example.demo.CreationTache.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByProject(Project project); // Trouver les tâches par projet

    List<Task> findByAssignedTo(User user); // Trouver les tâches assignées à un utilisateur
}
