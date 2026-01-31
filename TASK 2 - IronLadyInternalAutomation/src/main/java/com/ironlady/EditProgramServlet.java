package com.ironlady;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.ironlady.util.DBConnection;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/editProgram")
public class EditProgramServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Program program = new Program();

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM programs WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                program.setId(rs.getInt("id"));
                program.setProgramName(rs.getString("program_name"));
                program.setMode(rs.getString("mode"));
                program.setDuration(rs.getString("duration"));
                program.setDescription(rs.getString("description"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("program", program);
        RequestDispatcher rd =
                request.getRequestDispatcher("editProgram.jsp");
        rd.forward(request, response);
    }
}