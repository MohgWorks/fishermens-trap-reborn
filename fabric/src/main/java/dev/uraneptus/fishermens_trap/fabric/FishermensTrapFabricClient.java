package dev.uraneptus.fishermens_trap.fabric;

import dev.uraneptus.fishermens_trap.client.FishtrapScreen;
import dev.uraneptus.fishermens_trap.common.FTRegistries;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.WritableRegistry;

public class FishermensTrapFabricClient implements ClientModInitializer {
    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void onInitializeClient() {
        MenuScreens.register((WritableRegistry) BuiltInClientRegistries.MENU_SCREEN, FTRegistries.FISHTRAP_MENU.get(), FishtrapScreen::new);
    }
}
