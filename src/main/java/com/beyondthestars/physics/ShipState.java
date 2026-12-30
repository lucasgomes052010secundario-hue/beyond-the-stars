package com.beyondthestars.physics;

import com.beyondthestars.space.Vec3d;

/**
 * Snapshot of a vessel's physical and operational state, safe for networking and HUD sync.
 */
public final class ShipState {
    public String shipId;
    public String displayName;
    public Vec3d position = Vec3d.ZERO;
    public Vec3d velocity = Vec3d.ZERO;
    public double massKg = 25_000.0;
    public double thrustNewtons = 0.0;
    public double fuelKg = 10_000.0;
    public double maxFuelKg = 10_000.0;
    public double energyStoredWh = 50_000.0;
    public double energyMaxWh = 50_000.0;
    public double hullIntegrity = 100.0;
    public double hullTemperatureCelsius = 20.0;
    public double pitchDeg = 0.0;
    public double rollDeg = 0.0;
    public double yawDeg = 0.0;
    public boolean enginesRunning = false;
    public boolean jumpDriveReady = false;
    public String activeTargetBodyId = "";
    public String activeBodyId = "earth";

    public ShipState(String shipId, String displayName) {
        this.shipId = shipId;
        this.displayName = displayName;
    }
}
