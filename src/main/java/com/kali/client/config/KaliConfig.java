package com.kali.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.kali.client.module.ModuleManager;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.*;

public final class KaliConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("kali-client.json");

    private KaliConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) return;
        try {
            JsonObject root = GSON.fromJson(Files.readString(FILE), JsonObject.class);
            if (root == null || !root.has("modules")) return;
            JsonObject modules = root.getAsJsonObject("modules");
            for (var module : ModuleManager.all()) {
                if (modules.has(module.name())) module.setEnabled(modules.get(module.name()).getAsBoolean());
            }
        } catch (Exception exception) {
            System.err.println("[KALI] Could not load config: " + exception.getMessage());
        }
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            JsonObject root = new JsonObject();
            JsonObject modules = new JsonObject();
            for (var module : ModuleManager.all()) modules.addProperty(module.name(), module.enabled());
            root.add("modules", modules);
            Files.writeString(FILE, GSON.toJson(root), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException exception) {
            System.err.println("[KALI] Could not save config: " + exception.getMessage());
        }
    }
}
