package com.traffic.service;

import java.util.*;

import com.traffic.model.Edge;
import com.traffic.model.Graph;

public class DijkstraService {

	public Map<String, Integer> shortestPath(Graph graph, String source) {

	    Map<String, Integer> dist = new HashMap<>();

	    for (String node : graph.getAdjList().keySet()) {
	        dist.put(node, Integer.MAX_VALUE);
	    }

	    dist.put(source, 0);

	    PriorityQueue<String> pq =
	        new PriorityQueue<>(Comparator.comparingInt(n -> dist.get(n)));

	    pq.add(source);

	    while (!pq.isEmpty()) {
	        String u = pq.poll();

	        for (Edge e : graph.getAdjList().get(u)) {
	            if (dist.get(u) == Integer.MAX_VALUE) continue;

	            int newDist = dist.get(u) + e.getDistance();

	            if (newDist < dist.get(e.getDestination())) {
	                dist.put(e.getDestination(), newDist);
	                pq.add(e.getDestination());
	            }
	        }
	    }

	    return dist;
	}

}
