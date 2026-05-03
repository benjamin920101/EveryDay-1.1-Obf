/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq
 *  net.minecraft.class_4970$class_4971
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs;
import net.minecraft.class_4970;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_4970.class_4971.class})
public class y {
    @Inject(method={"getLuminance"}, at={@At(value="HEAD")}, cancellable=true)
    public void getLuminanceHook(CallbackInfoReturnable<Integer> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdHa()) {
            return;
        }
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.customLuminance.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            cir.setReturnValue((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.luminance.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyc());
        }
    }
}

