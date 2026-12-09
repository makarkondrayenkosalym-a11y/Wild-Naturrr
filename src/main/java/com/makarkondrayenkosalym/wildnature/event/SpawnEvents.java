package com.makarkondrayenkosalym.wildnature.event;

import com.makarkondrayenkosalym.wildnature.WildNature;
import com.makarkondrayenkosalym.wildnature.registry.ModEntities;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraftforge.event.world.BiomeLoadingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = WildNature.MOD_ID)
public final class SpawnEvents {
    @SubscribeEvent
    public static void onBiomeLoad(BiomeLoadingEvent event) {
        String biome = event.getName() == null ? "" : event.getName().getPath();

        if (biome.contains("river") || biome.contains("swamp") || biome.contains("mangrove")) {
            event.getSpawns().addSpawn(MobCategory.WATER_CREATURE,
                    new MobSpawnSettings.SpawnerData(ModEntities.CROCODILE.get(), 18, 1, 2));
            event.getSpawns().addSpawn(MobCategory.WATER_CREATURE,
                    new MobSpawnSettings.SpawnerData(ModEntities.OTTER.get(), 12, 1, 3));
            event.getSpawns().addSpawn(MobCategory.CREATURE,
                    new MobSpawnSettings.SpawnerData(ModEntities.BEAVER.get(), 10, 1, 2));
        }

        if (biome.contains("ocean")) {
            event.getSpawns().addSpawn(MobCategory.WATER_CREATURE,
                    new MobSpawnSettings.SpawnerData(ModEntities.SHARK.get(), 10, 1, 2));
        }

        if (biome.contains("taiga") || biome.contains("old_growth")) {
            event.getSpawns().addSpawn(MobCategory.CREATURE,
                    new MobSpawnSettings.SpawnerData(ModEntities.BROWN_BEAR.get(), 5, 1, 2));
            event.getSpawns().addSpawn(MobCategory.CREATURE,
                    new MobSpawnSettings.SpawnerData(ModEntities.MOOSE.get(), 8, 1, 3));
            event.getSpawns().addSpawn(MobCategory.CREATURE,
                    new MobSpawnSettings.SpawnerData(ModEntities.LYNX.get(), 5, 1, 1));
        }

        if (biome.contains("forest") || biome.contains("grove") || biome.contains("meadow")) {
            event.getSpawns().addSpawn(MobCategory.CREATURE,
                    new MobSpawnSettings.SpawnerData(ModEntities.DEER.get(), 12, 2, 4));
            event.getSpawns().addSpawn(MobCategory.CREATURE,
                    new MobSpawnSettings.SpawnerData(ModEntities.WILD_BOAR.get(), 8, 1, 3));
        }

        if (biome.contains("mountain") || biome.contains("windswept") || biome.contains("peak")) {
            event.getSpawns().addSpawn(MobCategory.CREATURE,
                    new MobSpawnSettings.SpawnerData(ModEntities.EAGLE.get(), 7, 1, 2));
        }
    }

    private SpawnEvents() {}
}
