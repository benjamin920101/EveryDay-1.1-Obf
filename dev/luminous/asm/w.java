/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhl
 *  net.minecraft.class_1922
 *  net.minecraft.class_2338
 *  net.minecraft.class_259
 *  net.minecraft.class_265
 *  net.minecraft.class_2680
 *  net.minecraft.class_3726
 *  net.minecraft.class_4970
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdn;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_4970.class})
public abstract class w {
    @Inject(method={"getAmbientOcclusionLightLevel"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetAmbientOcclusionLightLevel(class_2680 state, class_1922 world, class_2338 pos, CallbackInfoReturnable<Float> info) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdn event = (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdn)\u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdn.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdat());
        if (event.lightLevel != -1.0f) {
            info.setReturnValue((Object)Float.valueOf(event.lightLevel));
        }
    }

    @Inject(method={"getCollisionShape"}, at={@At(value="HEAD")}, cancellable=true)
    private void onComputeNextCollisionBox(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhl.INSTANCE != null && pos.equals((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbgB()) && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhl.INSTANCE.noCollide.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhl.ghost) {
            cir.setReturnValue((Object)class_259.method_1073());
        }
    }
}

