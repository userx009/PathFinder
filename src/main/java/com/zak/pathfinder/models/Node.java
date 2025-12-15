package com.zak.pathfinder.models;

public final class Node {

    private final String id;
    private final String classification;

    public Node(String id, String classification) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Node id cannot be null or blank");
        }
        this.id = id;
        this.classification = classification;
    }

    public String getId() {
        return id;
    }

    public String getClassification() {
        return classification;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Node n && id.equals(n.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

