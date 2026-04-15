package com.tugas.deploy.controller;

import com.tugas.deploy.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class UserController {

    // Data temporary disimpan dalam List statis agar tidak hilang saat pindah halaman
    private static List<User> daftarMahasiswa = new ArrayList<>();

    private final String USERNAME_VALID = "admin";
    // Sesuai instruksi di gambar: password adalah NIM masing-masing (contoh: 20210140019)
    private final String PASSWORD_VALID = "20230140236";

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login") // Pastikan ini PostMapping, bukan GetMapping
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {
        if (username.equals(USERNAME_VALID) && password.equals(PASSWORD_VALID)) {
            return "redirect:/home";
        } else {
            model.addAttribute("error", "Username atau Password salah!");
            return "login";
        }
    }

    @GetMapping("/home")
    public String home(Model model) {
        // Mengirimkan daftar mahasiswa ke tampilan home.html
        model.addAttribute("mahasiswaList", daftarMahasiswa);
        return "home";
    }

    @GetMapping("/form")
    public String formPage() {
        return "form";
    }

    @PostMapping("/tambah-mahasiswa")
    public String tambahMahasiswa(@RequestParam String nama,
                                  @RequestParam String nim,
                                  @RequestParam String jenisKelamin) {
        // Membuat objek baru dari model User
        User mahasiswaBaru = new User(nama, nim, jenisKelamin);

        // Menambahkan ke list temporary
        daftarMahasiswa.add(mahasiswaBaru);

        // Kembali ke halaman home untuk melihat hasil
        return "redirect:/home";
    }
}