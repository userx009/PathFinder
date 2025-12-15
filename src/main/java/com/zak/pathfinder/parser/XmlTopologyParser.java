package com.zak.pathfinder.parser;

import com.zak.pathfinder.exception.InvalidTopologyException;
import com.zak.pathfinder.models.Graph;
import com.zak.pathfinder.models.Node;
import com.zak.pathfinder.validator.InputValidator;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

@Component
public class XmlTopologyParser implements TopologyParser {

    private final InputValidator<Path> validator;

    public XmlTopologyParser(InputValidator<Path> validator) {
        this.validator = validator;
    }

    @Override
    public Graph parse(Path xmlPath) {
        validator.validate(xmlPath);

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlPath.toFile());

            document.getDocumentElement().normalize();

            // 1. Parse entities and classifications
            Map<String, String> classificationMap = parseClassifications(document);

            // 2. Parse associations and build graph
            Graph graph = new Graph();
            Map<String, Node> nodeCache = new HashMap<>();

            NodeList associations = document.getElementsByTagName("association");

            for (int i = 0; i < associations.getLength(); i++) {
                Element association = (Element) associations.item(i);

                String primary = association.getAttribute("primary");
                String secondary = association.getAttribute("secondary");

                Node from = nodeCache.computeIfAbsent(
                        primary,
                        id -> new Node(id, classificationMap.get(id))
                );

                Node to = nodeCache.computeIfAbsent(
                        secondary,
                        id -> new Node(id, classificationMap.get(id))
                );

                graph.addEdge(from, to);
            }

            return graph;

        } catch (Exception e) {
            throw new InvalidTopologyException("Failed to parse topology XML", e);
        }
    }

    private Map<String, String> parseClassifications(Document document) {
        Map<String, String> classifications = new HashMap<>();

        NodeList classNodes = document.getElementsByTagName("class");

        for (int i = 0; i < classNodes.getLength(); i++) {
            Element classElement = (Element) classNodes.item(i);
            String classKey = classElement.getAttribute("key");

            NodeList entityNodes = classElement.getElementsByTagName("entity");
            for (int j = 0; j < entityNodes.getLength(); j++) {
                Element entity = (Element) entityNodes.item(j);
                String entityKey = entity.getAttribute("key");

                classifications.put(entityKey, classKey);
            }
        }

        return classifications;
    }
}



