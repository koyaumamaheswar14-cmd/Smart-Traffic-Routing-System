package com.traffic.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


@WebServlet("/signup")
public class SignupServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unused")
	protected void doPost(HttpServletRequest req, HttpServletResponse resp, String username) throws IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String role = req.getParameter("role");


        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/trafficdb","root","root");

            String sql = "INSERT INTO users(username,email,password,role) VALUES(?,?,?,?)\r\n";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password); 
            ps.setString(3, username);
            ps.executeUpdate();

            con.close();
            resp.sendRedirect("signin.jsp");

        } catch(Exception e){
            resp.getWriter().println("Email already exists!");
        }
    }
}
