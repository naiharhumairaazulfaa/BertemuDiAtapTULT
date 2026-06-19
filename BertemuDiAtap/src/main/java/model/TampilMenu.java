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
public class TampilMenu {

    public static void menuAdmin(
            Scanner in,
            Admin admin,
            ProdukService produkService) {

        int pilih;

        do {

            System.out.println("\n===== MENU ADMIN =====");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Lihat Produk");
            System.out.println("3. Ubah Produk");
            System.out.println("4. Hapus Produk");
            System.out.println("5. Logout");
            System.out.print("Pilih : ");
            pilih = in.nextInt();
            in.nextLine();

            switch (pilih) {

                case 1:
                    admin.tambahProduk(in, produkService);
                    break;

                case 2:
                    admin.lihatProduk(produkService);
                    break;

                case 3:
                    admin.ubahProduk(in, produkService);
                    break;

                case 4:
                    admin.hapusProduk(in, produkService);
                    break;

            }

        } while (pilih != 5);

    }

    public static void menuKasir(Scanner in, Kasir kasir, ProdukService produkService, PesananService pesananService, TransaksiService transaksiService){

        int pilih;

        do {

            System.out.println("\n===== MENU KASIR =====");
            System.out.println("1. Lihat Produk");
            System.out.println("2. Tambah Pesanan");
            System.out.println("3. Lihat Pesanan");
            System.out.println("4. Checkout");
            System.out.println("5. Lihat Transaksi");
            System.out.println("6. Logout");
            System.out.print("Pilih : ");

            pilih = in.nextInt();
            in.nextLine();

            switch (pilih) {

                case 1:

                    kasir.lihatProduk(produkService);

                    break;

                case 2:

                    kasir.tambahPesanan(
                            in,
                            produkService,
                            pesananService);

                    break;

                case 3:

                    kasir.lihatPesanan(
                            pesananService);

                    break;

                case 4:

                    kasir.checkout(
                            pesananService,
                            produkService,
                            transaksiService);

                    break;

                case 5:

                    kasir.lihatTransaksi(
                            transaksiService);

                    break;

                case 6:

                    System.out.println("Logout berhasil...");
                    break;

                default:

                    System.out.println("Pilihan tidak tersedia!");

            }

        } while (pilih != 6);
    }
}
