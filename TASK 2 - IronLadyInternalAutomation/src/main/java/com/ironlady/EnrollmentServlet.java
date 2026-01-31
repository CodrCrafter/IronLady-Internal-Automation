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

@WebServlet("/enroll")
public class EnrollmentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("learner_name");
        String email = req.getParameter("email");
        String goal = req.getParameter("career_goal");
        String program = req.getParameter("program");
        String status = "New";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO enrollments (learner_name, email, career_goal, program, status) VALUES (?, ?, ?, ?, ?)"
            );

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, goal);
            ps.setString(4, program);
            ps.setString(5, status);

            ps.executeUpdate();

            // ✅ THIS is the fix
            res.sendRedirect("enrollment_success.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("Enrollment Failed");
        }
    }
}