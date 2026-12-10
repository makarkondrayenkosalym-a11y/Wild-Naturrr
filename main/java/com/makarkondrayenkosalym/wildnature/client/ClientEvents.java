package com.makarkondrayenkosalym.wildnature.client;

import com.makarkondrayenkosalym.wildnature.WildNature;
import com.makarkondrayenkosalym.wildnature.client.model.WildAnimalModel;
import com.makarkondrayenkosalym.wildnature.entity.WildAnimalEntity;
import com.makarkondrayenkosalym.wildnature.registry.ModEntities;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

@Mod.EventBusSubscriber(modid = WildNature.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientEvents {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.CROCODILE.get(), context -> new GeoEntityRenderer<WildAnimalEntity>(context, new WildAnimalModel()) {});
        event.registerEntityRenderer(ModEntities.BROWN_BEAR.get(), context -> new GeoEntityRenderer<WildAnimalEntity>(context, new WildAnimalModel()) {});
        event.registerEntityRenderer(ModEntities.MOOSE.get(), context -> new GeoEntityRenderer<WildAnimalEntity>(context, new WildAnimalModel()) {});
        event.registerEntityRenderer(ModEntities.SHARK.get(), context -> new GeoEntityRenderer<WildAnimalEntity>(context, new WildAnimalModel()) {});
        event.registerEntityRenderer(ModEntities.OTTER.get(), context -> new GeoEntityRenderer<WildAnimalEntity>(context, new WildAnimalModel()) {});
        event.registerEntityRenderer(ModEntities.WILD_BOAR.get(), context -> new GeoEntityRenderer<WildAnimalEntity>(context, new WildAnimalModel()) {});
        event.registerEntityRenderer(ModEntities.LYNX.get(), context -> new GeoEntityRenderer<WildAnimalEntity>(context, new WildAnimalModel()) {});
        event.registerEntityRenderer(ModEntities.DEER.get(), context -> new GeoEntityRenderer<WildAnimalEntity>(context, new WildAnimalModel()) {});
        event.registerEntityRenderer(ModEntities.BEAVER.get(), context -> new GeoEntityRenderer<WildAnimalEntity>(context, new WildAnimalModel()) {});
        event.registerEntityRenderer(ModEntities.EAGLE.get(), context -> new GeoEntityRenderer<WildAnimalEntity>(context, new WildAnimalModel()) {});
    }

    private ClientEvents() {}
}
