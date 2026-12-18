package dev.uraneptus.fishermens_trap.neoforge;

import dev.uraneptus.fishermens_trap.FishermensTrap;
import dev.uraneptus.fishermens_trap.client.FishtrapScreen;
import dev.uraneptus.fishermens_trap.common.blocks.container.FishtrapMenu;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(value = FishermensTrap.MOD_ID, dist = Dist.CLIENT)
public class FishermensTrapNeoForgeClient {
    private static final DeferredRegister<MenuScreens.ScreenConstructor<?, ?>> SCREENS = DeferredRegister.create(ClientRegistries.MENU_SCREEN, FishermensTrap.MOD_ID);

    public FishermensTrapNeoForgeClient(IEventBus modBus) {
        // Screen ids match the menu type id, which is how vanilla looks them up.
        SCREENS.register("fishtrap_menu", () -> (MenuScreens.ScreenConstructor<FishtrapMenu, FishtrapScreen>) FishtrapScreen::new);
        SCREENS.register(modBus);
    }
}
