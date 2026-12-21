package com.example.portofolio.controller;

import com.example.portofolio.model.ContactMessage;
import com.example.portofolio.model.Education;
import com.example.portofolio.service.PortfolioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PageController {

    private final PortfolioService service;

    public PageController(PortfolioService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("profile", service.getProfile());
        model.addAttribute("educations", service.getEducations());
        model.addAttribute("skills", service.getSkills());
        model.addAttribute("projects", service.getProjects());
        if (!model.containsAttribute("contactMessage")) {
            model.addAttribute("contactMessage", new ContactMessage());
        }
        return "index";
    }

    @PostMapping("/contact")
    public String submitContactForm(
            @Valid @ModelAttribute("contactMessage") ContactMessage contactMessage,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("profile", service.getProfile());
            model.addAttribute("educations", service.getEducations());
            model.addAttribute("skills", service.getSkills());
            model.addAttribute("projects", service.getProjects());
            model.addAttribute("contactError", "Periksa kembali isian formulir kontak.");
            return "index";
        }
        service.addMessage(contactMessage);
        redirectAttributes.addFlashAttribute("contactSuccess", "Pesan berhasil dikirim!");
        return "redirect:/#kontak";
        
    }

    @GetMapping("/pendidikan/{id}")
public String pendidikanDetail(@PathVariable Long id, Model model) {
    Education education = service.findEducationById(id);
    if (education == null) {
        return "redirect:/#pendidikan";
    }
    model.addAttribute("edu", education);
    model.addAttribute("profile", service.getProfile());
    return "pendidikan-detail";
}

}
