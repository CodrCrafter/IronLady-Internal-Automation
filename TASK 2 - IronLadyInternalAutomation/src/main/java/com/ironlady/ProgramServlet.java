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

@WebServlet("/addProgram")
public class ProgramServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Match form fields and DB column
        String programName = request.getParameter("program_name");
        String mode = request.getParameter("mode");
        String duration = request.getParameter("duration");
        String description = request.getParameter("description");

        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO programs (program_name, mode, duration, description) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, programName);
            ps.setString(2, mode);
            ps.setString(3, duration);
            ps.setString(4, description);

            ps.executeUpdate();

            // Redirect back to home or show success
            response.sendRedirect("index.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error adding program: " + e.getMessage());
        }
    }
}