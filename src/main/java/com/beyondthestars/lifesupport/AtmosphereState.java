package com.beyondthestars.lifesupport;

/**
 * Tracks atmospheric mixture inside a pressurized room, ship cabin, or airlock.
 */
public final class AtmosphereState {
    public double pressureBar;
    public double o2Bar;
    public double co2Bar;
    public double temperatureCelsius;
    public double humidityFraction;
    public boolean sealed;

    public AtmosphereState(double pressureBar, double o2Bar, double co2Bar,
                           double temperatureCelsius, double humidityFraction, boolean sealed) {
        this.pressureBar = pressureBar;
        this.o2Bar = o2Bar;
        this.co2Bar = co2Bar;
        this.temperatureCelsius = temperatureCelsius;
        this.humidityFraction = humidityFraction;
        this.sealed = sealed;
    }

    public static AtmosphereState earthStandard() {
        return new AtmosphereState(1.01325, 0.212, 0.0004, 21.0, 0.45, true);
    }

    public boolean isBreathable() {
        return pressureBar >= 0.65 && pressureBar <= 1.50
                && o2Bar >= 0.16 && co2Bar <= 0.03
                && temperatureCelsius >= 5.0 && temperatureCelsius <= 38.0;
    }

    /**
     * Exchanges gases and heat with an external environment when a breach or open door exists.
     */
    public void leakToward(double extPressureBar, double extO2Bar, double extCo2Bar,
                           double extTempCelsius, double leakRatePerSec, double dtSeconds) {
        double alpha = 1.0 - Math.exp(-Math.max(0.0, leakRatePerSec) * dtSeconds);
        pressureBar += (extPressureBar - pressureBar) * alpha;
        o2Bar += (extO2Bar - o2Bar) * alpha;
        co2Bar += (extCo2Bar - co2Bar) * alpha;
        temperatureCelsius += (extTempCelsius - temperatureCelsius) * alpha;
    }
}
