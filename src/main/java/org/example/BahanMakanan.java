package org.example;

public abstract class BahanMakanan {
    private String namaBahan;
    protected String kategori;
    protected int jumlahSendok;
    protected double gramPerSendok;
    protected double kaloriPer100g;
    protected double proteinPer100g;
    protected double karboPer100g;
    protected double lemakPer100g;

    public BahanMakanan(String namaBahan, String kategori, int jumlahSendok,
                        double gramPerSendok, double kaloriPer100g, double proteinPer100g,
                        double karboPer100g, double lemakPer100g) {
        this.namaBahan = namaBahan;
        this.kategori = kategori;
        this.jumlahSendok = jumlahSendok;
        this.gramPerSendok = gramPerSendok;
        this.kaloriPer100g = kaloriPer100g;
        this.proteinPer100g = proteinPer100g;
        this.karboPer100g = karboPer100g;
        this.lemakPer100g = lemakPer100g;
    }

    public String getNamaBahan() {
        return namaBahan;
    }

    public void setNamaBahan(String namaBahan) {
        this.namaBahan = namaBahan;
    }

    public String getKategori() {
        return kategori;
    }

    public int getJumlahSendok() {
        return jumlahSendok;
    }

    public double hitungBeratGram() {
        return jumlahSendok * gramPerSendok;
    }

    public abstract double hitungKalori();
    public abstract double hitungProtein();
    public abstract double hitungKarbo();
    public abstract double hitungLemak();
}