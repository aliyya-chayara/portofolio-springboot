package com.example.portofolio.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Project {
    private Long id;

    @NotBlank(message = "Judul proyek wajib diisi")
    @Size(max = 120, message = "Judul maksimal 120 karakter")
    private String judul;

    @NotBlank(message = "Deskripsi proyek wajib diisi")
    @Size(max = 1000, message = "Deskripsi maksimal 1000 karakter")
    private String deskripsi;

    @NotBlank(message = "Teknologi yang dipakai wajib diisi")
    private String teknologi;

    public Project() {}

    public Project(Long id, String judul, String deskripsi, String teknologi) {
        this.id = id;
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.teknologi = teknologi;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    public String getTeknologi() { return teknologi; }
    public void setTeknologi(String teknologi) { this.teknologi = teknologi; }
}

