package com.amilcarsystems.maxgraph.controller;

import com.amilcarsystems.maxgraph.entity.Graph;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.paint.Color;

import java.util.*;

public class GraphController {

    @FXML
    private TextField nodeField1, nodeField2, startNodeField;
    @FXML
    private TextArea resultArea;
    @FXML
    private Canvas canvas;

    private final Graph graph = new Graph();
    private final Map<String, double[]> nodePositions = new HashMap<>();
    private final Random random = new Random();

    @FXML
    private void initialize() {
        resultArea.setEditable(false);
    }

    @FXML
    private void onAddNode() {
        String node = nodeField1.getText().trim();
        if (node.isEmpty()) {
            showAlert("Ingrese un nombre de nodo.");
            return;
        }
        graph.addNode(node);
        nodePositions.putIfAbsent(node, new double[]{random.nextInt(380) + 20, random.nextInt(250) + 20});
        drawGraph();
        nodeField1.clear();
    }

    @FXML
    private void onAddEdge() {
        String n1 = nodeField1.getText().trim();
        String n2 = nodeField2.getText().trim();
        if (n1.isEmpty() || n2.isEmpty()) {
            showAlert("Ingrese los dos nodos.");
            return;
        }
        graph.addEdge(n1, n2);
        nodePositions.putIfAbsent(n1, new double[]{random.nextInt(380) + 20, random.nextInt(250) + 20});
        nodePositions.putIfAbsent(n2, new double[]{random.nextInt(380) + 20, random.nextInt(250) + 20});
        drawGraph();
        nodeField1.clear();
        nodeField2.clear();
    }

    @FXML
    private void onBFS() {
        String start = startNodeField.getText().trim();
        resultArea.setText("BFS desde " + start + ":\n" + graph.bfs(start));
    }

    @FXML
    private void onDFS() {
        String start = startNodeField.getText().trim();
        resultArea.setText("DFS desde " + start + ":\n" + graph.dfs(start));
    }

    private void drawGraph() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Dibuja aristas
        gc.setStroke(Color.GRAY);
        gc.setLineWidth(2);
        for (var entry : graph.getAdjacencyList().entrySet()) {
            double[] pos1 = nodePositions.get(entry.getKey());
            for (String neighbor : entry.getValue()) {
                double[] pos2 = nodePositions.get(neighbor);
                gc.strokeLine(pos1[0], pos1[1], pos2[0], pos2[1]);
            }
        }

        // Dibuja nodos
        for (var entry : nodePositions.entrySet()) {
            double x = entry.getValue()[0];
            double y = entry.getValue()[1];
            gc.setFill(Color.LIGHTBLUE);
            gc.fillOval(x - 15, y - 15, 30, 30);
            gc.setStroke(Color.BLACK);
            gc.strokeOval(x - 15, y - 15, 30, 30);
            gc.setFill(Color.BLACK);
            gc.fillText(entry.getKey(), x - 4, y + 4);
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Advertencia");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
