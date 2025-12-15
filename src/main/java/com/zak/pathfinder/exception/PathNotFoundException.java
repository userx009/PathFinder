package com.zak.pathfinder.exception;

public class PathNotFoundException extends RuntimeException {
    public PathNotFoundException(String start, String end) {
        super("No path found from " + start + " to " + end);
    }
}