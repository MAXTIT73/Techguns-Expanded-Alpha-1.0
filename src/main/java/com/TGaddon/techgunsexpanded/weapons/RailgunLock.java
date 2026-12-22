package com.TGaddon.techgunsexpanded.weapons;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

/**
 * Homing Railgun Ammo lock, server side. The client locks on
 * (RailgunLockClient) and tells the server which entity it is locked on to,
 * or that the lock is gone; the server keeps it per player and gives it to the
 * next homing slug the player fires (ItemRailgunSniperRifle.spawnProjectile).
 */
public final class RailgunLock {

    /** As Techguns' Guided Missile Launcher (GuidedMissileLauncher.LOCK_RANGE). */
    public static final double LOCK_RANGE = 150.0D;

    static SimpleNetworkWrapper channel;
    private static final Map<UUID, Integer> LOCKS = new ConcurrentHashMap<UUID, Integer>();

    private RailgunLock() {}

    /** preInit, both sides. */
    public static void init() {
        channel = NetworkRegistry.INSTANCE.newSimpleChannel("tge_railgunlock");
        channel.registerMessage(Handler.class, Msg.class, 0, Side.SERVER);
    }

    /** The entity this player's client is locked on to, if it is still valid. */
    public static Entity getTarget(EntityPlayer player) {
        Integer id = LOCKS.get(player.getUniqueID());
        if (id == null) {
            return null;
        }
        Entity e = player.world.getEntityByID(id);
        if (e == null || e.isDead || e == player
                || e.getDistanceSq(player) > (LOCK_RANGE + 16.0D) * (LOCK_RANGE + 16.0D)) {
            return null;
        }
        return e;
    }

    /** Client: send the lock (-1 = none). */
    static void sendLock(int entityId) {
        if (channel != null) {
            channel.sendToServer(new Msg(entityId));
        }
    }

    public static class Msg implements IMessage {
        int entityId;

        public Msg() {}

        Msg(int entityId) {
            this.entityId = entityId;
        }

        @Override
        public void fromBytes(ByteBuf buf) {
            this.entityId = buf.readInt();
        }

        @Override
        public void toBytes(ByteBuf buf) {
            buf.writeInt(this.entityId);
        }
    }

    public static class Handler implements IMessageHandler<Msg, IMessage> {
        @Override
        public IMessage onMessage(final Msg m, MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().player;
            player.getServerWorld().addScheduledTask(new Runnable() {
                @Override
                public void run() {
                    if (m.entityId < 0) {
                        LOCKS.remove(player.getUniqueID());
                    } else {
                        LOCKS.put(player.getUniqueID(), m.entityId);
                    }
                }
            });
            return null;
        }
    }
}
