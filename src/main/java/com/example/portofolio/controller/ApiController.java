package com.example.portofolio.controller;

import com.example.portofolio.model.ContactMessage;
import com.example.portofolio.model.Education;
import com.example.portofolio.model.Project;
import com.example.portofolio.model.Skill;
import com.example.portofolio.service.PortfolioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final PortfolioService portfolioService;

    public ApiController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping("/pendidikan")
    public List<Education> getEducations() {
        return portfolioService.getEducations();
    }

    @GetMapping("/kemampuan")
    public List<Skill> getSkills() {
        return portfolioService.getSkills();
    }

    @GetMapping("/proyek")
    public List<Project> getProjects() {
        return portfolioService.getProjects();
    }

    @PostMapping("/kontak")
    public Map<String, Object> postMessage(@RequestBody ContactMessage message) {
        portfolioService.addMessage(message);
        return Map.of(
                "status", "ok",
                "message", "Pesan berhasil dikirim!"
        );
    }
}
