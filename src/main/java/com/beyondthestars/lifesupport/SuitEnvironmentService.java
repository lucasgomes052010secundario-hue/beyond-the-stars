package com.beyondthestars.lifesupport;

/**
 * Evaluates EVA spacesuit limits, radiation dose accumulation, and predictable medical states.
 */
public final class SuitEnvironmentService {
    public enum SuitClass {
        LUNAR_EVA(1.5, -180.0, 130.0, 0.50),
        DEEP_SPACE_EVA(2.0, -220.0, 180.0, 0.75),
        VENUS_HEAVY_EVA(100.0, -200.0, 480.0, 0.65);

        public final double maxPressureBar;
        public final double minTempC;
        public final double maxTempC;
        public final double radiationShieldingFraction;

        SuitClass(double maxPressureBar, double minTempC, double maxTempC, double radiationShieldingFraction) {
            this.maxPressureBar = maxPressureBar;
            this.minTempC = minTempC;
            this.maxTempC = maxTempC;
            this.radiationShieldingFraction = radiationShieldingFraction;
        }
    }

    public enum MedicalCondition {
        NONE,
        RADIATION_EXPOSURE,
        RADIATION_SICKNESS,
        HYPOTHERMIA,
        HYPERTHERMIA,
        OXYGEN_DEPRIVATION,
        PRESSURE_TRAUMA
    }

    public MedicalCondition evaluate(SuitClass suit, double extPressureBar, double extTempC,
                                     double extRadSvPerHour, double suitO2Fraction,
                                     double accumulatedDoseSv) {
        if (suitO2Fraction <= 0.01) return MedicalCondition.OXYGEN_DEPRIVATION;
        if (extPressureBar > suit.maxPressureBar) return MedicalCondition.PRESSURE_TRAUMA;
        if (extTempC > suit.maxTempC) return MedicalCondition.HYPERTHERMIA;
        if (extTempC < suit.minTempC) return MedicalCondition.HYPOTHERMIA;
        if (accumulatedDoseSv >= 0.50) return MedicalCondition.RADIATION_SICKNESS;
        if (extRadSvPerHour * (1.0 - suit.radiationShieldingFraction) > 0.25) return MedicalCondition.RADIATION_EXPOSURE;
        return MedicalCondition.NONE;
    }

    public double computeThermalLoadPercent(SuitClass suit, double extTempC) {
        if (extTempC >= suit.minTempC && extTempC <= suit.maxTempC) return 0.0;
        double delta = extTempC > suit.maxTempC ? (extTempC - suit.maxTempC) : (suit.minTempC - extTempC);
        return Math.min(1000.0, delta * 2.5);
    }
}
