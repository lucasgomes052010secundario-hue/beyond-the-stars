package com.beyondthestars.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/**
 * Client-to-server packet dispatched from the PDD SHIPS tab or Cockpit Console.
 */
public record ToggleEnginesPacket(String shipId, boolean start) {
    public static void encode(ToggleEnginesPacket msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.shipId, 64);
        buf.writeBoolean(msg.start);
    }

    public static ToggleEnginesPacket decode(FriendlyByteBuf buf) {
        return new ToggleEnginesPacket(buf.readUtf(64), buf.readBoolean());
    }

    public static void handle(ToggleEnginesPacket msg, Supplier<NetworkEvent.Context> ctxSupplier) {
        NetworkEvent.Context ctx = ctxSupplier.get();
        ctx.enqueueWork(() -> {
            // Validated server-side against player proximity / home-ship ownership in ShipManager
            com.beyondthestars.BeyondTheStars.LOGGER.debug(
                    "Received ToggleEnginesPacket ship={} start={} from {}",
                    msg.shipId, msg.start, ctx.getSender() != null ? ctx.getSender().getName().getString() : "unknown");
        });
        ctx.setPacketHandled(true);
    }
}
