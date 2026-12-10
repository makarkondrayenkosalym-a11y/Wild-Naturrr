package com.makarkondrayenkosalym.wildnature.client;

import com.makarkondrayenkosalym.wildnature.client.model.CrocodileModel;
import com.makarkondrayenkosalym.wildnature.entity.CrocodileEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class CrocodileRenderer extends GeoEntityRenderer<CrocodileEntity> {
    public CrocodileRenderer(EntityRendererProvider.Context context) {
        super(context, new CrocodileModel());
        // Model spans 128.6 Blockbench units: 0.7465 scale is exactly six blocks.
        this.withScale(0.7465F, 0.7465F);
        this.shadowRadius = 1.05F;
    }
}