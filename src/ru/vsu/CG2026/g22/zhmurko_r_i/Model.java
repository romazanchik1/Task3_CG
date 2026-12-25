package ru.vsu.CG2026.g22.zhmurko_r_i;

import java.util.ArrayList;
import java.util.List;

public class Model {
    private final List<Vertex> vertices;
    private final List<TextureCoordinate> textureCoordinates;
    private final List<Normal> normals;
    private final List<Face> faces;

    public Model(List<Vertex> vertices, List<TextureCoordinate> textureCoordinates, List<Normal> normals, List<Face> faces) {
        if (vertices == null || textureCoordinates == null || normals == null || faces == null) {
            throw new IllegalArgumentException("Списки модели не должны быть null");
        }

        this.vertices = List.copyOf(vertices);
        this.textureCoordinates = List.copyOf(textureCoordinates);
        this.normals = List.copyOf(normals);
        this.faces = List.copyOf(faces);
    }

    public List<Vertex> getVertices() {
        return vertices;
    }

    public List<TextureCoordinate> getTextureCoordinates() {
        return textureCoordinates;
    }

    public List<Normal> getNormals() {
        return normals;
    }

    public List<Face> getFaces() {
        return faces;
    }

    List<ObjElement> getElements() {
        List<ObjElement> elements = new ArrayList<>();
        elements.addAll(vertices);
        elements.addAll(textureCoordinates);
        elements.addAll(normals);
        elements.addAll(faces);
        return elements;
    }

    void checkIndexes() {
        for (Face face : faces) {
            for (FaceVertex vertex : face.getVertices()) {
                checkIndex(vertex.getVertexIndex(), vertices.size(), "вершину");
                checkIndex(vertex.getTextureIndex(), textureCoordinates.size(), "текстуру");
                checkIndex(vertex.getNormalIndex(), normals.size(), "нормаль");
            }
        }
    }

    private void checkIndex(Integer index, int size, String name) {
        if (index != null && index >= size) {
            throw new IllegalArgumentException("Полигон ссылается на несуществующую " + name);
        }
    }
}
