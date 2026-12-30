package com.beyondthestars.client.ui;

import com.beyondthestars.network.ModNetwork;
import com.beyondthestars.network.ToggleEnginesPacket;
import com.beyondthestars.space.CelestialBody;
import com.beyondthestars.space.SolarSystemRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * 4-tab Personal Data Device (STATUS, MAP, SHIPS, SYSTEM).
 */
public class PddScreen extends Screen {
    private enum Tab { STATUS, MAP, SHIPS, SYSTEM }

    private Tab activeTab = Tab.STATUS;

    public PddScreen() {
        super(Component.translatable("item.beyondthestars.pdd"));
    }

    public static void openFromClient() {
        Minecraft.getInstance().setScreen(new PddScreen());
    }

    @Override
    protected void init() {
        int panelW = 320;
        int panelX = (this.width - panelW) / 2;
        int tabY = (this.height - 200) / 2 + 8;

        int btnW = panelW / 4;
        Tab[] tabs = Tab.values();
        for (int i = 0; i < tabs.length; i++) {
            final Tab tab = tabs[i];
            addRenderableWidget(Button.builder(Component.literal(tab.name()), b -> {
                activeTab = tab;
                this.rebuildWidgets();
            }).bounds(panelX + i * btnW, tabY, btnW - 2, 20).build());
        }

        if (activeTab == Tab.SHIPS && CockpitHudOverlay.activeClientShip != null) {
            boolean running = CockpitHudOverlay.activeClientShip.enginesRunning;
            addRenderableWidget(Button.builder(
                    Component.literal(running ? "Stop Engines" : "Start Engines"),
                    b -> ModNetwork.CHANNEL.sendToServer(
                            new ToggleEnginesPacket(CockpitHudOverlay.activeClientShip.shipId, !running))
            ).bounds(panelX + 12, tabY + 56, 120, 20).build());
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(g);
        int panelW = 320;
        int panelH = 200;
        int x = (this.width - panelW) / 2;
        int y = (this.height - panelH) / 2;

        g.fill(x, y, x + panelW, y + panelH, 0xE60B1914);
        g.renderOutline(x, y, panelW, panelH, 0xFF34D399);

        super.render(g, mouseX, mouseY, partialTick);

        int contentY = y + 36;
        switch (activeTab) {
            case STATUS -> {
                CelestialBody body = SolarSystemRegistry.get("venus").orElse(null);
                if (body != null) {
                    g.drawString(font, "ENVIRONMENT: " + body.displayName(), x + 12, contentY, 0xFF34D399);
                    g.drawString(font, String.format("Pressure: %.3f bar", body.surfacePressureBar()), x + 12, contentY + 14, 0xFFD1FAE5);
                    g.drawString(font, String.format("Temp: %.1f C | Rad: %.4f Sv/h", body.surfaceTempCelsius(), body.ambientRadiationSvPerHour()), x + 12, contentY + 26, 0xFFD1FAE5);
                    g.drawString(font, String.format("O2: %.1f%% | CO2: %.1f%%", body.o2Fraction() * 100.0, body.co2Fraction() * 100.0), x + 12, contentY + 38, 0xFFD1FAE5);
                }
            }
            case MAP -> {
                g.drawString(font, "REGISTERED BODIES & LANDMARKS:", x + 12, contentY, 0xFF34D399);
                int row = 14;
                for (CelestialBody body : SolarSystemRegistry.all()) {
                    g.drawString(font, String.format("- %s (%.2f m/s2, %.2f bar)", body.displayName(), body.surfaceGravityMs2(), body.surfacePressureBar()),
                            x + 12, contentY + row, 0xFFD1FAE5);
                    row += 12;
                }
            }
            case SHIPS -> {
                if (CockpitHudOverlay.activeClientShip == null) {
                    g.drawString(font, "No home ship linked. Board or scan a ship nearby.", x + 12, contentY, 0xFFFDE68A);
                } else {
                    g.drawString(font, "HOME SHIP: " + CockpitHudOverlay.activeClientShip.displayName, x + 12, contentY, 0xFF34D399);
                }
            }
            case SYSTEM -> {
                g.drawString(font, "Beyond The Stars PDD v0.1.0-alpha", x + 12, contentY, 0xFF34D399);
                g.drawString(font, "Architecture: Modular Forge 1.20.1", x + 12, contentY + 14, 0xFFD1FAE5);
                g.drawString(font, "Physics Adapter: Pure-Java Core (VS2/Jolt-ready)", x + 12, contentY + 26, 0xFFD1FAE5);
            }
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
