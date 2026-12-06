package com.mycompany.investarislabkom;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.io.Serializable;
/**
 *
 * @author Ashifa Safitri
 */
public abstract class Barang implements Serializable{

    private static final long serialVersionUID = 1L;

    protected String nama;
    protected String merek;
    protected int tahunPembelian;

    public static int totalBarangBerhasilDibuat = 0;

    public Barang(String nama, String merek, int tahunPembelian) {
        this.nama = nama;
        this.merek = merek;
        this.tahunPembelian = tahunPembelian;
        totalBarangBerhasilDibuat++;
    }

    public String getNama() {
        return nama;
    }

    public String getMerek() {
        return merek;
    }

    public int getTahunPembelian() {
        return tahunPembelian;
    }

    public abstract void cekKondisi();

    public void tampilkanInfo() {
        System.out.printf(
            "Nama: %-20s | Merek: %-15s | Tahun: %d%n",
            nama, merek, tahunPembelian
        );
    }

    public void caraPenggunaan() {
        System.out.println(
            "Barang digunakan untuk kebutuhan operasional laboratorium."
        );
    }
}