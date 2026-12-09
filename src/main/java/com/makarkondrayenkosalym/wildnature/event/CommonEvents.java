package com.makarkondrayenkosalym.wildnature.event;

import com.makarkondrayenkosalym.wildnature.WildNature;
import com.makarkondrayenkosalym.wildnature.entity.WildAnimalEntity;
import com.makarkondrayenkosalym.wildnature.registry.ModEntities;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = WildNature.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class CommonEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.CROCODILE.get(), WildAnimalEntity.createAttributes().build());
        event.put(ModEntities.BROWN_BEAR.get(), WildAnimalEntity.createAttributes().build());
        event.put(ModEntities.MOOSE.get(), WildAnimalEntity.createAttributes().build());
        event.put(ModEntities.SHARK.get(), WildAnimalEntity.createAttributes().build());
        event.put(ModEntities.OTTER.get(), WildAnimalEntity.createAttributes().build());
        event.put(ModEntities.WILD_BOAR.get(), WildAnimalEntity.createAttributes().build());
        event.put(ModEntities.LYNX.get(), WildAnimalEntity.createAttributes().build());
        event.put(ModEntities.DEER.get(), WildAnimalEntity.createAttributes().build());
        event.put(ModEntities.BEAVER.get(), WildAnimalEntity.createAttributes().build());
        event.put(ModEntities.EAGLE.get(), WildAnimalEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
        registerGroundSpawn(event, ModEntities.CROCODILE.get());
        registerGroundSpawn(event, ModEntities.BROWN_BEAR.get());
        registerGroundSpawn(event, ModEntities.MOOSE.get());
        registerGroundSpawn(event, ModEntities.OTTER.get());
        registerGroundSpawn(event, ModEntities.WILD_BOAR.get());
        registerGroundSpawn(event, ModEntities.LYNX.get());
        registerGroundSpawn(event, ModEntities.DEER.get());
        registerGroundSpawn(event, ModEntities.BEAVER.get());
        registerGroundSpawn(event, ModEntities.EAGLE.get());

        event.register(ModEntities.SHARK.get(),
                SpawnPlacements.Type.IN_WATER,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Mob::checkMobSpawnRules,
                SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    private static void registerGroundSpawn(SpawnPlacementRegisterEvent event,
                                            net.minecraft.world.entity.EntityType<WildAnimalEntity> type) {
        event.register(type,
                SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Mob::checkMobSpawnRules,
                SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    private CommonEvents() {}
}
