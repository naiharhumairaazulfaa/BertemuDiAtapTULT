/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mahar
 */
public class Produk {
    
    private int idProduk;
    private String namaProduk;
    private int stok;
    private double harga;

    public Produk(int idProduk, String namaProduk, int stok, double harga) {
        this.idProduk = idProduk;
        this.namaProduk = namaProduk;
        this.stok = stok;
        this.harga = harga;
    }

    public int getIdProduk() {
        return idProduk;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public int getStok() {
        return stok;
    }

    public double getHarga() {
        return harga;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public void tampilInfo() {

        System.out.println("ID Produk : " + idProduk);
        System.out.println("Nama Produk : " + namaProduk);
        System.out.println("Stok : " + stok);
        System.out.println("Harga : " + harga);

    }
}
