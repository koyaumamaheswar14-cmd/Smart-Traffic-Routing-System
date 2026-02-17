package com.traffic.controller;

import java.io.IOException;
import java.sql.*;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/addRoad")
public class AddRoadServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String src = req.getParameter("source");
        String dest = req.getParameter("destination");
        int dist = Integer.parseInt(req.getParameter("distance"));

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/trafficdb","root","root");

            String getId = "SELECT id FROM locations WHERE name=?";
            PreparedStatement ps = con.prepareStatement(getId);

            ps.setString(1, src);
            ResultSet rs1 = ps.executeQuery();
            if(!rs1.next()) { resp.getWriter().println("Source not found"); return; }
            int srcId = rs1.getInt(1);

            ps.setString(1, dest);
            ResultSet rs2 = ps.executeQuery();
            if(!rs2.next()) { resp.getWriter().println("Destination not found"); return; }
            int destId = rs2.getInt(1);

            String sql = "INSERT INTO roads(source_id,destination_id,distance) VALUES(?,?,?)";
            PreparedStatement ps2 = con.prepareStatement(sql);
            ps2.setInt(1, srcId);
            ps2.setInt(2, destId);
            ps2.setInt(3, dist);
            ps2.executeUpdate();

            con.close();
            resp.sendRedirect("addRoad.jsp");

        } catch (Exception e) {
            resp.getWriter().println("Error adding road");
        }
    }
}
