package com.example.portofolio.model;

public record Skill(
        Long id,
        String nama,
        String tingkatPenguasaan,
        String kategori,
        String keterangan
) {}
