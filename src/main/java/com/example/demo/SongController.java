package com.example.demo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SongController {
    private final SongService songService;

    public SongController(SongService songService) {
        this.songService = songService;
    }

    @GetMapping("/songs/long")
    public List<Song> getLongSongs() {
        return songService.getLongSong();
    }

    @GetMapping("/songs")
    public List<Song> getAllSongs() {
        return songService.getAllSong();
    }

    @GetMapping("/songs/totalduration")
    public Integer getTotalDuration() {
        return songService.getTotalDuration();
    }
}
