package com.amilcarsystems.graphapp.entity;

import java.util.*;

public class Graph {
    private Map<String, GraphNode> nodes;

    public Graph() {
        nodes = new HashMap<>();
    }

    // Agregar un nodo
    public void addNode(String name) {
        if (!nodes.containsKey(name)) {
            nodes.put(name, new GraphNode(name));
        }
    }

    // Conectar dos nodos (arista bidireccional)
    public void connect(String name1, String name2) {
        GraphNode node1 = nodes.get(name1);
        GraphNode node2 = nodes.get(name2);

        if (node1 != null && node2 != null) {
            node1.addNeighbor(node2);
            node2.addNeighbor(node1);
        }
    }

    // Mostrar lista de adyacencia
    public String showAdjacencyList() {
        StringBuilder sb = new StringBuilder();
        for (GraphNode node : nodes.values()) {
            sb.append(node.getName()).append(" -> ");
            for (GraphNode neighbor : node.getNeighbors()) {
                sb.append(neighbor.getName()).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    // Buscar si hay conexión directa entre dos nodos
    public boolean areConnected(String name1, String name2) {
        GraphNode node1 = nodes.get(name1);
        GraphNode node2 = nodes.get(name2);
        if (node1 == null || node2 == null) return false;
        return node1.getNeighbors().contains(node2);
    }
}
