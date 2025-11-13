package com.amilcarsystems.visualgraphapp.entity;

import javafx.scene.shape.Line;

public class GraphEdge {
    private GraphNode from;
    private GraphNode to;
    private Line line;

    public GraphEdge(GraphNode from, GraphNode to) {
        this.from = from;
        this.to = to;

        // Representación visual de la arista
        line = new Line(from.getX(), from.getY(), to.getX(), to.getY());
        line.setStyle("-fx-stroke: gray; -fx-stroke-width: 2;");
    }

    public Line getLine() {
        return line;
    }

    public GraphNode getFrom() {
        return from;
    }

    public GraphNode getTo() {
        return to;
    }
}
