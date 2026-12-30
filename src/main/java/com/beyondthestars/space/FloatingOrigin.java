package com.beyondthestars.space;

/**
 * Manages a double-precision reference frame origin so ships can operate at
 * very high velocities and astronomical distances without float32 jitter.
 */
public final class FloatingOrigin {
    private Vec3d originWorld = Vec3d.ZERO;
    private final double recenterThresholdMeters;

    public FloatingOrigin(double recenterThresholdMeters) {
        this.recenterThresholdMeters = Math.max(128.0, recenterThresholdMeters);
    }

    public Vec3d getOrigin() {
        return originWorld;
    }

    public Vec3d toLocal(Vec3d globalPos) {
        return globalPos.sub(originWorld);
    }

    public Vec3d toGlobal(Vec3d localPos) {
        return localPos.add(originWorld);
    }

    /**
     * Checks if the active camera/ship moved far enough from the local origin
     * and shifts the origin cleanly. Returns the delta applied (ZERO if unchanged).
     */
    public Vec3d recenterIfNeeded(Vec3d focusLocalPos) {
        if (focusLocalPos.length() < recenterThresholdMeters) {
            return Vec3d.ZERO;
        }
        originWorld = originWorld.add(focusLocalPos);
        return focusLocalPos;
    }
}
