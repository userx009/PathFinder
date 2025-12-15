package com.zak.pathfinder.exception;

public class NodeNotFoundException extends RuntimeException {
    public NodeNotFoundException(String node) {
        super("Node not found: " + node);
    }
}
