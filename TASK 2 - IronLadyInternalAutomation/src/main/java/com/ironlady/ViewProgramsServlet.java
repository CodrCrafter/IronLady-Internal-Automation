package com.ironlady;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.ironlady.util.DBConnection;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/programs")
public class ViewProgramsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Program> programs = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM programs");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Program p = new Program();
                p.setId(rs.getInt("id"));
                p.setProgramName(rs.getString("program_name"));
                p.setMode(rs.getString("mode"));
                p.setDuration(rs.getString("duration"));
                p.setDescription(rs.getString("description"));
                programs.add(p);
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("programs", programs);
        RequestDispatcher rd =
                request.getRequestDispatcher("programs.jsp");
        rd.forward(request, response);
    }
}