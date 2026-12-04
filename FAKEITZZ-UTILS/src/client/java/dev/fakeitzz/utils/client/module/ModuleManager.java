package dev.fakeitzz.utils.client.module;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public final class ModuleManager {
    private static final Map<String, ModModule> MODULES = new LinkedHashMap<>();
    private static final Path CONFIG = Path.of("config", "fakeitzz-utils.properties");

    private ModuleManager() {}

    public static void init() {
        add("Freecam", "Detach the camera from the player (controller pending).", false);
        add("Shulker Box Tooltip", "Preview shulker contents on hover (renderer pending).", true);
        add("Zoom", "Hold C to zoom in.", true);
        add("Coordinates HUD", "Show XYZ coordinates.", true);
        add("Keystrokes HUD", "Show movement and jump key states.", true);
        add("FPS & Ping Display", "Show FPS and server latency.", true);
        add("CPS Counter", "Count mouse clicks received by the GUI.", true);
        add("Armor Status HUD", "Show equipped armor durability.", true);
        add("Toggle Sprint", "Keep sprint enabled while active.", false);
        add("Toggle Sneak", "Keep sneak enabled while active.", false);
        add("Fullbright", "Raise gamma while active.", false);
        load();
    }

    private static void add(String name, String description, boolean enabled) {
        MODULES.put(name, new ModModule(name, description, enabled));
    }

    public static Collection<ModModule> all() { return Collections.unmodifiableCollection(MODULES.values()); }
    public static boolean enabled(String name) {
        ModModule module = MODULES.get(name);
        return module != null && module.enabled();
    }
    public static void toggle(String name) {
        ModModule module = MODULES.get(name);
        if (module != null) {
            module.toggle();
            save();
        }
    }
    public static void set(String name, boolean enabled) {
        ModModule module = MODULES.get(name);
        if (module != null) {
            module.setEnabled(enabled);
            save();
        }
    }
    private static void load() {
        Properties properties = new Properties();
        try {
            if (Files.exists(CONFIG)) {
                try (InputStream in = Files.newInputStream(CONFIG)) { properties.load(in); }
                for (ModModule module : MODULES.values()) {
                    String value = properties.getProperty(module.name());
                    if (value != null) module.setEnabled(Boolean.parseBoolean(value));
                }
            }
        } catch (IOException e) { System.err.println("Could not load FAKEITZZ UTILS config: " + e.getMessage()); }
    }
    public static void save() {
        Properties properties = new Properties();
        for (ModModule module : MODULES.values()) properties.setProperty(module.name(), Boolean.toString(module.enabled()));
        try {
            Files.createDirectories(CONFIG.getParent());
            try (OutputStream out = Files.newOutputStream(CONFIG)) {
                properties.store(out, "FAKEITZZ UTILS configuration");
            }
        } catch (IOException e) { System.err.println("Could not save FAKEITZZ UTILS config: " + e.getMessage()); }
    }
}
