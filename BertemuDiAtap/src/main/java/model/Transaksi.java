/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mahar
 */
public class Transaksi {

    private String namaProduk;
    private int jumlah;
    private double total;

    public Transaksi(String namaProduk, int jumlah, double total) {
        this.namaProduk = namaProduk;
        this.jumlah = jumlah;
        this.total = total;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getTotal() {
        return total;
    }

    public void tampilInfo() {

        System.out.println("Produk : " + namaProduk);
        System.out.println("Jumlah : " + jumlah);
        System.out.println("Total : " + total);

    }
}
