package com.beyondthestars.client.ui;

import com.beyondthestars.physics.ShipState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

/**
 * Renders the diegetic cockpit telemetry overlay when piloting a vessel.
 */
public final class CockpitHudOverlay implements IGuiOverlay {
    public static ShipState activeClientShip = null;

    @Override
    public void render(ForgeGui gui, GuiGraphics g, float partialTick, int screenWidth, int screenHeight) {
        if (activeClientShip == null) return;
        Font font = Minecraft.getInstance().font;

        int cx = screenWidth / 2;
        int cy = screenHeight / 2;

        // Horizon crosshair & status banner
        g.hLine(cx - 28, cx - 8, cy, 0xCC66E0FF);
        g.hLine(cx + 8, cx + 28, cy, 0xCC66E0FF);

        String engineLabel = activeClientShip.enginesRunning ? "ENGINES RUNNING" : "ENGINES OFF";
        int engineColor = activeClientShip.enginesRunning ? 0xFF4ADE80 : 0xFFFBBF24;
        g.drawCenteredString(font, engineLabel, cx, cy - 42, engineColor);

        if (activeClientShip.fuelKg / Math.max(1.0, activeClientShip.maxFuelKg) < 0.15) {
            g.drawCenteredString(font, "LOW FUEL", cx, cy + 42, 0xFFEF4444);
        }
        if (activeClientShip.jumpDriveReady) {
            g.drawCenteredString(font, "JUMP DRIVE READY", cx, cy - 56, 0xFF38BDF8);
        }
        if (activeClientShip.hullTemperatureCelsius > 800.0) {
            g.drawCenteredString(font, "ENGINE OVERHEATING", cx, cy + 56, 0xFFF97316);
        }

        // Left telemetry column
        g.drawString(font, String.format("SPD: %.1f m/s", activeClientShip.velocity.length()), 16, 16, 0xFFE2E8F0);
        g.drawString(font, String.format("FUEL: %.0f / %.0f kg", activeClientShip.fuelKg, activeClientShip.maxFuelKg), 16, 28, 0xFFE2E8F0);
        g.drawString(font, String.format("HULL: %.0f%% | %.0f C", activeClientShip.hullIntegrity, activeClientShip.hullTemperatureCelsius), 16, 40, 0xFFE2E8F0);
    }
}
