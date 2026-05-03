/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_5294
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs;
import java.awt.Color;
import net.minecraft.class_5294;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_5294.class})
public class W {
    @Inject(method={"getFogColorOverride"}, at={@At(value="HEAD")}, cancellable=true)
    private void hookGetFogColorOverride(float skyAngle, float tickDelta, CallbackInfoReturnable<float[]> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.dimensionColor.booleanValue) {
            Color color = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.dimensionColor.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB();
            cir.setReturnValue((Object)new float[]{(float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f, 1.0f});
        }
    }
}

