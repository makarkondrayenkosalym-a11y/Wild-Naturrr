package com.makarkondrayenkosalym.wildnature.registry;

import com.makarkondrayenkosalym.wildnature.WildNature;
import com.makarkondrayenkosalym.wildnature.entity.CrocodileEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, WildNature.MOD_ID);

    public static final RegistryObject<EntityType<CrocodileEntity>> CROCODILE =
            ENTITY_TYPES.register("crocodile", () -> EntityType.Builder
                    .of(CrocodileEntity::new, MobCategory.CREATURE)
                    .sized(1.25F, 0.95F)
                    .clientTrackingRange(12)
                    .build("crocodile"));

    private ModEntities() {}
}