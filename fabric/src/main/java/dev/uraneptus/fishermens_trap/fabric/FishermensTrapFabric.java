package dev.uraneptus.fishermens_trap.fabric;

import dev.uraneptus.fishermens_trap.FishermensTrap;
import dev.uraneptus.fishermens_trap.common.FTRegistries;
import dev.uraneptus.fishermens_trap.common.blocks.FishtrapBlock;
import dev.uraneptus.fishermens_trap.common.blocks.FishtrapBlockEntity;
import dev.uraneptus.fishermens_trap.common.blocks.container.FishtrapMenu;
import java.util.Set;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class FishermensTrapFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        FishermensTrap.init(FabricLoader.getInstance().getConfigDir());

        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, FishermensTrap.modPrefix("fishtrap"));
        FishtrapBlock block = Registry.register(BuiltInRegistries.BLOCK, blockKey, new FishtrapBlock(FTRegistries.blockProperties().setId(blockKey)));
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, FishermensTrap.modPrefix("fishtrap"));
        BlockItem item = Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix()));
        BlockEntityType<FishtrapBlockEntity> beType = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, FishermensTrap.modPrefix("fishtrap_block_entity"),
                new BlockEntityType<>(FishtrapBlockEntity::new, Set.of(block)));
        MenuType<FishtrapMenu> menuType = Registry.register(BuiltInRegistries.MENU, FishermensTrap.modPrefix("fishtrap_menu"),
                new MenuType<>(FishtrapMenu::new, FeatureFlags.VANILLA_SET));

        FTRegistries.FISHTRAP_BLOCK = () -> block;
        FTRegistries.FISHTRAP_ITEM = () -> item;
        FTRegistries.FISHTRAP_BE = () -> beType;
        FTRegistries.FISHTRAP_MENU = () -> menuType;

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> output.accept(item));
    }
}
