/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.investarislabkom;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert.AlertType;

import java.util.Optional;

/**
 *
 * @author Ashifa Safitri
 */
public class FormBarangController {
 
    @FXML private TextField txtNama;
    @FXML private TextField txtMerek;
    @FXML private TextField txtTahun;
    @FXML private ComboBox<String> cmbJenis;
    @FXML private TextArea txtDetail;
    @FXML private CheckBox chkKonfirmasi;
    @FXML private Label lblPesan;

    private InvestarisLabKom sistem;

    // Menghubungkan controller dengan sistem inventaris
    public void setSistem(InvestarisLabKom sistem) {
        this.sistem = sistem;
    }

    // Inisialisasi ComboBox
    @FXML
    public void initialize() {
        cmbJenis.getItems().addAll(
            "Komputer",
            "Monitor",
            "Printer",
            "Keyboard"
        );
    }

    // Event KeyEvent
    @FXML
    private void validasiInput(KeyEvent event) {
        String tahun = txtTahun.getText().trim();

        if (!tahun.isEmpty() && !tahun.matches("\\d+")) {
            lblPesan.setText("Tahun harus berupa angka.");
        } else {
            lblPesan.setText("");
        }

        System.out.println("Kode tombol: " + event.getCode());
        System.out.println("Sumber event: " + event.getSource());
    }

    // Event MouseEvent
    @FXML
    private void klikForm(MouseEvent event) {
        System.out.println(
            "Form diklik sebanyak "
            + event.getClickCount() + " kali."
        );

        System.out.println("Sumber klik: " + event.getSource());
    }

    // Event ActionEvent
    @FXML
    private void simpanBarang(ActionEvent event) {

        System.out.println(
            "Tombol yang digunakan: " + event.getSource()
        );

        try {
            if (sistem == null) {
                throw new IllegalStateException(
                    "Sistem inventaris belum terhubung."
                );
            }

            String nama = txtNama.getText().trim();
            String merek = txtMerek.getText().trim();
            String tahunText = txtTahun.getText().trim();
            String jenis = cmbJenis.getValue();
            String detail = txtDetail.getText().trim();

            // Validasi kolom kosong
            if (nama.isEmpty() || merek.isEmpty()
                    || tahunText.isEmpty()
                    || detail.isEmpty() || jenis == null) {

                tampilkanAlert(
                    AlertType.WARNING,
                    "Data belum lengkap",
                    "Semua kolom wajib diisi."
                );
                return;
            }

            // Validasi format nama dan merek
            if (!nama.matches("[a-zA-Z0-9 .-]+")
                    || !merek.matches("[a-zA-Z0-9 .-]+")) {

                tampilkanAlert(
                    AlertType.WARNING,
                    "Format tidak valid",
                    "Nama dan merek hanya boleh berisi huruf, angka, spasi, titik, atau tanda hubung."
                );
                return;
            }

            // Validasi tahun pembelian
            int tahun = Integer.parseInt(tahunText);

            if (tahun < 2000 || tahun > 2026) {
                tampilkanAlert(
                    AlertType.WARNING,
                    "Tahun tidak valid",
                    "Tahun harus antara 2000 sampai 2026."
                );
                return;
            }

            // Validasi nama barang duplikat
            for (Barang barang : sistem.getDaftarBarang()) {
                if (barang.getNama().equalsIgnoreCase(nama)) {
                    tampilkanAlert(
                        AlertType.WARNING,
                        "Barang sudah tersedia",
                        "Nama barang tersebut sudah terdaftar."
                    );
                    return;
                }
            }

            // Validasi checkbox
            if (!chkKonfirmasi.isSelected()) {
                tampilkanAlert(
                    AlertType.WARNING,
                    "Konfirmasi diperlukan",
                    "Centang konfirmasi sebelum menyimpan."
                );
                return;
            }

            // Membuat objek barang
            Barang barang;

            switch (jenis) {
                case "Komputer":
                    barang = new Komputer(
                        nama, merek, tahun, detail
                    );
                    break;

                case "Monitor":
                    int ukuran = Integer.parseInt(detail);

                    if (ukuran <= 0) {
                        tampilkanAlert(
                            AlertType.WARNING,
                            "Ukuran tidak valid",
                            "Ukuran monitor harus lebih dari 0."
                        );
                        return;
                    }

                    barang = new Monitor(
                        nama, merek, tahun, ukuran
                    );
                    break;

                case "Printer":
                    barang = new Printer(
                        nama, merek, tahun, detail
                    );
                    break;

                case "Keyboard":
                    barang = new Keyboard(
                        nama, merek, tahun, detail
                    );
                    break;

                default:
                    throw new IllegalArgumentException(
                        "Jenis barang tidak tersedia."
                    );
            }

            // Alert konfirmasi
            Alert konfirmasi = new Alert(
                AlertType.CONFIRMATION
            );

            konfirmasi.setTitle("Konfirmasi");
            konfirmasi.setHeaderText("Simpan barang?");
            konfirmasi.setContentText(
                "Nama barang: " + nama
            );

            Optional<ButtonType> hasil =
                konfirmasi.showAndWait();

            if (hasil.isEmpty()
                    || hasil.get() != ButtonType.OK) {
                return;
            }

            // Dialog tambahan
            TextInputDialog dialog =
                new TextInputDialog();

            dialog.setTitle("Catatan Barang");
            dialog.setHeaderText(
                "Tambahkan catatan barang"
            );
            dialog.setContentText("Catatan:");

            Optional<String> catatan =
                dialog.showAndWait();

            if (catatan.isEmpty()) {
                return;
            }

            // Menambahkan barang ke sistem
            sistem.tambahBarang(barang);
            sistem.simpanDataKeFile();

            lblPesan.setText(
                "Barang berhasil ditambahkan."
            );

            tampilkanAlert(
                AlertType.INFORMATION,
                "Berhasil",
                "Barang berhasil ditambahkan ke inventaris.\n"
                + "Catatan: " + catatan.get()
            );

            bersihkanIsian();

        } catch (NumberFormatException e) {
            tampilkanAlert(
                AlertType.ERROR,
                "Kesalahan angka",
                "Tahun atau ukuran monitor harus berupa angka."
            );

        } catch (NullPointerException e) {
            tampilkanAlert(
                AlertType.ERROR,
                "Kesalahan data",
                "Terdapat data atau komponen yang belum tersedia."
            );

        } catch (Exception e) {
            tampilkanAlert(
                AlertType.ERROR,
                "Terjadi kesalahan",
                e.getMessage()
            );
        }
    }

    // Membersihkan formulir
    @FXML
    private void bersihkanForm(ActionEvent event) {

        System.out.println(
            "Tombol bersihkan: " + event.getSource()
        );

        bersihkanIsian();

        tampilkanAlert(
            AlertType.INFORMATION,
            "Form dibersihkan",
            "Semua isian berhasil dikosongkan."
        );
    }

    private void bersihkanIsian() {
        txtNama.clear();
        txtMerek.clear();
        txtTahun.clear();
        cmbJenis.setValue(null);
        txtDetail.clear();
        chkKonfirmasi.setSelected(false);
        lblPesan.setText("");
    }

    // Menampilkan Alert
    private void tampilkanAlert(
            AlertType tipe,
            String judul,
            String pesan) {

        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

}
