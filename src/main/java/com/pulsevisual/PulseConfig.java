package com.pulsevisual.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public final class PulseConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path ROOT = FabricLoader.getInstance().getGameDir().resolve("pulse-visual");
    private static final Path CONFIG = ROOT.resolve("config.json");
    private static final Map<String, Boolean> ENABLED = new ConcurrentHashMap<>();
    private PulseConfig() {}
    public static boolean enabled(String id) { return ENABLED.getOrDefault(id, false); }
    public static void setEnabled(String id, boolean value) { ENABLED.put(id, value); save(); }
    public static void load() {
        try {
            Files.createDirectories(ROOT.resolve("profiles"));
            Files.createDirectories(ROOT.resolve("cosmetics"));
            if (!Files.exists(CONFIG)) { save(); return; }
            JsonObject root = GSON.fromJson(Files.readString(CONFIG), JsonObject.class);
            if (root != null && root.has("modules") && root.get("modules").isJsonObject())
                for (var e : root.getAsJsonObject("modules").entrySet())
                    if (e.getValue().isJsonPrimitive() && e.getValue().getAsJsonPrimitive().isBoolean())
                        ENABLED.put(e.getKey(), e.getValue().getAsBoolean());
        } catch (Exception e) { System.err.println("[pulse Visual] Config load failed: " + e.getMessage()); }
    }
    public static void save() {
        try {
            Files.createDirectories(ROOT);
            JsonObject root = new JsonObject(); root.addProperty("client", "pulse Visual");
            root.addProperty("version", "1.0.0"); JsonObject modules = new JsonObject();
            ENABLED.forEach(modules::addProperty); root.add("modules", modules);
            Files.writeString(CONFIG, GSON.toJson(root));
        } catch (IOException e) { System.err.println("[pulse Visual] Config save failed: " + e.getMessage()); }
    }
}

