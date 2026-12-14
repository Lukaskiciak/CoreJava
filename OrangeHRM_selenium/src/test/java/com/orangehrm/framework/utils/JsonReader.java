package com.orangehrm.framework.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;


public final class JsonReader {
    private static final Logger log = LogManager.getLogger(JsonReader.class);
    private static final ObjectMapper mapper =
            new ObjectMapper();

    private JsonReader() {
    }

    public static <T> List<T> readList(
            String resourcePath, Class<T> type) {

        try (InputStream in =
                     JsonReader.class.getClassLoader()
                             .getResourceAsStream(resourcePath)) {

            if (in == null) {
                throw new IllegalArgumentException(
                        "File not found: " + resourcePath);
            }

            log.info("Reading JSON test data: {}", resourcePath);
            return mapper.readValue(
                    in,
                    mapper.getTypeFactory()
                            .constructCollectionType(List.class, type)
            );

        } catch (IOException e) {
            log.error("Could not read JSON file: {}", resourcePath, e);
            throw new RuntimeException(
                    "Could not read JSON file", e);
        }
    }
}
