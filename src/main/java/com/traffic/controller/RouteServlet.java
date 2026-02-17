package com.traffic.controller;

import java.io.IOException;
import java.util.Map;

import com.traffic.dao.GraphDAO;
import com.traffic.model.Graph;
import com.traffic.service.DijkstraService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/route")
public class RouteServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String source = req.getParameter("source").trim();
        String destination = req.getParameter("destination").trim();

        GraphDAO dao = new GraphDAO();
        Graph graph = dao.loadGraph();

        // 🚨 Validate nodes exist
        if (!graph.getAdjList().containsKey(source)) {
            resp.getWriter().println("Invalid Source Location: " + source);
            return;
        }

        DijkstraService service = new DijkstraService();
        Map<String, Integer> dist = service.shortestPath(graph, source);

        if (!dist.containsKey(destination) || dist.get(destination) == Integer.MAX_VALUE) {
            resp.getWriter().println("No route found to: " + destination);
            return;
        }

        int shortest = dist.get(destination);

        req.getSession().setAttribute("distance", shortest);
        resp.sendRedirect("result.jsp");
    }
}

