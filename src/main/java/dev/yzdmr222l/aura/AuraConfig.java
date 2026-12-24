package dev.yzdmr222l.aura;

import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class AuraConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("aura.properties");
    public static boolean enabled = true;
    public static int color = 0x55D6FF;
    public static float intensity = 1.0f;

    private AuraConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) { save(); return; }
        Properties p = new Properties();
        try (var in = Files.newInputStream(FILE)) {
            p.load(in);
            enabled = Boolean.parseBoolean(p.getProperty("enabled", "true"));
            color = Integer.parseInt(p.getProperty("color", "0x55D6FF").replace("0x", ""), 16);
            intensity = Math.max(0.5f, Math.min(2.5f, Float.parseFloat(p.getProperty("intensity", "1.0"))));
        } catch (Exception ignored) { enabled = true; color = 0x55D6FF; intensity = 1.0f; }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("enabled", Boolean.toString(enabled));
        p.setProperty("color", String.format("0x%06X", color & 0xFFFFFF));
        p.setProperty("intensity", Float.toString(intensity));
        try {
            Files.createDirectories(FILE.getParent());
            try (var out = Files.newOutputStream(FILE)) { p.store(out, "Aura client settings"); }
        } catch (IOException ignored) {}
    }
}
