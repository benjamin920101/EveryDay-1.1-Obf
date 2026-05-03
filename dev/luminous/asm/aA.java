/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_243
 *  net.minecraft.class_4050
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdap;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdv;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_4050;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_1657.class})
public class aA
implements \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw {
    @Inject(method={"canChangeIntoPose"}, at={@At(value="RETURN")}, cancellable=true)
    private void poseNotCollide(class_4050 pose, CallbackInfoReturnable<Boolean> cir) {
        if (class_1657.class.cast(this) == aA.mc.field_1724 && !\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.crawl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && pose == class_4050.field_18079) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"getBlockInteractionRange"}, at={@At(value="HEAD")}, cancellable=true)
    public void getBlockInteractionRangeHook(CallbackInfoReturnable<Double> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbfg()) {
            cir.setReturnValue((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf.INSTANCE.blockRange.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya());
        }
    }

    @Inject(method={"getEntityInteractionRange"}, at={@At(value="HEAD")}, cancellable=true)
    public void getEntityInteractionRangeHook(CallbackInfoReturnable<Double> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbfg()) {
            cir.setReturnValue((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf.INSTANCE.entityRange.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya());
        }
    }

    @Redirect(method={"updatePose"}, at=@At(value="INVOKE", target="Lnet/minecraft/entity/player/PlayerEntity;isFallFlying()Z"))
    private boolean hookUpdatePose(class_1657 instance) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdv elytraTransformEvent = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdv((class_1297)instance);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)elytraTransformEvent);
        if (elytraTransformEvent.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            return false;
        }
        return instance.method_6128();
    }

    @Inject(method={"jump"}, at={@At(value="HEAD")})
    private void onJumpPre(CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdG.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbq(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Pre));
    }

    @Inject(method={"jump"}, at={@At(value="RETURN")})
    private void onJumpPost(CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdG.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbq(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Post));
    }

    @Inject(method={"travel"}, at={@At(value="HEAD")}, cancellable=true)
    private void onTravelPre(class_243 movementInput, CallbackInfo ci) {
        class_1657 player = (class_1657)class_1657.class.cast(this);
        if (player != aA.mc.field_1724) {
            return;
        }
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdap event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdap.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdda(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Pre, player);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            ci.cancel();
            event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdap.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdda(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Post, player);
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        }
    }

    @Inject(method={"travel"}, at={@At(value="RETURN")})
    private void onTravelPost(class_243 movementInput, CallbackInfo ci) {
        class_1657 player = (class_1657)class_1657.class.cast(this);
        if (player != aA.mc.field_1724) {
            return;
        }
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdap event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdap.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdda(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Post, player);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
    }
}

