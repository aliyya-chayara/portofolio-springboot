package com.example.portofolio.model;

public record Skill(
        Long id,
        String nama,
        String tingkatPenguasaan, // misal: "Menengah", "Mahir", atau "85%"
        String kategori
) {}
