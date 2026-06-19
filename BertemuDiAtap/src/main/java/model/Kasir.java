/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mahar
 */
import java.util.Scanner;
import service.PesananService;
import service.ProdukService;
import service.TransaksiService;
public class Kasir extends User {

    public Kasir(String username, String password) {
        super(username, password);
    }

    @Override
    public void login() {
        System.out.println("Login sebagai Kasir");
    }

    @Override
    public void logout() {
        System.out.println("Logout Kasir");
    }

    public void lihatProduk(ProdukService produkService) {

         if (produkService.daftarProduk.isEmpty()) {

            System.out.println("Belum ada produk!");

        } else {

            for (int i = 0; i < produkService.daftarProduk.size(); i++) {

                System.out.println("\nProduk ke-" + (i + 1));

                produkService.daftarProduk.get(i).tampilInfo();
            }
        }
    }
    
     public void tambahPesanan(Scanner in, ProdukService produkService, PesananService pesananService) {

        lihatProduk(produkService);
        System.out.print("Pilih Produk : ");
        int pilih = in.nextInt();

        System.out.print("Jumlah : ");
        int jumlah = in.nextInt();

        Produk produk =
                produkService.daftarProduk.get(pilih - 1);

        if(jumlah > produk.getStok()){

            System.out.println("Stok tidak cukup!");
            return;

        }

        Pesanan pesananBaru =
                new Pesanan(produk, jumlah);

        pesananService.daftarPesanan.add(
                pesananBaru);

        System.out.println("Produk masuk ke pesanan!");

    }

   public void checkout(PesananService pesananService, ProdukService produkService, TransaksiService transaksiService){

        if(pesananService.daftarPesanan.isEmpty()){
            
            System.out.println("Belum ada pesanan!");
            return;

        }

        double total = 0;

        for(Pesanan p : pesananService.daftarPesanan){

            total += p.getSubtotal();

            Produk produk = p.getProduk();

            produk.setStok(produk.getStok() - p.getJumlah());

        }

        Transaksi transaksiBaru = new Transaksi("Multi Produk", pesananService.daftarPesanan.size(), total);

        transaksiService.daftarTransaksi.add(transaksiBaru);

        pesananService.daftarPesanan.clear();

        System.out.println("Checkout berhasil!");

        System.out.println("Total Bayar : " + total);
    }

    public void lihatPesanan(PesananService pesananService){

        if(pesananService.daftarPesanan.isEmpty()){

            System.out.println("Belum ada pesanan!");

        }else{

            for(int i=0; i < pesananService.daftarPesanan.size(); i++){

                System.out.println("\nPesanan ke-"+(i+1));

                pesananService.daftarPesanan.get(i).tampilInfo();

            }
        }
    }
    
    public void lihatTransaksi(TransaksiService transaksiService) {

       if (transaksiService.daftarTransaksi.isEmpty()) {

            System.out.println("Belum ada transaksi!");

       } else {

            for (int i = 0; i < transaksiService.daftarTransaksi.size(); i++) {

                System.out.println("\nTransaksi ke-" + (i + 1));

                transaksiService.daftarTransaksi.get(i).tampilInfo();
            }
        }
    }
}
