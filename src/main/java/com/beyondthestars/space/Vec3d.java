package com.beyondthestars.space;

/**
 * Immutable IEEE-754 double-precision 3D vector for astronomical coordinates.
 * Keeps orbital and high-speed calculations decoupled from Minecraft's float rendering pipeline.
 */
public record Vec3d(double x, double y, double z) {
    public static final Vec3d ZERO = new Vec3d(0.0, 0.0, 0.0);

    public Vec3d add(Vec3d other) {
        return new Vec3d(x + other.x, y + other.y, z + other.z);
    }

    public Vec3d sub(Vec3d other) {
        return new Vec3d(x - other.x, y - other.y, z - other.z);
    }

    public Vec3d scale(double factor) {
        return new Vec3d(x * factor, y * factor, z * factor);
    }

    public double lengthSquared() {
        return x * x + y * y + z * z;
    }

    public double length() {
        return Math.sqrt(lengthSquared());
    }

    public Vec3d normalize() {
        double len = length();
        return len < 1e-12 ? ZERO : scale(1.0 / len);
    }

    public double dot(Vec3d other) {
        return x * other.x + y * other.y + z * other.z;
    }
}
