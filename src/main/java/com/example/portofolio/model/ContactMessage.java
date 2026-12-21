package com.example.portofolio.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class ContactMessage {
    private Long id;

    @NotBlank(message = "Nama wajib diisi")
    private String nama;

    @NotBlank(message = "Email wajib diisi")
    @Email(message = "Format email tidak valid")
    private String email;

    @NotBlank(message = "Pesan wajib diisi")
    @Size(max = 1000, message = "Pesan maksimal 1000 karakter")
    private String pesan;

    private LocalDateTime dikirimPada;

    public ContactMessage() {}

    public ContactMessage(Long id, String nama, String email, String pesan, LocalDateTime dikirimPada) {
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.pesan = pesan;
        this.dikirimPada = dikirimPada;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPesan() { return pesan; }
    public void setPesan(String pesan) { this.pesan = pesan; }

    public LocalDateTime getDikirimPada() { return dikirimPada; }
    public void setDikirimPada(LocalDateTime dikirimPada) { this.dikirimPada = dikirimPada; }
}
