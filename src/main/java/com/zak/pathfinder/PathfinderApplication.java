package com.zak.pathfinder;

import com.zak.pathfinder.models.Graph;
import com.zak.pathfinder.models.Node;
import com.zak.pathfinder.parser.TopologyParser;
import com.zak.pathfinder.service.ShortestPathFinder;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import java.nio.file.Path;
import java.util.List;

@SpringBootApplication
public class PathfinderApplication {

	public static void main(String[] args) {
		SpringApplication.run(PathfinderApplication.class, args);
	}

	@Bean
	@Profile("!test")
	CommandLineRunner run(
			TopologyParser parser,
			ShortestPathFinder pathFinder
	) {
		return args -> {

			if (args.length != 3) {
				System.err.println(
						"Usage: java -jar pathfinder.jar <topology.xml> <startNode> <endNode>"
				);
				System.exit(1);
			}

			Path topologyPath = Path.of(args[0]);
			String startNode = args[1];
			String endNode = args[2];

			Graph graph = parser.parse(topologyPath);
			List<Node> path = pathFinder.findPath(graph, startNode, endNode);

			path.forEach(node ->
					System.out.printf(
							"%s (%s)%n",
							node.getId(),
							node.getClassification()
					)
			);
		};
	}
}