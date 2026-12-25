package ru.vsu.CG2026.g22.zhmurko_r_i;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ObjWriter {

    public void write(Model model, Path filePath) throws IOException {
        if (model == null) {
            throw new IllegalArgumentException("Модель не должна быть null");
        }
        if (filePath == null) {
            throw new IllegalArgumentException("Путь к файлу не должен быть null");
        }

        model.checkIndexes();

        try (BufferedWriter writer = Files.newBufferedWriter(
                filePath, StandardCharsets.UTF_8)) {
            for (ObjElement element : model.getElements()) {
                writer.write(element.toObjLine());
                writer.newLine();
            }
        }
    }
}
