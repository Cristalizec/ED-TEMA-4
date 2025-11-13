package com.amilcarsystems.maxgraph.entity;

import java.util.*;

public class Graph {
    private Map<String, List<String>> adjacencyList = new HashMap<>();

    // Agrega un nodo al grafo
    public void addNode(String node) {
        adjacencyList.putIfAbsent(node, new ArrayList<>());
    }

    // Agrega una arista entre dos nodos
    public void addEdge(String node1, String node2) {
        addNode(node1);
        addNode(node2);
        adjacencyList.get(node1).add(node2);
        adjacencyList.get(node2).add(node1); // no dirigido
    }

    // Devuelve lista de adyacencia
    public Map<String, List<String>> getAdjacencyList() {
        return adjacencyList;
    }

    // Recorrido en anchura (BFS)
    public String bfs(String start) {
        if (!adjacencyList.containsKey(start)) return "Nodo no encontrado.";
        Set<String> visited = new LinkedHashSet<>();
        Queue<String> queue = new LinkedList<>();
        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String node = queue.poll();
            for (String neighbor : adjacencyList.get(node)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return String.join(" → ", visited);
    }

    // Recorrido en profundidad (DFS)
    public String dfs(String start) {
        if (!adjacencyList.containsKey(start)) return "Nodo no encontrado.";
        Set<String> visited = new LinkedHashSet<>();
        dfsHelper(start, visited);
        return String.join(" → ", visited);
    }

    private void dfsHelper(String node, Set<String> visited) {
        visited.add(node);
        for (String neighbor : adjacencyList.get(node)) {
            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited);
            }
        }
    }
}
