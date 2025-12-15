package com.zak.pathfinder.models;

import java.util.*;

public class Graph {

    private final Map<Node, List<Node>> adjacencyList = new HashMap<>();
    private final Map<String, Node> nodesById = new HashMap<>();

    public void addEdge(Node from, Node to) {
        nodesById.putIfAbsent(from.getId(), from);
        nodesById.putIfAbsent(to.getId(), to);

        adjacencyList
                .computeIfAbsent(from, k -> new ArrayList<>())
                .add(to);
    }

    public boolean contains(Node node) {
        return nodesById.containsKey(node.getId());
    }

    public Node getNode(String id) {
        return nodesById.get(id);
    }

    public List<Node> getNeighbours(Node node) {
        return adjacencyList.getOrDefault(node, List.of());
    }

    public Collection<Node> getNodes() {
        return nodesById.values();
    }
}


