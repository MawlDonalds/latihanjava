package com.example.demo.model;

public class Hobby extends Aktivitas implements Ringkasable {
    private String hobby;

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
        return getWaktu() >= 2;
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
