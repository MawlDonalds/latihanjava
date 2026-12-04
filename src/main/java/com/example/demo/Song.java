package com.example.demo;

public class Song {
    private String title;
    private int durationSec;

    public Song(String title, int durationSec) {
        this.title = title;
        this.durationSec = durationSec;
    }

    public String getTitle() {
        return title;
    }

    public Integer getDurationSec() {
        return durationSec;
    }

    public boolean isLongSec() {
        return durationSec > 240;
    }
}
