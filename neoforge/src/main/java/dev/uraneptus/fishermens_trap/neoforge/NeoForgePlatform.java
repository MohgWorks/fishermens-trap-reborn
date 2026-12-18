package dev.uraneptus.fishermens_trap.neoforge;

import dev.uraneptus.fishermens_trap.platform.FTPlatform;
import net.neoforged.fml.loading.FMLEnvironment;

public class NeoForgePlatform implements FTPlatform {
    @Override
    public boolean isDevEnvironment() {
        return !FMLEnvironment.isProduction();
    }
}
