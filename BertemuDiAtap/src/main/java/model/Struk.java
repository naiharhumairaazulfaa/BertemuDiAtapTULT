/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mahar
 */
public class Struk {

    private int nomorStruk;
    private double totalBayar;

    public Struk(int nomorStruk, double totalBayar) {
        this.nomorStruk = nomorStruk;
        this.totalBayar = totalBayar;
    }

    public void tampilStruk() {

        System.out.println("========== STRUK ==========");
        System.out.println("Nomor Struk : " + nomorStruk);
        System.out.println("Total Bayar : " + totalBayar);
        System.out.println("===========================");

    }
}
