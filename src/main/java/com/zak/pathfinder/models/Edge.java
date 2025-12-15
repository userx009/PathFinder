package com.zak.pathfinder.models;

public record Edge(Node from, Node to) {

    public Edge {
        if (from == null || to == null) {
            throw new IllegalArgumentException("Edge nodes cannot be null");
        }
    }
}
