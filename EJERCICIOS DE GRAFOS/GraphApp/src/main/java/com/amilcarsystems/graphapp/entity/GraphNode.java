package com.amilcarsystems.graphapp.entity;

import java.util.ArrayList;
import java.util.List;

public class GraphNode {
    private String name;
    private List<GraphNode> neighbors;

    public GraphNode(String name) {
        this.name = name;
        this.neighbors = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<GraphNode> getNeighbors() {
        return neighbors;
    }

    public void addNeighbor(GraphNode node) {
        if (!neighbors.contains(node)) {
            neighbors.add(node);
        }
    }
}
