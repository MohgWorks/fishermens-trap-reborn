package dev.uraneptus.fishermens_trap.common.blocks;

import dev.uraneptus.fishermens_trap.FTConfig;
import dev.uraneptus.fishermens_trap.FishermensTrap;
import dev.uraneptus.fishermens_trap.common.FTRegistries;
import dev.uraneptus.fishermens_trap.common.blocks.container.FishtrapMenu;
import dev.uraneptus.fishermens_trap.common.tags.FTTags;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

public class FishtrapBlockEntity extends RandomizableContainerBlockEntity {
    public static final Component FISHTRAP_NAME = Component.translatable("fishermens_trap.container.fishtrap");
    public static final int SIZE = 10;
    private NonNullList<ItemStack> items = NonNullList.withSize(SIZE, ItemStack.EMPTY);
    private int tickCounter = 0;
    private int nextCatchAt = -1;

    public FishtrapBlockEntity(BlockPos pos, BlockState state) {
        super(FTRegistries.FISHTRAP_BE.get(), pos, state);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        if (!this.trySaveLootTable(output)) {
            ContainerHelper.saveAllItems(output, this.items);
        }
        output.putInt("tickCounter", this.tickCounter);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.items = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
        if (!this.tryLoadLootTable(input)) {
            ContainerHelper.loadAllItems(input, this.items);
        }
        this.tickCounter = input.getIntOr("tickCounter", 0);
    }

    @Override
    public int getContainerSize() {
        return SIZE;
    }

    @Override
    protected Component getDefaultName() {
        return FISHTRAP_NAME;
    }

    @Override
    protected NonNullList<ItemStack> getItems() {
        return this.items;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> items) {
        this.items = items;
    }

    @Override
    protected AbstractContainerMenu createMenu(int containerId, Inventory inventory) {
        return new FishtrapMenu(containerId, inventory, ContainerLevelAccess.create(this.level, this.worldPosition), this);
    }

    private static int minTicks() {
        return FishermensTrap.PLATFORM.isDevEnvironment() ? 48 : FTConfig.get().minTicksToFish;
    }

    private static int maxTicks() {
        return FishermensTrap.PLATFORM.isDevEnvironment() ? 80 : FTConfig.get().maxTicksToFish;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, FishtrapBlockEntity trap) {
        int min = minTicks();
        int max = maxTicks();
        if (max <= min) {
            if (trap.tickCounter == 0) {
                FishermensTrap.LOGGER.error("[Fishermen's Trap] minTicksToFish must be below maxTicksToFish");
            }
            trap.tickCounter = 1;
            return;
        }
        RandomSource random = level.getRandom();
        if (trap.nextCatchAt < 0) {
            trap.nextCatchAt = random.nextIntBetweenInclusive(min, max);
        }
        if (++trap.tickCounter < trap.nextCatchAt) {
            if (trap.tickCounter % 200 == 0) trap.setChanged();
            return;
        }
        trap.tickCounter = 0;
        trap.nextCatchAt = random.nextIntBetweenInclusive(min, max);
        if (!(level instanceof ServerLevel serverLevel) || !isValidFishingLocation(level, pos)) {
            return;
        }

        ItemStack bait = trap.getItem(0);
        LootParams params = new LootParams.Builder(serverLevel)
                .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pos))
                .withParameter(LootContextParams.TOOL, new ItemStack(Items.FISHING_ROD))
                .create(LootContextParamSets.FISHING);

        LootTable table;
        if (!bait.isEmpty() && bait.is(FTTags.FISH_BAIT)) {
            Identifier baitId = BuiltInRegistries.ITEM.getKey(bait.getItem());
            Identifier tableId = FishermensTrap.modPrefix("gameplay/fishtrap_fishing/" + baitId.getNamespace() + "/" + baitId.getPath());
            table = serverLevel.getServer().reloadableRegistries().getLootTable(ResourceKey.create(Registries.LOOT_TABLE, tableId));
        } else {
            table = serverLevel.getServer().reloadableRegistries().getLootTable(BuiltInLootTables.FISHING_JUNK);
        }

        List<ItemStack> catches = table.getRandomItems(params);
        // Farmer's Delight fish slices are tagged as raw fish; the trap shouldn't catch those.
        catches.removeIf(stack -> BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath().contains("_slice"));
        FishtrapFillingBehavior.handleItemInsertion(trap, catches, bait, random);
        trap.setChanged();
    }

    private static boolean isValidFishingLocation(Level level, BlockPos pos) {
        if (!level.getBlockState(pos).getFluidState().is(FluidTags.WATER)) {
            return false;
        }
        if (!level.getBiome(pos).is(FTTags.CAN_FISHTRAP_FISH)) {
            return false;
        }
        for (Direction direction : Direction.values()) {
            if (level.getFluidState(pos.relative(direction)).is(FluidTags.WATER)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return slot == 0 ? stack.is(FTTags.FISH_BAIT) : stack.is(Items.WATER_BUCKET);
    }

    @Override
    public boolean canTakeItem(Container target, int slot, ItemStack stack) {
        return slot != 0 && !stack.is(Items.WATER_BUCKET);
    }
}
