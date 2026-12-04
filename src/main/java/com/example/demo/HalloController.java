package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HalloController {

    private List<String> tasks = new ArrayList<>();
    private List<String> hobbies = new ArrayList<>();

    @GetMapping("/hallo")
    public String sapa() {
        return "hallo dari springboot";
    }

    @GetMapping("/salam")
    public String salam(@RequestParam(defaultValue = "Teman") String nama) {
        return "Hallo " + nama + ", Selamat datang di Spring boot";
    }

    @GetMapping("/hitung")
    public int tambah(
            @RequestParam(defaultValue = "0") int a,
            @RequestParam(defaultValue = "0") int b) {
        int hasil = a + b;
        return hasil;
    }

    @PostMapping("/tasks")
    public String tambahTask(@RequestBody String judulTask) {
        if (judulTask == null || judulTask.isBlank()) {
            return "Judul task tidak boleh kosong";
        }
        tasks.add(judulTask.trim());
        return "Tersimpan " + judulTask.trim();
    }

    @GetMapping("/tasks")
    public List<String> lihatTask() {
        return tasks;
    }

    @PostMapping("/hobbie")
    public String addhobbies(@RequestBody String namaHobi) {
        if (namaHobi == null || namaHobi.isBlank()) {
            return "hobi tidak boleh kosong";
        }
        hobbies.add(namaHobi.trim());
        return "Tersimpan " + namaHobi.trim();
    }

    @GetMapping("/hobbie")
    public List<String> lihatsemuahobi() {
        return hobbies;
    }

    @GetMapping("/hobbie/{index}")
    public String lihathobi(@PathVariable int index) {
        if (index < 0 || index >= hobbies.size()) {
            return "hobi pada urutan ke-" + index + " tidak ditemukan";
        }
        return hobbies.get(index);
    }

    @DeleteMapping("/hobbie/{index}")
    public String hapus(@PathVariable int index) {
        if (index < 0 || index >= hobbies.size()) {
            return "hobi pada urutan- " + index + "tidak ditemukkan";
        }
        String delete = hobbies.remove(index);
        return "Succesfull Delte " + delete;
    }

    @PutMapping("/hobbie/{i}")
    public String updateHobi(@PathVariable int i, @RequestBody String newHobi) {
        if (i < 0 || i >= hobbies.size()) {
            return "hobi pada urutan ke- " + i + "tidak ditemukan";
        }
        if (newHobi == null || newHobi.isBlank()) {
            return "Hobi tidak boleh kosong";
        }
        String bersih = newHobi.trim();
        hobbies.set(i, bersih);
        return "Successfully Update Hobbie- " + bersih;
    }

}
