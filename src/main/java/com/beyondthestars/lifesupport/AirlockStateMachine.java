package com.beyondthestars.lifesupport;

/**
 * Interlocked airlock sequence ensuring inner and outer doors never open simultaneously.
 */
public final class AirlockStateMachine {
    public enum Phase {
        PRESSURIZED_INNER,
        DEPRESSURIZING,
        VACUUM_OUTER,
        PRESSURIZING
    }

    private Phase phase = Phase.PRESSURIZED_INNER;
    private double chamberPressureBar = 1.01325;
    private double targetPressureBar = 1.01325;
    private final double pumpRateBarPerSec;

    public AirlockStateMachine(double pumpRateBarPerSec) {
        this.pumpRateBarPerSec = Math.max(0.1, pumpRateBarPerSec);
    }

    public Phase getPhase() { return phase; }
    public double getChamberPressureBar() { return chamberPressureBar; }
    public boolean isInnerDoorUnlocked() { return phase == Phase.PRESSURIZED_INNER; }
    public boolean isOuterDoorUnlocked() { return phase == Phase.VACUUM_OUTER; }

    public void requestCycleToOuter(double exteriorPressureBar) {
        if (phase == Phase.PRESSURIZED_INNER) {
            targetPressureBar = Math.max(0.0, exteriorPressureBar);
            phase = Phase.DEPRESSURIZING;
        }
    }

    public void requestCycleToInner(double cabinPressureBar) {
        if (phase == Phase.VACUUM_OUTER) {
            targetPressureBar = Math.max(0.0, cabinPressureBar);
            phase = Phase.PRESSURIZING;
        }
    }

    public void tick(double dtSeconds) {
        if (phase != Phase.DEPRESSURIZING && phase != Phase.PRESSURIZING) return;

        double diff = targetPressureBar - chamberPressureBar;
        double step = Math.signum(diff) * Math.min(Math.abs(diff), pumpRateBarPerSec * dtSeconds);
        chamberPressureBar += step;

        if (Math.abs(targetPressureBar - chamberPressureBar) < 0.01) {
            chamberPressureBar = targetPressureBar;
            phase = (phase == Phase.DEPRESSURIZING) ? Phase.VACUUM_OUTER : Phase.PRESSURIZED_INNER;
        }
    }
}
