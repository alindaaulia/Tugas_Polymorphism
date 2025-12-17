package com.example.tugas_polymorphism;

public class Express extends Pengiriman{

    public Express (double berat, double jarak) {
        super(berat, jarak);
    }

    @Override
    public double hitungOngkir(){
        return 10000 + (3000 * getBerat()) + (800 * getJarak());
    }

    public String estimasi(){
        return "1 - 2 hari";
    }
}
