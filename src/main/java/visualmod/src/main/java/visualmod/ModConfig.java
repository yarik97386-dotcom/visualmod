package visualmod;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("visualmod.json");
    public static ModConfig INSTANCE = new ModConfig();

    public float fogDistance = 0.5f;
    public float fogR = 0.7f, fogG = 0.8f, fogB = 1.0f;
    public float skySpeed = 0.3f;
    public float hudScale = 1.0f;
    public float guiScale = 1.0f;
    public float aspectRatio = 16f / 9f;

    public static void load() {
        try {
            if (Files.exists(FILE)) INSTANCE = GSON.fromJson(Files.readString(FILE), ModConfig.class);
        } catch (Exception e) { INSTANCE = new ModConfig(); }
    }

    public static void save() {
        try { Files.writeString(FILE, GSON.toJson(INSTANCE)); } catch (Exception ignored) {}
    }
}
