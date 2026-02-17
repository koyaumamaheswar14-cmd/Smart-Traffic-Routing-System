package com.traffic.model;
import java.util.*;

public class Graph {

    private Map<String, List<Edge>> adjList = new HashMap<>();
    public void addEdge(String src, String dest, int dist) {
        adjList.computeIfAbsent(src, k -> new ArrayList<>()).add(new Edge(dest, dist));
        adjList.putIfAbsent(dest, new ArrayList<>());
    }


    public Map<String, List<Edge>> getAdjList() {
        return adjList;
    }
}