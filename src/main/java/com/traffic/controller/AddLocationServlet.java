package com.traffic.controller;

import java.io.IOException;
import java.sql.*;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/addLocation")
public class AddLocationServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String name = req.getParameter("name");

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/trafficdb","root","root");

            String sql = "INSERT INTO locations(name) VALUES(?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.executeUpdate();

            con.close();
            resp.sendRedirect("addLocation.jsp");

        } catch (Exception e) {
            resp.getWriter().println("Location already exists or error!");
        }
    }
}
