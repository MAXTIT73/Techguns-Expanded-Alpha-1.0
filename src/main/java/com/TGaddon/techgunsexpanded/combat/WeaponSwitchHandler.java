package com.TGaddon.techgunsexpanded.combat;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.WeakHashMap;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import techguns.TGPackets;
import techguns.capabilities.TGExtendedPlayer;
import techguns.client.audio.TGSoundCategory;
import techguns.items.guns.GenericGun;
import techguns.packets.ReloadStartedMessage;
import techguns.util.SoundUtil;

/**
 * Switching weapons doesn't carry the old weapon's cooldown over.
 *
 * Techguns keeps one fire delay per hand (TGExtendedPlayer), not per gun: after
 * a slow shot (Gauss Rifle, Railgun) or during a reload the delay kept running
 * after a switch, so the next weapon couldn't fire until the first one's
 * cooldown / reload was over. Now, when the item in a hand changes (another
 * hotbar slot, or another item in the slot), that hand's delay is cleared and
 * the new weapon fires at once if it is loaded.
 *
 * The cooldown stays with its own gun: a gun put away before its shot cooldown
 * is over remembers when it ends (NBT COOLDOWN_UNTIL, world time), and taking
 * it out again doesn't make it fire sooner (scrolling away and back doesn't
 * speed up a sniper).
 *
 * A reload is not skipped by switching away and back: Techguns fills the
 * magazine when the reload starts and only blocks firing for the reload time.
 * A gun put away mid-reload is marked (NBT PENDING_RELOAD); when it is taken
 * out again the reload starts over - full reload time, sound and animation.
 *
 * Runs on both sides (each keeps its own fire delays), at the end of the
 * player tick. Registered in TechgunsExpanded.preInit.
 */
public final class WeaponSwitchHandler {

    /** Stack tag: put away during a reload, the reload restarts when it is taken out. */
    public static final String PENDING_RELOAD = "tgeReloadPending";

    /** Stack tag: world time its shot cooldown ends (put away before it did). */
    public static final String COOLDOWN_UNTIL = "tgeCooldownUntil";

    private static final Field RELOAD_TIME = field("reloadtime");
    private static final Field MIN_FIRE_TIME = field("minFiretime");
    private static final Field RELOAD_SOUND = field("reloadsound");

    /** What each hand held last tick (per player object, so per side). */
    private static final Map<EntityPlayer, State> STATES = new WeakHashMap<>();

    private static final class State {
        int mainSlot = -1;
        Item mainItem;
        Item offItem;
        int mainAmmo = -1;
        int offAmmo = -1;
        boolean mainReloading;
        boolean offReloading;
    }

    private WeaponSwitchHandler() {
    }

