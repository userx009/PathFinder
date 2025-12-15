package com.zak.pathfinder.validator;

import com.zak.pathfinder.exception.InvalidTopologyException;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class XmlTopologyValidator implements InputValidator<Path> {

    @Override
    public void validate(Path xmlPath) {
        if (xmlPath == null) {
            throw new InvalidTopologyException("XML path is null");
        }
        if (!Files.exists(xmlPath)) {
            throw new InvalidTopologyException("XML file does not exist");
        }
        if (!xmlPath.toString().endsWith(".xml")
                && !xmlPath.toString().endsWith(".topology")) {
            throw new InvalidTopologyException("Unsupported file type");
        }
    }
}

