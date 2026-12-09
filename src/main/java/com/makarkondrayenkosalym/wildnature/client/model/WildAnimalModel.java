package com.makarkondrayenkosalym.wildnature.client.model;

import com.makarkondrayenkosalym.wildnature.WildNature;
import com.makarkondrayenkosalym.wildnature.entity.WildAnimalEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class WildAnimalModel extends GeoModel<WildAnimalEntity> {
    @Override
    public ResourceLocation getModelResource(WildAnimalEntity animal) {
        return new ResourceLocation(WildNature.MOD_ID, "geo/" + animal.getSpecies().id() + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(WildAnimalEntity animal) {
        return new ResourceLocation(WildNature.MOD_ID, "textures/entity/" + animal.getSpecies().id() + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(WildAnimalEntity animal) {
        return new ResourceLocation(WildNature.MOD_ID, "animations/" + animal.getSpecies().id() + ".animation.json");
    }
}
