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
public class studikasus2 {
    private List<String> playlists = new ArrayList<>();

    @PostMapping("/playlists")
    public String addPlaylist(@RequestBody String playlist) {
        if (playlist == null || playlist.isBlank()) {
            return "Playlist don't empty";
        }
        String clean = playlist.trim();
        playlists.add(clean);
        return "Success add Playlist" + clean;
    }

    @GetMapping("/playlists")
    public List<String> allPlaylists() {
        return playlists;
    }

    @GetMapping("/playlists/{i}")
    public String indexPlaylist(@PathVariable int i) {
        if (i < 0 || i >= playlists.size()) {
            return "Playlist- " + i + " not found";
        }
        return playlists.get(i);
    }

    @GetMapping("/playlists/search")
    public List<String> searchPlaylist(@RequestParam(required = false, defaultValue = "") String keyword) {
        List<String> result = new ArrayList<>();

        for (String song : playlists) {
            if (keyword == null || keyword.isBlank()) {
                result.add(song);
            } else if (song.toLowerCase().contains(keyword.trim().toLowerCase())) {
                result.add(song);
            }
        }
        return result;
    }

    @DeleteMapping("/playlists/{i}")
    public String deletePlaylist(@PathVariable int i) {
        if (i < 0 || i >= playlists.size()) {
            return "Playlist- " + i + " Not found";
        }
        playlists.remove(i);
        return "Playlist-" + i + " has been removed";
    }

    @PutMapping("/playlists/{i}")
    public String putPlaylist(@PathVariable int i, @RequestBody String newPlaylist) {
        if (i < 0 || i >= playlists.size()) {
            return "Playlist- " + i + " Not Found";
        }
        if (newPlaylist == null || newPlaylist.isBlank()) {
            return "Playlist don't empty";
        }
        String clean = newPlaylist.trim();
        playlists.set(i, clean);
        return "Playlist-" + i + " has been updated";
    }

    @GetMapping("/playlists/count")
    public int countPlaylist() {
        return playlists.size();
    }
}
