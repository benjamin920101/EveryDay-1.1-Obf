/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq
 *  net.minecraft.class_1293
 *  net.minecraft.class_1294
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1675
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_2374
 *  net.minecraft.class_238
 *  net.minecraft.class_239
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_3965
 *  net.minecraft.class_3966
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_5636
 *  net.minecraft.class_757
 *  net.minecraft.class_7833
 *  net.minecraft.class_9779
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdht;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhz;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1675;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2374;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_5636;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_757.class})
public class ag {
    @Shadow
    @Final
    class_310 field_4015;
    @Shadow
    private float field_4019;
    @Shadow
    private float field_3999;
    @Shadow
    private boolean field_4001;
    @Shadow
    private float field_4005;
    @Shadow
    private float field_3988;
    @Shadow
    private float field_4004;
    @Shadow
    private float field_4025;
    @Unique
    private class_1297 cameraEntity;
    @Unique
    private float originalYaw;
    @Unique
    private float originalPitch;

    @Shadow
    private static class_239 method_56154(class_239 hitResult, class_243 cameraPos, double interactionRange) {
        class_243 vec3d = hitResult.method_17784();
        if (!vec3d.method_24802((class_2374)cameraPos, interactionRange)) {
            class_243 vec3d2 = hitResult.method_17784();
            class_2350 direction = class_2350.method_10142((double)(vec3d2.field_1352 - cameraPos.field_1352), (double)(vec3d2.field_1351 - cameraPos.field_1351), (double)(vec3d2.field_1350 - cameraPos.field_1350));
            return class_3965.method_17778((class_243)vec3d2, (class_2350)direction, (class_2338)class_2338.method_49638((class_2374)vec3d2));
        }
        return hitResult;
    }

    @Inject(method={"showFloatingItem"}, at={@At(value="HEAD")}, cancellable=true)
    private void onShowFloatingItem(class_1799 floatingItem, CallbackInfo info) {
        if (floatingItem.method_7909() == class_1802.field_8288 && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.totem.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            info.cancel();
        }
    }

