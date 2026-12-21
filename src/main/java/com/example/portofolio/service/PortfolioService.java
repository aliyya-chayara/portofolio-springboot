package com.example.portofolio.service;

import com.example.portofolio.model.ContactMessage;
import com.example.portofolio.model.Education;
import com.example.portofolio.model.Profile;
import com.example.portofolio.model.Project;
import com.example.portofolio.model.Skill;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PortfolioService {

    private final Profile profile;
    private final List<Education> educations;
    private final List<Skill> skills;
    private final List<Project> projects;
    private final List<ContactMessage> messages = new ArrayList<>();
    private final AtomicLong messageIdCounter = new AtomicLong(1);

    public PortfolioService() {
        this.profile = createProfile();
        this.educations = createEducations();
        this.skills = createSkills();
        this.projects = createProjects();
    }

    private Profile createProfile() {
        return new Profile(
                "ALIYYA RAENI CHAYARA",
                "202515005",
                "Teknologi Rekayasa Perangkat Lunak",
                "/image/WhatsApp Image 2026-12-20 at 19.24.30.jpeg",
                "Mahasiswa Politeknik Kelapa Sawit Citra Widya Edukasi dengan program studi Teknologi Rekayasa Perangkat Lunak, yang memiliki minat besar dalam pengembangan perangkat lunak dan teknologi terkini. Aku juga aktif mengikuti berbagai kegiatan kampus terutama dalam lingkungan program studi, yang memungkinkan aku untuk terus mengembangkan keterampilan dan pengetahuan di bidang teknologi.",
                "aliyya@mhs.cwe.ac.id",
                "https://github.com/aliyya-chayara"
        );
    }

    private List<Education> createEducations() {
    return List.of(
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
}

public Education findEducationById(Long id) {
    return educations.stream()
            .filter(edu -> edu.id().equals(id))
            .findFirst()
            .orElse(null);
}


    private List<Skill> createSkills() {
    return List.of(
            new Skill(
                    1L,
                    "Java",
                    "Menengah",
                    "Backend",
                    "Menguasai konsep dasar pemrograman berorientasi objek dan struktur logika aplikasi. Terbiasa menggunakannya untuk membangun alur program backend yang rapi."
            ),
            new Skill(
                    2L,
                    "Spring Boot",
                    "Dasar",
                    "Backend",
                    "Mampu membuat aplikasi web dan layanan backend dengan struktur proyek standar. Masih terus mendalami konfigurasi dan integrasi fitur lanjutan secara bertahap."
            ),
            new Skill(
                    3L,
                    "HTML & CSS",
                    "Menengah",
                    "Frontend",
                    "Dapat menyusun struktur halaman web serta mengatur tata letak dan tampilan responsif. Cocok untuk menerjemahkan desain menjadi antarmuka yang nyaman dilihat."
            ),
            new Skill(
                    4L,
                    "Git & GitHub",
                    "Menengah",
                    "Tools",
                    "Terbiasa mencatat riwayat perubahan kode menggunakan commit dan branch. Mampu melakukan sinkronisasi antara proyek lokal dan repositori jarak jauh."
            ),
            new Skill(
                    5L,
                    "SQL",
                    "Dasar",
                    "Database",
                    "Memahami perintah dasar untuk mengambil, menyaring, dan mengelola data pada tabel. Sedang memperkuat pemahaman pada perancangan relasi antar tabel."
            )
    );
}


    private List<Project> createProjects() {
        List<Project> list = new ArrayList<>();
        list.add(new Project(
                1L,
                "Aplikasi Portofolio Web",
                "Website portofolio pribadi untuk menampilkan profil, pendidikan, keahlian, proyek, dan form kontak.",
                "Java, Spring Boot, Thymeleaf, HTML/CSS"
        ));
        list.add(new Project(
                2L,
                "Sistem Manajemen Tugas",
                "Aplikasi sederhana untuk mencatat daftar tugas harian, tenggat waktu, dan status penyelesaian.",
                "Java, Spring Boot, MySQL"
        ));
        list.add(new Project(
                3L,
                "Landing Page Kampus",
                "Halaman informasi kegiatan mahasiswa dan profil program studi dengan tampilan responsif.",
                "HTML, CSS, JavaScript"
        ));
        return list;
    }

    public Profile getProfile() {
        return profile;
    }

    public List<Education> getEducations() {
        return educations;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public List<ContactMessage> getMessages() {
        return Collections.unmodifiableList(messages);
    }

    public ContactMessage addMessage(ContactMessage message) {
        message.setId(messageIdCounter.getAndIncrement());
        message.setDikirimPada(LocalDateTime.now());
        messages.add(message);
        return message;
    }
}
