package com.makarkondrayenkosalym.wildnature.registry;

import com.makarkondrayenkosalym.wildnature.WildNature;
import com.makarkondrayenkosalym.wildnature.entity.WildAnimalEntity;
import com.makarkondrayenkosalym.wildnature.entity.WildSpecies;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, WildNature.MOD_ID);

    public static final RegistryObject<EntityType<WildAnimalEntity>> CROCODILE = register("crocodile", WildSpecies.CROCODILE, 1.35F, 0.75F, MobCategory.CREATURE);
    public static final RegistryObject<EntityType<WildAnimalEntity>> BROWN_BEAR = register("brown_bear", WildSpecies.BROWN_BEAR, 1.45F, 1.65F, MobCategory.CREATURE);
    public static final RegistryObject<EntityType<WildAnimalEntity>> MOOSE = register("moose", WildSpecies.MOOSE, 1.35F, 2.45F, MobCategory.CREATURE);
    public static final RegistryObject<EntityType<WildAnimalEntity>> SHARK = register("shark", WildSpecies.SHARK, 1.55F, 0.9F, MobCategory.WATER_CREATURE);
    public static final RegistryObject<EntityType<WildAnimalEntity>> OTTER = register("otter", WildSpecies.OTTER, 0.65F, 0.45F, MobCategory.CREATURE);
    public static final RegistryObject<EntityType<WildAnimalEntity>> WILD_BOAR = register("wild_boar", WildSpecies.WILD_BOAR, 0.95F, 0.85F, MobCategory.CREATURE);
    public static final RegistryObject<EntityType<WildAnimalEntity>> LYNX = register("lynx", WildSpecies.LYNX, 0.9F, 0.8F, MobCategory.CREATURE);
    public static final RegistryObject<EntityType<WildAnimalEntity>> DEER = register("deer", WildSpecies.DEER, 0.9F, 1.55F, MobCategory.CREATURE);
    public static final RegistryObject<EntityType<WildAnimalEntity>> BEAVER = register("beaver", WildSpecies.BEAVER, 0.7F, 0.6F, MobCategory.CREATURE);
    public static final RegistryObject<EntityType<WildAnimalEntity>> EAGLE = register("eagle", WildSpecies.EAGLE, 0.95F, 0.8F, MobCategory.CREATURE);

    private static RegistryObject<EntityType<WildAnimalEntity>> register(
            String id, WildSpecies species, float width, float height, MobCategory category) {
        return ENTITY_TYPES.register(id, () -> EntityType.Builder
                .of((EntityType<WildAnimalEntity> type, net.minecraft.world.level.Level level) ->
                        new WildAnimalEntity(type, level, species), category)
                .sized(width, height)
                .clientTrackingRange(10)
                .build(id));
    }

    private ModEntities() {}
}
