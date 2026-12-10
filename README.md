# Wild Nature — crocodile milestone

Wild Nature is a Minecraft Java 1.20.1 Forge wildlife mod.

## Current crocodile build

- User's revised Blockbench model: 173 geometry cubes, including 10 rotated details.
- User-supplied 256×256 `kro.webp` texture is used without changing its pixel colours; the game copy is a PNG conversion.
- The model renders at 0.7465 scale, making its length 6 Minecraft blocks.
- Separate lower jaw and upper head bones; the jaw opens and snaps shut during the bite.
- GeckoLib animations: idle, water idle, walk, swim and attack.
- Walking animates diagonal leg pairs and the three-part tail.
- Swimming uses a smooth aquatic move controller, amphibious navigation, paddling legs and a wave-like tail.
- Land movement speed attribute: 0.27; melee pursuit speed modifier: 1.24.
- Prey targeting for nearby animals; retaliates when attacked.
- Swamp and mangrove-swamp natural spawning.
- Creative-mode spawn egg and `/summon wildnature:crocodile` support.

## Model / animation asset layout

- `src/main/resources/assets/wildnature/geo/crocodile.geo.json` — GeckoLib geometry.
- `src/main/resources/assets/wildnature/animations/crocodile.animation.json` — animation tracks.
- `src/main/resources/assets/wildnature/textures/entity/crocodile.png` — in-game texture.
- `src/main/java/com/makarkondrayenkosalym/wildnature/entity/CrocodileEntity.java` — AI, aquatic movement and animation state selection.
- `src/main/java/com/makarkondrayenkosalym/wildnature/client/CrocodileRenderer.java` — render scale.
- `src/main/java/com/makarkondrayenkosalym/wildnature/registry/ModEntities.java` — hitbox dimensions.
- `assets/crocodile.geo.json.gz.b64`, `assets/crocodile.animation.json.gz.b64`, `assets/kro.webp.b64` — source asset payloads expanded by the build workflow.

The custom build workflow expands the asset payloads before Gradle compilation. The original, editable Blockbench project with the supplied texture embedded is included in the exported source archive `wildnature-crocodile-updated-source.zip`.

## Build requirements

- Minecraft 1.20.1
- Forge 47.2.x
- Java 17
- GeckoLib Forge for Minecraft 1.20.1 (4.7.1 or compatible 4.x)

Build with Gradle 8.8:

```bash
gradle build --no-daemon
```

The resource pack metadata uses `pack_format: 15` for Minecraft 1.20.1.

## Test in game

1. Install Forge 1.20.1 and GeckoLib 4 for Minecraft 1.20.1.
2. Remove older Wild Nature jars from the mods folder and install only the latest jar.
3. Create a world with cheats enabled.
4. Run `/summon wildnature:crocodile` or use the crocodile spawn egg.
5. Test it on flat ground, in shallow water and in deeper water.
6. Trigger the bite on a nearby animal and check that the lower jaw moves independently.

## Remaining verification / known limitations

- The latest source compiled successfully with Java 17 / Gradle 8.8 and the JAR archive, resource JSON, PNG and metadata were checked.
- The build has **not** been launched inside a live Minecraft client in this environment. In-game scale, bone orientation, animation transitions and real swimming pathing still need visual testing.
- Ambient / hurt / death sounds still temporarily use vanilla turtle sounds; unique crocodile audio has not been added.
- If the model faces the wrong direction or the jaw rotates upward instead of downward, adjust the bone rotations in `crocodile.animation.json` and rebuild.
