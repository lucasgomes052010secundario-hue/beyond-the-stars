package com.beyondthestars.space;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Registry of celestial bodies with realistic environmental parameters.
 * Venus landmarks mirror NASA Magellan radar mapping features.
 */
public final class SolarSystemRegistry {
    private static final Map<String, CelestialBody> BODIES = new LinkedHashMap<>();

    static {
        register(new CelestialBody(
                "earth", "Earth", "sol",
                6_371_000, 9.81, 149_597_870,
                1.01325, 8_500, 15.0,
                0.2095, 0.0004, 0.0003, 100_000,
                List.of(new CelestialBody.Landmark("Launch Complex Alpha", "Spaceport", 0.0, 0.0, 0, 0))
        ));

        register(new CelestialBody(
                "moon", "Moon", "earth",
                1_737_400, 1.62, 384_400,
                0.0, 0.0, 5.0,
                0.0, 0.0, 1.00, 0.0,
                List.of(
                        new CelestialBody.Landmark("Tycho Crater", "Crater", -43.3, -11.2, -4100, 9200),
                        new CelestialBody.Landmark("Mare Tranquillitatis", "Basin", 8.5, 31.4, 6200, -1800)
                )
        ));

        register(new CelestialBody(
                "venus", "Venus", "sol",
                6_051_800, 8.87, 108_200_000,
                86.809, 15_900, 458.0,
                0.0, 0.965, 0.0000, 250_000,
                List.of(
                        new CelestialBody.Landmark("Maat Mons", "Volcano", 1.3, 164.8, -87450, -700),
                        new CelestialBody.Landmark("Lakshmi Planum", "Plateau", 68.5, -21.0, -11141, -50504),
                        new CelestialBody.Landmark("Lava Flow Plains", "Plains", 13.6, 7.4, 3900, 7300)
                )
        ));

        register(new CelestialBody(
                "mars", "Mars", "sol",
                3_389_500, 3.71, 227_900_000,
                0.0061, 11_100, -63.0,
                0.0013, 0.953, 0.67, 120_000,
                List.of(
                        new CelestialBody.Landmark("Olympus Mons", "Volcano", 18.65, -133.8, -42000, 12000),
                        new CelestialBody.Landmark("Valles Marineris", "Canyon", -13.9, -59.2, -18000, -8400)
                )
        ));

        register(new CelestialBody(
                "jupiter", "Jupiter", "sol",
                69_911_000, 24.79, 778_500_000,
                1000.0, 27_000, -110.0,
                0.0, 0.0, 15.0, 500_000,
                List.of()
        ));

        register(new CelestialBody(
                "saturn", "Saturn", "sol",
                58_232_000, 10.44, 1_434_000_000,
                1000.0, 59_500, -140.0,
                0.0, 0.0, 0.05, 600_000,
                List.of()
        ));
    }

    private static void register(CelestialBody body) {
        BODIES.put(body.id(), body);
    }

    public static Optional<CelestialBody> get(String id) {
        return Optional.ofNullable(BODIES.get(id));
    }

    public static Collection<CelestialBody> all() {
        return BODIES.values();
    }

    private SolarSystemRegistry() {}
}
