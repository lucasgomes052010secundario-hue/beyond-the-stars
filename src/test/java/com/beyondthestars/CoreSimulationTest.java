package com.beyondthestars;

import com.beyondthestars.lifesupport.AirlockStateMachine;
import com.beyondthestars.lifesupport.AtmosphereState;
import com.beyondthestars.lifesupport.SuitEnvironmentService;
import com.beyondthestars.physics.ShipPhysicsEngine;
import com.beyondthestars.physics.ShipState;
import com.beyondthestars.space.CelestialBody;
import com.beyondthestars.space.FloatingOrigin;
import com.beyondthestars.space.SolarSystemRegistry;
import com.beyondthestars.space.Vec3d;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoreSimulationTest {
    @Test
    void floatingOriginRecentersAboveThreshold() {
        FloatingOrigin origin = new FloatingOrigin(1024.0);
        Vec3d shift = origin.recenterIfNeeded(new Vec3d(2000.0, 0.0, 0.0));
        assertEquals(2000.0, shift.x(), 1e-6);
        assertEquals(2000.0, origin.getOrigin().x(), 1e-6);
    }

    @Test
    void airlockInterlockPreventsDualOpen() {
        AirlockStateMachine airlock = new AirlockStateMachine(0.5);
        assertTrue(airlock.isInnerDoorUnlocked());
        assertFalse(airlock.isOuterDoorUnlocked());

        airlock.requestCycleToOuter(0.0);
        assertFalse(airlock.isInnerDoorUnlocked());
        assertFalse(airlock.isOuterDoorUnlocked());

        for (int i = 0; i < 10; i++) airlock.tick(0.5);
        assertTrue(airlock.isOuterDoorUnlocked());
        assertEquals(0.0, airlock.getChamberPressureBar(), 0.02);
    }

    @Test
    void venusEnvironmentRequiresHeavySuit() {
        CelestialBody venus = SolarSystemRegistry.get("venus").orElseThrow();
        SuitEnvironmentService svc = new SuitEnvironmentService();
        assertEquals(
                SuitEnvironmentService.MedicalCondition.PRESSURE_TRAUMA,
                svc.evaluate(SuitEnvironmentService.SuitClass.LUNAR_EVA, venus.surfacePressureBar(), venus.surfaceTempCelsius(), 0.0, 1.0, 0.0)
        );
        assertEquals(
                SuitEnvironmentService.MedicalCondition.NONE,
                svc.evaluate(SuitEnvironmentService.SuitClass.VENUS_HEAVY_EVA, venus.surfacePressureBar(), venus.surfaceTempCelsius(), 0.0, 1.0, 0.0)
        );
    }

    @Test
    void shipConsumesFuelAndAcceleratesOnMoon() {
        CelestialBody moon = SolarSystemRegistry.get("moon").orElseThrow();
        ShipState ship = new ShipState("test-1", "Test Vessel");
        ship.thrustNewtons = 120_000.0;
        ship.enginesRunning = true;

        ShipPhysicsEngine engine = new ShipPhysicsEngine();
        engine.step(ship, moon, 500.0, new Vec3d(0.0, 1.0, 0.0), 1.0, 1.0);

        assertTrue(ship.velocity.y() > 0.0, "Thrust should overcome lunar gravity");
        assertTrue(ship.fuelKg < ship.maxFuelKg, "Fuel should be consumed");
    }

    @Test
    void roomAtmosphereLeaksTowardExterior() {
        AtmosphereState room = AtmosphereState.earthStandard();
        assertTrue(room.isBreathable());
        room.leakToward(86.8, 0.0, 83.7, 458.0, 0.5, 2.0);
        assertFalse(room.isBreathable());
        assertTrue(room.pressureBar > 20.0);
    }
}
