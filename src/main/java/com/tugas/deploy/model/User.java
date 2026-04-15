package com.tugas.deploy.model;

/**
 * Class Model untuk menyimpan data User/Mahasiswa
 */
public class User {
    private String nama;
    private String nim;
    private String jenisKelamin;

    // Constructor Kosong
    public User() {
    }

    // Constructor dengan Parameter
    public User(String nama, String nim, String jenisKelamin) {
        this.nama = nama;
        this.nim = nim;
        this.jenisKelamin = jenisKelamin;
    }

    // Getter dan Setter (Penting agar data bisa dibaca oleh Controller/View)
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }
}