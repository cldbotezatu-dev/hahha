package dev.quiet.hud;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class QuietHudConfig {
    private static final Path FILE = FabricLoader.getInstance()
            .getConfigDir().resolve("quiet-hud.properties");

    public static boolean hideSelectedSlot = true;
    public static boolean hideHeldItemName = true;

    private QuietHudConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }

        Properties properties = new Properties();
        try (InputStream in = Files.newInputStream(FILE)) {
            properties.load(in);
            hideSelectedSlot = Boolean.parseBoolean(
                    properties.getProperty("hideSelectedSlot", "true"));
            hideHeldItemName = Boolean.parseBoolean(
                    properties.getProperty("hideHeldItemName", "true"));
        } catch (IOException exception) {
            System.err.println("[Quiet HUD] Could not read config: " + exception.getMessage());
        }
    }

    public static void save() {
        Properties properties = new Properties();
        properties.setProperty("hideSelectedSlot", Boolean.toString(hideSelectedSlot));
        properties.setProperty("hideHeldItemName", Boolean.toString(hideHeldItemName));

        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) {
                properties.store(out, "Quiet HUD settings");
            }
        } catch (IOException exception) {
            System.err.println("[Quiet HUD] Could not save config: " + exception.getMessage());
        }
    }
}
