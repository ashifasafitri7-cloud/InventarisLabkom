/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.investarislabkom;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.Alert.AlertType;

/**
 *
 * @author Ashifa Safitri
 */
public class FormPetugasController {
 
    @FXML private TextField txtId;
    @FXML private TextField txtNama;
    @FXML private ComboBox<String> cmbJabatan;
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
        cmbJabatan.getItems().addAll(
            "Admin",
            "Teknisi",
            "Petugas Lab"
        );
    }

    // Event KeyEvent
    @FXML
    private void validasiInput(KeyEvent event) {

        String nama = txtNama.getText().trim();

        if (!nama.isEmpty() && !nama.matches("[a-zA-Z ]+")) {
            lblPesan.setText(
                "Nama hanya boleh berisi huruf."
            );
        } else {
            lblPesan.setText("");
        }

        System.out.println(
            "Kode tombol: " + event.getCode()
        );

        System.out.println(
            "Sumber event: " + event.getSource()
        );
    }

    // Event MouseEvent
    @FXML
    private void klikForm(MouseEvent event) {

        System.out.println(
            "Form diklik sebanyak "
            + event.getClickCount() + " kali."
        );

        System.out.println(
            "Sumber klik: " + event.getSource()
        );
    }

    // Event ActionEvent
    @FXML
    private void simpanPetugas(ActionEvent event) {

        System.out.println(
            "Tombol yang digunakan: " + event.getSource()
        );

        try {

            if (sistem == null) {
                throw new IllegalStateException(
                    "Sistem inventaris belum terhubung."
                );
            }

            String id = txtId.getText().trim();
            String nama = txtNama.getText().trim();
            String jabatan = cmbJabatan.getValue();

            // Validasi kolom kosong
            if (id.isEmpty() || nama.isEmpty()
                    || jabatan == null) {

                tampilkanAlert(
                    AlertType.WARNING,
                    "Data belum lengkap",
                    "Semua kolom wajib diisi."
                );
                return;
            }

            // Validasi format ID
            if (!id.matches("PT\\d{3}")) {

                tampilkanAlert(
                    AlertType.WARNING,
                    "Format ID tidak valid",
                    "ID harus menggunakan format PT001."
                );
                return;
            }

            // Validasi format nama
            if (!nama.matches("[a-zA-Z ]+")) {

                tampilkanAlert(
                    AlertType.WARNING,
                    "Nama tidak valid",
                    "Nama hanya boleh berisi huruf dan spasi."
                );
                return;
            }

            // Validasi ID duplikat
            if (sistem.getDataPetugas().containsKey(id)) {

                tampilkanAlert(
                    AlertType.WARNING,
                    "ID sudah tersedia",
                    "ID petugas tersebut sudah terdaftar."
                );
                return;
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

            // Alert konfirmasi
            Alert konfirmasi = new Alert(
                AlertType.CONFIRMATION
            );

            konfirmasi.setTitle("Konfirmasi");
            konfirmasi.setHeaderText("Simpan petugas?");
            konfirmasi.setContentText(
                "Nama petugas: " + nama
            );

            if (konfirmasi.showAndWait().orElse(ButtonType.CANCEL)
                    != ButtonType.OK) {
                return;
            }

            // Membuat objek petugas
            Petugas petugas = new Petugas(
                id,
                nama,
                jabatan
            );

            // Menyimpan data petugas
            sistem.getDataPetugas().put(id, petugas);
            sistem.simpanDataKeFile();

            tampilkanAlert(
                AlertType.INFORMATION,
                "Berhasil",
                "Data petugas berhasil ditambahkan."
            );

            bersihkanIsian();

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
                e.getMessage() == null
                    ? "Terjadi kesalahan saat menyimpan petugas."
                    : e.getMessage()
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
        txtId.clear();
        txtNama.clear();
        cmbJabatan.setValue(null);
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
