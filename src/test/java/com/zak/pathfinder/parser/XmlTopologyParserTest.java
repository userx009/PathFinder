package com.zak.pathfinder.parser;

import com.zak.pathfinder.models.Graph;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.nio.file.Path;

@SpringBootTest
@ActiveProfiles("test")
class XmlTopologyParserTest {

    @Autowired
    private TopologyParser parser;

    @Test
    void parsesValidTopology() {
        Graph graph = parser.parse(
                Path.of("src/test/resources/example.topology"));
        Assertions.assertFalse(graph.getNodes().isEmpty());
    }
}

