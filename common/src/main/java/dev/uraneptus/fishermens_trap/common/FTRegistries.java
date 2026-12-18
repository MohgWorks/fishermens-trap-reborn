package dev.uraneptus.fishermens_trap.common;

import dev.uraneptus.fishermens_trap.common.blocks.FishtrapBlock;
import dev.uraneptus.fishermens_trap.common.blocks.FishtrapBlockEntity;
import dev.uraneptus.fishermens_trap.common.blocks.container.FishtrapMenu;
import java.util.function.Supplier;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

/** Filled in by each loader's registration code. */
public final class FTRegistries {
    public static Supplier<FishtrapBlock> FISHTRAP_BLOCK;
    public static Supplier<BlockItem> FISHTRAP_ITEM;
    public static Supplier<BlockEntityType<FishtrapBlockEntity>> FISHTRAP_BE;
    public static Supplier<MenuType<FishtrapMenu>> FISHTRAP_MENU;

    public static BlockBehaviour.Properties blockProperties() {
        return BlockBehaviour.Properties.of().sound(BlockSoundSets.WOOL).mapColor(MapColor.COLOR_BROWN).noOcclusion().pushReaction(PushReaction.POPPED);
    }

    private FTRegistries() {}
}
