/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.investarislabkom;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.stage.Modality;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.collections.FXCollections;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;
import javafx.fxml.FXMLLoader;

import java.io.File;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/**
 *
 * @author Ashifa Safitri
 */
public class Launcher extends Application {

    private InvestarisLabKom sistem;
    private Stage stage;

    private Label jumlahBarang;
    private Label jumlahPetugas;

    private TableView<Barang> tabelBarang;
    private TableView<Petugas> tabelPetugas;

    private final TransaksiPeminjaman transaksi =
            new TransaksiPeminjaman();

    private final String NAVY = "#172554";
    private final String BLUE = "#2563eb";
    private final String LIGHT = "#f1f5f9";
    private final String WHITE = "#ffffff";
    private final String TEXT = "#1e293b";

    @Override
    public void start(Stage primaryStage) {

        stage = primaryStage;
        sistem = new InvestarisLabKom();

        if (!sistem.muatDataDariFile()) {
            sistem.isiDataAwal();
            sistem.simpanDataKeFile();
        }

        tampilkanLogin();

        stage.setTitle("Sistem Inventaris Labkom");
        stage.setMinWidth(850);
        stage.setMinHeight(600);
        stage.show();
    }

    private String tombolStyle(String warna) {
        return "-fx-background-color: " + warna + ";"
                + "-fx-text-fill: white;"
                + "-fx-font-size: 13px;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 8px;"
                + "-fx-padding: 11px 18px;"
                + "-fx-cursor: hand;";
    }

    private String judulStyle() {
        return "-fx-font-size: 25px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + NAVY + ";";
    }

    private String inputStyle() {
        return "-fx-background-color: white;"
                + "-fx-border-color: #cbd5e1;"
                + "-fx-border-radius: 7px;"
                + "-fx-background-radius: 7px;"
                + "-fx-padding: 10px;"
                + "-fx-font-size: 13px;";
    }

    private void aturScene(Scene scene) {

        scene.getRoot().setStyle(
                "-fx-font-family: 'Segoe UI';"
                + "-fx-background-color: " + LIGHT + ";"
        );

        stage.setScene(scene);
    }

    private Label buatJudul(String teks) {

        Label label = new Label(teks);
        label.setStyle(judulStyle());

        return label;
    }

    private Button buatTombol(String teks, String warna) {

        Button tombol = new Button(teks);
        tombol.setStyle(tombolStyle(warna));

        return tombol;
    }

    private VBox buatKartu(String judul, Label nilai, String warna) {

        Label nama = new Label(judul);

        nama.setStyle(
                "-fx-font-size: 13px;"
                + "-fx-text-fill: #475569;"
                + "-fx-font-weight: bold;"
        );

        nilai.setStyle(
                "-fx-font-size: 28px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + warna + ";"
        );

        VBox kartu = new VBox(12, nama, nilai);

        kartu.setPadding(new Insets(22));
        kartu.setPrefWidth(220);
        kartu.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 12px;"
                + "-fx-border-color: #e2e8f0;"
                + "-fx-border-radius: 12px;"
        );

