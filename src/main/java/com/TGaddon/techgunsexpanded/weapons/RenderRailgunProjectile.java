package com.TGaddon.techgunsexpanded.weapons;

import com.TGaddon.techgunsexpanded.TechgunsExpanded;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import techguns.client.render.entities.projectiles.RenderAdvancedBulletProjectile;

/** CLIENT ONLY. The Gauss slug's renderer (RenderAdvancedBulletProjectile) with the red copy of bullet_blue.png. */
public class RenderRailgunProjectile extends RenderAdvancedBulletProjectile<RailgunProjectile> {

    public static final ResourceLocation TEXTURE =
            new ResourceLocation(TechgunsExpanded.MODID, "textures/entity/railgun_bullet.png");

    public RenderRailgunProjectile(RenderManager manager) {
        super(manager);
    }

    @Override
    protected ResourceLocation getEntityTexture(RailgunProjectile entity) {
        return TEXTURE;
    }
}
