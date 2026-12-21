package com.example.portofolio.controller;

import com.example.portofolio.model.ContactMessage;
import com.example.portofolio.service.PortfolioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PageController {

    private final PortfolioService portfolioService;

    public PageController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("siteTitle", portfolioService.getSiteTitle());
        model.addAttribute("brandName", portfolioService.getBrandName());
        model.addAttribute("namaLengkap", portfolioService.getNamaLengkap());
        model.addAttribute("emailKontak", portfolioService.getEmailKontak());
        model.addAttribute("educations", portfolioService.getEducations());
        model.addAttribute("skills", portfolioService.getSkills());
        model.addAttribute("projects", portfolioService.getProjects());

        if (!model.containsAttribute("contactForm")) {
            model.addAttribute("contactForm", new ContactMessage("", "", ""));
        }
        return "index";
    }

    @PostMapping("/kontak")
    public String kirimKontak(@ModelAttribute("contactForm") ContactMessage contactForm,
                              RedirectAttributes redirectAttributes) {
        portfolioService.addMessage(contactForm);
        redirectAttributes.addFlashAttribute("terkirim", true);
        return "redirect:/";
    }
}
