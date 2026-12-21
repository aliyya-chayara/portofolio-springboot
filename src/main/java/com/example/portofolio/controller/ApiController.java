package com.example.portofolio.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.portofolio.model.ContactMessage;
import com.example.portofolio.model.Education;
import com.example.portofolio.model.Profile;
import com.example.portofolio.model.Project;
import com.example.portofolio.model.Skill;
import com.example.portofolio.service.PortfolioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final PortfolioService service;

    public ApiController(PortfolioService service) {
        this.service = service;
    }

    @GetMapping("/profile")
    public Profile getProfile() {
        return service.getProfile();
    }

    @GetMapping("/educations")
    public List<Education> getEducations() {
        return service.getEducations();
    }

    @GetMapping("/skills")
    public List<Skill> getSkills() {
        return service.getSkills();
    }

    @GetMapping("/projects")
    public List<Project> getProjects() {
        return service.getProjects();
    }

    @GetMapping("/projects/{id}")
public ResponseEntity<Project> getProjectById(@PathVariable Long id) {
    Project project = service.getProjectById(id); // sesuaikan nama method di PortfolioService
    if (project == null) {
        return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(project);
}

@PostMapping("/projects")
public ResponseEntity<Project> createProject(@RequestBody Project project) {
    Project saved = service.addProject(project);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
}
@DeleteMapping("/projects/{id}")
public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
    boolean deleted = service.deleteProjectById(id);
    if (!deleted) {
        return ResponseEntity.notFound().build();
    }
    return ResponseEntity.noContent().build();
}
@PutMapping("/projects/{id}")
public ResponseEntity<Project> updateProject(
        @PathVariable Long id,
        @RequestBody Project updatedProject) {
    Project saved = service.updateProjectById(id, updatedProject);
    if (saved == null) {
        return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(saved);
}


    @PostMapping("/contact")
    public ResponseEntity<?> createMessage(@Valid @RequestBody ContactMessage message) {
        ContactMessage saved = service.addMessage(message);
        return ResponseEntity.status(HttpStatus.CREATED).body(
            Map.of(
                "message", "Pesan berhasil dikirim",
                "data", saved
            )
        );
    }
}
