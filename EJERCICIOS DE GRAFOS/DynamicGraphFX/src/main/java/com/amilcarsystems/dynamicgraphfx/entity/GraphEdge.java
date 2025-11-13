package com.amilcarsystems.dynamicgraphfx.entity;

import javafx.animation.FadeTransition;
import javafx.scene.shape.Line;
import javafx.util.Duration;

public class GraphEdge {
    private GraphNode nodeA;
    private GraphNode nodeB;
    private Line line;

    public GraphEdge(GraphNode nodeA, GraphNode nodeB) {
        this.nodeA = nodeA;
        this.nodeB = nodeB;

        line = new Line(nodeA.getX(), nodeA.getY(), nodeB.getX(), nodeB.getY());
        line.setStyle("-fx-stroke: gray; -fx-stroke-width: 2;");

        // Animación de aparición
        FadeTransition ft = new FadeTransition(Duration.millis(600), line);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.play();
    }

    public void update() {
        line.setStartX(nodeA.getX());
        line.setStartY(nodeA.getY());
        line.setEndX(nodeB.getX());
        line.setEndY(nodeB.getY());
    }

    public Line getLine() {
        return line;
    }

    public GraphNode getNodeA() {
        return nodeA;
    }

    public GraphNode getNodeB() {
        return nodeB;
    }
}
