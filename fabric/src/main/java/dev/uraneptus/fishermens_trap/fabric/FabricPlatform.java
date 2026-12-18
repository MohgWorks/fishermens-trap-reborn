package dev.uraneptus.fishermens_trap.fabric;

import dev.uraneptus.fishermens_trap.platform.FTPlatform;
import net.fabricmc.loader.api.FabricLoader;

public class FabricPlatform implements FTPlatform {
    @Override
    public boolean isDevEnvironment() {
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }
}
