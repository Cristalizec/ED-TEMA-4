package com.amilcarsystems.graphvisualizer.controller;


import com.amilcarsystems.graphvisualizer.entity.Graph;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class GraphController {

    @FXML
    private TextField vertex1Field;
    @FXML
    private TextField vertex2Field;
    @FXML
    private TextArea adjacencyArea;
    @FXML
    private Pane graphPane;

    private Graph graph;
    private Map<String, Circle> vertexNodes;
    private Random random;

    public void initialize() {
        graph = new Graph();
        vertexNodes = new HashMap<>();
        random = new Random();
    }

    @FXML
    private void onAddVertex() {
        String v1 = vertex1Field.getText().trim();
        if (!v1.isEmpty()) {
            graph.addVertex(v1);
            drawVertex(v1);
            vertex1Field.clear();
            updateAdjacencyList();
        }
    }

    @FXML
    private void onAddEdge() {
        String v1 = vertex1Field.getText().trim();
        String v2 = vertex2Field.getText().trim();
        if (!v1.isEmpty() && !v2.isEmpty()) {
            graph.addEdge(v1, v2);
            drawVertex(v1);
            drawVertex(v2);
            drawEdge(v1, v2);
            vertex1Field.clear();
            vertex2Field.clear();
            updateAdjacencyList();
        }
    }

    private void drawVertex(String name) {
        if (vertexNodes.containsKey(name)) return;

        double x = 50 + random.nextDouble() * (graphPane.getWidth() - 100);
        double y = 50 + random.nextDouble() * (graphPane.getHeight() - 100);

        Circle circle = new Circle(x, y, 20);
        Text label = new Text(x - 5, y + 5, name);

        vertexNodes.put(name, circle);
        graphPane.getChildren().addAll(circle, label);
    }

    private void drawEdge(String v1, String v2) {
        Circle c1 = vertexNodes.get(v1);
        Circle c2 = vertexNodes.get(v2);

        if (c1 == null || c2 == null) return;

        Line line = new Line(c1.getCenterX(), c1.getCenterY(), c2.getCenterX(), c2.getCenterY());
        graphPane.getChildren().add(0, line);
    }

    private void updateAdjacencyList() {
        adjacencyArea.setText(graph.getAdjacencyList());
    }

    @FXML
    private void onClear() {
        graphPane.getChildren().clear();
        adjacencyArea.clear();
        vertexNodes.clear();
        graph.clear();
    }
}
