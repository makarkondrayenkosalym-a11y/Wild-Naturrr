package com.makarkondrayenkosalym.wildnature.registry;

import com.makarkondrayenkosalym.wildnature.WildNature;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, WildNature.MOD_ID);

    public static final RegistryObject<Item> CROCODILE_SPAWN_EGG = ITEMS.register(
            "crocodile_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CROCODILE, 0x526B37, 0xB8A66C, new Item.Properties()));

    private ModItems() {}
}