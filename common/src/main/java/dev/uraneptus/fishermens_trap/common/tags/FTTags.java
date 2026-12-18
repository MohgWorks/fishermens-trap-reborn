package dev.uraneptus.fishermens_trap.common.tags;

import dev.uraneptus.fishermens_trap.FishermensTrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;

public final class FTTags {
    public static final TagKey<Item> FISH_BAIT = TagKey.create(Registries.ITEM, FishermensTrap.modPrefix("fish_baits"));
    public static final TagKey<Biome> CAN_FISHTRAP_FISH = TagKey.create(Registries.BIOME, FishermensTrap.modPrefix("can_fishtrap_fish"));

    private FTTags() {}
}
