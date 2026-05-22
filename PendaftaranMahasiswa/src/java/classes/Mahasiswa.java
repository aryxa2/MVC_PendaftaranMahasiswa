/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

/**
 *
 * @author Arya Satriawansyah
 */
public class Mahasiswa {
    private int idMahasiswa;
    private String nim;
    private String namaMahasiswa;
    private int idJurusan;
    private String namaJurusan;
    private double nilaiTes;
    private String statusPenerimaan;

    public Mahasiswa(int idMahasiswa, String nim, String namaMahasiswa, int idJurusan, double nilaiTes) {
        this.idMahasiswa = idMahasiswa;
        this.nim = nim;
        this.namaMahasiswa = namaMahasiswa;
        this.idJurusan = idJurusan;
        this.nilaiTes = nilaiTes;
        this.statusPenerimaan = "Menunggu";
    }

    public Mahasiswa(int idMahasiswa, String nim, String namaMahasiswa, String namaJurusan, double nilaiTes, String statusPenerimaan, int idJurusan) {
        this.idMahasiswa = idMahasiswa;
        this.nim = nim;
        this.namaMahasiswa = namaMahasiswa;
        this.namaJurusan = namaJurusan;
        this.nilaiTes = nilaiTes;
        this.statusPenerimaan = statusPenerimaan;
        this.idJurusan = idJurusan;
    }

    public int getIdMahasiswa() { return idMahasiswa; }
    public String getNim() { return nim; }
    public String getNamaMahasiswa() { return namaMahasiswa; }
    public int getIdJurusan() { return idJurusan; }
    public String getNamaJurusan() { return namaJurusan; }
    public double getNilaiTes() { return nilaiTes; }
    public String getStatusPenerimaan() { return statusPenerimaan; }
}