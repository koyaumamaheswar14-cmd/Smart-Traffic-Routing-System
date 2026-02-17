package com.traffic.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/signin")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        String sql = "SELECT id, username, role FROM users WHERE email=? AND password=?";

        try (Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/trafficdb", "root", "root");
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                HttpSession session = req.getSession();
                session.setAttribute("username", rs.getString("username"));
                session.setAttribute("userId", rs.getInt("id"));
                session.setAttribute("email", email);
                session.setAttribute("role", rs.getString("role"));

                String role = rs.getString("role");

                if ("ADMIN".equalsIgnoreCase(role)) {
                    resp.sendRedirect("admin-dashboard.jsp");
                } else {
                    resp.sendRedirect("user-dashboard.jsp");
                }

            } else {
                resp.sendRedirect("login.jsp?error=invalid");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("Server Error: " + e.getMessage());
        }
    }
}
