/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peminjamanbuku;

/**
 *
 * @author agrass
 */
public class Buku {
    private String isbn;
    private String judul;
    
    public Buku(String isbn, String judul) {
        this.isbn = isbn;
        this.judul = judul;
    }
    public String getisbn() {
        return isbn;
    }
    public String getjudul() {
        return judul;
    }
}
