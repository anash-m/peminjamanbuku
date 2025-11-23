/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peminjamanbuku;
import java.util.ArrayList;
/**
 *
 * @author agrass
 */
public class Mahasiswa {
    private String nim;
    private String nama;
    private ArrayList<Buku> listBuku = new ArrayList<>();

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }
    public void pinjam(Buku b) {
        listBuku.add(b);
    }
    public ArrayList<Buku> getListBuku() {
        return listBuku;
    }
    public String getnim() {
        return nim;
    }
    public String getnama() {
        return nama;
    }
}

