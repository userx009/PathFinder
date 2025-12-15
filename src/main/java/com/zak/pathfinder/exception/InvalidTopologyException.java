package com.zak.pathfinder.exception;

public class InvalidTopologyException extends RuntimeException {
    public InvalidTopologyException(String msg, Throwable cause) {
        super(msg);
    }

    public InvalidTopologyException(String msg) {
        super(msg);
    }
}