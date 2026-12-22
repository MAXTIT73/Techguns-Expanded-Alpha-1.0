package com.TGaddon.techgunsexpanded.weapons;

import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.RayTraceResult.Type;
import net.minecraft.world.World;
import techguns.TGPackets;
import techguns.TGSounds;
import techguns.Techguns;
import techguns.api.damagesystem.DamageType;
import techguns.entities.projectiles.AdvancedBulletProjectile;
import techguns.entities.projectiles.EnumBulletFirePos;
import techguns.items.guns.GenericGun;
import techguns.items.guns.IProjectileFactory;
import techguns.packets.PacketSpawnParticle;
import techguns.packets.PacketSpawnParticleOnEntity;

/**
 * Railgun Sniper Rifle slug: Techguns' GaussProjectile, line for line, with
 * the red copies of its effects (particles/railgun_fx.txt, every name
 * prefixed "Railgun_") and red light pulses. It extends what GaussProjectile
 * extends, not GaussProjectile itself: that one starts its blue trail in its
 * own constructor. Drawn by RenderRailgunProjectile (red bolt).
 */
public class RailgunProjectile extends AdvancedBulletProjectile {

    private static final String FX = "Railgun_";

    /** Light pulse colour (Gauss: 0.5, 0.75, 1 - light blue). */
    private static final float LIGHT_R = 1.0F, LIGHT_G = 0.45F, LIGHT_B = 0.4F;

    public RailgunProjectile(World world, EntityLivingBase p, float damage, float speed, int ttl, float spread,
                             float dmgDropStart, float dmgDropEnd, float dmgMin, float penetration,
                             boolean blockdamage, EnumBulletFirePos firePos) {
        super(world, p, damage, speed, ttl, spread, dmgDropStart, dmgDropEnd, dmgMin, penetration, blockdamage,
                firePos);
    }

    public RailgunProjectile(World world) {
        super(world);
        if (world.isRemote) {
            Techguns.proxy.createFXOnEntity(FX + "GaussProjectileTrail", this);
        }
    }

    @Override
    protected void doImpactEffects(Material mat, RayTraceResult rayTraceResult, SoundType sound) {
        double x = rayTraceResult.hitVec.x;
        double y = rayTraceResult.hitVec.y;
        double z = rayTraceResult.hitVec.z;
        boolean distdelay = true;

        float pitch = 0.0F;
        float yaw = 0.0F;
        if (rayTraceResult.typeOfHit == Type.BLOCK) {
            if (rayTraceResult.sideHit == EnumFacing.UP) {
                pitch = -90.0F;
            } else if (rayTraceResult.sideHit == EnumFacing.DOWN) {
                pitch = 90.0F;
            } else {
                yaw = rayTraceResult.sideHit.getHorizontalAngle();
            }
        } else {
            pitch = -this.rotationPitch;
            yaw = -this.rotationYaw;
        }

        String fx;
        if (sound == SoundType.STONE) {
            this.world.playSound(x, y, z, TGSounds.BULLET_IMPACT_STONE, SoundCategory.AMBIENT, 1.0F, 1.0F, distdelay);
            fx = "Impact_BulletRock_Blue";
        } else if (sound == SoundType.WOOD || sound == SoundType.LADDER) {
            this.world.playSound(x, y, z, TGSounds.BULLET_IMPACT_WOOD, SoundCategory.AMBIENT, 1.0F, 1.0F, distdelay);
            fx = "Impact_BulletWood_Blue";
        } else if (sound == SoundType.GLASS) {
            this.world.playSound(x, y, z, TGSounds.BULLET_IMPACT_GLASS, SoundCategory.AMBIENT, 1.0F, 1.0F, distdelay);
            fx = "Impact_BulletGlass_Blue";
        } else if (sound == SoundType.METAL || sound == SoundType.ANVIL) {
            this.world.playSound(x, y, z, TGSounds.BULLET_IMPACT_METAL, SoundCategory.AMBIENT, 1.0F, 1.0F, distdelay);
            fx = "Impact_BulletMetal_Blue";
        } else if (sound == SoundType.GROUND || sound == SoundType.SAND) {
            this.world.playSound(x, y, z, TGSounds.BULLET_IMPACT_DIRT, SoundCategory.AMBIENT, 1.0F, 1.0F, distdelay);
            fx = "Impact_BulletDirt_Blue";
        } else {
            this.world.playSound(x, y, z, TGSounds.BULLET_IMPACT_DIRT, SoundCategory.AMBIENT, 1.0F, 1.0F, distdelay);
            fx = "Impact_BulletDefault_Blue";
        }
        Techguns.proxy.createFX(FX + fx, this.world, x, y, z, 0.0D, 0.0D, 0.0D, pitch, yaw);
    }

    @Override
    protected void onHitEffect(EntityLivingBase ent, RayTraceResult rayTraceResult) {
        super.onHitEffect(ent, rayTraceResult);
        double x = rayTraceResult.hitVec.x;
        double y = rayTraceResult.hitVec.y;
        double z = rayTraceResult.hitVec.z;
        Techguns.proxy.createFX(FX + "GaussRifleImpact_Block", this.world, x, y, z, 0, 0, 0);
        Techguns.proxy.createLightPulse(x, y, z, 5, 10, 3.0F, 1.0F, LIGHT_R, LIGHT_G, LIGHT_B);
    }

    @Override
    protected void hitBlock(RayTraceResult raytraceResultIn) {
        super.hitBlock(raytraceResultIn);
        double x = raytraceResultIn.hitVec.x;
        double y = raytraceResultIn.hitVec.y;
        double z = raytraceResultIn.hitVec.z;
        if (!this.world.isRemote) {
            TGPackets.network.sendToAllAround(new PacketSpawnParticle(FX + "GaussRifleImpact_Block", x, y, z),
                    TGPackets.targetPointAroundEnt(this, 50.0F));
        } else {
            Techguns.proxy.createLightPulse(x, y, z, 5, 10, 3.0F, 1.0F, LIGHT_R, LIGHT_G, LIGHT_B);
        }
    }

    public static class Factory implements IProjectileFactory<RailgunProjectile> {

        @Override
        public RailgunProjectile createProjectile(GenericGun gun, World world, EntityLivingBase p, float damage,
                float speed, int ttl, float spread, float dmgDropStart, float dmgDropEnd, float dmgMin,
                float penetration, boolean blockdamage, EnumBulletFirePos firePos, float radius, double gravity) {
            sendMuzzleFx(p, firePos);
            return new RailgunProjectile(world, p, damage, speed, ttl, spread, dmgDropStart, dmgDropEnd, dmgMin,
                    penetration, blockdamage, firePos);
        }

        /** Muzzle flash particles, as the Gauss Rifle's (same offsets). */
        static void sendMuzzleFx(EntityLivingBase p, EnumBulletFirePos firePos) {
            float offsetX = 0.0F;
            if (firePos == EnumBulletFirePos.RIGHT) {
                offsetX = -0.14F;
            } else if (firePos == EnumBulletFirePos.LEFT) {
                offsetX = 0.14F;
            }
            TGPackets.network.sendToAllAround(
                    new PacketSpawnParticleOnEntity(FX + "GaussFireFX", p, offsetX, -0.09F, 0.5F, true),
                    TGPackets.targetPointAroundEnt(p, 25.0F));
        }

        @Override
        public DamageType getDamageType() {
            return DamageType.PROJECTILE;
        }
    }
}
