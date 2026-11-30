package org.example;

public class PengelolaHarian {

    // Array 2 Dimensi template 14 bahan makanan:
    // [0]Nama, [1]Kategori, [2]Gram/sdm, [3]Kalori/100g, [4]Protein/100g, [5]Karbo/100g, [6]Lemak/100g, [7]Pedoman Takaran
    public static final String[][] TEMPLATE_BAHAN = {
            {"Nasi", "Lauk", "15", "130", "2.7", "28.0", "0.3", "1 centong rice cooker standar ≈ 6-7 sdm"},
            {"Mie Instan", "Lauk", "20", "160", "3.5", "24.0", "6.0", "1 bungkus mie instan matang ≈ 10-12 sdm"},
            {"Roti Tawar", "Lauk", "15", "265", "9.0", "49.0", "3.2", "1 lembar roti tawar standar (30g) ≈ 2 sdm"},
            {"Nugget", "Lauk", "15", "295", "14.5", "16.0", "19.0", "1 potong nugget ukuran standar ≈ 1 sdm"},
            {"Daging Ayam", "Lauk", "15", "239", "27.0", "0.0", "14.0", "1 potong ayam paha/dada sedang ≈ 4-5 sdm"},
            {"Sarden", "Lauk", "15", "185", "20.0", "1.5", "11.0", "1 potong ikan sarden kaleng sedang ≈ 2-3 sdm"},
            {"Tahu", "Lauk", "15", "76", "8.0", "1.9", "4.8", "1 potong tahu putih/kuning sedang ≈ 2-3 sdm"},
            {"Tempe", "Lauk", "15", "193", "19.0", "9.0", "11.0", "1 potong tempe goreng ukuran sedang ≈ 2 sdm"},
            {"Sayur Kangkung", "Sayur", "15", "30", "2.6", "3.1", "0.5", "1 mangkuk kecil tumis kangkung ≈ 4-5 sdm"},
            {"Sayur Bayam", "Sayur", "15", "23", "2.9", "3.6", "0.4", "1 mangkuk kecil sayur bayam ≈ 4-5 sdm"},
            {"Sayur Sop", "Sayur", "15", "45", "1.8", "6.5", "1.5", "1 mangkuk sedang isian sayur sop ≈ 5-6 sdm"},
            {"Buah Pisang", "Buah", "15", "89", "1.1", "22.8", "0.3", "1 buah pisang ukuran sedang ≈ 5-6 sdm"},
            {"Mangga", "Buah", "15", "60", "0.8", "15.0", "0.4", "1/2 buah mangga potong dadu ≈ 5-6 sdm"},
            {"Apel", "Buah", "15", "52", "0.3", "13.8", "0.2", "1 buah apel ukuran sedang ≈ 6-7 sdm"}
    };

    // Array 1 Dimensi untuk menyimpan catatan konsumsi harian (kapasitas 50 data)
    private BahanMakanan[] daftarKonsumsi = new BahanMakanan[50];
    private int jumlahData = 0;

    public String[] cariTemplate(String namaBahan) {
        for (int i = 0; i < TEMPLATE_BAHAN.length; i++) {
            if (TEMPLATE_BAHAN[i][0].equals(namaBahan)) {
                return TEMPLATE_BAHAN[i];
            }
        }
        return null;
    }

    public boolean tambahKonsumsi(BahanMakanan item) {
        if (jumlahData >= daftarKonsumsi.length) {
            return false;
        }
        daftarKonsumsi[jumlahData] = item;
        jumlahData++;
        return true;
    }

    public void hapusTerakhir() {
        if (jumlahData > 0) {
            jumlahData--;
            daftarKonsumsi[jumlahData] = null;
        }
    }

    public BahanMakanan[] getDaftarKonsumsi() {
        return daftarKonsumsi;
    }

    public int getJumlahData() {
        return jumlahData;
    }

    public double hitungTotalKalori() {
        double total = 0;
        for (int i = 0; i < jumlahData; i++) {
            total += daftarKonsumsi[i].hitungKalori();
        }
        return total;
    }

    public double hitungTotalProtein() {
        double total = 0;
        for (int i = 0; i < jumlahData; i++) {
            total += daftarKonsumsi[i].hitungProtein();
        }
        return total;
    }

    public double hitungTotalKarbo() {
        double total = 0;
        for (int i = 0; i < jumlahData; i++) {
            total += daftarKonsumsi[i].hitungKarbo();
        }
        return total;
    }

    public double hitungTotalLemak() {
        double total = 0;
        for (int i = 0; i < jumlahData; i++) {
            total += daftarKonsumsi[i].hitungLemak();
        }
        return total;
    }

    public String cekStatusGizi() {
        double kalori = hitungTotalKalori();
        if (kalori == 0) {
            return "Belum ada data konsumsi hari ini.";
        } else if (kalori < 1500) {
            return "Asupan Kurang (Perlu tambah porsi makan)";
        } else if (kalori <= 2200) {
            return "Asupan Ideal (Kebutuhan harian terpenuhi)";
        } else {
            return "Asupan Berlebih (Melebihi kebutuhan harian)";
        }
    }
}