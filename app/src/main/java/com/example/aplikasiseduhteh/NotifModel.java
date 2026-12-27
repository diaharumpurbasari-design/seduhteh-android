package com.example.aplikasiseduhteh;

public class NotifModel {
    private String judul;
    private String pesan;
    public NotifModel(String judul, String pesan) {
        this.judul = judul;
        this.pesan = pesan;
    }

    public String getJudul() { return judul; }
    public String getPesan() { return pesan; }
}