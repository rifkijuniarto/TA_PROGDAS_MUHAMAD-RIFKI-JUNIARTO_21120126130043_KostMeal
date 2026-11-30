package org.example;

public class SayurDanBuah extends BahanMakanan {

    public SayurDanBuah(String namaBahan, String kategori, int jumlahSendok,
                        double gramPerSendok, double kaloriPer100g, double proteinPer100g,
                        double karboPer100g, double lemakPer100g) {
        super(namaBahan, kategori, jumlahSendok, gramPerSendok,
                kaloriPer100g, proteinPer100g, karboPer100g, lemakPer100g);
    }

    @Override
    public double hitungKalori() {
        return (hitungBeratGram() / 100.0) * kaloriPer100g;
    }

    @Override
    public double hitungProtein() {
        return (hitungBeratGram() / 100.0) * proteinPer100g;
    }

    @Override
    public double hitungKarbo() {
        return (hitungBeratGram() / 100.0) * karboPer100g;
    }

    @Override
    public double hitungLemak() {
        return (hitungBeratGram() / 100.0) * lemakPer100g;
    }
}