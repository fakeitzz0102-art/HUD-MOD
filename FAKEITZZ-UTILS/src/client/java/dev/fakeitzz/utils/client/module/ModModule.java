package dev.fakeitzz.utils.client.module;

public final class ModModule {
    private final String name;
    private final String description;
    private boolean enabled;

    public ModModule(String name, String description, boolean enabled) {
        this.name = name;
        this.description = description;
        this.enabled = enabled;
    }

    public String name() { return name; }
    public String description() { return description; }
    public boolean enabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public void toggle() { this.enabled = !this.enabled; }
}
