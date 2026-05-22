/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

/**
 *
 * @author Arya Satriawansyah
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper {
    private String url = "jdbc:mysql://localhost:3306/pendaftaranmahasiswa";
    private String user = "root";
    private String pass = "";

    public Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }

    public List<Jurusan> getJurusan() {
        List<Jurusan> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM jurusan");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Jurusan(rs.getInt("id_jurusan"), rs.getString("nama_jurusan")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public void tambahJurusan(String nama) {
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement("INSERT INTO jurusan (nama_jurusan) VALUES (?)")) {
            ps.setString(1, nama);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void hapusJurusan(int id) {
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement("DELETE FROM jurusan WHERE id_jurusan=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Mahasiswa> getMahasiswa(String orderBy, String filterStatus, String filterJurusan) {
        List<Mahasiswa> list = new ArrayList<>();
        String query = "SELECT m.id_mahasiswa, m.nim, m.nama_mahasiswa, j.nama_jurusan, m.nilai_tes, m.status_penerimaan, m.id_jurusan " +
                       "FROM mahasiswa m LEFT JOIN jurusan j ON m.id_jurusan = j.id_jurusan WHERE 1=1 ";
        
        if (filterStatus != null && !filterStatus.isEmpty()) query += "AND m.status_penerimaan = '" + filterStatus + "' ";
        if (filterJurusan != null && !filterJurusan.isEmpty()) query += "AND m.id_jurusan = " + filterJurusan + " ";
        if (orderBy != null && !orderBy.isEmpty()) query += "ORDER BY " + orderBy;
        
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(query); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Mahasiswa(rs.getInt("id_mahasiswa"), rs.getString("nim"), rs.getString("nama_mahasiswa"), rs.getString("nama_jurusan"), rs.getDouble("nilai_tes"), rs.getString("status_penerimaan"), rs.getInt("id_jurusan")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public Mahasiswa getMahasiswaById(int id) {
        Mahasiswa m = null;
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement("SELECT m.*, j.nama_jurusan FROM mahasiswa m LEFT JOIN jurusan j ON m.id_jurusan = j.id_jurusan WHERE m.id_mahasiswa=?")) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                m = new Mahasiswa(rs.getInt("id_mahasiswa"), rs.getString("nim"), rs.getString("nama_mahasiswa"), rs.getString("nama_jurusan"), rs.getDouble("nilai_tes"), rs.getString("status_penerimaan"), rs.getInt("id_jurusan"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return m;
    }

    public void tambahMahasiswa(Mahasiswa m) {
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement("INSERT INTO mahasiswa (nim, nama_mahasiswa, id_jurusan, nilai_tes, status_penerimaan) VALUES (?, ?, ?, ?, ?)")) {
            ps.setString(1, m.getNim());
            ps.setString(2, m.getNamaMahasiswa());
            ps.setInt(3, m.getIdJurusan());
            ps.setDouble(4, m.getNilaiTes());
            ps.setString(5, m.getStatusPenerimaan());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void editMahasiswa(int id, String nim, String nama, int idJurusan) {
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement("UPDATE mahasiswa SET nim=?, nama_mahasiswa=?, id_jurusan=? WHERE id_mahasiswa=?")) {
            ps.setString(1, nim);
            ps.setString(2, nama);
            ps.setInt(3, idJurusan);
            ps.setInt(4, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void updateNilaiMahasiswa(int id, double nilai, String status) {
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement("UPDATE mahasiswa SET nilai_tes=?, status_penerimaan=? WHERE id_mahasiswa=?")) {
            ps.setDouble(1, nilai);
            ps.setString(2, status);
            ps.setInt(3, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void hapusMahasiswa(int id) {
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement("DELETE FROM mahasiswa WHERE id_mahasiswa=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
