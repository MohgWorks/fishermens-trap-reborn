# Fishermen's Trap Reborn (26.4 port)

A fish trap that catches fish on its own. Put it in water, add bait, come back later. For Minecraft 26.4 on **Fabric** and **NeoForge**.

This is a port by **MohgWorks** of Uraneptus's [Fishermen's Trap](https://modrinth.com/mod/fishermens-trap), which stopped updating at 1.21.1. The original code is by Uraneptus and the idea and textures by toomanykitkats, released under MIT (see `LICENSE`). This port is not affiliated with or endorsed by them.

## How it works

- Craft a **Fish Trap** from sticks and string and place it in water (rivers, oceans, beaches, swamps).
- Put bait in the top slot: bread, golden carrots, beetroot, sweet berries or melon slices. Every few minutes the trap catches a fish and uses one bait.
- No bait? It still catches, but only fishing junk.
- Put a water bucket in the trap and you may catch a live fish in it.
- Hoppers can feed bait and water buckets in and pull the catch out.
- Config in `config/fishermens_trap-common.json`: time between catches, bucket chance, whether catches stack.
- Bait and catch rules are data: tag `fishermens_trap:fish_baits`, loot tables under `fishermens_trap:gameplay/fishtrap_fishing/`, biome tag `fishermens_trap:can_fishtrap_fish`.

## Requirements

- Minecraft 26.4 or 26.4.1, Java 25
- Fabric: Fabric Loader 0.20.1+ and Fabric API
- NeoForge: 26.4.1.0-beta or newer
- Install on both the server and the client.

## Building

```
./gradlew build
```

## License

MIT, the same as the original mod.
