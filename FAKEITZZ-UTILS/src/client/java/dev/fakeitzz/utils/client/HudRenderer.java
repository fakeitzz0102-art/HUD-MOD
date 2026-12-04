package dev.fakeitzz.utils.client;

import dev.fakeitzz.utils.client.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public final class HudRenderer {
    private HudRenderer() {}

    public static void render(DrawContext ctx, MinecraftClient mc) {
        if (mc.player == null || mc.options == null || mc.currentScreen != null) return;

        int x = 8, y = 8;
        ctx.fill(x - 4, y - 4, x + 150, y + 18, 0x990D1510);
        ctx.fill(x - 4, y - 4, x - 2, y + 18, 0xFF65D68A);
        ctx.drawText(mc.textRenderer, "FAKEITZZ", x + 2, y + 2, 0xFF83E6A2, false);

        List<String> lines = new ArrayList<>();
        if (ModuleManager.enabled("Coordinates HUD")) {
            lines.add(String.format("XYZ  %.1f / %.1f / %.1f",
                    mc.player.getX(), mc.player.getY(), mc.player.getZ()));
        }
        if (ModuleManager.enabled("FPS & Ping Display")) {
            int ping = -1;
            if (mc.getNetworkHandler() != null) {
                PlayerListEntry entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
                if (entry != null) ping = entry.getLatency();
            }
            lines.add("FPS  " + mc.getCurrentFps() + "   PING  " + (ping < 0 ? "--" : ping + "ms"));
        }

        int lineY = 34;
        for (String line : lines) {
            drawPanelText(ctx, mc, line, 8, lineY);
            lineY += 16;
        }

        if (ModuleManager.enabled("Keystrokes HUD")) {
            drawPanelText(ctx, mc, "W", mc.getWindow().getScaledWidth() - 42, 70);
            drawPanelText(ctx, keyState(mc.options.forwardKey.isPressed()), mc.getWindow().getScaledWidth() - 42, 84);
            drawPanelText(ctx, keyState(mc.options.leftKey.isPressed()) + " " +
                    keyState(mc.options.backKey.isPressed()) + " " +
                    keyState(mc.options.rightKey.isPressed()), mc.getWindow().getScaledWidth() - 50, 98);
            drawPanelText(ctx, "J " + keyState(mc.options.jumpKey.isPressed()), mc.getWindow().getScaledWidth() - 50, 112);
        }

        if (ModuleManager.enabled("Armor Status HUD")) {
            int armorY = mc.getWindow().getScaledHeight() - 18;
            int armorX = 8;
            for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
                ItemStack stack = mc.player.getEquippedStack(slot);
                if (!stack.isEmpty()) {
                    ctx.drawItem(stack, armorX, armorY - 16);
                    if (stack.isDamageable()) {
                        int remaining = stack.getMaxDamage() - stack.getDamage();
                        ctx.drawText(mc.textRenderer, Integer.toString(remaining), armorX + 2, armorY, 0xFFFFFFFF, true);
                    }
                }
                armorX += 20;
            }
        }
    }

    private static String keyState(boolean pressed) { return pressed ? "■" : "□"; }

    private static void drawPanelText(DrawContext ctx, MinecraftClient mc, String text, int x, int y) {
        int w = mc.textRenderer.getWidth(text);
        ctx.fill(x - 4, y - 3, x + w + 4, y + 11, 0xAA0D1510);
        ctx.drawText(mc.textRenderer, Text.literal(text), x, y, 0xFFEAF2EC, false);
    }
}
