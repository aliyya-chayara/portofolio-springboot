package com.example.portofolio.service;

import com.example.portofolio.model.ContactMessage;
import com.example.portofolio.model.Education;
import com.example.portofolio.model.Project;
import com.example.portofolio.model.Skill;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PortfolioService {

    private final List<Education> educations = List.of(
            new Education(
                    1L,
                    "2025 - SEKARANG",
                    "D4 / Sarjana Terapan",
                    "Politeknik Kelapa Sawit Citra Widya Edukasi",
                    "Teknologi Rekayasa Perangkat Lunak",
                    "Saat ini menempuh pendidikan Teknologi Rekayasa Perangkat Lunak dan sedang mendalami pengembangan aplikasi web, Java, serta Spring Boot. Fokus utama saya adalah membiasakan diri menulis kode yang rapi dan membangun proyek-proyek latihan secara bertahap."
            ),
            new Education(
                    2L,
                    "2022 - 2025",
                    "SMA",
                    "SMAN 2 MUKOMUKO",
                    "Matematika dan Ilmu Pengetahuan Alam",
                    "Selama bersekolah di SMAN 2 Mukomuko, saya belajar mengatur waktu, bekerja sama dalam tugas kelompok, dan membangun kebiasaan belajar yang konsisten. Masa SMA menjadi titik awal ketertarikan saya pada dunia teknologi dan pemecahan masalah."
            )
    );

    private final List<Skill> skills = List.of(
            new Skill(
                    "Java & Spring Boot",
                    "Menengah",
                    "Membangun aplikasi web berbasis MVC, routing halaman, dan pengolahan data terstruktur."
            ),
            new Skill(
                    "HTML, CSS & Thymeleaf",
                    "Menengah",
                    "Menyusun antarmuka halaman web yang responsif dan dinamis dengan template Thymeleaf."
            ),
            new Skill(
                    "Git & GitHub",
                    "Dasar - Menengah",
                    "Mengelola riwayat perubahan kode, commit, dan sinkronisasi repositori proyek."
            )
    );

    private final List<Project> projects = List.of(
            new Project(
                    "Website Portofolio Pribadi",
                    "Web Aplikasi",
                    "Aplikasi web portofolio multi-halaman yang menampilkan profil, riwayat pendidikan, kemampuan, proyek, dan formulir kontak.",
                    "Java, Spring Boot, Thymeleaf, CSS"
            ),
            new Project(
                    "Catatan & Latihan Pemrograman",
                    "Pengembangan Web",
                    "Kumpulan latihan pembuatan halaman, komponen antarmuka, dan alur navigasi antarhalaman.",
                    "HTML5, CSS3, Git"
            )
    );

    private final List<ContactMessage> messages = new ArrayList<>();

    public String getSiteTitle() {
        return "ALIYYA RAENI CHAYARA — Portofolio";
    }

    public String getBrandName() {
        return "Portofolio.";
    }

    public String getNamaLengkap() {
        return "Aliyya Raeni Chayara";
    }

    public String getEmailKontak() {
        return "aliyya@mhs.cwe.ac.id";
    }

    public List<Education> getEducations() {
        return educations;
    }

    public Education findEducationById(Long id) {
        return educations.stream()
                .filter(edu -> edu.id().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void addMessage(ContactMessage message) {
        messages.add(message);
    }

    public List<ContactMessage> getMessages() {
        return List.copyOf(messages);
    }
}
