package ru.vsu.CG2026.g22.zhmurko_r_i;

import java.util.List;

public class Face implements ObjElement {
    private final List<FaceVertex> vertices;

    public Face(List<FaceVertex> vertices) {
        if (vertices == null) {
            throw new IllegalArgumentException("Список вершин полигона не должен быть null");
        }
        if (vertices.size() < 3) {
            throw new IllegalArgumentException("Полигон должен содержать минимум три вершины");
        }

        this.vertices = List.copyOf(vertices);
    }

    public List<FaceVertex> getVertices() {
        return vertices;
    }

    @Override
    public String toObjLine() {
        String line = "f";
        for (FaceVertex vertex : vertices) {
            line += " " + vertex.toObjIndices();
        }
        return line;
    }
}
