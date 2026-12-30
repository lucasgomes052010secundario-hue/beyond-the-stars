package com.beyondthestars.core;

import com.beyondthestars.BeyondTheStars;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, BeyondTheStars.MOD_ID);

    private static BlockBehaviour.Properties metal(float strength) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .strength(strength)
                .sound(SoundType.METAL)
                .requiresCorrectToolForDrops();
    }

    // Ship propulsion & command
    public static final RegistryObject<Block> COCKPIT_CONSOLE =
            BLOCKS.register("cockpit_console", () -> new Block(metal(3.5f)));
    public static final RegistryObject<Block> THRUSTER_CHEMICAL =
            BLOCKS.register("thruster_chemical", () -> new Block(metal(4.0f)));
    public static final RegistryObject<Block> FUEL_TANK =
            BLOCKS.register("fuel_tank", () -> new Block(metal(3.0f)));
    public static final RegistryObject<Block> GRAVITY_GENERATOR =
            BLOCKS.register("gravity_generator", () -> new Block(metal(4.5f)));

    // Life support & base atmosphere
    public static final RegistryObject<Block> O2_ELECTROLYZER =
            BLOCKS.register("o2_electrolyzer", () -> new Block(metal(3.5f)));
    public static final RegistryObject<Block> CO2_SCRUBBER =
            BLOCKS.register("co2_scrubber", () -> new Block(metal(3.5f)));
    public static final RegistryObject<Block> CO2_CONVERTER =
            BLOCKS.register("co2_converter", () -> new Block(metal(3.5f)));
    public static final RegistryObject<Block> PURGE_PUMP =
            BLOCKS.register("purge_pump", () -> new Block(metal(3.5f)));
    public static final RegistryObject<Block> HEAT_PUMP =
            BLOCKS.register("heat_pump", () -> new Block(metal(3.5f)));
    public static final RegistryObject<Block> THERMOSTAT =
            BLOCKS.register("thermostat", () -> new Block(metal(2.5f)));
    public static final RegistryObject<Block> AIRLOCK_CONTROLLER =
            BLOCKS.register("airlock_controller", () -> new Block(metal(4.0f)));
    public static final RegistryObject<Block> GROW_LIGHT =
            BLOCKS.register("grow_light", () -> new Block(metal(2.0f).lightLevel(s -> 15)));

    private ModBlocks() {}
}
