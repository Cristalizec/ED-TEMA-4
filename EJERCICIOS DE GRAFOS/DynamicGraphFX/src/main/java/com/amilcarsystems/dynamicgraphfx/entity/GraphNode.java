package com.amilcarsystems.dynamicgraphfx.entity;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

public class GraphNode {
    private String name;
    private Circle circle;
    private Text label;
    private double dragX, dragY;

    public GraphNode(String name, double x, double y) {
        this.name = name;

        circle = new Circle(x, y, 25);
        circle.setFill(Color.LIGHTGREEN);
        circle.setStroke(Color.DARKGREEN);
        circle.setStrokeWidth(2);

        label = new Text(x - 7, y + 5, name);
        label.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");

        // Permitir arrastrar el nodo
        enableDrag();
    }

    private void enableDrag() {
        circle.setOnMousePressed(e -> {
            dragX = e.getSceneX() - circle.getCenterX();
            dragY = e.getSceneY() - circle.getCenterY();
            circle.setFill(Color.LIGHTYELLOW);
        });

        circle.setOnMouseDragged(e -> {
            double newX = e.getSceneX() - dragX;
            double newY = e.getSceneY() - dragY;
            circle.setCenterX(newX);
            circle.setCenterY(newY);
            label.setX(newX - 7);
            label.setY(newY + 5);
        });

        circle.setOnMouseReleased(e -> circle.setFill(Color.LIGHTGREEN));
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
        return circle.getCenterX();
    }

    public double getY() {
        return circle.getCenterY();
    }

    public void setColor(Color color) {
        circle.setFill(color);
    }
}
