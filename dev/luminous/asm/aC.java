/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_9779$class_9781
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdam;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_9779.class_9781.class})
public class aC {
    @Shadow
    private float field_51958;
    @Shadow
    private float field_51959;
    @Shadow
    private long field_51962;
    @Final
    @Shadow
    private float field_51964;

    @Inject(method={"beginRenderTick(J)I"}, at={@At(value="HEAD")}, cancellable=true)
    private void beginRenderTickHook(long timeMillis, CallbackInfoReturnable<Integer> cir) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdam event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdam.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcO();
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (!event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            float timer = event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcR() ? event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcP() : \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.TIMER.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdtu();
            if (timer == 1.0f) {
                return;
            }
            this.field_51958 = (float)(timeMillis - this.field_51962) / this.field_51964 * timer;
            this.field_51962 = timeMillis;
            this.field_51959 += this.field_51958;
            int i2 = (int)this.field_51959;
            this.field_51959 -= (float)i2;
            cir.setReturnValue((Object)i2);
        }
    }
}

