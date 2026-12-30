package com.beyondthestars.core;

import com.beyondthestars.BeyondTheStars;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BeyondTheStars.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MAIN_TAB = CREATIVE_TABS.register("main", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.beyondthestars"))
                    .icon(() -> new ItemStack(ModItems.PDD.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.PDD.get());
                        output.accept(ModItems.OXYGEN_CANISTER.get());
                        output.accept(ModItems.COCKPIT_CONSOLE.get());
                        output.accept(ModItems.THRUSTER_CHEMICAL.get());
                        output.accept(ModItems.FUEL_TANK.get());
                        output.accept(ModItems.GRAVITY_GENERATOR.get());
                        output.accept(ModItems.O2_ELECTROLYZER.get());
                        output.accept(ModItems.CO2_SCRUBBER.get());
                        output.accept(ModItems.CO2_CONVERTER.get());
                        output.accept(ModItems.PURGE_PUMP.get());
                        output.accept(ModItems.HEAT_PUMP.get());
                        output.accept(ModItems.THERMOSTAT.get());
                        output.accept(ModItems.AIRLOCK_CONTROLLER.get());
                        output.accept(ModItems.GROW_LIGHT.get());
                    })
                    .build());

    private ModCreativeTabs() {}
}
