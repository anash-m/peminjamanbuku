/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peminjamanbuku;
import java.util.Scanner;
/**
 *
 * @author agrass
 */
public class Peminjaman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM      : ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama     : ");
        String nama = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        System.out.print("Berapa buku yang dipinjam? : ");
        int jumlah = Integer.parseInt(input.nextLine());

        for (int i = 1; i <= jumlah; i++) {
            System.out.println("Buku " + i);
            System.out.print("   Masukkan ISBN  : ");
            String isbn = input.nextLine();

            System.out.print("   Masukkan Judul : ");
            String judul = input.nextLine();

            mhs.pinjam(new Buku(isbn, judul));
        }
        System.out.println("======================================================");
        System.out.println("Nim   : " + mhs.getnim());
        System.out.println("Nama  : " + mhs.getnama());
        System.out.println("------------------------------------------------------");
        System.out.printf("| %-3s | %-30s | %-50s |\n", "No", "ISBN", "Judul");
        System.out.println("------------------------------------------------------");

        int no = 1;
        for (Buku b : mhs.getListBuku()) {
            System.out.printf("| %-3d | %-30s | %-50s |\n", no, b.getisbn(), b.getjudul());
            no++;
        }

        System.out.println("------------------------------------------------------");
    }
}

