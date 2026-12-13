package ru.otus.dataprocessor;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Map;

public class FileSerializer implements Serializer {
    private final ObjectMapper mapper;
    private final String fileName;

    public FileSerializer(String fileName) {
        this.mapper=new ObjectMapper();
        this.fileName=fileName;
    }

    @Override
    public void serialize(Map<String, Double> data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            String json = mapper.writeValueAsString(data);
            writer.write(json);
        } catch (IOException e) {
            throw new FileProcessException("Failed to serialize data to file: " + fileName);
        }
    }


}
