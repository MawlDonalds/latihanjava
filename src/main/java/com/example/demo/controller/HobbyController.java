package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Hobby;
import com.example.demo.service.HobbyService;

@RestController
public class HobbyController {
    private final HobbyService hobbyService;

    public HobbyController(HobbyService hobbyService) {
        this.hobbyService = hobbyService;
    }

    @GetMapping("/hobbies")
    public List<Hobby> getAllHobbies() {
        return hobbyService.getAllHobby();
    }

    @GetMapping("/hobbies/routin")
    public List<Hobby> getRoutinHobbies() {
        return hobbyService.getRoutinHobby();
    }

    @GetMapping("/hobbies/totalduration")
    public int getTotalDuration() {
        return hobbyService.getTotalDuration();
    }

    @GetMapping("/hobbies/search")
    public Hobby getHobbyByName(@RequestParam String name) {
        return hobbyService.getFindByName(name);
    }

    @GetMapping("/hobbies/keyword")
    public List<Hobby> getByKeyword(@RequestParam String keyword) {
        return hobbyService.searchByKeyword(keyword);
    }

    @PostMapping("/hobbies")
    public ResponseEntity<?> addHobby(@RequestBody Hobby newHobby) {
        try {
            Hobby saved = hobbyService.addHobby(newHobby);
            return ResponseEntity.ok(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

    }

    @DeleteMapping("/hobbies/{name}")
    public String deleteHobby(@PathVariable String name) {
        boolean deleted = hobbyService.deletedByName(name);
        if (deleted) {
            return "Berhasil Hapus";
        }
        return "Hobi tida ditemukan";
    }

    @PutMapping("/hobbies/{name}")
    public ResponseEntity<String> updateHobby(@PathVariable String name, @RequestBody Hobby updateHobby) {
        Hobby updated = hobbyService.updateByName(name, updateHobby);
        if (updated != null) {
            return ResponseEntity.ok("Berhasil Update");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("hobi tidak ditemukan");
    }
}
