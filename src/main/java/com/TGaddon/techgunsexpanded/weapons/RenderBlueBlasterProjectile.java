package com.TGaddon.techgunsexpanded.weapons;

import com.TGaddon.techgunsexpanded.TechgunsExpanded;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import techguns.client.render.entities.projectiles.RenderBlasterProjectile;

/** CLIENT ONLY. Techguns' blaster bolt renderer with the blue copy of laser3.png. */
public class RenderBlueBlasterProjectile extends RenderBlasterProjectile<BlueBlasterProjectile> {

    public static final ResourceLocation TEXTURE =
            new ResourceLocation(TechgunsExpanded.MODID, "textures/fx/blue_blaster_bolt.png");

    public RenderBlueBlasterProjectile(RenderManager manager) {
        super(manager);
    }

    @Override
    protected ResourceLocation getEntityTexture(BlueBlasterProjectile entity) {
        return TEXTURE;
    }
}
