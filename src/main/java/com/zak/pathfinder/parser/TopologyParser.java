package com.zak.pathfinder.parser;

import com.zak.pathfinder.models.Graph;

import java.nio.file.Path;

public interface TopologyParser {
    Graph parse(Path xmlPath);
}
