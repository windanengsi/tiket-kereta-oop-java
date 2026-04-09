package com.tiket.model;

public class Kereta {
    private String nama;
    private String rute;
    private double harga;

    public Kereta(String nama, String rute, double harga) {
        this.nama = nama;
        this.rute = rute;
        this.harga = harga;
    }

    public String getNama() {
        return nama;
    }

    public String getRute() {
        return rute;
    }

    public double getHarga() {
        return harga;
    }
}