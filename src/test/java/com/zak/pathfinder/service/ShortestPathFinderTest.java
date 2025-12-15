package com.zak.pathfinder.service;

import com.zak.pathfinder.models.Graph;
import com.zak.pathfinder.models.Node;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class ShortestPathFinderTest {

    private PathFinder pathFinder;
    private Graph graph;

    @BeforeEach
    void setUp() {
        pathFinder = new ShortestPathFinder();
        graph = new Graph();

        Node a = new Node("A","AA");
        Node b = new Node("B", "AA");
        Node c = new Node("C", "AA");

        graph.addEdge(a, b);
        graph.addEdge(b, c);
    }

    @Test
    void findsShortestPath() {
        List<Node> path = pathFinder.findPath(graph, "A", "C");
        Assertions.assertEquals(3, path.size());
    }
}

