package ru.vsu.CG2026.g22.zhmurko_r_i;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ObjWriterTest {

    @TempDir
    Path tempDirectory;

    private final ObjWriter writer = new ObjWriter();

    @Test
    void writesVerticesAndFace() throws IOException {
        List<Vertex> vertices = new ArrayList<>();
        vertices.add(new Vertex(0, 0, 0));
        vertices.add(new Vertex(1, 0, 0));
        vertices.add(new Vertex(0, 1, 0));

        List<FaceVertex> faceVertices = new ArrayList<>();
        faceVertices.add(new FaceVertex(0, null, null));
        faceVertices.add(new FaceVertex(1, null, null));
        faceVertices.add(new FaceVertex(2, null, null));

        List<Face> faces = new ArrayList<>();
        faces.add(new Face(faceVertices));

        Model model = new Model(vertices, Collections.emptyList(),
                Collections.emptyList(), faces);

        Path file = tempDirectory.resolve("triangle.obj");
        writer.write(model, file);

        String expected = "v 0.0 0.0 0.0\n"
                + "v 1.0 0.0 0.0\n"
                + "v 0.0 1.0 0.0\n"
                + "f 1 2 3\n";

        assertEquals(expected, normalizeLines(Files.readString(file)));
    }

    @Test
    void writesTextureCoordinatesAndNormals() throws IOException {
        List<Vertex> vertices = Arrays.asList(
                new Vertex(0, 0, 0),
                new Vertex(1, 0, 0),
                new Vertex(0, 1, 0));

        List<TextureCoordinate> textures = Arrays.asList(
                new TextureCoordinate(0, 0),
                new TextureCoordinate(1, 0),
                new TextureCoordinate(0, 1));

        List<Normal> normals = Collections.singletonList(new Normal(0, 0, 1));

        List<FaceVertex> faceVertices = Arrays.asList(
                new FaceVertex(0, 0, 0),
                new FaceVertex(1, 1, 0),
                new FaceVertex(2, 2, 0));

        Model model = new Model(vertices, textures, normals,
                Collections.singletonList(new Face(faceVertices)));

        Path file = tempDirectory.resolve("details.obj");
        writer.write(model, file);

        String result = normalizeLines(Files.readString(file));
        assertTrue(result.contains("vt 0.0 0.0\n"));
        assertTrue(result.contains("vn 0.0 0.0 1.0\n"));
        assertTrue(result.endsWith("f 1/1/1 2/2/1 3/3/1\n"));
    }

    @Test
    void writesNormalWithoutTexture() throws IOException {
        List<Vertex> vertices = Arrays.asList(
                new Vertex(0, 0, 0),
                new Vertex(1, 0, 0),
                new Vertex(0, 1, 0));

        List<FaceVertex> faceVertices = Arrays.asList(
                new FaceVertex(0, null, 0),
                new FaceVertex(1, null, 0),
                new FaceVertex(2, null, 0));

        Model model = new Model(vertices, Collections.emptyList(),
                Collections.singletonList(new Normal(0, 0, 1)),
                Collections.singletonList(new Face(faceVertices)));

        Path file = tempDirectory.resolve("normals.obj");
        writer.write(model, file);

        assertTrue(normalizeLines(Files.readString(file))
                .endsWith("f 1//1 2//1 3//1\n"));
    }

    @Test
    void writesEmptyModel() throws IOException {
        Model model = new Model(Collections.emptyList(), Collections.emptyList(),
                Collections.emptyList(), Collections.emptyList());

        Path file = tempDirectory.resolve("empty.obj");
        writer.write(model, file);

        assertEquals("", Files.readString(file));
    }

    @Test
    void rejectsNullModel() {
        Path file = tempDirectory.resolve("null.obj");
        assertThrows(IllegalArgumentException.class,
                () -> writer.write(null, file));
    }

    @Test
    void rejectsNullPath() {
        Model model = new Model(Collections.emptyList(), Collections.emptyList(),
                Collections.emptyList(), Collections.emptyList());

        assertThrows(IllegalArgumentException.class,
                () -> writer.write(model, null));
    }

    @Test
    void rejectsMissingVertex() {
        List<Vertex> vertices = Arrays.asList(
                new Vertex(0, 0, 0), new Vertex(1, 0, 0));

        List<FaceVertex> faceVertices = Arrays.asList(
                new FaceVertex(0, null, null),
                new FaceVertex(1, null, null),
                new FaceVertex(2, null, null));

        Model model = new Model(vertices, Collections.emptyList(),
                Collections.emptyList(),
                Collections.singletonList(new Face(faceVertices)));

        assertThrows(IllegalArgumentException.class,
                () -> writer.write(model, tempDirectory.resolve("bad.obj")));
    }

    @Test
    void rejectsMissingTexture() {
        List<Vertex> vertices = Arrays.asList(
                new Vertex(0, 0, 0),
                new Vertex(1, 0, 0),
                new Vertex(0, 1, 0));

        List<FaceVertex> faceVertices = Arrays.asList(
                new FaceVertex(0, 0, null),
                new FaceVertex(1, 0, null),
                new FaceVertex(2, 0, null));

        Model model = new Model(vertices, Collections.emptyList(),
                Collections.emptyList(),
                Collections.singletonList(new Face(faceVertices)));

        assertThrows(IllegalArgumentException.class,
                () -> writer.write(model, tempDirectory.resolve("bad-texture.obj")));
    }

    @Test
    void rejectsMissingNormal() {
        List<Vertex> vertices = Arrays.asList(
                new Vertex(0, 0, 0),
                new Vertex(1, 0, 0),
                new Vertex(0, 1, 0));

        List<FaceVertex> faceVertices = Arrays.asList(
                new FaceVertex(0, null, 0),
                new FaceVertex(1, null, 0),
                new FaceVertex(2, null, 0));

        Model model = new Model(vertices, Collections.emptyList(),
                Collections.emptyList(),
                Collections.singletonList(new Face(faceVertices)));

        assertThrows(IllegalArgumentException.class,
                () -> writer.write(model, tempDirectory.resolve("bad-normal.obj")));
    }

    @Test
    void polygonMustHaveAtLeastThreeVertices() {
        List<FaceVertex> faceVertices = Arrays.asList(
                new FaceVertex(0, null, null),
                new FaceVertex(1, null, null));

        assertThrows(IllegalArgumentException.class,
                () -> new Face(faceVertices));
    }

    @Test
    void writesTextureWithoutNormal() {
        Face face = new Face(List.of(
                new FaceVertex(0, 2, null),
                new FaceVertex(1, 0, null),
                new FaceVertex(2, 1, null)));

        assertEquals("f 1/3 2/1 3/2", face.toObjLine());
    }

    @Test
    void writesDifferentElementsThroughOneInterface() {
        List<ObjElement> elements = List.of(
                new Vertex(1, 2, 3),
                new TextureCoordinate(0, 1),
                new Normal(0, 0, 1));

        List<String> lines = new ArrayList<>();
        for (ObjElement element : elements) {
            lines.add(element.toObjLine());
        }

        assertEquals(List.of("v 1.0 2.0 3.0", "vt 0.0 1.0", "vn 0.0 0.0 1.0"), lines);
    }

    private String normalizeLines(String text) {
        return text.replace("\r\n", "\n");
    }
}
