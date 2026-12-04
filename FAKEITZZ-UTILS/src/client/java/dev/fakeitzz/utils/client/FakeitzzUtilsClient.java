package dev.fakeitzz.utils.client;

import dev.fakeitzz.utils.FakeitzzUtils;
import dev.fakeitzz.utils.client.gui.ClickGuiScreen;
import dev.fakeitzz.utils.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class FakeitzzUtilsClient implements ClientModInitializer {
    private static KeyBinding clickGuiKey;
    private static KeyBinding zoomKey;
    private static KeyBinding freecamKey;
    private static KeyBinding fullbrightKey;
    private static KeyBinding sprintKey;
    private static KeyBinding sneakKey;

    private double previousGamma = 1.0;
    private boolean gammaCaptured = false;

    @Override
    public void onInitializeClient() {
        ModuleManager.init();

        clickGuiKey = register("click_gui", GLFW.GLFW_KEY_RIGHT_SHIFT);
        zoomKey = register("zoom", GLFW.GLFW_KEY_C);
        freecamKey = register("freecam", GLFW.GLFW_KEY_F6);
        fullbrightKey = register("fullbright", GLFW.GLFW_KEY_F7);
        sprintKey = register("toggle_sprint", GLFW.GLFW_KEY_F8);
        sneakKey = register("toggle_sneak", GLFW.GLFW_KEY_F9);

        ClientTickEvents.END_CLIENT_TICK.register(client -> tick(client));
        HudRenderCallback.EVENT.register((drawContext, tickCounter) ->
                HudRenderer.render(drawContext, MinecraftClient.getInstance()));

        System.out.println("[FAKEITZZ UTILS] loaded");
    }

    private KeyBinding register(String name, int key) {
        return KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.fakeitzz_utils." + name,
                InputUtil.Type.KEYSYM,
                key,
                "category.fakeitzz_utils"
        ));
    }

    private void tick(MinecraftClient client) {
        if (client.player == null || client.options == null) return;

        while (clickGuiKey.wasPressed()) client.setScreen(new ClickGuiScreen());
        while (freecamKey.wasPressed()) ModuleManager.toggle("Freecam");
        while (fullbrightKey.wasPressed()) ModuleManager.toggle("Fullbright");
        while (sprintKey.wasPressed()) ModuleManager.toggle("Toggle Sprint");
        while (sneakKey.wasPressed()) ModuleManager.toggle("Toggle Sneak");

        boolean zoom = zoomKey.isPressed();
        if (zoom) {
            if (!ZoomState.active) {
                ZoomState.originalFov = client.options.getFov().getValue();
                ZoomState.active = true;
            }
            client.options.getFov().setValue(Math.max(15, ZoomState.originalFov * 0.25));
        } else if (ZoomState.active) {
            client.options.getFov().setValue(ZoomState.originalFov);
            ZoomState.active = false;
        }

        if (ModuleManager.enabled("Fullbright")) {
            if (!gammaCaptured) {
                previousGamma = client.options.getGamma().getValue();
                gammaCaptured = true;
            }
            client.options.getGamma().setValue(16.0);
        } else if (gammaCaptured) {
            client.options.getGamma().setValue(previousGamma);
            gammaCaptured = false;
        }

        if (ModuleManager.enabled("Toggle Sprint")) client.player.setSprinting(true);
        if (ModuleManager.enabled("Toggle Sneak")) client.options.sneakKey.setPressed(true);
        else client.options.sneakKey.setPressed(false);
    }

    public static final class ZoomState {
        public static boolean active = false;
        public static double originalFov = 70.0;
    }
}
