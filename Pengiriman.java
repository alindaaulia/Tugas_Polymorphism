package com.example.tugas_polymorphism;

public abstract class Pengiriman {
    protected double berat;
    protected double jarak;

    public Pengiriman (double berat, double jarak){
        this.berat = berat;
        this.jarak = jarak;
    }

    public double getBerat(){
        return berat;
    }
    public double getJarak(){
        return jarak;
    }

    public void setBerat(double berat){
        this.berat = berat;
    }
    public void setJarak(double jarak){
        this.jarak = jarak;
    }

    public abstract double hitungOngkir();
    public abstract String estimasi();
}
