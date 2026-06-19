package model;

import java.util.Scanner;
import service.ProdukService;

public class Admin extends User {

    public Admin(String username, String password) {
        super(username, password);
    }

    @Override
    public void login() {
        System.out.println("Login sebagai Admin");
    }

    @Override
    public void logout() {
        System.out.println("Logout Admin");
    }

    public void tambahProduk(Scanner in, ProdukService produkService) {

        System.out.print("ID Produk : ");
        int id = in.nextInt();
        in.nextLine();

        System.out.print("Nama Produk : ");
        String nama = in.nextLine();

        System.out.print("Stok : ");
        int stok = in.nextInt();

        System.out.print("Harga : ");
        double harga = in.nextDouble();

        Produk produkBaru = new Produk(id, nama, stok, harga);

        produkService.daftarProduk.add(produkBaru);

        System.out.println("Produk berhasil ditambahkan!");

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

    public void ubahProduk(Scanner in, ProdukService produkService) {

        lihatProduk(produkService);

        System.out.print("Pilih produk yang ingin diubah : ");
        int pilih = in.nextInt();
        in.nextLine();

        if (pilih > 0 &&
                pilih <= produkService.daftarProduk.size()) {

            Produk produk = produkService.daftarProduk.get(pilih - 1);

            System.out.print("Nama baru : ");
            String nama = in.nextLine();

            System.out.print("Stok baru : ");
            int stok = in.nextInt();

            System.out.print("Harga baru : ");
            double harga = in.nextDouble();

            produk.setNamaProduk(nama);
            produk.setStok(stok);
            produk.setHarga(harga);

            System.out.println("Produk berhasil diubah!");

        } else {

            System.out.println("Produk tidak ditemukan!");

        }
    }

    public void hapusProduk(Scanner in, ProdukService produkService) {

        lihatProduk(produkService);

        System.out.print("Pilih produk yang ingin dihapus : ");
        int pilih = in.nextInt();

        if (pilih > 0 &&
                pilih <= produkService.daftarProduk.size()) {

            produkService.daftarProduk.remove(pilih - 1);

            System.out.println("Produk berhasil dihapus!");

        } else {

            System.out.println("Produk tidak ditemukan!");

        }
    }
}