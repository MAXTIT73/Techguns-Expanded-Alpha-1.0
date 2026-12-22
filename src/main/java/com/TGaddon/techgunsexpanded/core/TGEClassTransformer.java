package com.TGaddon.techgunsexpanded.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * Bytecode patches for Techguns classes that expose no API for what we change.
 *
 * 1) techguns.items.guns.GenericGun.shootGunPrimary
 *    Makes the "spread while blocking with a shield" penalty configurable.
 *    The penalty is:
 *        if (mainHand && player.isActiveItemStackBlocking())
 *            spreadPenalty = (handType == ONE_HANDED) ? 4.0 : 8.0;
 *    Each constant is redirected to a static getter reading our JSON config:
 *        4.0 (one-handed)       -> ShieldSpreadConfig.oneHanded()
 *        8.0 (1.5-/two-handed)  -> ShieldSpreadConfig.other()
 *    The 4.0 literal is NOT unique in the method (it is also a sound range), so we
 *    only start replacing after the GunHandType.ONE_HANDED comparison that begins
 *    the penalty branch, and replace one of each.
 *
 * 2) techguns.events.TGGuiEvents.onRenderGameOverlyEvent
 *    Shows the back-slot charge HUD line for our jetpacks too. The original check
 *        item == JETPACK || item == JUMPPACK || item == ANTI_GRAV_PACK
 *    ends with
 *        getstatic TGItems.ANTI_GRAV_PACK ; if_acmpne SKIP
 *    which becomes
 *        invokestatic JetpackHudHooks.showsChargeHud(Item)Z ; ifeq SKIP
 *    (the item is already on the stack). See JetpackHudHooks.
 *
 * 3) techguns.tileentities.FabricatorTileEntMaster
 *    isItemValidForSlot(int, ItemStack) and getValidSlotForItemInMachine(ItemStack)
 *    get new bodies that call FabricatorSlotRules: an item on a slot whitelist
 *    can also go in the main slot when a recipe needs it there, so recipes
 *    with such items (Elite Cybernetic Parts, ...) can be loaded.
 *
 * 4) net.minecraft.client.renderer.RenderGlobal.isOutlineActive (func_184383_a)
 *    starts with
 *        if (HudTargetingClient.forceOutline(entity, camera)) return true;
 *    so the HUD Targeting System outlines entities like the Glowing effect.
 *
 * 5) net.minecraft.client.renderer.entity.Render.getTeamColor (func_188298_c)
 *    starts with
 *        if (HudTargetingClient.hasOutlineColor(entity)) return HudTargetingClient.outlineColor(entity);
 *    (white, or light blue in front of light blocks).
 *
 *    4 and 5 insert a branch at the very start of the method; the target gets
 *    an F_SAME frame (nothing on the stack, the locals are the parameters).
 */
public class TGEClassTransformer implements IClassTransformer {

    private static final String GUN_CLASS  = "techguns.items.guns.GenericGun";
    private static final String GUN_METHOD = "shootGunPrimary";
    private static final String CONFIG = "com/TGaddon/techgunsexpanded/core/ShieldSpreadConfig";

    private static final String HUD_CLASS  = "techguns.events.TGGuiEvents";
    private static final String HUD_METHOD = "onRenderGameOverlyEvent";
    private static final String HUD_HOOK   = "com/TGaddon/techgunsexpanded/equipment/JetpackHudHooks";

    private static final String FAB_CLASS = "techguns.tileentities.FabricatorTileEntMaster";
    private static final String FAB_OWNER = "techguns/tileentities/FabricatorTileEntMaster";
    private static final String FAB_HOOK  = "com/TGaddon/techgunsexpanded/init/FabricatorSlotRules";

    private static final String OUTLINE_CLASS = "net.minecraft.client.renderer.RenderGlobal";
    private static final String TEAM_COLOR_CLASS = "net.minecraft.client.renderer.entity.Render";
    private static final String HUD_TARGETING = "com/TGaddon/techgunsexpanded/hud/HudTargetingClient";

