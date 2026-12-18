package dev.uraneptus.fishermens_trap;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/** JSON config in config/fishermens_trap-common.json. */
public final class FTConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static FTConfig instance = new FTConfig();

    /** Fewest ticks between catches (20 ticks = 1 second). Must be below maxTicksToFish. */
    public int minTicksToFish = 4800;
    /** Most ticks between catches. */
    public int maxTicksToFish = 8000;
    /** Chance (0 to 1) to catch a live fish in a bucket when a water bucket is in the trap. */
    public double fishBucketChance = 0.15;
    /** Let catches stack in the trap's slots instead of one item per slot. */
    public boolean fullStackCatch = false;

    public static FTConfig get() {
        return instance;
    }

    public static void load(Path file) {
        try {
            if (Files.isRegularFile(file)) {
                try (Reader reader = Files.newBufferedReader(file)) {
                    FTConfig loaded = GSON.fromJson(reader, FTConfig.class);
                    if (loaded != null) instance = loaded;
                }
            }
            Files.createDirectories(file.getParent());
            try (Writer writer = Files.newBufferedWriter(file)) {
                GSON.toJson(instance, writer);
            }
        } catch (Exception e) {
            FishermensTrap.LOGGER.error("[Fishermen's Trap] Could not read or write {}, using defaults", file, e);
        }
    }
}
