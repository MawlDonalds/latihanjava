package com.example.demo.model;

public abstract class Aktivitas {
    private int waktu;

    public Aktivitas() {
    }

    public Aktivitas(int waktu) {
        this.waktu = waktu;
    }

    public int getWaktu() {
        return waktu;
    }

    public void setWaktu(int waktu) {
        this.waktu = waktu;
    }

    public abstract String getLabel();
}