    @Inject(method={"tiltViewWhenHurt"}, at={@At(value="HEAD")}, cancellable=true)
    private void tiltViewWhenHurtHook(class_4587 matrices, float tickDelta, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.hurtCam.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            ci.cancel();
        }
    }

    @Inject(method={"shouldRenderBlockOutline"}, at={@At(value="HEAD")}, cancellable=true)
    public void hookOutline(CallbackInfoReturnable<Boolean> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(at={@At(value="FIELD", target="Lnet/minecraft/client/render/GameRenderer;renderHand:Z", opcode=180, ordinal=0)}, method={"renderWorld"})
    void render3dHook(class_9779 tickCounter, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdHa()) {
            return;
        }
        class_4184 camera = class_310.method_1551().field_1773.method_19418();
        class_4587 matrixStack = new class_4587();
        matrixStack.method_22907(class_7833.field_40714.rotationDegrees(camera.method_19329()));
        matrixStack.method_22907(class_7833.field_40716.rotationDegrees(camera.method_19330() + 180.0f));
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbC.lastProjMat.set((Matrix4fc)RenderSystem.getProjectionMatrix());
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbC.lastModMat.set((Matrix4fc)RenderSystem.getModelViewMatrix());
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbC.lastWorldSpaceMatrix.set((Matrix4fc)matrixStack.method_23760().method_23761());
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.FPS.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdnW();
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.MODULE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoW(matrixStack);
    }

    @Inject(at={@At(value="TAIL")}, method={"renderWorld"})
    void render3dTail(class_9779 tickCounter, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.INSTANCE.hand.booleanValue) {
            RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        }
    }

    @Inject(method={"getFov(Lnet/minecraft/client/render/Camera;FZ)D"}, at={@At(value="HEAD")}, cancellable=true)
    public void getFov(class_4184 camera, float tickDelta, boolean changingFov, CallbackInfoReturnable<Double> ci) {
        if (!this.field_4001 && (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhz.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() || \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhX.on)) {
            class_5636 cameraSubmersionType;
            double d2 = 70.0;
            if (changingFov) {
                if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhz.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
                    double fov = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhz.INSTANCE.fov.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya();
                    if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhX.on) {
                        ci.setReturnValue((Object)Math.min(Math.max(fov - \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhX.INSTANCE.currentFov, 1.0), 177.0));
                    } else {
                        ci.setReturnValue((Object)fov);
                    }
                    return;
                }
                d2 = ((Integer)this.field_4015.field_1690.method_41808().method_41753()).intValue();
                d2 *= (double)class_3532.method_16439((float)tickDelta, (float)this.field_3999, (float)this.field_4019);
                if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhX.on) {
                    d2 = Math.min(Math.max(d2 - \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhX.INSTANCE.currentFov, 1.0), 177.0);
                }
            } else if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhz.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
                ci.setReturnValue((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhz.INSTANCE.itemFov.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya());
                return;
            }
            if (camera.method_19331() instanceof class_1309 && ((class_1309)camera.method_19331()).method_29504()) {
                float f2 = Math.min((float)((class_1309)camera.method_19331()).field_6213 + tickDelta, 20.0f);
                d2 /= (double)((1.0f - 500.0f / (f2 + 500.0f)) * 2.0f + 1.0f);
            }
            if ((cameraSubmersionType = camera.method_19334()) == class_5636.field_27885 || cameraSubmersionType == class_5636.field_27886) {
                d2 *= class_3532.method_16436((double)((Double)this.field_4015.field_1690.method_42454().method_41753()), (double)1.0, (double)0.8571428656578064);
            }
            ci.setReturnValue((Object)d2);
        }
    }

    @Inject(method={"getNightVisionStrength"}, at={@At(value="HEAD")}, cancellable=true)
    private static void getNightVisionStrengthHook(class_1309 entity, float tickDelta, CallbackInfoReturnable<Float> cir) {
        class_1293 statusEffectInstance = entity.method_6112(class_1294.field_5925);
        if (statusEffectInstance == null) {
            cir.setReturnValue((Object)Float.valueOf(1.0f));
        }
    }

    @Inject(method={"renderWorld"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/render/GameRenderer;renderHand(Lnet/minecraft/client/render/Camera;FLorg/joml/Matrix4f;)V", shift=At.Shift.AFTER)})
    public void postRender3dHook(class_9779 tickCounter, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.SHADER.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdrM();
    }

    @Inject(method={"getBasicProjectionMatrix"}, at={@At(value="TAIL")}, cancellable=true)
    public void getBasicProjectionMatrixHook(double fov, CallbackInfoReturnable<Matrix4f> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdht.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            class_4587 matrixStack = new class_4587();
            matrixStack.method_23760().method_23761().identity();
            if (this.field_4005 != 1.0f) {
                matrixStack.method_46416(this.field_3988, -this.field_4004, 0.0f);
                matrixStack.method_22905(this.field_4005, this.field_4005, 1.0f);
            }
            matrixStack.method_23760().method_23761().mul((Matrix4fc)new Matrix4f().setPerspective((float)(fov * 0.01745329238474369), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdht.INSTANCE.ratio.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb(), 0.05f, this.field_4025 * 4.0f));
            cir.setReturnValue((Object)matrixStack.method_23760().method_23761());
        }
    }

    @Inject(method={"findCrosshairTarget"}, at={@At(value="HEAD")}, cancellable=true)
    private void findCrosshairTarget(class_1297 camera, double blockInteractionRange, double entityInteractionRange, float tickDelta, CallbackInfoReturnable<class_239> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            cir.setReturnValue((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbG.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdlw(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbeL(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbeM(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbeN(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbeO(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbeP()));
            return;
        }
        double d2 = Math.max(blockInteractionRange, entityInteractionRange);
        double e2 = class_3532.method_33723((double)d2);
        class_243 vec3d = camera.method_5836(tickDelta);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf.INSTANCE.isActive = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbfm();
        class_239 hitResult = camera.method_5745(d2, tickDelta, false);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf.INSTANCE.isActive = false;
        double f2 = hitResult.method_17784().method_1025(vec3d);
        if (hitResult.method_17783() != class_239.class_240.field_1333) {
            e2 = f2;
            d2 = Math.sqrt(f2);
        }
        class_243 vec3d2 = camera.method_5828(tickDelta);
        class_243 vec3d3 = vec3d.method_1031(vec3d2.field_1352 * d2, vec3d2.field_1351 * d2, vec3d2.field_1350 * d2);
        class_238 box = camera.method_5829().method_18804(vec3d2.method_1021(d2)).method_1009(1.0, 1.0, 1.0);
        if (!\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbfl()) {
            class_3966 entityHitResult = class_1675.method_18075((class_1297)camera, (class_243)vec3d, (class_243)vec3d3, (class_238)box, entity -> !entity.method_7325() && entity.method_5863(), (double)e2);
            cir.setReturnValue((Object)(entityHitResult != null && entityHitResult.method_17784().method_1025(vec3d) < f2 ? ag.method_56154((class_239)entityHitResult, vec3d, entityInteractionRange) : ag.method_56154(hitResult, vec3d, blockInteractionRange)));
        } else {
            cir.setReturnValue((Object)ag.method_56154(hitResult, vec3d, blockInteractionRange));
        }
    }
}

