package ru.vsu.CG2026.g22.zhmurko_r_i;

public class TextureCoordinate implements ObjElement {
    private final double u;
    private final double v;

    public TextureCoordinate(double u, double v) {
        this.u = u;
        this.v = v;
    }

    public double getU() {
        return u;
    }

    public double getV() {
        return v;
    }

    @Override
    public String toObjLine() {
        return "vt " + u + " " + v;
    }
}
