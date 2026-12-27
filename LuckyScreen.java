package com.lucky;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.Slot;

public class LuckyScreen extends AbstractContainerScreen<ChestMenu> {
    public LuckyScreen(ChestMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, 176, 168);
        this.inventoryLabelY = 74;
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        super.extractBackground(g, mouseX, mouseY, delta);
        int x = leftPos, y = topPos;
        g.fill(x, y, x + imageWidth, y + imageHeight, 0xFFC6C6C6);
        shine(g, x, y, imageWidth, 3);
        shine(g, x, y + imageHeight - 3, imageWidth, 3);
        shine(g, x, y, 3, imageHeight);
        shine(g, x + imageWidth - 3, y, 3, imageHeight);
        for (Slot slot : menu.slots) {
            int sx = x + slot.x - 1, sy = y + slot.y - 1;
            g.fill(sx, sy, sx + 18, sy + 18, 0xFF8B8B8B);
            g.fill(sx, sy, sx + 17, sy + 1, 0xFF6B4A00);
            g.fill(sx, sy, sx + 1, sy + 17, 0xFF6B4A00);
            shine(g, sx + 1, sy + 17, 17, 1);
            shine(g, sx + 17, sy + 1, 1, 17);
        }
    }

    // Gold rectangle with a bright band that sweeps across every 2 seconds.
    private void shine(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        int band = (int) (System.currentTimeMillis() % 2000L * 500 / 2000) - 60;
        for (int px = x; px < x + w; px += 2) {
            for (int py = y; py < y + h; py += 2) {
                int distance = Math.abs((px - leftPos) + (py - topPos) - band);
                float glow = Math.max(0f, 1f - distance / 30f);
                int green = 184 + (int) (66 * glow);
                int blue = 20 + (int) (200 * glow);
                g.fill(px, py, Math.min(px + 2, x + w), Math.min(py + 2, y + h),
                        0xFF000000 | 255 << 16 | green << 8 | blue);
            }
        }
    }
}
