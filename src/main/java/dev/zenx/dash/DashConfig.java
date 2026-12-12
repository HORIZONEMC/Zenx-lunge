
package dev.zenx.dash;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class DashConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance()
            .getConfigDir().resolve("zenx-dash.json");

    private static Settings settings = new Settings();

    public static Settings get() {
        return settings;
    }

    public static void load() {
        if (Files.exists(FILE)) {
            try {
                Settings loaded = GSON.fromJson(
                        Files.readString(FILE), Settings.class);
                if (loaded != null) settings = loaded;
            } catch (Exception e) {
                settings = new Settings();
            }
        }
        settings.sanitize();
        save();
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(settings));
        } catch (IOException e) {
            System.err.println("[ZenX Dash] Config save failed: " + e.getMessage());
        }
    }

    public static final class Settings {
        public double strength = 1.5;
        public double verticalBoost = 0.12;
        public int cooldownMs = 500;

        private void sanitize() {
            strength = Math.max(0.1, Math.min(4.0, strength));
            verticalBoost = Math.max(0.0, Math.min(1.5, verticalBoost));
            cooldownMs = Math.max(100, Math.min(5000, cooldownMs));
        }
    }
  }
