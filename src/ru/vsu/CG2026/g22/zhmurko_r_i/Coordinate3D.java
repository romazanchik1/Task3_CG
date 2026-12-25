package ru.vsu.CG2026.g22.zhmurko_r_i;

public abstract class Coordinate3D implements ObjElement {
    private final double x;
    private final double y;
    private final double z;

    protected Coordinate3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    protected String coordinates() {
        return x + " " + y + " " + z;
    }
}
