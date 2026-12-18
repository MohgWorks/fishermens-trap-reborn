package dev.uraneptus.fishermens_trap.common.blocks.container;

import dev.uraneptus.fishermens_trap.FTConfig;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class FishtrapCollectSlot extends Slot {
    public FishtrapCollectSlot(Container container, int slot, int x, int y) {
        super(container, slot, x, y, Section.CONTAINER);
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        return FTConfig.get().fullStackCatch ? stack.getMaxStackSize() : 1;
    }
}
