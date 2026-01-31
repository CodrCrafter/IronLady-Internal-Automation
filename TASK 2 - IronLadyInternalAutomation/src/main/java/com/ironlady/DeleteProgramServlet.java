package com.ironlady;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.ironlady.util.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/deleteProgram")
public class DeleteProgramServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps =
                    con.prepareStatement("DELETE FROM programs WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();

            response.sendRedirect("programs");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Delete Program Failed");
        }
    }
}