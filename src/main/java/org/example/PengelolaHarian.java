package org.example;

public class PengelolaHarian {

    public static final String[][] TEMPLATE_BAHAN = {
            {"Nasi", "Lauk", "25", "180", "3.0", "39.8", "0.3", "1 centong penuh rice cooker ≈ 6-8 sdm (150-200g)"},
            {"Mie Instan", "Lauk", "30", "220", "4.5", "31.0", "8.5", "1 bungkus mie instan goreng/kuah matang ≈ 8-10 sdm"},
            {"Roti Tawar", "Lauk", "25", "270", "8.8", "50.0", "3.5", "1 lembar roti tawar tebal ≈ 1-2 sdm (35-40g)"},
            {"Nugget", "Lauk", "25", "310", "15.5", "17.0", "20.0", "1 potong nugget goreng ukuran sedang ≈ 1 sdm"},
            {"Daging Ayam", "Lauk", "25", "285", "26.0", "1.5", "19.0", "1 potong ayam goreng/bakar ukuran sedang ≈ 4-5 sdm"},
            {"Telur Ayam", "Lauk", "25", "195", "12.5", "1.2", "15.0", "1 butir telur dadar/ceplok goreng ≈ 2-3 sdm (60g)"},
            {"Sarden", "Lauk", "25", "210", "18.0", "2.5", "14.0", "1 potong ikan sarden + saus kaleng ≈ 2 sdm"},
            {"Tahu", "Lauk", "25", "145", "10.0", "2.5", "10.5", "1 potong tahu goreng ukuran sedang ≈ 1-2 sdm"},
            {"Tempe", "Lauk", "25", "225", "18.5", "9.5", "13.0", "1 potong tempe goreng ukuran sedang ≈ 1-2 sdm"},
            {"Sayur Kangkung", "Sayur", "20", "95", "3.2", "6.5", "6.5", "1 porsi tumis kangkung warung ≈ 4-5 sdm"},
            {"Sayur Bayam", "Sayur", "20", "55", "2.5", "5.0", "2.8", "1 mangkuk kecil sayur bening bayam ≈ 5-6 sdm"},
            {"Sayur Sop", "Sayur", "20", "75", "3.0", "8.5", "3.2", "1 mangkuk kecil sayur sop + kuah ≈ 5-6 sdm"},
            {"Buah Pisang", "Sayur", "25", "110", "1.2", "26.0", "0.4", "1 buah pisang ukuran sedang ≈ 4 sdm (100g)"},
            {"Mangga", "Sayur", "25", "75", "0.8", "18.5", "0.4", "1 mangkuk kecil potongan mangga ≈ 5-6 sdm"},
            {"Apel", "Sayur", "25", "65", "0.4", "16.0", "0.3", "1 buah apel ukuran sedang ≈ 5-6 sdm (140g)"}
    };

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