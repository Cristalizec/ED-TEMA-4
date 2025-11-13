package com.amilcarsystems.visualgraphapp.entity;

import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

public class GraphNode {
    private String name;
    private double x;
    private double y;
    private Circle circle;
    private Text label;

    public GraphNode(String name, double x, double y) {
        this.name = name;
        this.x = x;
        this.y = y;

        // Representación gráfica
        circle = new Circle(x, y, 20);
        circle.setStyle("-fx-fill: lightblue; -fx-stroke: darkblue; -fx-stroke-width: 2;");

        // Etiqueta del nodo
        label = new Text(x - 5, y + 5, name);
        label.setStyle("-fx-font-weight: bold;");
    }

    public String getName() {
        return name;
    }

    public Circle getCircle() {
        return circle;
    }

    public Text getLabel() {
        return label;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
