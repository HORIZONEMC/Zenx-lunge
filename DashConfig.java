package dev.zenx.dash;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class DashConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("zenx-dash.json");
    private static Settings settings = new Settings();

    private DashConfig() {}

    public static Settings get() {
        return settings;
    }

    public static void load() {
        if (Files.exists(FILE)) {
            try {
                Settings loaded = GSON.fromJson(Files.readString(FILE), Settings.class);
                if (loaded != null) settings = loaded;
            } catch (Exception ignored) {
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
            System.err.println("[ZenX Dash] Could not save config: " + e.getMessage());
        }
    }

    public static final class Settings {
        public double strength = 1.5;
        public double verticalBoost = 0.12;
        public int cooldownMs = 500;

        private void sanitize() {
            strength = clamp(strength, 0.1, 4.0);
            verticalBoost = clamp(verticalBoost, 0.0, 1.5);
            cooldownMs = Math.max(100, Math.min(5000, cooldownMs));
        }

        private static double clamp(double value, double min, double max) {
            if (Double.isNaN(value) || Double.isInfinite(value)) return min;
            return Math.max(min, Math.min(max, value));
        }
    }
}
