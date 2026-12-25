package com.example.autofish;

import com.google.gson.Gson;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
    // 20 ticks = 1 second. A fish only stays on the hook for about 1-2 seconds.
    public static final int LOWEST = 2;
    public static final int HIGHEST = 18;

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("autofish.json");

    public boolean enabled = false;
    public boolean recast = true;
    public int minDelay = 4;
    public int maxDelay = 15;

    public static Config load() {
        try {
            if (Files.exists(FILE)) {
                Config c = new Gson().fromJson(Files.readString(FILE), Config.class);
                if (c != null) {
                    c.minDelay = Math.clamp(c.minDelay, LOWEST, HIGHEST);
                    c.maxDelay = Math.clamp(c.maxDelay, LOWEST, HIGHEST);
                    return c;
                }
            }
        } catch (IOException | RuntimeException e) {
            System.err.println("[AutoFish] Could not read config: " + e.getMessage());
        }
        return new Config();
    }

    public void save() {
        try {
            Files.writeString(FILE, new Gson().toJson(this));
        } catch (IOException e) {
            System.err.println("[AutoFish] Could not save config: " + e.getMessage());
        }
    }
}
