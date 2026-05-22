/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package servlets;

import classes.DatabaseHelper;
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
@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private DatabaseHelper db = new DatabaseHelper();
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String aksi = request.getParameter("aksi");
        
        if ("hapusMahasiswa".equals(aksi)) {
            db.hapusMahasiswa(Integer.parseInt(request.getParameter("id")));
            response.sendRedirect("admin");
            return;
        } else if ("hapusJurusan".equals(aksi)) {
            db.hapusJurusan(Integer.parseInt(request.getParameter("id")));
            response.sendRedirect("admin");
            return;
        } else if ("editForm".equals(aksi)) {
            request.setAttribute("daftarJurusan", db.getJurusan());
            request.setAttribute("mhs", db.getMahasiswaById(Integer.parseInt(request.getParameter("id"))));
            request.getRequestDispatcher("edit.jsp").forward(request, response);
            return;
        }

        String sort = request.getParameter("sort");
        String filterStatus = request.getParameter("filterStatus");
        String filterJurusan = request.getParameter("filterJurusan");

        request.setAttribute("daftarMahasiswa", db.getMahasiswa(sort, filterStatus, filterJurusan));
        request.setAttribute("daftarJurusan", db.getJurusan());
        request.getRequestDispatcher("admin.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String aksi = request.getParameter("aksi");

        if ("tambahJurusan".equals(aksi)) {
            db.tambahJurusan(request.getParameter("nama_jurusan"));
        } else if ("updateNilai".equals(aksi)) {
            int id = Integer.parseInt(request.getParameter("id_mahasiswa"));
            double nilai = Double.parseDouble(request.getParameter("nilai_tes"));
            String status = nilai >= 75.0 ? "Diterima" : "Ditolak";
            db.updateNilaiMahasiswa(id, nilai, status);
        } else if ("editMahasiswa".equals(aksi)) {
            int id = Integer.parseInt(request.getParameter("id_mahasiswa"));
            String nim = request.getParameter("nim");
            String nama = request.getParameter("nama_mahasiswa");
            int idJurusan = Integer.parseInt(request.getParameter("id_jurusan"));
            db.editMahasiswa(id, nim, nama, idJurusan);
        }
        response.sendRedirect("admin");
    }
}
