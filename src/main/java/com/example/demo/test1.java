package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class test1 {
    private List<String> notes = new ArrayList<>();

    @PostMapping("/notes")
    public String addNotes(@RequestBody String note) {
        if (note == null || note.isBlank()) {
            return "note do not empty";
        }
        String clean = note.trim();
        notes.add(clean);
        return "noted is added " + clean;
    }

    @GetMapping("/notes/count")
    public int countNotes() {
        return notes.size();
    }

    @GetMapping("/notes/search")
    public List<String> searchNotes(@RequestParam(required = false, defaultValue = "") String keyword) {
        List<String> hasil = new ArrayList<>();

        for (String item : notes) {
            if (keyword == null || keyword.isBlank()) {
                hasil.add(item);
            } else if (item.toLowerCase().contains(keyword.trim().toLowerCase())) {
                hasil.add(item);
            }
        }
        return hasil;
    }

}
