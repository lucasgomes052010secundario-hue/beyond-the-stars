package com.beyondthestars.core;

import net.minecraftforge.common.ForgeConfigSpec;

public final class ModConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec COMMON_SPEC;

    public static final ForgeConfigSpec.DoubleValue FLOATING_ORIGIN_RECENTER_DISTANCE;
    public static final ForgeConfigSpec.IntValue MAX_ROOM_SCAN_BLOCKS;
    public static final ForgeConfigSpec.DoubleValue RADIATION_MULTIPLIER;
    public static final ForgeConfigSpec.DoubleValue THERMAL_DAMAGE_MULTIPLIER;
    public static final ForgeConfigSpec.IntValue LOD_PLANET_CUTOFF_BLOCKS;

    static {
        BUILDER.push("space_simulation");
        FLOATING_ORIGIN_RECENTER_DISTANCE = BUILDER
                .comment("Distance in meters before floating origin recenters relative coordinates.")
                .defineInRange("floatingOriginRecenterDistance", 1024.0, 128.0, 32768.0);
        LOD_PLANET_CUTOFF_BLOCKS = BUILDER
                .comment("Altitude threshold (blocks) where spherical planet LOD transitions to full orbital shader.")
                .defineInRange("lodPlanetCutoffBlocks", 40000, 8000, 200000);
        BUILDER.pop();

        BUILDER.push("life_support");
        MAX_ROOM_SCAN_BLOCKS = BUILDER
                .comment("Maximum blocks checked by the bounded flood-fill pressurization solver.")
                .defineInRange("maxRoomScanBlocks", 4096, 256, 32768);
        RADIATION_MULTIPLIER = BUILDER
                .comment("Global multiplier for environmental radiation dose accumulation.")
                .defineInRange("radiationMultiplier", 1.0, 0.0, 10.0);
        THERMAL_DAMAGE_MULTIPLIER = BUILDER
                .comment("Global multiplier for extreme temperature thermal load.")
                .defineInRange("thermalDamageMultiplier", 1.0, 0.0, 10.0);
        BUILDER.pop();

        COMMON_SPEC = BUILDER.build();
    }

    private ModConfig() {}
}
