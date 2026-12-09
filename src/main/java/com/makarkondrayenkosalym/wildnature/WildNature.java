package com.makarkondrayenkosalym.wildnature;

import com.makarkondrayenkosalym.wildnature.registry.ModEntities;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(WildNature.MOD_ID)
public class WildNature {
    public static final String MOD_ID = "wildnature";

    public WildNature() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITY_TYPES.register(modBus);
        MinecraftForge.EVENT_BUS.register(this);
    }
}
