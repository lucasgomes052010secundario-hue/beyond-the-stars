package com.beyondthestars.space;

import java.util.List;

/**
 * Immutable physical descriptor for stars, planets, moons, and stations.
 * All units follow SI or bar/Celsius conventions matching the HUD and PDD.
 */
public record CelestialBody(
        String id,
        String displayName,
        String parentId,
        double radiusMeters,
        double surfaceGravityMs2,
        double orbitalRadiusKm,
        double surfacePressureBar,
        double scaleHeightMeters,
        double surfaceTempCelsius,
        double o2Fraction,
        double co2Fraction,
        double ambientRadiationSvPerHour,
        double atmosphereTopMeters,
        List<Landmark> landmarks
) {
    public record Landmark(String name, String type, double latDeg, double lonDeg, int x, int z) {}

    /** Barometric exponential approximation of atmospheric pressure at altitude. */
    public double pressureAtAltitudeBar(double altitudeMeters) {
        if (surfacePressureBar <= 0.0 || scaleHeightMeters <= 0.0 || altitudeMeters >= atmosphereTopMeters) {
            return 0.0;
        }
        return surfacePressureBar * Math.exp(-Math.max(0.0, altitudeMeters) / scaleHeightMeters);
    }

    /** Estimates air density (kg/m^3) via simplified ideal-gas scaling from Earth sea level. */
    public double densityAtAltitudeKgM3(double altitudeMeters) {
        double pBar = pressureAtAltitudeBar(altitudeMeters);
        if (pBar <= 0.0) return 0.0;
        double tempKelvin = Math.max(50.0, surfaceTempCelsius + 273.15);
        double refKelvin = 288.15;
        return 1.225 * (pBar / 1.01325) * (refKelvin / tempKelvin);
    }
}
