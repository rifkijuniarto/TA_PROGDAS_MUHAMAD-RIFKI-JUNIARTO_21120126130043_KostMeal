package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Main extends Application {

    private PengelolaHarian pengelola = new PengelolaHarian();

    @Override
    public void start(Stage stage) {
        // Palet Warna Hangat (Warm Latte & Terracotta):
        // Background: #FAF6F0 | Kartu: #FFFFFF | Box Dalam: #F5EFE6 | Teks: #3B281E | Aksen: #C26D38
        String styleCardHangat =
                "-fx-background-color: #FFFFFF;" +
                        "-fx-background-radius: 14;" +
                        "-fx-border-color: #E6DCD2;" +
                        "-fx-border-width: 1.3;" +
                        "-fx-border-radius: 14;";

        String styleBoxLatte =
                "-fx-background-color: #F5EFE6;" +
                        "-fx-background-radius: 10;" +
                        "-fx-border-color: #E2D5C5;" +
                        "-fx-border-width: 1;" +
                        "-fx-border-radius: 10;" +
                        "-fx-padding: 10 12 10 12;";

        String styleInput =
                "-fx-background-color: #FAF6F0;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #D8C8B8;" +
                        "-fx-border-width: 1.2;" +
                        "-fx-border-radius: 8;" +
                        "-fx-padding: 8 10 8 10;" +
                        "-fx-text-fill: #3B281E;" +
                        "-fx-prompt-text-fill: #9C8578;";

        // --- HEADER ---
        Label judul = new Label("KostMeal");
        judul.setFont(Font.font("Segoe UI", FontWeight.BOLD, 23));
        judul.setTextFill(Color.web("#C26D38"));

        Label subJudul = new Label("Pemantau Asupan Gizi Harian Anak Kost");
        subJudul.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 13));
        subJudul.setTextFill(Color.web("#7A6356"));

        VBox headerBox = new VBox(2, judul, subJudul);
        headerBox.setAlignment(Pos.CENTER);
        headerBox.setPadding(new Insets(15, 22, 15, 22));
        headerBox.setStyle(styleCardHangat);

        // --- PANEL KIRI: FORM INPUT ---
        Label lblTitleInput = new Label("Catat Sekali Makan");
        lblTitleInput.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        lblTitleInput.setTextFill(Color.web("#3B281E"));

        Label lblBahan = new Label("Pilih Makanan:");
        lblBahan.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        lblBahan.setTextFill(Color.web("#5C4335"));

        ComboBox<String> comboBahan = new ComboBox<>();
        for (int i = 0; i < PengelolaHarian.TEMPLATE_BAHAN.length; i++) {
            comboBahan.getItems().add(PengelolaHarian.TEMPLATE_BAHAN[i][0]);
        }
        comboBahan.getSelectionModel().selectFirst();
        comboBahan.setMaxWidth(Double.MAX_VALUE);
        comboBahan.getStyleClass().add("warm-combo");

        Label lblPedoman = new Label(
                "• 1 sdm ≈ 15 gram (130 kkal/100g)\n" +
                        "• Pedoman: 1 centong rice cooker standar ≈ 6-7 sdm"
        );
        lblPedoman.setWrapText(true);
        lblPedoman.setFont(Font.font("Segoe UI", 11.5));
        lblPedoman.setTextFill(Color.web("#5C4335"));
        lblPedoman.setStyle(styleBoxLatte);

        comboBahan.setOnAction(e -> {
            String[] dataDipilih = pengelola.cariTemplate(comboBahan.getValue());
            if (dataDipilih != null) {
                lblPedoman.setText(
                        "• 1 sdm ≈ " + dataDipilih[2] + " gram (" + dataDipilih[3] + " kkal/100g)\n" +
                                "• Pedoman: " + dataDipilih[7]
                );
            }
        });

        Label lblSendok = new Label("Jumlah Takaran (Sendok Makan):");
        lblSendok.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        lblSendok.setTextFill(Color.web("#5C4335"));

        TextField inputSendok = new TextField();
        inputSendok.setPromptText("Contoh: 4");
        inputSendok.setStyle(styleInput);

        Button btnTambah = new Button("+ Catat Makanan");
        btnTambah.setMaxWidth(Double.MAX_VALUE);
        btnTambah.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
        btnTambah.setStyle(
                "-fx-background-color: #C26D38;" +
                        "-fx-text-fill: #FFFFFF;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 10;" +
                        "-fx-cursor: hand;"
        );

        Button btnHapus = new Button("Hapus Catatan Terakhir");
        btnHapus.setMaxWidth(Double.MAX_VALUE);
        btnHapus.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 12));
        btnHapus.setStyle(
                "-fx-background-color: #F5EFE6;" +
                        "-fx-text-fill: #5C4335;" +
                        "-fx-border-color: #D8C8B8;" +
                        "-fx-border-width: 1.2;" +
                        "-fx-border-radius: 8;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 8;" +
                        "-fx-cursor: hand;"
        );

        Label lblPesan = new Label("");
        lblPesan.setTextFill(Color.web("#C26D38"));
        lblPesan.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11.5));
        lblPesan.setWrapText(true);

        VBox panelKiri = new VBox(10,
                lblTitleInput,
                lblBahan, comboBahan, lblPedoman,
                lblSendok, inputSendok,
                btnTambah, btnHapus, lblPesan
        );
        panelKiri.setPadding(new Insets(18));
        panelKiri.setPrefWidth(335);
        panelKiri.setStyle(styleCardHangat);

        // --- PANEL KANAN: OUTPUT SEKALI MAKAN & TOTAL 1 HARI ---
        Label lblTitleOutput = new Label("Rincian Gizi Sekali Makan & Konsumsi Hari Ini");
        lblTitleOutput.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        lblTitleOutput.setTextFill(Color.web("#3B281E"));

        TextArea areaDaftar = new TextArea();
        areaDaftar.setEditable(false);
        areaDaftar.setWrapText(true);
        areaDaftar.setPrefHeight(225);
        areaDaftar.setPromptText("Belum ada catatan makanan hari ini...");
        areaDaftar.setStyle(
                "-fx-control-inner-background: #FAF6F0;" +
                        "-fx-background-color: #FAF6F0;" +
                        "-fx-border-color: #E2D5C5;" +
                        "-fx-border-width: 1.2;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-radius: 10;" +
                        "-fx-text-fill: #3B281E;" +
                        "-fx-prompt-text-fill: #9C8578;" +
                        "-fx-font-family: 'Segoe UI';" +
                        "-fx-font-size: 12px;"
        );

        Label lblJudulRingkasan = new Label("TOTAL ASUPAN GIZI DALAM 1 HARI");
        lblJudulRingkasan.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12.5));
        lblJudulRingkasan.setTextFill(Color.web("#C26D38"));

        Label lblRingkasanNutrisi = new Label(
                "Total Berat: 0 gram  •  Total Kalori: 0 kkal\n" +
                        "Protein: 0.0g  |  Karbohidrat: 0.0g  |  Lemak: 0.0g\n" +
                        "Status Gizi: Belum ada data konsumsi hari ini."
        );
        lblRingkasanNutrisi.setFont(Font.font("Segoe UI", 12.5));
        lblRingkasanNutrisi.setTextFill(Color.web("#3B281E"));

        VBox boxRingkasan = new VBox(6, lblJudulRingkasan, lblRingkasanNutrisi);
        boxRingkasan.setStyle(styleBoxLatte);

        VBox panelKanan = new VBox(12, lblTitleOutput, areaDaftar, boxRingkasan);
        panelKanan.setPadding(new Insets(18));
        panelKanan.setPrefWidth(540);
        panelKanan.setStyle(styleCardHangat);

        // Event Tombol Catat Makanan
        btnTambah.setOnAction(event -> {
            String nama = comboBahan.getValue();
            String teksSendok = inputSendok.getText().trim();

            if (teksSendok.isEmpty()) {
                lblPesan.setTextFill(Color.web("#B45309"));
                lblPesan.setText("Silakan isi jumlah takaran sendok terlebih dahulu!");
                return;
            }

            try {
                int sdm = Integer.parseInt(teksSendok);
                if (sdm <= 0) {
                    lblPesan.setTextFill(Color.web("#B45309"));
                    lblPesan.setText("Takaran sendok harus lebih dari 0!");
                    return;
                }

                String[] data = pengelola.cariTemplate(nama);
                String kategori = data[1];
                double gramPerSdm = Double.parseDouble(data[2]);
                double kal100 = Double.parseDouble(data[3]);
                double prot100 = Double.parseDouble(data[4]);
                double karbo100 = Double.parseDouble(data[5]);
                double lemak100 = Double.parseDouble(data[6]);

                BahanMakanan item;
                if (kategori.equals("Lauk")) {
                    item = new LaukPauk(nama, kategori, sdm, gramPerSdm, kal100, prot100, karbo100, lemak100);
                } else {
                    item = new SayurDanBuah(nama, kategori, sdm, gramPerSdm, kal100, prot100, karbo100, lemak100);
                }

                if (pengelola.tambahKonsumsi(item)) {
                    inputSendok.clear();
                    lblPesan.setTextFill(Color.web("#2F6F4E"));
                    lblPesan.setText("Berhasil mencatat: " + nama + " (" + sdm + " sdm)");
                    perbaruiTampilan(areaDaftar, lblRingkasanNutrisi);
                } else {
                    lblPesan.setTextFill(Color.web("#DC2626"));
                    lblPesan.setText("Kapasitas catatan harian sudah penuh (maks 50)!");
                }

            } catch (NumberFormatException e) {
                lblPesan.setTextFill(Color.web("#B45309"));
                lblPesan.setText("Takaran sendok harus berupa angka bulat!");
            }
        });

        // Event Tombol Hapus Terakhir
        btnHapus.setOnAction(event -> {
            pengelola.hapusTerakhir();
            lblPesan.setTextFill(Color.web("#7A6356"));
            lblPesan.setText("Catatan terakhir dihapus.");
            perbaruiTampilan(areaDaftar, lblRingkasanNutrisi);
        });

        HBox kontenUtama = new HBox(16, panelKiri, panelKanan);
        kontenUtama.setAlignment(Pos.CENTER);

        // Background Utama: Warm Oatmilk (#FAF6F0)
        VBox root = new VBox(16, headerBox, kontenUtama);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(22));
        root.setStyle("-fx-background-color: #FAF6F0;");

        Scene scene = new Scene(root, 930, 535);
        scene.getStylesheets().add("data:text/css," +
                ".warm-combo { -fx-background-color: #FAF6F0; -fx-background-radius: 8; -fx-border-color: #D8C8B8; -fx-border-width: 1.2; -fx-border-radius: 8; -fx-padding: 3 8 3 8; }" +
                ".warm-combo .list-cell { -fx-text-fill: #3B281E; -fx-background-color: transparent; }" +
                ".warm-combo .arrow { -fx-background-color: #C26D38; }" +
                ".warm-combo .combo-box-popup .list-view { -fx-background-color: #FFFFFF; -fx-border-color: #D8C8B8; }" +
                ".warm-combo .combo-box-popup .list-cell:hover { -fx-background-color: #F5EFE6; -fx-text-fill: #C26D38; }"
        );

        stage.setTitle("KostMeal - Pemantau Asupan Gizi Harian Anak Kost");
        stage.setScene(scene);
        stage.show();
    }

    private void perbaruiTampilan(TextArea areaDaftar, Label lblRingkasanNutrisi) {
        String daftarTeks = "";
        double totalGram = 0;
        BahanMakanan[] daftar = pengelola.getDaftarKonsumsi();

        for (int i = 0; i < pengelola.getJumlahData(); i++) {
            BahanMakanan b = daftar[i];
            totalGram += b.hitungBeratGram();
            daftarTeks += String.format("%d. %s (%d sdm ≈ %.0fg)  •  %.0f kkal  |  Protein: %.1fg  |  Karbo: %.1fg  |  Lemak: %.1fg\n",
                    (i + 1), b.getNamaBahan(), b.getJumlahSendok(), b.hitungBeratGram(),
                    b.hitungKalori(), b.hitungProtein(), b.hitungKarbo(), b.hitungLemak());
        }
        areaDaftar.setText(daftarTeks);

        lblRingkasanNutrisi.setText(String.format(
                "Total Berat: %.0f gram  •  Total Kalori: %.0f kkal\n" +
                        "Protein: %.1fg  |  Karbohidrat: %.1fg  |  Lemak: %.1fg\n" +
                        "Status Gizi: %s",
                totalGram,
                pengelola.hitungTotalKalori(),
                pengelola.hitungTotalProtein(),
                pengelola.hitungTotalKarbo(),
                pengelola.hitungTotalLemak(),
                pengelola.cekStatusGizi()
        ));
    }

    public static void main(String[] args) {
        launch(args);
    }
}