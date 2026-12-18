package dev.uraneptus.fishermens_trap.common.blocks.container;

import dev.uraneptus.fishermens_trap.FishermensTrap;
import dev.uraneptus.fishermens_trap.common.tags.FTTags;
import net.minecraft.resources.Identifier;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class FishtrapBaitSlot extends Slot {
    public static final Identifier BAIT_ICON = FishermensTrap.modPrefix("container/slot/fishtrap_bait");

    public FishtrapBaitSlot(Container container, int slot, int x, int y) {
        super(container, slot, x, y, Section.CONTAINER);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return stack.is(FTTags.FISH_BAIT);
    }

    @Override
    public Identifier getNoItemIcon() {
        return BAIT_ICON;
    }
}
