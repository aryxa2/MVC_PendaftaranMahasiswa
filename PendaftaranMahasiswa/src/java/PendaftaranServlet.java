/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import classes.DatabaseHelper;
import classes.Mahasiswa;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author Arya Satriawansyah
 */
@WebServlet("/pendaftaran")
public class PendaftaranServlet extends HttpServlet {
    private DatabaseHelper db = new DatabaseHelper();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("daftarJurusan", db.getJurusan());
        request.getRequestDispatcher("input.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nim = request.getParameter("nim");
        String nama = request.getParameter("nama_mahasiswa");
        int idJurusan = Integer.parseInt(request.getParameter("id_jurusan"));
        
        Mahasiswa m = new Mahasiswa(0, nim, nama, idJurusan, 0.0);
        db.tambahMahasiswa(m);
        response.sendRedirect("index.jsp");
    }
}