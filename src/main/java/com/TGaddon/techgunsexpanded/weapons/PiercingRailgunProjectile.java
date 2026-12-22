package com.TGaddon.techgunsexpanded.weapons;

import java.util.HashSet;
import java.util.Set;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import techguns.api.damagesystem.DamageType;
import techguns.entities.projectiles.EnumBulletFirePos;
import techguns.items.guns.GenericGun;
import techguns.items.guns.IProjectileFactory;

/**
 * Railgun slug from Barricade Piercing Ammo: the normal railgun slug that
 * goes through blocks.
 *
 * Piercing budget: 4 points per shot.
 *   - a light block (leaves, glass and panes, ice, cobweb, plants, vines,
 *     carpet, snow layers) costs 1 point and 2% of the damage;
 *   - any other block costs 4 points (so at most one, and only if nothing
 *     was pierced before it) and 5% of the damage.
 * A block the slug cannot pay for stops it as usual. Unbreakable blocks
 * (bedrock, barriers: hardness < 0) always stop it. Grass, flowers and other
 * blocks without a collision box are not hit at all (as for every bullet).
 * The damage penalty is subtracted from the base: 2 light blocks = -4%.
 *
 * Runs the same on server and client (the client simulates the slug too, so
 * its trail keeps flying through the wall). A block hit is resolved here, and
 * the rest of the tick's path behind it is traced at once (further blocks and
 * entities), because Techguns only traces up to the first block per tick.
 */
public class PiercingRailgunProjectile extends RailgunProjectile {

    public static final int BUDGET = 4;
    public static final int COST_LIGHT = 1;
    public static final int COST_SOLID = 4;
    public static final float PENALTY_LIGHT = 0.02F;
    public static final float PENALTY_SOLID = 0.05F;

    private int spent = 0;
    private float penalty = 0.0F;
    private final Set<BlockPos> pierced = new HashSet<BlockPos>();
    private boolean resolving = false;

    public PiercingRailgunProjectile(World world, EntityLivingBase p, float damage, float speed, int ttl,
                                     float spread, float dmgDropStart, float dmgDropEnd, float dmgMin,
                                     float penetration, boolean blockdamage, EnumBulletFirePos firePos) {
        super(world, p, damage, speed, ttl, spread, dmgDropStart, dmgDropEnd, dmgMin, penetration, blockdamage,
                firePos);
    }

    public PiercingRailgunProjectile(World world) {
        super(world);
    }

    @Override
    protected float getDamage() {
        return super.getDamage() * Math.max(0.0F, 1.0F - this.penalty);
    }

    @Override
    protected void onHit(RayTraceResult hit) {
        if (this.resolving || hit == null || hit.typeOfHit != RayTraceResult.Type.BLOCK) {
            super.onHit(hit);
            return;
        }
        this.resolving = true;
        try {
            this.resolveBlockHit(hit);
        } finally {
            this.resolving = false;
        }
    }

    private void resolveBlockHit(RayTraceResult first) {
        Vec3d end = new Vec3d(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);
        RayTraceResult cur = first;
        for (int guard = 0; guard < 16 && cur != null && !this.isDead; guard++) {
            BlockPos pos = cur.getBlockPos();
            if (!this.pierced.contains(pos)) {
                if (!this.tryPierce(pos)) {
                    super.onHit(cur);          // stops here: impact + setDead
                    return;
                }
                this.hitBlock(cur);            // impact effects where it enters
            }
            // Where the slug leaves this block on the way to the end of this tick.
            IBlockState state = this.world.getBlockState(pos);
            AxisAlignedBB box = state.getBoundingBox(this.world, pos).offset(pos);
            if (box.contains(end)) {
                return;                        // ends inside it; next tick goes on from there
            }
            RayTraceResult out = box.calculateIntercept(end, cur.hitVec);
            Vec3d exit = out != null ? out.hitVec : cur.hitVec;
            Vec3d dir = end.subtract(exit);
            if (dir.lengthSquared() < 1.0E-8D) {
                return;
            }
            Vec3d from = exit.add(dir.normalize().scale(1.0E-3D));

            RayTraceResult next = this.world.rayTraceBlocks(from, end, false, true, false);
            Vec3d segEnd = next != null ? next.hitVec : end;
            RayTraceResult ent = this.findEntityOnPath(from, segEnd);
            if (ent != null) {
                super.onHit(ent);
                if (this.isDead) {
                    return;
                }
            }
            cur = next;
        }
    }

    /** Pays for the block if the budget allows; false = the slug stops on it. */
    private boolean tryPierce(BlockPos pos) {
        IBlockState state = this.world.getBlockState(pos);
        if (state.getBlockHardness(this.world, pos) < 0.0F) {
            return false;
        }
        boolean light = isLight(state.getMaterial());
        int cost = light ? COST_LIGHT : COST_SOLID;
        if (this.spent + cost > BUDGET) {
            return false;
        }
        this.spent += cost;
        this.penalty += light ? PENALTY_LIGHT : PENALTY_SOLID;
        this.pierced.add(pos.toImmutable());
        return true;
    }

    public static boolean isLight(Material m) {
        return m == Material.LEAVES || m == Material.GLASS || m == Material.ICE || m == Material.WEB
                || m == Material.PLANTS || m == Material.VINE || m == Material.CARPET || m == Material.SNOW;
    }

    public static class Factory implements IProjectileFactory<RailgunProjectile> {

        @Override
        public RailgunProjectile createProjectile(GenericGun gun, World world, EntityLivingBase p, float damage,
                float speed, int ttl, float spread, float dmgDropStart, float dmgDropEnd, float dmgMin,
                float penetration, boolean blockdamage, EnumBulletFirePos firePos, float radius, double gravity) {
            RailgunProjectile.Factory.sendMuzzleFx(p, firePos);
            return new PiercingRailgunProjectile(world, p, damage, speed, ttl, spread, dmgDropStart, dmgDropEnd,
                    dmgMin, penetration, blockdamage, firePos);
        }

        @Override
        public DamageType getDamageType() {
            return DamageType.PROJECTILE;
        }
    }
}
