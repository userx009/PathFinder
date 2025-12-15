package com.zak.pathfinder.service;

import com.zak.pathfinder.exception.NodeNotFoundException;
import com.zak.pathfinder.exception.PathNotFoundException;
import com.zak.pathfinder.models.Graph;
import com.zak.pathfinder.models.Node;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ShortestPathFinder implements PathFinder {

    @Override
    public List<Node> findPath(Graph graph, String start, String end) {

        Node startNode = graph.getNode(start);
        Node endNode = graph.getNode(end);

        if (startNode == null) {
            throw new NodeNotFoundException(start);
        }

        if (endNode == null) {
            throw new NodeNotFoundException(end);
        }

        Queue<Node> queue = new LinkedList<>();
        Map<Node, Node> parent = new HashMap<>();
        Set<Node> visited = new HashSet<>();

        queue.add(startNode);
        visited.add(startNode);

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            if (current.equals(endNode)) {
                return buildPath(parent, endNode);
            }

            for (Node neighbour : graph.getNeighbours(current)) {
                if (visited.add(neighbour)) {
                    parent.put(neighbour, current);
                    queue.add(neighbour);
                }
            }
        }

        throw new PathNotFoundException(start, end);
    }


    private List<Node> buildPath(Map<Node, Node> parent, Node end) {
        LinkedList<Node> path = new LinkedList<>();
        for (Node n = end; n != null; n = parent.get(n)) {
            path.addFirst(n);
        }
        return path;
    }
}

