/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgP
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhQ
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_310
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArgs
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.invoke.arg.Args
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdai;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhQ;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value={class_1297.class})
public abstract class aa {
    @Shadow
    private static final int field_29976 = 3;

    @Inject(method={"changeLookDirection"}, at={@At(value="HEAD")}, cancellable=true)
    private void hookChangeLookDirection(double cursorDeltaX, double cursorDeltaY, CallbackInfo ci) {
        if (class_1297.class.cast(this) == \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1724) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ lookDirectionEvent = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbB((class_1297)class_1297.class.cast(this), cursorDeltaX, cursorDeltaY);
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)lookDirectionEvent);
            if (lookDirectionEvent.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
                ci.cancel();
            }
        }
    }

    @Inject(at={@At(value="HEAD")}, method={"isInvisibleTo(Lnet/minecraft/entity/player/PlayerEntity;)Z"}, cancellable=true)
    private void onIsInvisibleCheck(class_1657 message, CallbackInfoReturnable<Boolean> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.invisible.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"isGlowing"}, at={@At(value="HEAD")}, cancellable=true)
    void isGlowingHook(CallbackInfoReturnable<Boolean> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhQ.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            cir.setReturnValue((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhQ.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbtu((class_1297)class_1297.class.cast(this)));
        }
    }

    @ModifyArgs(method={"pushAwayFrom"}, at=@At(value="INVOKE", target="Lnet/minecraft/entity/Entity;addVelocity(DDD)V"))
    private void pushAwayFromHook(Args args) {
        if (class_1297.class.cast(this) == class_310.method_1551().field_1724 && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgP.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgP.INSTANCE.entityPush.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            args.set(0, (Object)0.0);
            args.set(1, (Object)0.0);
            args.set(2, (Object)0.0);
        }
    }

    @Inject(method={"isOnFire"}, at={@At(value="HEAD")}, cancellable=true)
    void isOnFireHook(CallbackInfoReturnable<Boolean> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.fireEntity.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"setSprinting"}, at={@At(value="HEAD")}, cancellable=true)
    public void setSprintingHook(boolean sprinting, CallbackInfo ci) {
        if (class_1297.class.cast(this) == class_310.method_1551().field_1724) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdai event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdai.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcG();
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
            if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
                ci.cancel();
                sprinting = event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcH();
                this.method_5729(3, sprinting);
            }
        }
    }

    @Shadow
    protected void method_5729(int index, boolean value) {
    }
}

