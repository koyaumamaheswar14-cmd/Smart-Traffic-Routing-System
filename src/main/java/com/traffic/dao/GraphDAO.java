package com.traffic.dao;

import java.sql.*;
import com.traffic.model.Graph;




public class GraphDAO {

    private final String URL = "jdbc:mysql://localhost:3306/trafficdb";
    private final String USER = "root";
    private final String PASS = "root";

    public Graph loadGraph() {
        Graph graph = new Graph();

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            String sql = """
                SELECT l1.name AS src, l2.name AS dest, r.distance
                FROM roads r
                JOIN locations l1 ON r.source_id = l1.id
                JOIN locations l2 ON r.destination_id = l2.id
            """;

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                graph.addEdge(
                    rs.getString("src"),
                    rs.getString("dest"),
                    rs.getInt("distance")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return graph;
    }
}
