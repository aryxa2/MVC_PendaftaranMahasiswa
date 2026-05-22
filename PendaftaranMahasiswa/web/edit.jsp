<%-- 
    Document   : edit
    Created on : 22 May 2026, 17.33.32
    Author     : Arya Satriawansyah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Data Mahasiswa</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
    <div class="container">
        <h2>Ubah Data Mahasiswa</h2>
        <form action="admin" method="post">
            <input type="hidden" name="aksi" value="editMahasiswa">
            <input type="hidden" name="id_mahasiswa" value="${mhs.idMahasiswa}">
            <div class="form-group">
                <label>NIM</label>
                <input type="text" name="nim" value="${mhs.nim}" required>
            </div>
            <div class="form-group">
                <label>Nama Lengkap</label>
                <input type="text" name="nama_mahasiswa" value="${mhs.namaMahasiswa}" required>
            </div>
            <div class="form-group">
                <label>Jurusan</label>
                <select name="id_jurusan" required>
                    <c:forEach var="jurusan" items="${daftarJurusan}">
                        <option value="${jurusan.idJurusan}" <c:if test="${jurusan.idJurusan == mhs.idJurusan}">selected</c:if>>${jurusan.namaJurusan}</option>
                    </c:forEach>
                </select>
            </div>
            <div style="margin-top: 20px;">
                <button type="submit" class="btn">Simpan Perubahan</button>
                <a href="admin" class="btn btn-danger">Batal</a>
            </div>
        </form>
    </div>
</body>
</html>