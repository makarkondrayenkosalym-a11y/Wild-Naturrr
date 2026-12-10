package com.makarkondrayenkosalym.wildnature.client.model;

import com.makarkondrayenkosalym.wildnature.WildNature;
import com.makarkondrayenkosalym.wildnature.entity.CrocodileEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CrocodileModel extends GeoModel<CrocodileEntity> {
    private static final ResourceLocation MODEL =
            new ResourceLocation(WildNature.MOD_ID, "geo/crocodile.geo.json");
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(WildNature.MOD_ID, "textures/entity/crocodile.png");
    private static final ResourceLocation ANIMATION =
            new ResourceLocation(WildNature.MOD_ID, "animations/crocodile.animation.json");

    @Override
    public ResourceLocation getModelResource(CrocodileEntity entity) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(CrocodileEntity entity) {
        return TEXTURE;
    }

    @Override
    public ResourceLocation getAnimationResource(CrocodileEntity entity) {
        return ANIMATION;
    }
}