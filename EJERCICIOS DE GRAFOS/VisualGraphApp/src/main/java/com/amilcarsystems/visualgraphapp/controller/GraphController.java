package com.amilcarsystems.visualgraphapp.controller;

import com.amilcarsystems.visualgraphapp.entity.GraphEdge;
import com.amilcarsystems.visualgraphapp.entity.GraphNode;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.List;

public class GraphController {

    @FXML
    private TextField nodeNameField;
    @FXML
    private TextField node1Field;
    @FXML
    private TextField node2Field;
    @FXML
    private TextArea infoArea;
    @FXML
    private Pane graphPane;

    private List<GraphNode> nodes = new ArrayList<>();
    private List<GraphEdge> edges = new ArrayList<>();

    @FXML
    public void initialize() {
        infoArea.setEditable(false);
    }

    @FXML
    private void onAddNode() {
        String name = nodeNameField.getText().trim();
        if (name.isEmpty()) {
            showAlert("Error", "Ingrese un nombre para el nodo.");
            return;
        }

        // Posición aleatoria dentro del área
        double x = 50 + Math.random() * (graphPane.getWidth() - 100);
        double y = 50 + Math.random() * (graphPane.getHeight() - 100);

        GraphNode node = new GraphNode(name, x, y);
        nodes.add(node);

        graphPane.getChildren().addAll(node.getCircle(), node.getLabel());
        infoArea.setText("Nodo agregado: " + name);
        nodeNameField.clear();
    }

    @FXML
    private void onConnectNodes() {
        String n1 = node1Field.getText().trim();
        String n2 = node2Field.getText().trim();

        if (n1.isEmpty() || n2.isEmpty()) {
            showAlert("Error", "Ingrese los nombres de ambos nodos.");
            return;
        }

        GraphNode nodeA = findNode(n1);
        GraphNode nodeB = findNode(n2);

        if (nodeA == null || nodeB == null) {
            showAlert("Error", "Uno o ambos nodos no existen.");
            return;
        }

        GraphEdge edge = new GraphEdge(nodeA, nodeB);
        edges.add(edge);
        graphPane.getChildren().add(0, edge.getLine()); // la línea va debajo de los círculos

        infoArea.setText("Conectados: " + n1 + " ↔ " + n2);
        node1Field.clear();
        node2Field.clear();
    }

    @FXML
    private void onShowConnections() {
        StringBuilder sb = new StringBuilder("Conexiones:\n");
        for (GraphEdge e : edges) {
            sb.append(e.getFrom().getName())
                    .append(" ↔ ")
                    .append(e.getTo().getName())
                    .append("\n");
        }
        infoArea.setText(sb.toString());
    }

    private GraphNode findNode(String name) {
        for (GraphNode node : nodes) {
            if (node.getName().equalsIgnoreCase(name))
                return node;
        }
        return null;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
