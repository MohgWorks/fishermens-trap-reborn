package dev.uraneptus.fishermens_trap.neoforge;

import dev.uraneptus.fishermens_trap.FishermensTrap;
import dev.uraneptus.fishermens_trap.common.FTRegistries;
import dev.uraneptus.fishermens_trap.common.blocks.FishtrapBlock;
import dev.uraneptus.fishermens_trap.common.blocks.FishtrapBlockEntity;
import dev.uraneptus.fishermens_trap.common.blocks.container.FishtrapMenu;
import java.util.Set;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(FishermensTrap.MOD_ID)
public class FishermensTrapNeoForge {
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FishermensTrap.MOD_ID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FishermensTrap.MOD_ID);
    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, FishermensTrap.MOD_ID);
    private static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, FishermensTrap.MOD_ID);

    public FishermensTrapNeoForge(IEventBus modBus) {
        FishermensTrap.init(FMLPaths.CONFIGDIR.get());

        DeferredBlock<FishtrapBlock> block = BLOCKS.registerBlock("fishtrap", FishtrapBlock::new, FTRegistries::blockProperties);
        DeferredItem<BlockItem> item = ITEMS.registerSimpleBlockItem(block);
        DeferredHolder<BlockEntityType<?>, BlockEntityType<FishtrapBlockEntity>> beType = BLOCK_ENTITIES.register("fishtrap_block_entity",
                () -> new BlockEntityType<>(FishtrapBlockEntity::new, Set.of(block.get())));
        DeferredHolder<MenuType<?>, MenuType<FishtrapMenu>> menuType = MENUS.register("fishtrap_menu",
                () -> new MenuType<>(FishtrapMenu::new, FeatureFlags.VANILLA_SET));

        FTRegistries.FISHTRAP_BLOCK = block;
        FTRegistries.FISHTRAP_ITEM = item;
        FTRegistries.FISHTRAP_BE = beType;
        FTRegistries.FISHTRAP_MENU = menuType;

        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        BLOCK_ENTITIES.register(modBus);
        MENUS.register(modBus);

        modBus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey().equals(CreativeModeTabs.FUNCTIONAL_BLOCKS)) {
                event.accept(item.get());
            }
        });
    }
}
