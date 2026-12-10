# Wild Nature — Crocodile milestone

Wild Nature is a Minecraft Java 1.20.1 Forge wildlife mod.

## Current playable milestone
- One custom GeckoLib crocodile entity.
- Custom crocodile geometry, texture atlas and separate idle, walk, swim and attack animations.
- Amphibious navigation with land movement and swimming.
- Prey targeting for nearby animals; retaliates when attacked.
- Swamp and mangrove-swamp natural spawning.
- Creative-mode spawn egg and /summon support.

## Build requirements
- Minecraft 1.20.1
- Forge 47.2.0
- Java 17
- GeckoLib Forge 1.20.1 (4.7.1 or compatible 4.x)

Build with Gradle 8.8:
```bash
gradle build --no-daemon
```

The first milestone intentionally registers only the crocodile. Other planned species are not registered until they have their own models, textures, animation sets and behavior, so placeholder assets cannot appear as broken entities.

## Test in game
1. Install Forge 1.20.1 and GeckoLib 4 for Minecraft 1.20.1.
2. Put the built Wild Nature jar into the mods folder.
3. Create a world with cheats enabled.
4. Run `/summon wildnature:crocodile` or use the crocodile spawn egg.
5. Test it in a swamp, river and on land.
