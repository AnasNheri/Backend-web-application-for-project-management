package com.example.demo.CreationTache.controllers;
import com.example.demo.CreationTache.entities.Project;
import com.example.demo.CreationTache.entities.Role;
import com.example.demo.CreationTache.entities.User;
import com.example.demo.CreationTache.repositories.ProjectRepository;
import com.example.demo.CreationTache.repositories.UserRepository;
import com.example.demo.CreationTache.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.CreationTache.controllers.UserRequestDTO;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody UserRequestDTO dto) {
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setFirstname(dto.getFirstname());
        user.setLastname(dto.getLastname());
        user.setPassword(dto.getPassword());
        user.setRole(Role.valueOf(dto.getRole()));
/*
        List<Project> projects = projectRepository.findAllById(dto.getProjectIds());
        user.setProjects(projects);

        // Mettre à jour la relation inverse (optionnel mais recommandé)
        for (Project p : projects) {
            List<User> members = p.getMembers();
            if (!members.contains(user)) {
                members.add(user);
                projectRepository.save(p);  // <-- Sauvegarder la modification côté projet
            }
        }*/
        userRepository.save(user);
        return ResponseEntity.ok("User created");
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        return ResponseEntity.ok(userService.updateUser(id, user));
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
