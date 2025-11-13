/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package martproject;
import java.util.Scanner;
/**
 *
 * @author agrass
 */

    class listharga {
        static String[] namabarang = {"Beras", "Gula", "Minyak Goreng", "Sabun", "Telur"};
        static int[] hargabarang = {55000, 100000, 56000, 15000, 2500};
        public static int getHarga(String nama) {
            for (int i = 0; i < namabarang.length; i++) {
                if (nama.equalsIgnoreCase(namabarang[i])){
                    return hargabarang[i];
                }
            }
            return 0;
        }
    }
    class barang {
        String nama;
        int harga;
        int jumlah;
        
        public barang(String nama, int jumlah) {
            this.nama = nama;
            this.harga = listharga.getHarga(nama);
            this.jumlah = jumlah;
        }
        public int getTotal() {
            return harga*jumlah;
        }
        public void tampilData() {
            System.out.printf("%-15s Rp%-9d x%-5d Rp%-10d\n", nama, harga, jumlah, getTotal());
        }
    }
public class martfilkom {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Jumlah barang: ");
        int jumlah = input.nextInt();
        input.nextLine();
        
        barang[] keranjang = new barang[jumlah];
        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nBarang ke-" + (i + 1));
            System.out.print("Nama barang: ");
            String nama = input.nextLine();
            System.out.print("Jumlah: ");
            int n = input.nextInt();
            input.nextLine();
            
            keranjang[i] = new barang(nama, n);
        }
        System.out.println("\n========= STRUK BELANJA FILKOM MART =========");
        System.out.printf("%-15s %-10s %-8s %-10s\n", "Nama", "Harga", "n", "Total");
        System.out.println("--------------------------------------------");
        int totalbelanja = 0;
        for (barang b : keranjang) {
            b.tampilData();
            totalbelanja += b.getTotal();
        }
        System.out.println("--------------------------------------------");
        System.out.println("Total belanja: Rp" + totalbelanja);
        System.out.println("============================================");
                
                
    }
}