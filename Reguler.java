package com.example.tugas_polymorphism;

public class Reguler extends Pengiriman {

    public Reguler(double berat, double jarak) {
        super(berat, jarak);
    }

    @Override
    public double hitungOngkir(){
        return 5000 + (2000 * getBerat()) + (500 * getJarak());
    }

    public String estimasi(){
        return "3 - 5 hari";
    }
}
