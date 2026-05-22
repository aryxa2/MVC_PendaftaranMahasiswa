<%-- 
    Document   : input
    Created on : 22 May 2026, 16.47.37
    Author     : Arya Satriawansyah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Pendaftaran Mahasiswa</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
    <div class="container">
        <h2>Formulir Calon Mahasiswa</h2>
        <form action="pendaftaran" method="post">
            <div class="form-group">
                <label>Nomor Induk Mahasiswa</label>
                <input type="text" name="nim" required placeholder="Masukkan NIM">
            </div>
            <div class="form-group">
                <label>Nama Lengkap</label>
                <input type="text" name="nama_mahasiswa" required placeholder="Masukkan nama lengkap">
            </div>
            <div class="form-group">
                <label>Pilih Jurusan</label>
                <select name="id_jurusan" required>
                    <option value="" disabled selected>Pilih Jurusan</option>
                    <c:forEach var="jurusan" items="${daftarJurusan}">
                        <option value="${jurusan.idJurusan}">${jurusan.namaJurusan}</option>
                    </c:forEach>
                </select>
            </div>
            <div style="margin-top: 20px;">
                <button type="submit" class="btn">Kirim Formulir</button>
                <a href="index.jsp" class="btn btn-danger">Batal</a>
            </div>
        </form>
    </div>
</body>
</html>