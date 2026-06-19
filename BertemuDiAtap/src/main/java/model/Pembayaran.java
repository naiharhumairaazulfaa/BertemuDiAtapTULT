/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mahar
 */
public class Pembayaran {

    private double totalBayar;
    private double uangBayar;
    private double kembalian;

    public Pembayaran(double totalBayar, double uangBayar) {

        this.totalBayar = totalBayar;
        this.uangBayar = uangBayar;
        this.kembalian = uangBayar - totalBayar;

    }

    public double getTotalBayar() {
        return totalBayar;
    }

    public double getUangBayar() {
        return uangBayar;
    }

    public double getKembalian() {
        return kembalian;
    }
}
