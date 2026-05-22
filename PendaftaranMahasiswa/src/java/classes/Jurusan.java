/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

/**
 *
 * @author Arya Satriawansyah
 */
public class Jurusan {
    private int idJurusan;
    private String namaJurusan;

    public Jurusan(int idJurusan, String namaJurusan) {
        this.idJurusan = idJurusan;
        this.namaJurusan = namaJurusan;
    }

    public int getIdJurusan() { 
        return idJurusan; 
    }
    
    public String getNamaJurusan() { 
        return namaJurusan; 
    }
}
