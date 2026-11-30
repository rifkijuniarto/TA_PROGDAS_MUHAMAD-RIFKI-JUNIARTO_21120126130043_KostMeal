# KostMeal

**Aplikasi Desktop Pemantau Asupan Gizi Harian Anak Kost**

![Java](https://img.shields.io/badge/Java-JDK%2019-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/GUI-JavaFX%2019-007396?style=flat-square)
![Maven](https://img.shields.io/badge/Build-Apache%20Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![Course](https://img.shields.io/badge/Prak.%20Progdas-2026-C26D38?style=flat-square)

**KostMeal** membantu mahasiswa indekos (*anak kost*) menghitung dan mengontrol asupan kalori serta zat gizi makro harian secara praktis tanpa memerlukan timbangan makanan digital. Pengguna cukup memilih jenis makanan yang dikonsumsi dan memasukkan takaran porsinya dalam satuan **sendok makan (sdm)**, lalu aplikasi otomatis mengonversinya menjadi estimasi berat gram dan nilai gizi lengkap berdasarkan acuan Angka Kecukupan Gizi (AKG).

* **Nama:** Muhamad Rifki Juniarto
* **NIM:** 21120126130043
* **Program Studi:** Teknik Komputer, Fakultas Teknik — Universitas Diponegoro
* **Mata Kuliah:** Tugas Akhir Praktikum Pemrograman Dasar 2026

---

## Fitur Utama

* **Katalog 14 Bahan Makanan Harian** — Menyediakan data referensi gizi per 100 gram untuk 14 menu yang umum dikonsumsi anak kost: *Nasi, Mie Instan, Roti Tawar, Nugget, Daging Ayam, Sarden, Tahu, Tempe, Sayur Kangkung, Sayur Bayam, Sayur Sop, Buah Pisang, Mangga,* dan *Apel*.
* **Pedoman Konversi Takaran Dinamis** — Otomatis menampilkan panduan kesetaraan porsi umum ke satuan sendok makan setiap kali bahan makanan dipilih pada `ComboBox` (misalnya: *1 centong nasi standar ≈ 6–7 sdm* atau *1 potong nugget ≈ 1 sdm*).
* **Kalkulasi Gizi Sekali Makan** — Menghitung estimasi berat (gram), energi (kkal), protein (g), karbohidrat (g), dan lemak (g) secara presisi pada setiap item makanan yang dicatat.
* **Akumulasi Total Asupan 1 Hari** — Menjumlahkan seluruh berat makanan, total kalori, dan total makronutrisi yang dikonsumsi dalam satu hari penuh.
* **Evaluasi Status Kecukupan Gizi Otomatis** — Mengklasifikasikan kondisi asupan energi harian ke dalam tiga status: **Asupan Kurang** (`< 1500 kkal`), **Asupan Ideal** (`1500–2200 kkal`), dan **Asupan Berlebih** (`> 2200 kkal`).
* **Koreksi Catatan Makanan** — Dilengkapi tombol **Hapus Catatan Terakhir** untuk membatalkan input apabila terjadi kesalahan pencatatan porsi.
* **Validasi Input Ketat** — Mencegah *error* dengan memeriksa kolom takaran agar tidak kosong, hanya menerima bilangan bulat valid, dan bernilai lebih dari `0`.
* **Antarmuka Warm Latte & Terracotta** — Tampilan desktop dua panel yang bersih, terstruktur, dan nyaman dibaca.

---

## Pemetaan Materi Praktikum

| No | Modul Praktikum | Implementasi dalam Program |
| :--- | :--- | :--- |
| 1 | **Variabel, Tipe Data, & Array** | Tipe data `int`, `double`, dan `String`; **Array 2 Dimensi** (`TEMPLATE_BAHAN`) untuk tabel referensi 14 makanan; serta **Array 1 Dimensi** (`BahanMakanan[] daftarKonsumsi`) berkapasitas 50 item pada `PengelolaHarian.java`. |
| 2 | **Pengkondisian** | Pengecekan validasi input (`kosong`, `NumberFormatException`, `sdm <= 0`) di `Main.java` serta klasifikasi status gizi harian (`if - else if - else`) pada method `cekStatusGizi()`. |
| 3 | **Perulangan** | Perulangan `for` untuk mengisi pilihan `ComboBox`, mencari data template makanan, menyusun daftar rincian konsumsi, dan menghitung total gizi harian. |
| 4 | **Function & Method** | Modularisasi fungsi berparameter dan mengembalikan nilai (`cariTemplate()`, `hitungBeratGram()`, `tambahKonsumsi()`, `hapusTerakhir()`, `cekStatusGizi()`). |
| 5 | **OOP I** | Penerapan *Class*, *Object*, *Constructor*, dan pewarisan (`extends BahanMakanan`) pada *subclass* `LaukPauk.java` dan `SayurDanBuah.java`. |
| 6 | **OOP II** | Penggunaan `abstract class BahanMakanan`, enkapsulasi atribut `private`/`protected` beserta *getter/setter*, serta *polymorphism* (`@Override` method perhitungan gizi). |
| 7 | **GUI (JavaFX)** | Perancangan antarmuka grafis menggunakan `Stage`, `Scene`, `VBox`, `HBox`, `Label`, `ComboBox`, `TextField`, `TextArea`, dan `Button` pada `Main.java`. |

---

## Menjalankan Aplikasi

Pastikan perangkat sudah terpasang **JDK 19** dan **Apache Maven**, lalu jalankan perintah berikut pada direktori utama proyek:

```bash
mvn clean javafx:run
