package com.example.tugas_polymorphism;

public class SameDay extends Pengiriman{

    public SameDay(double berat, double jarak) {
        super(berat, jarak);
    }

    @Override
    public double hitungOngkir(){
        return 20000 + (4000 * getBerat()) + (1200 * getJarak());
    }

    public String estimasi(){
        return "6 - 10 Jam";
    }
}
