# Store page text (same on Modrinth and CurseForge)

**Title:** Fishermen's Trap Reborn

**Summary:** A fish trap that fishes while you're busy. Uraneptus's Fishermen's Trap, ported to 26.4.

**Categories:** Food, Utility, Technology (CurseForge: Food, Farming, Utility & QoL)

**Loaders:** Fabric, Quilt (through Fabric), NeoForge
**Versions:** 26.4, 26.4.1
**Environment (Modrinth):** Required on client and server.
**Dependencies:** Fabric API (required on Fabric).
**License:** MIT

---

## Description

Fishing is relaxing until you need forty cod. **Fishermen's Trap Reborn** adds a simple fish trap: drop it in the water, toss in some bait, and go do something else.

*(gallery screenshot here)*

### How it works

1. Craft a **Fish Trap** from sticks and string.
2. Place it in water: a river, ocean, beach or swamp.
3. Put **bait** in the top slot: bread, golden carrots, beetroot, sweet berries or melon slices.
4. Come back later. Every few minutes the trap catches a fish and eats one bait.

No bait means only junk. Put a **water bucket** in the trap and you might catch a live fish in it. Hoppers work for bait in and fish out, so it slots right into a food farm.

### For pack makers

Bait, catches and biomes are all data: the `fishermens_trap:fish_baits` item tag, one loot table per bait, and the `fishermens_trap:can_fishtrap_fish` biome tag. A config file sets the catch time, bucket chance and stacking.

### Requirements

- Minecraft 26.4 or 26.4.1
- Fabric Loader + Fabric API, or NeoForge

### FAQ

**Client or server?** Both.

**Is this the original mod?** No. It's a port by MohgWorks of Uraneptus's mod, which stopped updating at 1.21.1. The original code is Uraneptus's and the idea and textures are toomanykitkats's, shared under MIT. This port isn't made or endorsed by them.

**Can I use it in my modpack?** Yes.

### License and credits

MIT. Original mod by Uraneptus, idea and textures by toomanykitkats. Port by MohgWorks.
