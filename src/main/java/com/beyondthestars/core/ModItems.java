package com.beyondthestars.core;

import com.beyondthestars.BeyondTheStars;
import com.beyondthestars.equipment.PddItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, BeyondTheStars.MOD_ID);

    public static final RegistryObject<Item> PDD =
            ITEMS.register("pdd", () -> new PddItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> OXYGEN_CANISTER =
            ITEMS.register("oxygen_canister", () -> new Item(new Item.Properties().stacksTo(1).durability(600)));

    public static final RegistryObject<Item> COCKPIT_CONSOLE = registerBlockItem("cockpit_console", ModBlocks.COCKPIT_CONSOLE);
    public static final RegistryObject<Item> THRUSTER_CHEMICAL = registerBlockItem("thruster_chemical", ModBlocks.THRUSTER_CHEMICAL);
    public static final RegistryObject<Item> FUEL_TANK = registerBlockItem("fuel_tank", ModBlocks.FUEL_TANK);
    public static final RegistryObject<Item> GRAVITY_GENERATOR = registerBlockItem("gravity_generator", ModBlocks.GRAVITY_GENERATOR);
    public static final RegistryObject<Item> O2_ELECTROLYZER = registerBlockItem("o2_electrolyzer", ModBlocks.O2_ELECTROLYZER);
    public static final RegistryObject<Item> CO2_SCRUBBER = registerBlockItem("co2_scrubber", ModBlocks.CO2_SCRUBBER);
    public static final RegistryObject<Item> CO2_CONVERTER = registerBlockItem("co2_converter", ModBlocks.CO2_CONVERTER);
    public static final RegistryObject<Item> PURGE_PUMP = registerBlockItem("purge_pump", ModBlocks.PURGE_PUMP);
    public static final RegistryObject<Item> HEAT_PUMP = registerBlockItem("heat_pump", ModBlocks.HEAT_PUMP);
    public static final RegistryObject<Item> THERMOSTAT = registerBlockItem("thermostat", ModBlocks.THERMOSTAT);
    public static final RegistryObject<Item> AIRLOCK_CONTROLLER = registerBlockItem("airlock_controller", ModBlocks.AIRLOCK_CONTROLLER);
    public static final RegistryObject<Item> GROW_LIGHT = registerBlockItem("grow_light", ModBlocks.GROW_LIGHT);

    private static RegistryObject<Item> registerBlockItem(String name, RegistryObject<net.minecraft.world.level.block.Block> block) {
        return ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    private ModItems() {}
}
