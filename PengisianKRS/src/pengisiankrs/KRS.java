/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pengisiankrs;
import java.util.ArrayList;
/**
 *
 * @author agrass
 */
public class KRS {
    private Mahasiswa mahasiswa;
    private ArrayList<Matkul> daftarMK = new ArrayList<>();
    private final int MAX_SKS = 24;
    
    public KRS(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
    }
    public boolean tambahMatkul(Matkul mk) {
        if (totalSKS() + mk.getSks() > MAX_SKS) {
            return false;
        }
        daftarMK.add(mk);
        return true;
    }
    public int totalSKS() {
        int total = 0;
        for (Matkul mk : daftarMK) {
            total += mk.getSks();
        }
        return total;
    }
    public void cetakKRS() {
        System.out.println("\n=================== KARTU RENCANA STUDI (KRS) ===================");
        System.out.println("NIM   : " + mahasiswa.getNim());
        System.out.println("Nama  : " + mahasiswa.getNama());
        System.out.println("-----------------------------------------------------------------");
        System.out.println("DAFTAR MATA KULIAH: ");
        System.out.println("Kode\tNama Mata Kuliah\tSKS");
        System.out.println("-----------------------------------------------------------------");
        for (Matkul mk : daftarMK) {
            System.out.println(mk.getKode() + "\t" + mk.getNama() + "\t\t" + mk.getSks());
        }
        System.out.println("-----------------------------------------------------------------");
        System.out.println("Total SKS: " + totalSKS());
        System.out.println("-----------------------------------------------------------------");
        System.out.println("TTD KPS : " + mahasiswa.getNim() + " - " + mahasiswa.getNama());
        System.out.println("=================================================================");
    }
}
