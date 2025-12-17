package com.example.tugas_polymorphism;

import java.util.Scanner;

public class main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan berat paket (kg) : ");
        double berat = input.nextDouble();

        System.out.println("Masukka jarak pengiriman (km) : ");
        double jarak = input.nextDouble();

        System.out.println(" ===== Pilih Layanan ==== ");
        System.out.println(" 1. Reguler");
        System.out.println(" 2. Express");
        System.out.println(" 3. SameDay");
        System.out.println(" Pilihan : ");
        int pilihan = input.nextInt();

        Pengiriman pengiriman;

        if (pilihan == 1){
            pengiriman = new Reguler(berat,jarak);
        }else if (pilihan == 2){
            pengiriman = new Express(berat, jarak);
        }else {
            pengiriman = new SameDay(berat, jarak);
        }

        System.out.println("\n ==== Ringkasan Pengiriman ====");
        System.out.println(" Berat paket : " + berat + "kg");
        System.out.println(" Jarak pengiriman : " + jarak + "km");
        System.out.println(" Ongkir : Rp. " + pengiriman.hitungOngkir());
        System.out.println(" Estimasi : " + pengiriman.estimasi());
    }
}
