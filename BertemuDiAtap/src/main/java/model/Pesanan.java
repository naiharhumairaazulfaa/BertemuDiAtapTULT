/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mahar
 */
public class Pesanan {

    private Produk produk;
    private int jumlah;
    private double subtotal;

    public Pesanan(Produk produk, int jumlah) {
        this.produk = produk;
        this.jumlah = jumlah;
        this.subtotal = produk.getHarga() * jumlah;
    }

    public Produk getProduk() {
        return produk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void tampilInfo() {

        System.out.println("Produk : " + produk.getNamaProduk());
        System.out.println("Jumlah : " + jumlah);
        System.out.println("Subtotal : " + subtotal);

    }
}
