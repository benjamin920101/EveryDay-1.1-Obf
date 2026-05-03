/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_4002
 *  net.minecraft.class_638
 *  net.minecraft.class_734
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import dev.luminous.asm.ay;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdao;
import java.awt.Color;
import net.minecraft.class_4002;
import net.minecraft.class_638;
import net.minecraft.class_734;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_734.class})
public abstract class aI
extends ay {
    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    private void hookInit(class_638 world, double x2, double y2, double z2, double velocityX, double velocityY, double velocityZ, class_4002 spriteProvider, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcX(velocityX, velocityY, velocityZ);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            this.field_3852 = event.velocityX;
            this.field_3869 = event.velocityY;
            this.field_3850 = event.velocityZ;
            Color color = event.color;
            if (color != null) {
                this.method_3084((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f);
                this.method_3083((float)color.getAlpha() / 255.0f);
            }
        }
    }
}

