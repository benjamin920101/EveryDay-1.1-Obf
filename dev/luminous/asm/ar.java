/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfZ
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgP
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgq
 *  net.minecraft.class_1291
 *  net.minecraft.class_1294
 *  net.minecraft.class_1297
 *  net.minecraft.class_1297$class_5529
 *  net.minecraft.class_1299
 *  net.minecraft.class_1309
 *  net.minecraft.class_1320
 *  net.minecraft.class_1322
 *  net.minecraft.class_1324
 *  net.minecraft.class_1937
 *  net.minecraft.class_310
 *  net.minecraft.class_5131
 *  net.minecraft.class_5134
 *  net.minecraft.class_6880
 *  net.minecraft.class_746
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdai;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdv;
import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1320;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_5131;
import net.minecraft.class_5134;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_1309.class})
public abstract class ar
extends class_1297 {
    @Final
    @Shadow
    private static class_1322 field_6231;
    @Unique
    private boolean previousElytra = false;
    @Unique
    private long lastLerp = 0L;

    public ar(class_1299<?> type, class_1937 world) {
        super(type, world);
    }

    @Shadow
    @Nullable
    public class_1324 method_5996(class_6880<class_1320> attribute) {
        return this.method_6127().method_45329(attribute);
    }

    @Shadow
    public class_5131 method_6127() {
        return null;
    }

    @Shadow
    public abstract void method_5650(class_1297.class_5529 var1);

    @Redirect(method={"tick"}, at=@At(value="INVOKE", target="Lnet/minecraft/entity/LivingEntity;isFallFlying()Z"))
    private boolean hookTick(class_1309 instance) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdv elytraTransformEvent = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdv((class_1297)instance);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)elytraTransformEvent);
        if (elytraTransformEvent.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            return false;
        }
        return instance.method_6128();
    }

    @Inject(method={"getHandSwingDuration"}, at={@At(value="HEAD")}, cancellable=true)
    private void getArmSwingAnimationEnd(CallbackInfoReturnable<Integer> info) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhU.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhU.INSTANCE.slowAnimation.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            info.setReturnValue((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhU.INSTANCE.slowAnimationVal.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyc());
        }
    }

    @Inject(method={"isFallFlying"}, at={@At(value="TAIL")}, cancellable=true)
    public void recastOnLand(CallbackInfoReturnable<Boolean> cir) {
        boolean elytra = (Boolean)cir.getReturnValue();
        if (this.previousElytra && !elytra && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdfZ.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdfZ.INSTANCE.mode.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxV(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfY.Bounce)) {
            cir.setReturnValue((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfZ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaOb((class_746)class_310.method_1551().field_1724));
        }
        this.previousElytra = elytra;
    }

    @Redirect(method={"travel"}, at=@At(value="INVOKE", target="Lnet/minecraft/entity/LivingEntity;hasStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Z"), require=0)
    private boolean travelEffectHook(class_1309 instance, class_6880<class_1291> effect) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgR.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            if (effect == class_1294.field_5906 && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgR.INSTANCE.slowFalling.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                return false;
            }
            if (effect == class_1294.field_5902 && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgR.INSTANCE.levitation.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                return false;
            }
        }
        return instance.method_6059(effect);
    }

    @Redirect(method={"applyMovementInput"}, at=@At(value="INVOKE", target="Lnet/minecraft/entity/LivingEntity;isClimbing()Z"), require=0)
    public boolean climbingHook(class_1309 instance) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgP.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgP.INSTANCE.noClimb.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && class_1309.class.cast((Object)this) == class_310.method_1551().field_1724) {
            return false;
        }
        return instance.method_6101();
    }

    @Redirect(method={"applyClimbingSpeed"}, at=@At(value="INVOKE", target="Lnet/minecraft/entity/LivingEntity;isClimbing()Z"), require=0)
    public boolean climbingHook2(class_1309 instance) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgq.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaUJ() && class_1309.class.cast((Object)this) == class_310.method_1551().field_1724) {
            return false;
        }
        return instance.method_6101();
    }

    @Inject(method={"updateTrackedPositionAndAngles"}, at={@At(value="HEAD")})
    private void lerpToHook(double x2, double y2, double z2, float yRot, float xRot, int steps, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdI.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbs((class_1309)class_1309.class.cast((Object)this), x2, y2, z2, yRot, xRot, this.lastLerp));
        this.lastLerp = System.currentTimeMillis();
    }

    @Inject(method={"setSprinting"}, at={@At(value="HEAD")}, cancellable=true)
    public void setSprintingHook(boolean sprinting, CallbackInfo ci) {
        if (class_1309.class.cast((Object)this) == class_310.method_1551().field_1724) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdai event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdai.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcG();
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
            if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
                ci.cancel();
                sprinting = event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcH();
                super.method_5728(sprinting);
                class_1324 entityAttributeInstance = this.method_5996((class_6880<class_1320>)class_5134.field_23719);
                entityAttributeInstance.method_6200(field_6231.comp_2447());
                if (sprinting) {
                    entityAttributeInstance.method_26835(field_6231);
                }
            }
        }
    }
}

