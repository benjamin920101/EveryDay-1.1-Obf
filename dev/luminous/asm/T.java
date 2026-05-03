/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1297$class_5529
 *  net.minecraft.class_1937
 *  net.minecraft.class_243
 *  net.minecraft.class_2874
 *  net.minecraft.class_3695
 *  net.minecraft.class_5269
 *  net.minecraft.class_5294
 *  net.minecraft.class_5294$class_5297
 *  net.minecraft.class_5321
 *  net.minecraft.class_5455
 *  net.minecraft.class_638
 *  net.minecraft.class_6880
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdx;
import java.awt.Color;
import java.util.function.Supplier;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_2874;
import net.minecraft.class_3695;
import net.minecraft.class_5269;
import net.minecraft.class_5294;
import net.minecraft.class_5321;
import net.minecraft.class_5455;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_638.class})
public abstract class T
extends class_1937 {
    @Unique
    private final class_5294 overworld = new class_5294.class_5297();

    protected T(class_5269 properties, class_5321<class_1937> registryRef, class_5455 registryManager, class_6880<class_2874> dimensionEntry, Supplier<class_3695> profiler, boolean isClient, boolean debugWorld, long biomeAccess, int maxChainedNeighborUpdates) {
        super(properties, registryRef, registryManager, dimensionEntry, profiler, isClient, debugWorld, biomeAccess, maxChainedNeighborUpdates);
    }

    @Inject(method={"tickEntity"}, at={@At(value="HEAD")}, cancellable=true)
    public void onTickEntity(class_1297 entity, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaj event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaj.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcL(entity);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            ci.cancel();
        }
    }

    @Inject(method={"addEntity"}, at={@At(value="HEAD")}, cancellable=true)
    public void onAddEntity(class_1297 entity, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdw event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaM(entity);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            ci.cancel();
        }
    }

    @Inject(method={"removeEntity"}, at={@At(value="HEAD")})
    private void hookRemoveEntity(int entityId, class_1297.class_5529 removalReason, CallbackInfo ci) {
        class_1297 entity = this.method_8469(entityId);
        if (entity == null) {
            return;
        }
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdV removeEntityEvent = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdV.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbW(entity, removalReason);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)removeEntityEvent);
    }

    @Inject(method={"addEntity"}, at={@At(value="TAIL")})
    public void onAddEntityTail(class_1297 entity, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdx event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaO(entity);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
    }

    @Inject(method={"getSkyColor"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetSkyColor(class_243 cameraPos, float tickDelta, CallbackInfoReturnable<class_243> info) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.sky.booleanValue) {
            Color sky = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.sky.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB();
            info.setReturnValue((Object)new class_243((double)sky.getRed() / 255.0, (double)sky.getGreen() / 255.0, (double)sky.getBlue() / 255.0));
        }
    }

    @Inject(method={"getCloudsColor"}, at={@At(value="HEAD")}, cancellable=true)
    private void hookGetCloudsColor(float tickDelta, CallbackInfoReturnable<class_243> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.cloud.booleanValue) {
            Color sky = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.cloud.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB();
            cir.setReturnValue((Object)new class_243((double)sky.getRed() / 255.0, (double)sky.getGreen() / 255.0, (double)sky.getBlue() / 255.0));
        }
    }

    @Inject(method={"getDimensionEffects"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetSkyProperties(CallbackInfoReturnable<class_5294> info) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.forceOverworld.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            info.setReturnValue((Object)this.overworld);
        }
    }

    public float method_8430(float delta) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.weather.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() ? 0.0f : super.method_8430(delta);
    }

    public float method_8478(float delta) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.weather.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() ? 0.0f : super.method_8478(delta);
    }
}

