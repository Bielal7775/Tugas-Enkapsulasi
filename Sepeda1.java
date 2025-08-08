package com.mycompany.sepeda;

public class Sepeda1 {
    public String kode;
    public String merek;
    String jenis;
    private float kecepatan;
    private int gigi;

    public Sepeda1(){
        System.out.println("Objek terbentuk menggunakan konstruktor default");
        kode = merek = jenis = "KOSONG";
        kecepatan = gigi = 0;
    }

    public Sepeda1(int g){
        System.out.println("Objek terbentuk menggunakan konstruktor berparameter 1");
        kode = merek = jenis = "KOSONG";
        kecepatan = 0;
        gigi = g;
    }

    public Sepeda1(int g, float v){
        System.out.println("Objek terbentuk menggunakan konstruktor berparameter 2");
        kode = merek = jenis = "KOSONG";
        kecepatan = v;
        gigi = g;
    }

    public void start(){
        gigi = 1;
        kecepatan = 0;
    }

    public void tambahKecepatan(float v){
        kecepatan += v;
    }

    public void kurangiKecepatan(float v){
        kecepatan -= v;
    }

    public void kurangGigi(){
        gigi--;
    }

    public void tampilData() {
        System.out.println("KODE = " + kode);
        System.out.println("MEREK = " + merek);
        System.out.println("JENIS = " + jenis);
        System.out.println("KECEPATAN = " + kecepatan);
        System.out.println("GIGI = " + gigi);
    }

    public static void main(String[] args){
        Sepeda1 s1 = new Sepeda1();
        s1.kode="S001";
        s1.merek="polygon";
        s1.jenis="XC";
        s1.kecepatan=0;
        s1.gigi=0;
        s1.start();
        s1.tambahKecepatan(15);
        s1.kurangiKecepatan(3);
        s1.tampilData();

        Sepeda1 s2 = new Sepeda1(2);
        s2.tampilData();

        Sepeda1 s3 = new Sepeda1(3);
        s3.tampilData();
    }
}