package dev.aetheris.config;

import com.google.gson.*;
import dev.aetheris.module.Module;
import dev.aetheris.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File FILE = new File(MinecraftClient.getInstance().runDirectory, "config/aetheris-1.16.5.json");

    public static void save() {
        try {
            FILE.getParentFile().mkdirs();
            JsonObject root = new JsonObject();
            for (Module m : ModuleManager.getModules()) {
                JsonObject obj = new JsonObject();
                obj.addProperty("enabled", m.isEnabled());
                obj.addProperty("key", m.getKeyCode());
                root.add(m.getName(), obj);
            }
            try (FileWriter fw = new FileWriter(FILE)) {
                GSON.toJson(root, fw);
            }
        } catch (Exception ignored) {}
    }

    public static void load() {
        try {
            if (!FILE.exists()) return;
            String raw = new String(Files.readAllBytes(FILE.toPath()));
            JsonObject root = new JsonParser().parse(raw).getAsJsonObject();
            for (Module m : ModuleManager.getModules()) {
                if (root.has(m.getName())) {
                    JsonObject obj = root.getAsJsonObject(m.getName());
                    m.setEnabled(obj.get("enabled").getAsBoolean());
                    m.setKeyCode(obj.get("key").getAsInt());
                }
            }
        } catch (Exception ignored) {}
    }
}
