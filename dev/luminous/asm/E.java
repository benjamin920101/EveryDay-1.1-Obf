/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgq
 *  net.minecraft.class_1922
 *  net.minecraft.class_1935
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_2680
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhV;
import net.minecraft.class_1922;
import net.minecraft.class_1935;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_2248.class})
public abstract class E
implements class_1935 {
    @Inject(at={@At(value="HEAD")}, method={"getVelocityMultiplier()F"}, cancellable=true)
    private void onGetVelocityMultiplier(CallbackInfoReturnable<Float> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgq.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaUI() && cir.getReturnValueF() < 1.0f) {
            cir.setReturnValue((Object)Float.valueOf(1.0f));
        }
    }

    @ModifyReturnValue(method={"shouldDrawSide"}, at={@At(value="RETURN")})
    private static boolean onShouldDrawSide(boolean original, class_2680 state, class_1922 world, class_2338 pos, class_2350 side, class_2338 blockPos) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhV xray = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhV.INSTANCE;
        if (xray.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            return xray.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvD(state, world, pos, side, original);
        }
        return original;
    }
}

