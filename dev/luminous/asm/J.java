/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1922
 *  net.minecraft.class_4184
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

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhv;
import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value={class_4184.class})
public abstract class J {
    @Shadow
    private boolean field_18719;

    @Shadow
    protected abstract float method_19318(float var1);

    @ModifyArgs(method={"update"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/render/Camera;moveBy(FFF)V", ordinal=0))
    private void modifyCameraDistance(Args args) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhv.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            args.set(0, (Object)Float.valueOf(-this.method_19318((float)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhv.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbnL())));
        }
    }

    @Inject(method={"clipToSpace"}, at={@At(value="HEAD")}, cancellable=true)
    private void onClipToSpace(float f2, CallbackInfoReturnable<Float> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhv.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            cir.setReturnValue((Object)Float.valueOf((float)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhv.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbnL()));
        }
    }

    @Inject(method={"update"}, at={@At(value="TAIL")})
    private void updateHook(class_1922 area, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            this.field_18719 = true;
        }
    }

    @ModifyArgs(method={"update"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/render/Camera;setRotation(FF)V"))
    private void setRotationHook(Args args) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            args.setAll(new Object[]{Float.valueOf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbeL()), Float.valueOf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbeM())});
        } else if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhd.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            args.setAll(new Object[]{Float.valueOf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhd.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbez()), Float.valueOf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhd.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbeA())});
        }
    }

    @ModifyArgs(method={"update"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/render/Camera;setPos(DDD)V"))
    private void setPosHook(Args args) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            args.setAll(new Object[]{\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbeN(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbeO(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbeP()});
        } else if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhE.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqm()) {
            args.setAll(new Object[]{\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhE.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqo(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhE.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqp(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhE.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqq()});
        }
    }
}

