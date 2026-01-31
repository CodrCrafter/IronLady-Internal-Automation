package com.ironlady;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/recommend")
public class RecommendationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String goal = req.getParameter("goal");

        String recommendedProgram;

        if (goal != null && goal.toLowerCase().contains("leader")) {
            recommendedProgram = "Leadership Excellence Program";
        } else if (goal != null && goal.toLowerCase().contains("job")) {
            recommendedProgram = "Career Acceleration Program";
        } else {
            recommendedProgram = "Mentorship & Skill Development Program";
        }

        res.setContentType("application/json");
        res.getWriter().print(
            "{ \"program\": \"" + recommendedProgram + "\" }"
        );
    }
}