package com.amilcarsystems.dynamicgraphfx.controller;


import com.amilcarsystems.dynamicgraphfx.entity.GraphEdge;
import com.amilcarsystems.dynamicgraphfx.entity.GraphNode;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

public class GraphController {

    @FXML
    private TextField nodeNameField, connect1Field, connect2Field;
    @FXML
    private Pane graphPane;
    @FXML
    private TextArea infoArea;

    private final List<GraphNode> nodes = new ArrayList<>();
    private final List<GraphEdge> edges = new ArrayList<>();

    @FXML
    public void initialize() {
        infoArea.setEditable(false);
        startEdgeUpdater();
    }

    private void startEdgeUpdater() {
        new AnimationTimer() {
            @Override
            public void handle(long now) {
                for (GraphEdge e : edges) {
                    e.update();
                }
            }
        }.start();
    }

    @FXML
    private void onAddNode() {
        String name = nodeNameField.getText().trim();
        if (name.isEmpty()) {
            showAlert("Error", "Ingrese un nombre para el nodo.");
            return;
        }

        double x = 100 + Math.random() * (graphPane.getWidth() - 200);
        double y = 100 + Math.random() * (graphPane.getHeight() - 200);

        GraphNode node = new GraphNode(name, x, y);
        nodes.add(node);

        graphPane.getChildren().addAll(node.getCircle(), node.getLabel());
        infoArea.setText("Nodo agregado: " + name);
        nodeNameField.clear();
    }

    @FXML
    private void onConnect() {
        String n1 = connect1Field.getText().trim();
        String n2 = connect2Field.getText().trim();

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
        graphPane.getChildren().add(0, edge.getLine());

        // Color dinámico para resaltar la conexión
        nodeA.setColor(Color.LIGHTPINK);
        nodeB.setColor(Color.LIGHTPINK);

        infoArea.setText("Conectados: " + n1 + " ↔ " + n2);
        connect1Field.clear();
        connect2Field.clear();
    }

    @FXML
    private void onShowConnections() {
        StringBuilder sb = new StringBuilder("Conexiones:\n");
        for (GraphEdge e : edges) {
            sb.append(e.getNodeA().getName())
                    .append(" ↔ ")
                    .append(e.getNodeB().getName())
                    .append("\n");
        }
        infoArea.setText(sb.toString());
    }

    private GraphNode findNode(String name) {
        for (GraphNode n : nodes) {
            if (n.getName().equalsIgnoreCase(name)) return n;
        }
        return null;
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
