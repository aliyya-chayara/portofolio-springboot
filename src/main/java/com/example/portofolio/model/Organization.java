package com.example.portofolio.model;

public class Organization {
    private String periode;
    private String peran;
    private String namaOrganisasi;
    private String deskripsi;

    public Organization(String periode, String peran, String namaOrganisasi, String deskripsi) {
        this.periode = periode;
        this.peran = peran;
        this.namaOrganisasi = namaOrganisasi;
        this.deskripsi = deskripsi;
    }

    public String getPeriode() {
        return periode;
    }

    public String getPeran() {
        return peran;
    }

    public String getNamaOrganisasi() {
        return namaOrganisasi;
    }

    public String getDeskripsi() {
        return deskripsi;
    }
}

