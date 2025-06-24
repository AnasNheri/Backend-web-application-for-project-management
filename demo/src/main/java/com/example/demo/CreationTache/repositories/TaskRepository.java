package com.example.demo.CreationTache.repositories;
import com.example.demo.CreationTache.entities.Task;
import com.example.demo.CreationTache.entities.Project;
import com.example.demo.CreationTache.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Find all tasks by a specific project ID
    List<Task> findByProjectId(Long projectId);

    // Find all tasks assigned to a specific user
    List<Task> findByAssignedTo(User user);
}
