/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pengisiankrs;
import java.util.Scanner;
/**
 *
 * @author agrass
 */
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan NIM  : ");
        String nim = input.nextLine();
        System.out.print("Masukkan Nama : ");
        String nama = input.nextLine();
        Mahasiswa mhs = new Mahasiswa(nim, nama);
        KRS krs = new KRS(mhs);
        
        while(true) {
            System.out.println("\n=== Tambah Mata Kuliah ===");
            System.out.print("Kode MK        : ");
            String kode = input.nextLine();
            System.out.print("Nama Mata Kuliah : ");
            String namaMK = input.nextLine();
            System.out.print("Jumlah SKS       : ");
            int sks = Integer.parseInt(input.nextLine());
            
            Matkul mk = new Matkul(kode, namaMK, sks);
            if(krs.tambahMatkul(mk)) {
                System.out.println("Mata kuliah berhasil ditambahkan");
            } else {
                System.out.println("Gagal, total SKS melebihi 24 SKS.");
                break;
            }
            System.out.print("Ingin menambahkan Mata kuliah lagi? (yes/no): ");
            String lagi = input.nextLine();
            if(!lagi.equalsIgnoreCase("yes")) {
                break;
            }
        }
        krs.cetakKRS();
        input.close();
    }
}
