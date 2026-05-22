<%-- 
    Document   : admin
    Created on : 22 May 2026, 17.32.43
    Author     : Arya Satriawansyah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Dasbor Admin</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
    <div class="container">
        <h2>Dasbor Admin Aplikasi</h2>
        <a href="index.jsp" class="btn btn-danger">Keluar</a>
        
        <h3>Kelola Jurusan</h3>
        <form action="admin" method="post" style="margin-bottom: 15px;">
            <input type="hidden" name="aksi" value="tambahJurusan">
            <input type="text" name="nama_jurusan" required placeholder="Nama jurusan baru" style="padding: 8px;">
            <button type="submit" class="btn">Tambah Jurusan</button>
        </form>
        <table style="margin-bottom: 30px;">
            <tr><th>Nama Jurusan</th><th>Aksi</th></tr>
            <c:forEach var="jur" items="${daftarJurusan}">
            <tr>
                <td>${jur.namaJurusan}</td>
                <td><a href="admin?aksi=hapusJurusan&id=${jur.idJurusan}" class="btn btn-danger">Hapus</a></td>
            </tr>
            </c:forEach>
        </table>

        <h3>Laporan dan Kelola Mahasiswa</h3>
        <form action="admin" method="get" class="filter-section">
            <select name="filterStatus">
                <option value="">Semua Status</option>
                <option value="Diterima">Diterima</option>
                <option value="Ditolak">Ditolak</option>
                <option value="Menunggu">Menunggu</option>
            </select>
            <select name="filterJurusan">
                <option value="">Semua Jurusan</option>
                <c:forEach var="jur" items="${daftarJurusan}">
                    <option value="${jur.idJurusan}">${jur.namaJurusan}</option>
                </c:forEach>
            </select>
            <select name="sort">
                <option value="m.nama_mahasiswa ASC">Urutkan Nama</option>
                <option value="m.nilai_tes DESC">Urutkan Nilai Tes</option>
                <option value="j.nama_jurusan ASC">Urutkan Jurusan</option>
            </select>
            <button type="submit" class="btn">Filter & Urutkan</button>
        </form>

        <table>
            <tr>
                <th>NIM</th>
                <th>Nama Lengkap</th>
                <th>Jurusan</th>
                <th>Nilai Tes</th>
                <th>Status</th>
                <th>Aksi</th>
            </tr>
            <c:forEach var="mhs" items="${daftarMahasiswa}">
            <tr>
                <td>${mhs.nim}</td>
                <td>${mhs.namaMahasiswa}</td>
                <td>${mhs.namaJurusan}</td>
                <td>
                    <form action="admin" method="post" style="display:inline;">
                        <input type="hidden" name="aksi" value="updateNilai">
                        <input type="hidden" name="id_mahasiswa" value="${mhs.idMahasiswa}">
                        <input type="number" step="0.1" name="nilai_tes" value="${mhs.nilaiTes}" style="width: 70px; padding: 5px;">
                        <button type="submit" class="btn" style="padding: 5px 10px;">Simpan</button>
                    </form>
                </td>
                <td><strong>${mhs.statusPenerimaan}</strong></td>
                <td>
                    <a href="admin?aksi=editForm&id=${mhs.idMahasiswa}" class="btn">Edit</a>
                    <a href="admin?aksi=hapusMahasiswa&id=${mhs.idMahasiswa}" class="btn btn-danger">Hapus</a>
                </td>
            </tr>
            </c:forEach>
        </table>
    </div>
</body>
</html>