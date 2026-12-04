package com.example.demo.model;

public class Hobby extends Aktivitas implements Ringkasable {
    private String hobby;
    private int waktu;

    public Hobby() {
        super();
    }

    public Hobby(String hobby, int waktu) {
        super(waktu);
        this.hobby = hobby;
    }

    public String getHobby() {
        return hobby;
    }

    public void setHobby(String hobby) {
        this.hobby = hobby;
    }

    public boolean isRoutineHobby() {
        return waktu >= 2;
    }

    @Override
    public String getLabel() {
        return hobby;
    }

    @Override
    public String ringkas() {
        return hobby + "-" + getWaktu() + "jam";
    }

}
