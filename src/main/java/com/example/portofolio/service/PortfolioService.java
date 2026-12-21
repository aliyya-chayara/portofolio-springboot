package com.example.portofolio.service;

import com.example.portofolio.model.ContactMessage;
import com.example.portofolio.model.Education;
import com.example.portofolio.model.Organization;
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
        List<Education> list = new ArrayList<>();
        list.add(new Education(
                "SMP",
                "SMPN 2 MUKOMUKO",
                "2019 - 2022",
                "Ilmu Pengetahuan Alam"
        ));
        list.add(new Education(
                "SMA",
                "SMAN 2 MUKOMUKO",
                "2022 - 2025",
                "Matematika dan Ilmu Pengetahuan Alam"
        ));
        list.add(new Education(
                "D4 / Sarjana Terapan",
                "Politeknik Kelapa Sawit Citra Widya Edukasi",
                "2025 - Sekarang",
                "Teknologi Rekayasa Perangkat Lunak"
        ));
        return list;
    }


        private List<Skill> createSkills() {
        List<Skill> list = new ArrayList<>();
        list.add(new Skill(1L, "Java", "Menengah", "Backend"));
        list.add(new Skill(2L, "Spring Boot", "Dasar", "Backend"));
        list.add(new Skill(3L, "HTML & CSS", "Dasar", "Frontend"));
        list.add(new Skill(4L, "Git & GitHub", "Dasar", "Tools"));
        list.add(new Skill(5L, "SQL", "Menengah", "Database"));

        return list;
    }

        private List<Project> createProjects() {
        List<Project> list = new ArrayList<>();
        list.add(new Project(
                1L,
                "Website Portofolio Pribadi",
                "Website portofolio pribadi yang berisi informasi tentang profil, pendidikan, keahlian, proyek, dan form kontak, memudahkan orang lain untuk mengetahui lebih banyak tentang saya dan menghubungi saya secara langsung.",
                "Java, Spring Boot, Thymeleaf, HTML/CSS"
        ));
        list.add(new Project(
                2L,
                "Sistem Aplikasi SawitCuan",
                "Aplikasi sederhana untuk mencatat daftar panen sawit, pendapatan hasil panen, status buah sawit, serta pengelolaan data, agar mempermudah para petani dalam mengelola aktivitas mereka.",
                "Java, Spring Boot, Thymeleaf, HTML/CSS dan figma"
        ));
        list.add(new Project(
                3L,
                "Pembuatan Sistem Peminjaman Kendaraan kampus berbasis web",
                "Sistem untuk mengelola peminjaman kendaraan di lingkungan kampus bagi dosen dan staff, termasuk fitur pemesanan, persetujuan, dan pelacakan status kendaraan.",
                "HTML, CSS, JavaScript, PHP, MySQL"
        ));
        return list;
    }

    public List<Organization> getOrganizations() {
    return List.of(
        new Organization(
            "2025 - Sekarang",
            "Anggota Divisi Public Relations",
            "HIMAPRODI TRPL",
            "Sebagai anggota divisi Public Relations, saya bertanggung jawab untuk mengelola komunikasi eksternal organisasi, termasuk promosi kegiatan, pengelolaan media sosial, dan membangun hubungan dengan pihak luar untuk meningkatkan visibilitas dan reputasi organisasi."
        )
    );
}
public Project getProjectById(Long id) {
    return getProjects().stream()
            .filter(p -> p.getId() != null && p.getId().equals(id))
            .findFirst()
            .orElse(null);
}
public Project addProject(Project project) {
    Long nextId = getProjects().stream()
            .mapToLong(p -> p.getId() != null ? p.getId() : 0L)
            .max()
            .orElse(0L) + 1L;
    project.setId(nextId);
    getProjects().add(project);
    return project;
}
public boolean deleteProjectById(Long id) {
    return getProjects().removeIf(p -> id.equals(p.getId()));
}
public Project updateProjectById(Long id, Project updatedProject) {
    for (Project project : getProjects()) {
        if (id.equals(project.getId())) {
            project.setJudul(updatedProject.getJudul());
            project.setDeskripsi(updatedProject.getDeskripsi());
            project.setTeknologi(updatedProject.getTeknologi());
            return project;
        }
    }
    return null;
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