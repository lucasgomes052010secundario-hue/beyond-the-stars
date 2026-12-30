package com.beyondthestars.network;

import com.beyondthestars.BeyondTheStars;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public final class ModNetwork {
    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(BeyondTheStars.MOD_ID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    private static int nextId = 0;

    public static void register() {
        CHANNEL.messageBuilder(ToggleEnginesPacket.class, nextId++)
                .encoder(ToggleEnginesPacket::encode)
                .decoder(ToggleEnginesPacket::decode)
                .consumerMainThread(ToggleEnginesPacket::handle)
                .add();
    }

    private ModNetwork() {}
}
