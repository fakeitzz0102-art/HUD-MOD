package dev.fakeitzz.utils.client.gui;

import dev.fakeitzz.utils.client.module.ModModule;
import dev.fakeitzz.utils.client.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public final class ClickGuiScreen extends Screen {
    private static final int PANEL_W = 310;
    private static final int ROW_H = 25;
    private int panelX, panelY;
    private final List<ModModule> modules = new ArrayList<>();

    public ClickGuiScreen() {
        super(Text.literal("FAKEITZZ UTILS"));
        modules.addAll(ModuleManager.all());
    }

    @Override
    protected void init() {
        panelX = (width - PANEL_W) / 2;
        panelY = Math.max(20, (height - 360) / 2);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        int panelH = 52 + modules.size() * ROW_H;
        ctx.fill(panelX, panelY, panelX + PANEL_W, panelY + panelH, 0xEE101713);
        ctx.fill(panelX, panelY, panelX + PANEL_W, panelY + 3, 0xFF65D68A);
        ctx.drawText(textRenderer, "FAKEITZZ UTILS", panelX + 14, panelY + 12, 0xFFFFFFFF, false);
        ctx.drawText(textRenderer, "CLIENT MODULES  /  1.21.5", panelX + 14, panelY + 29, 0xFF9BAAA0, false);

        int y = panelY + 48;
        for (ModModule module : modules) {
            boolean hover = mouseX >= panelX + 8 && mouseX <= panelX + PANEL_W - 8
                    && mouseY >= y && mouseY < y + ROW_H;
            ctx.fill(panelX + 8, y, panelX + PANEL_W - 8, y + ROW_H - 2,
                    hover ? 0xFF26372D : 0xFF19231D);
            ctx.drawText(textRenderer, module.name(), panelX + 16, y + 7, 0xFFEAF2EC, false);
            String state = module.enabled() ? "ON" : "OFF";
            int color = module.enabled() ? 0xFF77E39B : 0xFF87928A;
            ctx.drawText(textRenderer, state, panelX + PANEL_W - 42, y + 7, color, false);
            y += ROW_H;
        }
        ctx.drawText(textRenderer, "Click a module to toggle  •  ESC to close",
                panelX + 10, panelY + panelH + 7, 0xFF9BAAA0, false);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int y = panelY + 48;
            for (ModModule module : modules) {
                if (mouseX >= panelX + 8 && mouseX <= panelX + PANEL_W - 8
                        && mouseY >= y && mouseY < y + ROW_H) {
                    ModuleManager.toggle(module.name());
                    return true;
                }
                y += ROW_H;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() { return false; }
}
