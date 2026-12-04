package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Hobby;

@Service
public class HobbyService {

    private final List<Hobby> hobbies = new ArrayList<>();

    public HobbyService() {
        hobbies.add(new Hobby("Lari", 3));
        hobbies.add(new Hobby("berenang", 4));
        hobbies.add(new Hobby("baca", 1));
        hobbies.add(new Hobby("nonton", 2));
    }

    public List<Hobby> getAllHobby() {
        return hobbies;
    }

    public List<Hobby> getRoutinHobby() {
        List<Hobby> routinHobbies = new ArrayList<>();
        for (Hobby hobby : hobbies) {
            if (hobby.isRoutineHobby()) {
                routinHobbies.add(hobby);
            }
        }
        return routinHobbies;
    }

    public int getTotalDuration() {
        int totalDuration = 0;
        for (Hobby hobby : hobbies) {
            totalDuration = totalDuration + hobby.getWaktu();
        }

        return totalDuration;
    }

    public Hobby getFindByName(String name) {
        if (name == null) {
            return null;
        }
        for (Hobby hobby : hobbies) {
            if (hobby.getHobby().equalsIgnoreCase(name)) {
                return hobby;
            }
        }
        return null;
    }

    public List<Hobby> searchByKeyword(String keyword) {
        List<Hobby> result = new ArrayList<>();
        if (keyword == null) {
            return result;
        }

        String lowerKeyword = keyword.trim().toLowerCase();
        for (Hobby hobby : hobbies) {
            if (hobby.getHobby().toLowerCase().contains(lowerKeyword)) {
                result.add(hobby);
            }
        }
        return result;
    }

    public Hobby addHobby(Hobby newHobby) {
        if (newHobby == null) {
            throw new IllegalArgumentException("Data Hobby tidak boleh kosong");
        }

        boolean hobbyKosong = (newHobby.getHobby() == null || newHobby.getHobby().trim().isEmpty());
        boolean waktuKosong = (newHobby.getWaktu() <= 0);

        if (hobbyKosong && waktuKosong) {
            throw new IllegalArgumentException("Hobby dan Waktu tidak boleh kosong");
        }
        if (hobbyKosong) {
            throw new IllegalArgumentException("Hobby tidak boleh kosong");
        }
        if (waktuKosong) {
            throw new IllegalArgumentException("Waktu Tidak boleh kosong");
        }
        for (Hobby existing : hobbies) {
            if (existing.getHobby().trim().equalsIgnoreCase(newHobby.getHobby().trim())) {
                throw new IllegalArgumentException("Hobby Sudah ada di daftar");
            }
        }

        hobbies.add(newHobby);
        return newHobby;
    }

    public boolean deletedByName(String name) {
        if (name == null) {
            return false;
        }
        String clean = name.trim().toLowerCase();
        for (Hobby hobby : hobbies) {
            if (hobby.getHobby().trim().equalsIgnoreCase(clean)) {
                hobbies.remove(hobby);
                return true;
            }
        }
        return false;
    }

    public Hobby updateByName(String name, Hobby updateHobby) {
        if (name == null || updateHobby == null) {
            return null;
        }

        String cleanName = name.trim();
        for (Hobby hobby : hobbies) {
            if (hobby.getHobby().trim().equalsIgnoreCase(cleanName)) {
                hobby.setHobby(updateHobby.getHobby());
                hobby.setWaktu(updateHobby.getWaktu());
                return hobby;
            }
        }
        return null;
    }
}
