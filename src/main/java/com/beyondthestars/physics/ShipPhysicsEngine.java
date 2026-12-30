package com.beyondthestars.physics;

import com.beyondthestars.space.CelestialBody;
import com.beyondthestars.space.Vec3d;

/**
 * Pure-Java ship dynamics integrator.
 * Designed behind an explicit adapter boundary so Valkyrien Skies 2 or Jolt (jolt-jni)
 * can provide world-collision impulses while this engine owns propulsion, drag, and heat.
 */
public final class ShipPhysicsEngine {
    private static final double REFERENCE_DRAG_AREA_M2 = 18.0;
    private static final double DRAG_COEFFICIENT = 0.42;
    private static final double CHEMICAL_ISP_SECONDS = 320.0;
    private static final double G0 = 9.80665;

    /**
     * Advances the ship state by dt seconds along its current forward direction.
     */
    public void step(ShipState ship, CelestialBody body, double altitudeMeters,
                     Vec3d forwardDir, double throttle01, double dtSeconds) {
        if (dtSeconds <= 0.0 || ship.massKg <= 0.0) return;

        double clampedThrottle = ship.enginesRunning ? Math.max(0.0, Math.min(1.0, throttle01)) : 0.0;
        double activeThrust = 0.0;

        if (clampedThrottle > 0.0 && ship.fuelKg > 0.0) {
            double desiredThrust = ship.thrustNewtons * clampedThrottle;
            double massFlowKgPerS = desiredThrust / (CHEMICAL_ISP_SECONDS * G0);
            double burned = Math.min(ship.fuelKg, massFlowKgPerS * dtSeconds);
            ship.fuelKg -= burned;
            activeThrust = desiredThrust * (burned / Math.max(1e-9, massFlowKgPerS * dtSeconds));
            if (ship.fuelKg <= 0.001) {
                ship.fuelKg = 0.0;
                ship.enginesRunning = false;
            }
        }

        Vec3d accelThrust = forwardDir.normalize().scale(activeThrust / ship.massKg);
        Vec3d accelGravity = new Vec3d(0.0, -body.surfaceGravityMs2(), 0.0);

        double speed = ship.velocity.length();
        double density = body.densityAtAltitudeKgM3(altitudeMeters);
        Vec3d accelDrag = Vec3d.ZERO;
        if (speed > 0.01 && density > 0.0) {
            double dragForce = 0.5 * density * speed * speed * DRAG_COEFFICIENT * REFERENCE_DRAG_AREA_M2;
            accelDrag = ship.velocity.normalize().scale(-dragForce / ship.massKg);

            // Simplified convective heating during high-speed atmospheric entry
            double heatFluxWattsM2 = 1.83e-4 * Math.sqrt(Math.max(1e-6, density / 1.0)) * Math.pow(speed, 3);
            double targetTemp = Math.max(body.surfaceTempCelsius(), Math.min(3500.0, body.surfaceTempCelsius() + heatFluxWattsM2 * 0.0001));
            ship.hullTemperatureCelsius += (targetTemp - ship.hullTemperatureCelsius) * Math.min(1.0, dtSeconds * 0.25);
        } else {
            ship.hullTemperatureCelsius += (body.surfaceTempCelsius() - ship.hullTemperatureCelsius) * Math.min(1.0, dtSeconds * 0.05);
        }

        Vec3d totalAccel = accelThrust.add(accelGravity).add(accelDrag);
        ship.velocity = ship.velocity.add(totalAccel.scale(dtSeconds));
        ship.position = ship.position.add(ship.velocity.scale(dtSeconds));
    }
}
