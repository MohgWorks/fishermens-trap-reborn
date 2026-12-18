package dev.uraneptus.fishermens_trap;

import com.mojang.logging.LogUtils;
import dev.uraneptus.fishermens_trap.platform.FTPlatform;
import java.nio.file.Path;
import java.util.ServiceLoader;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;

public final class FishermensTrap {
    public static final String MOD_ID = "fishermens_trap";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final FTPlatform PLATFORM = ServiceLoader.load(FTPlatform.class, FishermensTrap.class.getClassLoader())
            .findFirst().orElseThrow(() -> new IllegalStateException("No FTPlatform service found"));

    private FishermensTrap() {}

    public static Identifier modPrefix(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public static void init(Path configDir) {
        FTConfig.load(configDir.resolve(MOD_ID + "-common.json"));
    }
}
