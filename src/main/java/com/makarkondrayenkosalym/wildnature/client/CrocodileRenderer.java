package com.makarkondrayenkosalym.wildnature.client;

import com.makarkondrayenkosalym.wildnature.client.model.CrocodileModel;
import com.makarkondrayenkosalym.wildnature.entity.CrocodileEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class CrocodileRenderer extends GeoEntityRenderer<CrocodileEntity> {
    public CrocodileRenderer(EntityRendererProvider.Context context) {
        super(context, new CrocodileModel());
        this.withScale(0.45F, 0.60F);
        this.shadowRadius = 0.9F;
    }
}