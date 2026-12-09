package com.makarkondrayenkosalym.wildnature.event;

import com.makarkondrayenkosalym.wildnature.WildNature;
import com.makarkondrayenkosalym.wildnature.entity.WildAnimalEntity;
import com.makarkondrayenkosalym.wildnature.registry.ModEntities;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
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

    private CommonEvents() {}
}
