package ru.vsu.CG2026.g22.zhmurko_r_i;

public class Vertex extends Coordinate3D {
    public Vertex(double x, double y, double z) {
        super(x, y, z);
    }

    @Override
    public String toObjLine() {
        return "v " + coordinates();
    }
}