        return kartu;
    }

    private void aturTabel(TableView<?> tabel) {

        tabel.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        tabel.setPrefHeight(350);

        tabel.setStyle(
                "-fx-background-color: white;"
                + "-fx-border-color: #e2e8f0;"
                + "-fx-background-radius: 10px;"
        );
    }

    // ================= LOGIN =================

    private void tampilkanLogin() {

        Label logo = new Label("LABKOM");
        logo.setStyle(
                "-fx-font-size: 34px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: white;"
        );

        Label subLogo = new Label(
                "SISTEM INVENTARIS LABORATORIUM"
        );

        subLogo.setStyle(
                "-fx-font-size: 12px;"
                + "-fx-text-fill: #bfdbfe;"
        );

        VBox bagianKiri = new VBox(12, logo, subLogo);

        bagianKiri.setAlignment(Pos.CENTER);
        bagianKiri.setPrefWidth(350);
        bagianKiri.setStyle(
                "-fx-background-color: " + NAVY + ";"
        );

        Label judul = buatJudul("Selamat Datang!");

        Label keterangan = new Label(
                "Silakan login untuk masuk ke sistem"
        );

        keterangan.setStyle(
                "-fx-text-fill: #64748b;"
        );

        TextField username = new TextField();
        username.setPromptText("Masukkan username");
        username.setStyle(inputStyle());

        PasswordField password = new PasswordField();
        password.setPromptText("Masukkan password");
        password.setStyle(inputStyle());

        Button login = buatTombol("MASUK", BLUE);
        login.setMaxWidth(Double.MAX_VALUE);

        login.setOnAction(e -> {

            if (username.getText().equals("admin")
                    && password.getText().equals("admin123")) {

                tampilkanDashboard();

            } else {

                tampilkanPesan(
                        "Username atau password salah!"
                );
            }
        });

        VBox form = new VBox(
                17,
                judul,
                keterangan,
                new Label("Username"),
                username,
                new Label("Password"),
                password,
                login
        );

        form.setAlignment(Pos.CENTER_LEFT);
        form.setPadding(new Insets(40));
        form.setMaxWidth(420);

        StackPane bagianKanan = new StackPane(form);
        bagianKanan.setStyle(
                "-fx-background-color: white;"
        );

        HBox utama = new HBox(
                bagianKiri,
                bagianKanan
        );

        aturScene(new Scene(utama, 950, 600));
    }

    // ================= DASHBOARD =================

    private void tampilkanDashboard() {

        BorderPane utama = new BorderPane();

        Label logo = new Label("LABKOM");
        logo.setStyle(
                "-fx-font-size: 25px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: white;"
        );

        Label subLogo = new Label("INVENTARIS SYSTEM");

        subLogo.setStyle(
                "-fx-text-fill: #93c5fd;"
                + "-fx-font-size: 10px;"
        );

        Button btnDashboard = buatTombol(
                "⌂   Dashboard", "#1e40af"
        );

        Button btnBarang = buatTombol(
                "▣   Data Barang", "#1e3a8a"
        );

        Button btnPetugas = buatTombol(
                "♙   Data Petugas", "#1e3a8a"
        );

        Button btnPeminjaman = buatTombol(
                "⇄   Peminjaman", "#1e3a8a"
        );

        Button btnLogout = buatTombol(
                "Keluar / Logout", "#dc2626"
        );

        for (Button tombol : new Button[]{
            btnDashboard,
            btnBarang,
            btnPetugas,
            btnPeminjaman,
            btnLogout
        }) {
            tombol.setMaxWidth(Double.MAX_VALUE);
        }

        VBox sidebar = new VBox(
                20,
                logo,
                subLogo,
                new Separator(),
                btnDashboard,
                btnBarang,
                btnPetugas,
                btnPeminjaman,
                new Region(),
                btnLogout
        );

        sidebar.setPadding(new Insets(25, 18, 25, 18));
        sidebar.setPrefWidth(230);

        VBox.setVgrow(
                sidebar.getChildren().get(8),
                Priority.ALWAYS
        );

        sidebar.setStyle(
                "-fx-background-color: " + NAVY + ";"
        );

        Label judul = buatJudul("Dashboard");

        Label sambutan = new Label(
                "Selamat datang di Sistem Inventaris Labkom"
        );

        sambutan.setStyle(
                "-fx-text-fill: #64748b;"
        );

        jumlahBarang = new Label();
        jumlahPetugas = new Label();

        perbaruiJumlah();

        HBox kartu = new HBox(
                20,
                buatKartu("TOTAL BARANG", jumlahBarang, BLUE),
                buatKartu("TOTAL PETUGAS", jumlahPetugas, "#16a34a")
        );

        Label bagianMenu = new Label("Menu Utama");

        bagianMenu.setStyle(
                "-fx-font-size: 18px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: " + TEXT + ";"
        );

        Button menuBarang = buatTombol(
                "Kelola Data Barang", BLUE
        );

        Button menuPetugas = buatTombol(
                "Kelola Data Petugas", "#16a34a"
        );

        Button menuPinjam = buatTombol(
                "Transaksi Peminjaman", "#7c3aed"
        );

        menuBarang.setMaxWidth(Double.MAX_VALUE);
        menuPetugas.setMaxWidth(Double.MAX_VALUE);
        menuPinjam.setMaxWidth(Double.MAX_VALUE);

        VBox menu = new VBox(
                12,
                menuBarang,
                menuPetugas,
                menuPinjam
        );

        VBox konten = new VBox(
                25,
                judul,
                sambutan,
                kartu,
                bagianMenu,
                menu
        );

        konten.setPadding(new Insets(35));

        utama.setLeft(sidebar);
        utama.setCenter(konten);

        btnDashboard.setOnAction(e -> tampilkanDashboard());
        btnBarang.setOnAction(e -> tampilkanDataBarang());
        btnPetugas.setOnAction(e -> tampilkanDataPetugas());
        btnPeminjaman.setOnAction(e -> tampilkanPeminjaman());
        btnLogout.setOnAction(e -> tampilkanLogin());

        menuBarang.setOnAction(e -> tampilkanDataBarang());
        menuPetugas.setOnAction(e -> tampilkanDataPetugas());
        menuPinjam.setOnAction(e -> tampilkanPeminjaman());

        aturScene(new Scene(utama, 1100, 700));
    }

    private void perbaruiJumlah() {

        if (jumlahBarang != null) {
            jumlahBarang.setText(
                    sistem.getDaftarBarang().size() + " Barang"
            );
        }

        if (jumlahPetugas != null) {
            jumlahPetugas.setText(
                    sistem.getJumlahPetugas() + " Petugas"
            );
        }
    }

    private VBox buatHeader(String judul, String deskripsi) {

        Label nama = buatJudul(judul);

        Label keterangan = new Label(deskripsi);

        keterangan.setStyle(
                "-fx-text-fill: #64748b;"
        );

        return new VBox(7, nama, keterangan);
    }

    // ================= DATA BARANG =================

    private void tampilkanDataBarang() {

        tabelBarang = new TableView<>();

        TableColumn<Barang, String> kolomNama =
                new TableColumn<>("Nama Barang");

        kolomNama.setCellValueFactory(
                new PropertyValueFactory<>("nama")
        );

        TableColumn<Barang, String> kolomMerek =
                new TableColumn<>("Merek");

        kolomMerek.setCellValueFactory(
                new PropertyValueFactory<>("merek")
        );

        TableColumn<Barang, Integer> kolomTahun =
                new TableColumn<>("Tahun Pembelian");

        kolomTahun.setCellValueFactory(
                new PropertyValueFactory<>("tahunPembelian")
        );

        tabelBarang.getColumns().addAll(
                kolomNama,
                kolomMerek,
                kolomTahun
        );

        aturTabel(tabelBarang);
        perbaruiTabelBarang();

        Button tambah = buatTombol(
                "+ Tambah Barang", BLUE
        );

        Button kembali = buatTombol(
                "Kembali", "#64748b"
        );

        tambah.setOnAction(e -> tambahBarang());
        kembali.setOnAction(e -> tampilkanDashboard());

        HBox tombol = new HBox(12, tambah, kembali);

        VBox konten = new VBox(
                22,
                buatHeader(
                        "Data Barang",
                        "Kelola seluruh inventaris laboratorium"
                ),
                tabelBarang,
                tombol
        );

        konten.setPadding(new Insets(35));

        aturScene(new Scene(konten, 1000, 650));
    }

    private void perbaruiTabelBarang() {

        if (tabelBarang != null) {
            tabelBarang.setItems(
                    FXCollections.observableArrayList(
                            sistem.getDaftarBarang()
                    )
            );
        }
    }

    // ================= FORM BARANG FXML =================

    private void tambahBarang() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/fxml/form-barang.fxml"
                    )
            );

            Parent root = loader.load();

            FormBarangController controller =
                    loader.getController();

            controller.setSistem(sistem);

            Stage formStage = new Stage();

            formStage.setTitle("Form Tambah Barang");
            formStage.initOwner(stage);
            formStage.initModality(Modality.APPLICATION_MODAL);

            formStage.setScene(new Scene(root));
            formStage.setResizable(false);

            formStage.setOnHidden(e -> {
                perbaruiTabelBarang();
                perbaruiJumlah();
            });

            formStage.showAndWait();

        } catch (Exception e) {

            tampilkanError(
                    "Form barang gagal dibuka",
                    e
            );
        }
    }

    // ================= DATA PETUGAS =================

    private void tampilkanDataPetugas() {

        tabelPetugas = new TableView<>();

        TableColumn<Petugas, String> kolomId =
                new TableColumn<>("ID Petugas");

        kolomId.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        TableColumn<Petugas, String> kolomNama =
                new TableColumn<>("Nama Petugas");

        kolomNama.setCellValueFactory(
                new PropertyValueFactory<>("nama")
        );

        TableColumn<Petugas, String> kolomJabatan =
                new TableColumn<>("Jabatan");

        kolomJabatan.setCellValueFactory(
                new PropertyValueFactory<>("jabatan")
        );

        tabelPetugas.getColumns().addAll(
                kolomId,
                kolomNama,
                kolomJabatan
        );

        aturTabel(tabelPetugas);
        perbaruiTabelPetugas();

        Button tambah = buatTombol(
                "+ Tambah Petugas", "#16a34a"
        );

        Button kembali = buatTombol(
                "Kembali", "#64748b"
        );

        tambah.setOnAction(e -> tambahPetugas());
        kembali.setOnAction(e -> tampilkanDashboard());

        HBox tombol = new HBox(12, tambah, kembali);

        VBox konten = new VBox(
                22,
                buatHeader(
                        "Data Petugas",
                        "Kelola data petugas laboratorium"
                ),
                tabelPetugas,
                tombol
        );

        konten.setPadding(new Insets(35));

        aturScene(new Scene(konten, 1000, 650));
    }

    private void perbaruiTabelPetugas() {

        if (tabelPetugas != null) {
            tabelPetugas.setItems(
                    FXCollections.observableArrayList(
                            sistem.getDataPetugas().values()
                    )
            );
        }
    }

    // ================= FORM PETUGAS FXML =================

    private void tambahPetugas() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/fxml/form-petugas.fxml"
                    )
            );

            Parent root = loader.load();

            FormPetugasController controller =
                    loader.getController();

            controller.setSistem(sistem);

            Stage formStage = new Stage();

            formStage.setTitle("Form Tambah Petugas");
            formStage.initOwner(stage);
            formStage.initModality(Modality.APPLICATION_MODAL);

            formStage.setScene(new Scene(root));
            formStage.setResizable(false);

            formStage.setOnHidden(e -> {
                perbaruiTabelPetugas();
                perbaruiJumlah();
            });

            formStage.showAndWait();

        } catch (Exception e) {

            tampilkanError(
                    "Form petugas gagal dibuka",
                    e
            );
        }
    }

    // ================= PEMINJAMAN =================

    private void tampilkanPeminjaman() {

        Label judul = buatJudul("Peminjaman Barang");

        Label deskripsi = new Label(
                "Kelola transaksi peminjaman barang laboratorium"
        );

        deskripsi.setStyle(
                "-fx-text-fill: #64748b;"
        );

        ComboBox<Petugas> pilihanPetugas =
                new ComboBox<>();

        pilihanPetugas.setItems(
                FXCollections.observableArrayList(
                        sistem.getDataPetugas().values()
                )
        );

        pilihanPetugas.setMaxWidth(Double.MAX_VALUE);

        pilihanPetugas.setConverter(
                new StringConverter<Petugas>() {

            @Override
            public String toString(Petugas petugas) {

                if (petugas == null) {
                    return "";
                }

                return petugas.getId()
                        + " - "
                        + petugas.getNama();
            }

            @Override
            public Petugas fromString(String string) {
                return null;
            }
        });

        ComboBox<Barang> pilihanBarang =
                new ComboBox<>();

        ArrayList<Barang> barangBisaDipinjam =
                new ArrayList<>();

        for (Barang barang : sistem.getDaftarBarang()) {

            if (barang instanceof DapatDipinjam) {
                barangBisaDipinjam.add(barang);
            }
        }

        pilihanBarang.setItems(
                FXCollections.observableArrayList(
                        barangBisaDipinjam
                )
        );

        pilihanBarang.setMaxWidth(Double.MAX_VALUE);

        pilihanBarang.setConverter(
                new StringConverter<Barang>() {

            @Override
            public String toString(Barang barang) {

                if (barang == null) {
                    return "";
                }

                return barang.getNama()
                        + " - "
                        + barang.getMerek();
            }

            @Override
            public Barang fromString(String string) {
                return null;
            }
        });

        TextArea riwayat = new TextArea();

        riwayat.setEditable(false);
        riwayat.setWrapText(true);
        riwayat.setPrefHeight(180);

        tampilkanRiwayat(riwayat);

        Button proses = buatTombol(
                "Proses Peminjaman", "#7c3aed"
        );

        Button refresh = buatTombol(
                "Refresh Riwayat", BLUE
        );

        Button kembali = buatTombol(
                "Kembali", "#64748b"
        );

        proses.setMaxWidth(Double.MAX_VALUE);

        proses.setOnAction(e -> {

            Petugas petugas = pilihanPetugas.getValue();
            Barang barang = pilihanBarang.getValue();

            if (petugas == null) {
                tampilkanPesan(
                        "Silakan pilih petugas!"
                );
                return;
            }

            if (barang == null) {
                tampilkanPesan(
                        "Silakan pilih barang yang dapat dipinjam!"
                );
                return;
            }

            if (!(barang instanceof DapatDipinjam)) {
                tampilkanPesan(
                        "Barang tersebut tidak dapat dipinjam!"
                );
                return;
            }

            transaksi.prosesTransaksi(
                    petugas,
                    barang
            );

            tampilkanRiwayat(riwayat);

            tampilkanPesan(
                    "Proses transaksi telah dijalankan. "
                    + "Periksa hasil dan riwayat transaksi."
            );
        });

        refresh.setOnAction(
                e -> tampilkanRiwayat(riwayat)
        );

        kembali.setOnAction(
                e -> tampilkanDashboard()
        );

        VBox form = new VBox(
                12,
                new Label("Pilih Petugas"),
                pilihanPetugas,
                new Label("Pilih Barang"),
                pilihanBarang,
                proses
        );

        form.setPadding(new Insets(20));

        form.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 12px;"
                + "-fx-border-color: #e2e8f0;"
                + "-fx-border-radius: 12px;"
        );

        VBox riwayatBox = new VBox(
                12,
                new Label("Riwayat Transaksi"),
                riwayat,
                refresh
        );

        riwayatBox.setPadding(new Insets(20));

        riwayatBox.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 12px;"
                + "-fx-border-color: #e2e8f0;"
                + "-fx-border-radius: 12px;"
        );

        VBox konten = new VBox(
                20,
                new VBox(7, judul, deskripsi),
                form,
                riwayatBox,
                kembali
        );

        konten.setPadding(new Insets(30));

        ScrollPane scroll = new ScrollPane(konten);
        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background: " + LIGHT + ";"
                + "-fx-background-color: " + LIGHT + ";"
        );

        aturScene(new Scene(scroll, 1000, 700));
    }

    // ================= RIWAYAT TRANSAKSI =================

    private void tampilkanRiwayat(TextArea area) {

        File file = new File("log_transaksi.txt");

        if (!file.exists()) {
            area.setText(
                    "Belum ada riwayat transaksi."
            );
            return;
        }

        try {

            String isi = Files.readString(
                    file.toPath(),
                    StandardCharsets.UTF_8
            );

            if (isi.isBlank()) {
                area.setText(
                        "Belum ada riwayat transaksi."
                );
            } else {
                area.setText(isi);
            }

        } catch (Exception e) {

            area.setText(
                    "Gagal membaca riwayat: "
                    + e.getMessage()
            );
        }
    }

    // ================= PESAN =================

    private void tampilkanPesan(String pesan) {

        Alert alert = new Alert(
                Alert.AlertType.INFORMATION
        );

        alert.setTitle("Informasi Sistem");
        alert.setHeaderText(null);
        alert.setContentText(pesan);

        alert.showAndWait();
    }

    private void tampilkanError(String judul, Exception e) {

        Alert alert = new Alert(
                Alert.AlertType.ERROR
        );

        alert.setTitle("Kesalahan");
        alert.setHeaderText(judul);
        alert.setContentText(
                e.getMessage() == null
                ? "Terjadi kesalahan saat membuka form."
                : e.getMessage()
        );

        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
