package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class SongService {

    public List<Song> getLongSong() {
        List<Song> songs = new ArrayList<>();
        songs.add(new Song("Putih abu", 250));
        songs.add(new Song("Merah putih", 120));

        List<Song> longSongs = new ArrayList<>();
        for (Song song : songs) {
            if (song.isLongSec()) {
                longSongs.add(song);
            }
        }
        return longSongs;
    }

    public List<Song> getAllSong() {
        List<Song> songs = new ArrayList<>();
        songs.add(new Song("DENI", 230));
        songs.add(new Song("Au kamu dan hai", 120));

        return songs;
    }

    public Integer getTotalDuration() {
        List<Song> songs = new ArrayList<>();
        songs.add(new Song("Putih abu", 250));
        songs.add(new Song("Merah putih", 120));

        Integer totalDuration = 0;
        for (Song song : songs) {
            totalDuration = totalDuration + song.getDurationSec();
        }
        return totalDuration;
    }
}
