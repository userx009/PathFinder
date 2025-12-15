package com.zak.pathfinder.service;

import com.zak.pathfinder.models.Graph;
import com.zak.pathfinder.models.Node;

import java.util.List;

public interface PathFinder {
    List<Node> findPath(Graph graph, String start, String end);
}
