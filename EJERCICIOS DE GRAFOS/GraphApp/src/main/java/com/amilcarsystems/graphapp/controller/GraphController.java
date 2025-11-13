package com.amilcarsystems.graphapp.controller;

import com.amilcarsystems.graphapp.entity.Graph;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class GraphController {

    @FXML
    private TextField nodeField1;
    @FXML
    private TextField nodeField2;
    @FXML
    private TextArea resultArea;
    @FXML
    private Button addNodeButton;
    @FXML
    private Button connectButton;
    @FXML
    private Button showButton;
    @FXML
    private Button checkConnectionButton;

    private Graph graph;

    @FXML
    public void initialize() {
        graph = new Graph();
        resultArea.setEditable(false);
    }

    @FXML
    private void onAddNode() {
        String name = nodeField1.getText().trim();
        if (name.isEmpty()) {
            showAlert("Error", "Ingrese el nombre del nodo.");
            return;
        }
        graph.addNode(name);
        resultArea.setText("Nodo agregado: " + name);
        nodeField1.clear();
    }

    @FXML
    private void onConnect() {
        String n1 = nodeField1.getText().trim();
        String n2 = nodeField2.getText().trim();
        if (n1.isEmpty() || n2.isEmpty()) {
            showAlert("Error", "Ingrese ambos nombres de nodos.");
            return;
        }
        graph.connect(n1, n2);
        resultArea.setText("Conectados: " + n1 + " ↔ " + n2);
        nodeField1.clear();
        nodeField2.clear();
    }

    @FXML
    private void onShow() {
        resultArea.setText("Lista de adyacencia:\n" + graph.showAdjacencyList());
    }

    @FXML
    private void onCheckConnection() {
        String n1 = nodeField1.getText().trim();
        String n2 = nodeField2.getText().trim();
        if (n1.isEmpty() || n2.isEmpty()) {
            showAlert("Error", "Ingrese ambos nombres de nodos.");
            return;
        }
        if (graph.areConnected(n1, n2)) {
            resultArea.setText("Sí existe conexión directa entre " + n1 + " y " + n2 + ".");
        } else {
            resultArea.setText("No hay conexión directa entre " + n1 + " y " + n2 + ".");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
