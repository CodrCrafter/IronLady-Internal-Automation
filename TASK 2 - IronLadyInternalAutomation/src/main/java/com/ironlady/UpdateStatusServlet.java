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

@WebServlet("/updateStatus")
public class UpdateStatusServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String status = request.getParameter("status");

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps =
                    con.prepareStatement(
                        "UPDATE enrollments SET status=? WHERE id=?"
                    );
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();

            response.sendRedirect("viewEnrollments");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Status Update Failed");
        }
    }
}