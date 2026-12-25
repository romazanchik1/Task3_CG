package ru.vsu.CG2026.g22.zhmurko_r_i;

public class FaceVertex {
    private final int vertexIndex;
    private final Integer textureIndex;
    private final Integer normalIndex;

    public FaceVertex(int vertexIndex, Integer textureIndex, Integer normalIndex) {
        if (vertexIndex < 0) {
            throw new IllegalArgumentException("Индекс вершины не может быть отрицательным");
        }
        if (textureIndex != null && textureIndex < 0) {
            throw new IllegalArgumentException("Индекс текстуры не может быть отрицательным");
        }
        if (normalIndex != null && normalIndex < 0) {
            throw new IllegalArgumentException("Индекс нормали не может быть отрицательным");
        }

        this.vertexIndex = vertexIndex;
        this.textureIndex = textureIndex;
        this.normalIndex = normalIndex;
    }

    public int getVertexIndex() {
        return vertexIndex;
    }

    public Integer getTextureIndex() {
        return textureIndex;
    }

    public Integer getNormalIndex() {
        return normalIndex;
    }

    String toObjIndices() {
        String indices = String.valueOf(vertexIndex + 1);
        if (textureIndex != null) {
            indices += "/" + (textureIndex + 1);
        }
        if (normalIndex != null) {
            if (textureIndex == null) {
                indices += "/";
            }
            indices += "/" + (normalIndex + 1);
        }
        return indices;
    }
}
