package com.mycompany.sepeda;
public class Sepeda {
    public String kode;
    protected String merek;
    String jenis; 
    private float kecepatan;
    private int gigi;

public Sepeda() {
    System.out.println("Objek terbentuk menggunakan konstruktor default");
    }
    public Sepeda(String kode, String merek) {
        this.kode = kode;
        this.merek = merek;
        System.out.println("Objek terbentuk menggunakan konstruktor berparameter 2");
    }
    public void start() {
        kecepatan = 0;
        gigi = 1;
        System.out.println("Sepeda mulai berjalan");
    }
    public void tambahKecepatan(float v) {
        kecepatan += v;
        tambahGigi();
    }
    public void kurangiKecapatan(float v) {
        kecepatan -= v;
        kurangiGigi();
    }
    private void tambahGigi() {
        gigi++;
    }
    private void kurangiGigi() {
        gigi--;
    }
    public void stop() {
        kecepatan = 0;
        System.out.println("Sepeda berhenti");
    }
    public void tampilData() {
        System.out.println("KODE = " + kode);
        System.out.println("MEREK = " + merek);
        System.out.println("JENIS = " + jenis);
        System.out.println("KECEPATAN = " + kecepatan);
        System.out.println("GIGI = " + gigi);
    }

    public static void main(String[] args) {
        Sepeda s = new Sepeda();
        s.kode = "RX7";
        s.merek = "Mazda";
        s.jenis = "Rotary";
        s.start();
        s.tambahKecepatan(10);
        s.kurangiKecapatan(3);
        s.stop();
        s.tampilData();
    }
}
