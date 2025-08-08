package com.mycompany.sepeda;
public class SepedaDemo {
    public static void main(String[] args) {
        Sepeda s1 = new Sepeda("RX7", "Mazda");
        s1.jenis = "Rotary"; 
        s1.start();
        s1.tambahKecepatan(20);
        s1.kurangiKecapatan(5);
        s1.stop();
        s1.tampilData();
    }
}   