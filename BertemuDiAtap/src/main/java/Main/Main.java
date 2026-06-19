/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author mahar
 */
import java.util.Scanner;
import model.Admin;
import model.Kasir;
import model.TampilMenu;
import model.User;
import service.AuthService;
import service.PesananService;
import service.ProdukService;
import service.TransaksiService;
public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        AuthService authService = new AuthService();
        ProdukService produkService = new ProdukService();
        PesananService pesananService = new PesananService();
        TransaksiService transaksiService = new TransaksiService();

        int pilih;

        do {

            System.out.println("\n==============================");
            System.out.println("         MENU LOGIN");
            System.out.println("==============================");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Keluar");
            System.out.println("==============================");

            System.out.print("Pilih : ");
            pilih = in.nextInt();
            in.nextLine();

            switch (pilih) {

                case 1:

                    System.out.print("Username : ");
                    String username = in.nextLine();

                    System.out.print("Password : ");
                    String password = in.nextLine();

                    User user = authService.login(username, password);

                    if (user != null) {

                        user.login();

                        if (user instanceof Admin) {

                            TampilMenu.menuAdmin(in,(Admin) user, produkService);

                        } else if (user instanceof Kasir) {

                            TampilMenu.menuKasir(in, (Kasir) user, produkService, pesananService, transaksiService);

                        }

                    } else {

                        System.out.println(
                                "Username atau Password salah!");

                    }

                    break;

                case 2:

                    System.out.println("\n===== REGISTER =====");

                    System.out.print("Username : ");
                    String usernameBaru =
                            in.nextLine();

                    System.out.print("Password : ");
                    String passwordBaru =
                            in.nextLine();

                    System.out.println("Pilih Role");
                    System.out.println("1. Admin");
                    System.out.println("2. Kasir");
                    System.out.print("Pilihan : ");

                    int role = in.nextInt();
                    in.nextLine();

                    System.out.println("\n=== VERIFIKASI ===");
                    System.out.println("Kode 1 : 123");
                    System.out.println("Kode 2 : 456");

                    System.out.print(
                            "Masukkan Kode Verifikasi 1 : ");

                    String kode1 =
                            in.nextLine();

                    System.out.print(
                            "Masukkan Kode Verifikasi 2 : ");

                    String kode2 =
                            in.nextLine();

                    if (kode1.equals("123")
                            && kode2.equals("456")) {

                        User userBaru;

                        if (role == 1) {

                            userBaru =
                                    new Admin(
                                            usernameBaru,
                                            passwordBaru);

                        } else {

                            userBaru =
                                    new Kasir(
                                            usernameBaru,
                                            passwordBaru);

                        }

                        boolean berhasil =
                                authService.register(
                                        userBaru);

                        if (berhasil) {

                            System.out.println(
                                    "Register berhasil!");

                        } else {

                            System.out.println(
                                    "Username sudah digunakan!");

                        }

                    } else {

                        System.out.println(
                                "Kode verifikasi salah!");

                    }

                    break;

                case 3:

                    System.out.println(
                            "Program selesai...");
                    break;

                default:

                    System.out.println(
                            "Pilihan tidak tersedia!");

            }

        } while (pilih != 3);

        in.close();

    }
}
