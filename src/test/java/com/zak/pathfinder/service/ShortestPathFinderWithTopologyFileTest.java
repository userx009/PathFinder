package com.zak.pathfinder.service;

import com.zak.pathfinder.exception.NodeNotFoundException;
import com.zak.pathfinder.exception.PathNotFoundException;
import com.zak.pathfinder.models.Graph;
import com.zak.pathfinder.models.Node;
import com.zak.pathfinder.parser.TopologyParser;
import com.zak.pathfinder.parser.XmlTopologyParser;
import com.zak.pathfinder.validator.XmlTopologyValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShortestPathFinderWithTopologyFileTest {

    private PathFinder pathFinder;
    private Graph graph;

    @BeforeEach
    void setUp() {

        TopologyParser parser =
                new XmlTopologyParser(new XmlTopologyValidator());

        graph = parser.parse(
                Path.of("src/test/resources/example.topology")
        );

        pathFinder = new ShortestPathFinder();
    }

    @Test
    void shouldFindShortestPathFromTransceiverToTransceiver() {
        List<Node> path =
                pathFinder.findPath(graph, "T/2345", "T/0032");

        assertEquals(
                List.of(
                        new Node("T/2345", "Transceiver"),
                        new Node("Bartrum-X5", "Link"),
                        new Node("X7898980", "Fibre"),
                        new Node("Whisper-A4", "Link"),
                        new Node("T/0032", "Transceiver")
                ),
                path
        );
    }

    @Test
    void shouldFindAlternativeShortestPath() {
        List<Node> path =
                pathFinder.findPath(graph, "T/2347", "T/0031");

        assertEquals(
                List.of(
                        new Node("T/2347", "Transceiver"),
                        new Node("Bartrum-X5", "Link"),
                        new Node("M60", "Fibre"),
                        new Node("Matfold-A4", "Link"),
                        new Node("T/0031", "Transceiver")
                ),
                path
        );
    }

    @Test
    void shouldThrowExceptionWhenNoPathExists() {
        assertThrows(
                PathNotFoundException.class,
                () -> pathFinder.findPath(graph, "T/0031", "T/2345")
        );
    }

    @Test
    void shouldThrowExceptionWhenStartNodeDoesNotExist() {
        assertThrows(
                NodeNotFoundException.class,
                () -> pathFinder.findPath(graph, "UNKNOWN_NODE", "T/0032")
        );
    }
}