    @Override
    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null) {
            return basicClass;
        }
        if (GUN_CLASS.equals(transformedName)) {
            return patchShieldSpread(basicClass);
        }
        if (HUD_CLASS.equals(transformedName)) {
            return patchJetpackHud(basicClass);
        }
        if (FAB_CLASS.equals(transformedName)) {
            return patchFabricatorSlots(basicClass);
        }
        if (OUTLINE_CLASS.equals(transformedName)) {
            return patchOutline(basicClass);
        }
        if (TEAM_COLOR_CLASS.equals(transformedName)) {
            return patchTeamColor(basicClass);
        }
        return basicClass;
    }

    // ------------------------------------------------------------------ patch 1

    private static byte[] patchShieldSpread(byte[] basicClass) {
        ClassNode cn = new ClassNode();
        new ClassReader(basicClass).accept(cn, 0);

        int oneDone = 0, otherDone = 0;
        for (MethodNode mn : cn.methods) {
            if (!GUN_METHOD.equals(mn.name)) {
                continue;
            }
            boolean afterHandTypeCheck = false;
            for (AbstractInsnNode insn : mn.instructions.toArray()) {
                if (insn instanceof FieldInsnNode) {
                    FieldInsnNode fi = (FieldInsnNode) insn;
                    if (fi.getOpcode() == Opcodes.GETSTATIC
                            && fi.owner.endsWith("GunHandType")
                            && "ONE_HANDED".equals(fi.name)) {
                        afterHandTypeCheck = true;
                    }
                }
                if (afterHandTypeCheck && insn instanceof LdcInsnNode) {
                    LdcInsnNode ldc = (LdcInsnNode) insn;
                    if (ldc.cst instanceof Float) {
                        float v = (Float) ldc.cst;
                        if (v == 4.0f && oneDone == 0) {
                            mn.instructions.set(ldc, new MethodInsnNode(
                                    Opcodes.INVOKESTATIC, CONFIG, "oneHanded", "()F", false));
                            oneDone++;
                        } else if (v == 8.0f && otherDone == 0) {
                            mn.instructions.set(ldc, new MethodInsnNode(
                                    Opcodes.INVOKESTATIC, CONFIG, "other", "()F", false));
                            otherDone++;
                        }
                    }
                }
            }
        }

        if (oneDone == 1 && otherDone == 1) {
            System.out.println("[TechgunsExpanded Core] Shield-block spread is now config-driven "
                    + "(one-handed + 1.5/two-handed penalties redirected to JSON).");
        } else {
            System.out.println("[TechgunsExpanded Core] WARNING: shield-spread patch incomplete "
                    + "(oneHanded=" + oneDone + ", other=" + otherDone + "). Techguns may have changed; "
                    + "penalty left as-is.");
        }

        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cn.accept(cw);
        return cw.toByteArray();
    }

    // ------------------------------------------------------------------ patch 2

    private static byte[] patchJetpackHud(byte[] basicClass) {
        ClassNode cn = new ClassNode();
        new ClassReader(basicClass).accept(cn, 0);

        int done = 0;
        for (MethodNode mn : cn.methods) {
            if (!HUD_METHOD.equals(mn.name)) {
                continue;
            }
            for (AbstractInsnNode insn : mn.instructions.toArray()) {
                if (!(insn instanceof FieldInsnNode)) {
                    continue;
                }
                FieldInsnNode fi = (FieldInsnNode) insn;
                if (fi.getOpcode() != Opcodes.GETSTATIC
                        || !"techguns/TGItems".equals(fi.owner)
                        || !"ANTI_GRAV_PACK".equals(fi.name)) {
                    continue;
                }
                AbstractInsnNode next = fi.getNext();
                while (next != null && next.getOpcode() < 0) { // skip labels/line numbers/frames
                    next = next.getNext();
                }
                if (!(next instanceof JumpInsnNode) || next.getOpcode() != Opcodes.IF_ACMPNE) {
                    continue;
                }
                JumpInsnNode jump = (JumpInsnNode) next;

                mn.instructions.set(fi, new MethodInsnNode(Opcodes.INVOKESTATIC, HUD_HOOK,
                        "showsChargeHud", "(Lnet/minecraft/item/Item;)Z", false));
                mn.instructions.set(jump, new JumpInsnNode(Opcodes.IFEQ, jump.label));
                done++;
            }
        }

        if (done == 1) {
            System.out.println("[TechgunsExpanded Core] Back-slot charge HUD now also covers "
                    + "Techguns Expanded jetpacks.");
        } else {
            System.out.println("[TechgunsExpanded Core] WARNING: jetpack HUD patch applied "
                    + done + " times (expected 1). Techguns may have changed.");
        }

        // Stack depth only shrinks (item + static -> item), so COMPUTE_MAXS is enough;
        // branch targets are unchanged, so existing stack map frames stay valid.
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cn.accept(cw);
        return cw.toByteArray();
    }

    // ------------------------------------------------------------------ patch 3

    private static byte[] patchFabricatorSlots(byte[] basicClass) {
        ClassNode cn = new ClassNode();
        new ClassReader(basicClass).accept(cn, 0);
        int done = 0;
        for (MethodNode mn : cn.methods) {
            org.objectweb.asm.tree.InsnList body = new org.objectweb.asm.tree.InsnList();
            if ("isItemValidForSlot".equals(mn.name) && "(ILnet/minecraft/item/ItemStack;)Z".equals(mn.desc)) {
                // return FabricatorSlotRules.masterIsItemValidForSlot(this, slot, stack);
                body.add(new org.objectweb.asm.tree.VarInsnNode(Opcodes.ALOAD, 0));
                body.add(new org.objectweb.asm.tree.VarInsnNode(Opcodes.ILOAD, 1));
                body.add(new org.objectweb.asm.tree.VarInsnNode(Opcodes.ALOAD, 2));
                body.add(new MethodInsnNode(Opcodes.INVOKESTATIC, FAB_HOOK, "masterIsItemValidForSlot",
                        "(L" + FAB_OWNER + ";ILnet/minecraft/item/ItemStack;)Z", false));
                body.add(new org.objectweb.asm.tree.InsnNode(Opcodes.IRETURN));
            } else if ("getValidSlotForItemInMachine".equals(mn.name)
                    && "(Lnet/minecraft/item/ItemStack;)I".equals(mn.desc)) {
                // return FabricatorSlotRules.masterValidSlot(this, stack);
                body.add(new org.objectweb.asm.tree.VarInsnNode(Opcodes.ALOAD, 0));
                body.add(new org.objectweb.asm.tree.VarInsnNode(Opcodes.ALOAD, 1));
                body.add(new MethodInsnNode(Opcodes.INVOKESTATIC, FAB_HOOK, "masterValidSlot",
                        "(L" + FAB_OWNER + ";Lnet/minecraft/item/ItemStack;)I", false));
                body.add(new org.objectweb.asm.tree.InsnNode(Opcodes.IRETURN));
            } else {
                continue;
            }
            mn.instructions.clear();
            mn.tryCatchBlocks.clear();
            if (mn.localVariables != null) {
                mn.localVariables.clear();
            }
            mn.instructions.add(body);
            done++;
        }
        if (done == 2) {
            System.out.println("[TechgunsExpanded] Fabricator slots: items can go where a recipe needs them.");
        } else {
            System.out.println("[TechgunsExpanded Core] WARNING: Fabricator slot patch applied "
                    + done + " times (expected 2). Techguns may have changed.");
        }
        // New bodies have no branches: no stack map frames needed in them, and
        // the other methods keep theirs.
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cn.accept(cw);
        return cw.toByteArray();
    }

    // ------------------------------------------------------------------ patches 4, 5

    private static byte[] patchOutline(byte[] basicClass) {
        ClassNode cn = new ClassNode();
        new ClassReader(basicClass).accept(cn, 0);
        int done = 0;
        for (MethodNode mn : cn.methods) {
            if (!("isOutlineActive".equals(mn.name) || "func_184383_a".equals(mn.name))
                    || !"(Lnet/minecraft/entity/Entity;Lnet/minecraft/entity/Entity;Lnet/minecraft/client/renderer/culling/ICamera;)Z".equals(mn.desc)) {
                continue;
            }
            org.objectweb.asm.tree.InsnList head = new org.objectweb.asm.tree.InsnList();
            org.objectweb.asm.tree.LabelNode orig = new org.objectweb.asm.tree.LabelNode();
            head.add(new org.objectweb.asm.tree.VarInsnNode(Opcodes.ALOAD, 1));
            head.add(new org.objectweb.asm.tree.VarInsnNode(Opcodes.ALOAD, 3));
            head.add(new MethodInsnNode(Opcodes.INVOKESTATIC, HUD_TARGETING, "forceOutline",
                    "(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/renderer/culling/ICamera;)Z", false));
            head.add(new JumpInsnNode(Opcodes.IFEQ, orig));
            head.add(new org.objectweb.asm.tree.InsnNode(Opcodes.ICONST_1));
            head.add(new org.objectweb.asm.tree.InsnNode(Opcodes.IRETURN));
            head.add(orig);
            head.add(new org.objectweb.asm.tree.FrameNode(Opcodes.F_SAME, 0, null, 0, null));
            mn.instructions.insert(head);
            done++;
        }
        report("HUD Targeting outline", done, 1);
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cn.accept(cw);
        return cw.toByteArray();
    }

    private static byte[] patchTeamColor(byte[] basicClass) {
        ClassNode cn = new ClassNode();
        new ClassReader(basicClass).accept(cn, 0);
        int done = 0;
        for (MethodNode mn : cn.methods) {
            if (!("getTeamColor".equals(mn.name) || "func_188298_c".equals(mn.name))
                    || !"(Lnet/minecraft/entity/Entity;)I".equals(mn.desc)) {
                continue;
            }
            org.objectweb.asm.tree.InsnList head = new org.objectweb.asm.tree.InsnList();
            org.objectweb.asm.tree.LabelNode orig = new org.objectweb.asm.tree.LabelNode();
            head.add(new org.objectweb.asm.tree.VarInsnNode(Opcodes.ALOAD, 1));
            head.add(new MethodInsnNode(Opcodes.INVOKESTATIC, HUD_TARGETING, "hasOutlineColor",
                    "(Lnet/minecraft/entity/Entity;)Z", false));
            head.add(new JumpInsnNode(Opcodes.IFEQ, orig));
            head.add(new org.objectweb.asm.tree.VarInsnNode(Opcodes.ALOAD, 1));
            head.add(new MethodInsnNode(Opcodes.INVOKESTATIC, HUD_TARGETING, "outlineColor",
                    "(Lnet/minecraft/entity/Entity;)I", false));
            head.add(new org.objectweb.asm.tree.InsnNode(Opcodes.IRETURN));
            head.add(orig);
            head.add(new org.objectweb.asm.tree.FrameNode(Opcodes.F_SAME, 0, null, 0, null));
            mn.instructions.insert(head);
            done++;
        }
        report("HUD Targeting outline colour", done, 1);
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cn.accept(cw);
        return cw.toByteArray();
    }

    private static void report(String what, int done, int expected) {
        if (done == expected) {
            System.out.println("[TechgunsExpanded Core] Patched: " + what + ".");
        } else {
            System.out.println("[TechgunsExpanded Core] WARNING: " + what + " patch applied " + done
                    + " times (expected " + expected + "). Minecraft / Forge may differ.");
        }
    }
}