    private static Field field(String name) {
        try {
            Field f = GenericGun.class.getDeclaredField(name);
            f.setAccessible(true);
            return f;
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Techguns GenericGun." + name + " not found", e);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        EntityPlayer player = event.player;
        TGExtendedPlayer props = TGExtendedPlayer.get(player);
        if (props == null) {
            return;
        }
        State st = STATES.get(player);
        int slot = player.inventory.currentItem;
        ItemStack main = player.getHeldItemMainhand();
        ItemStack off = player.getHeldItemOffhand();
        if (st == null) {
            st = new State();
            STATES.put(player, st);
            remember(st, props, slot, main, off);
            return;
        }

        // Swapping hands (F): Techguns swaps the hands' delays itself.
        if (slot == st.mainSlot && main.getItem() != st.mainItem && main.getItem() == st.offItem
                && off.getItem() == st.mainItem) {
            boolean r = st.mainReloading;
            st.mainReloading = st.offReloading;
            st.offReloading = r;
            remember(st, props, slot, main, off);
            return;
        }

        // Main hand: another hotbar slot, or another item in the slot.
        if (slot != st.mainSlot || main.getItem() != st.mainItem) {
            ItemStack old = st.mainSlot >= 0 && st.mainSlot < 9 ? player.inventory.getStackInSlot(st.mainSlot)
                    : ItemStack.EMPTY;
            switched(player, props, EnumHand.MAIN_HAND, old.getItem() == st.mainItem ? old : ItemStack.EMPTY,
                    st.mainReloading, main);
            st.mainReloading = false;
            st.mainAmmo = -1;
        } else {
            st.mainReloading = reloading(props, EnumHand.MAIN_HAND, main, st.mainAmmo, st.mainReloading);
        }
        // Off hand: another item.
        if (off.getItem() != st.offItem) {
            switched(player, props, EnumHand.OFF_HAND, ItemStack.EMPTY, false, off);
            st.offReloading = false;
            st.offAmmo = -1;
        } else {
            st.offReloading = reloading(props, EnumHand.OFF_HAND, off, st.offAmmo, st.offReloading);
        }
        remember(st, props, slot, main, off);
    }

    private static void remember(State st, TGExtendedPlayer props, int slot, ItemStack main, ItemStack off) {
        st.mainSlot = slot;
        st.mainItem = main.getItem();
        st.offItem = off.getItem();
        st.mainAmmo = ammo(main);
        st.offAmmo = ammo(off);
    }

    private static int ammo(ItemStack stack) {
        return stack.getItem() instanceof GenericGun ? ((GenericGun) stack.getItem()).getCurrentAmmo(stack) : -1;
    }

    /** A reload started this tick (the magazine got fuller while the hand is blocked), or one still running. */
    private static boolean reloading(TGExtendedPlayer props, EnumHand hand, ItemStack stack, int lastAmmo,
                                     boolean wasReloading) {
        if (props.getFireDelay(hand) <= 0) {
            return false;
        }
        int ammo = ammo(stack);
        return wasReloading || (lastAmmo >= 0 && ammo > lastAmmo);
    }

    /**
     * @param putAway the gun that was in the hand (main hand only, still in its
     *                slot), or empty
     * @param wasReloading it was put away during a reload
     */
    private static void switched(EntityPlayer player, TGExtendedPlayer props, EnumHand hand, ItemStack putAway,
                                 boolean wasReloading, ItemStack taken) {
        int delay = props.getFireDelay(hand);
        long now = player.world.getTotalWorldTime();
        if (putAway.getItem() instanceof GenericGun && delay > 0) {
            if (wasReloading) {
                tag(putAway).setBoolean(PENDING_RELOAD, true);
            } else {
                tag(putAway).setLong(COOLDOWN_UNTIL, now + delay);
            }
        }
        props.setFireDelay(hand, 0);
        if (player.world.isRemote) {
            WeaponSwitchClient.resetAnimations(player, hand);
        }
        if (!(taken.getItem() instanceof GenericGun) || !taken.hasTagCompound()) {
            return;
        }
        NBTTagCompound tag = taken.getTagCompound();
        if (tag.hasKey(COOLDOWN_UNTIL)) {
            long left = tag.getLong(COOLDOWN_UNTIL) - now;
            tag.removeTag(COOLDOWN_UNTIL);
            if (left > 0) {
                props.setFireDelay(hand, (int) Math.min(left, Integer.MAX_VALUE));
            }
        }
        if (tag.getBoolean(PENDING_RELOAD)) {
            tag.removeTag(PENDING_RELOAD);
            restartReload(player, props, hand, (GenericGun) taken.getItem());
        }
    }

    private static NBTTagCompound tag(ItemStack stack) {
        if (!stack.hasTagCompound()) {
            stack.setTagCompound(new NBTTagCompound());
        }
        return stack.getTagCompound();
    }

    /** As Techguns starts a reload (GenericGun.shootGunPrimary), without touching the magazine. */
    private static void restartReload(EntityPlayer player, TGExtendedPlayer props, EnumHand hand, GenericGun gun) {
        int reloadTime;
        int minFireTime;
        SoundEvent sound;
        try {
            reloadTime = RELOAD_TIME.getInt(gun);
            minFireTime = MIN_FIRE_TIME.getInt(gun);
            sound = (SoundEvent) RELOAD_SOUND.get(gun);
        } catch (IllegalAccessException e) {
            return;
        }
        props.setFireDelay(hand, reloadTime - minFireTime);
        if (sound != null) {
            SoundUtil.playReloadSoundOnEntity(player.world, player, sound, 1.0F, 1.0F, false, true,
                    TGSoundCategory.RELOAD);
        }
        int ms = (int) ((reloadTime / 20.0F) * 1000);
        if (player.world.isRemote) {
            WeaponSwitchClient.startReloadAnimation(player, hand, ms);
        } else {
            TGPackets.network.sendToAllAround(new ReloadStartedMessage(player, hand, ms, 0),
                    TGPackets.targetPointAroundEnt(player, 100.0));
        }
    }
}
