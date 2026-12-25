package ru.vsu.CG2026.g22.zhmurko_r_i;

public class Normal extends Coordinate3D {
    public Normal(double x, double y, double z) {
        super(x, y, z);
    }

    @Override
    public String toObjLine() {
        return "vn " + coordinates();
    }
}
