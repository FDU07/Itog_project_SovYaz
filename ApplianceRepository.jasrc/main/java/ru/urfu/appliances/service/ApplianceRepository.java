package ru.urfu.appliances.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import ru.urfu.appliances.model.Appliance;

public class ApplianceRepository {
    private final Path storageFile;
    private final ObjectMapper mapper;

    public ApplianceRepository(Path storageFile) {
        this.storageFile = storageFile;
        this.mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    }

    public List<Appliance> loadAll() {
        if (!Files.exists(storageFile)) {
            return new ArrayList<>();
        }
        try {
            List<Appliance> items = mapper.readValue(storageFile.toFile(), new TypeReference<>() {});
            return items != null ? new ArrayList<>(items) : new ArrayList<>();
        } catch (IOException e) {
            throw new IllegalStateException("Ошибка чтения JSON-файла: " + storageFile, e);
        }
    }

    public void saveAll(List<Appliance> appliances) {
        try {
            Path parent = storageFile.getParent();
            if (parent != null && !Files.exists(parent)) {
                Files.createDirectories(parent);
            }
            mapper.writeValue(storageFile.toFile(), appliances);
        } catch (IOException e) {
            throw new IllegalStateException("Ошибка записи JSON-файла: " + storageFile, e);
        }
    }
}
