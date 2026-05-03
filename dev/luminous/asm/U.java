/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1937
 *  net.minecraft.class_2338
 *  net.minecraft.class_243
 *  net.minecraft.class_2560
 *  net.minecraft.class_2680
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgi;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2560;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_2560.class})
public class U {
    @Inject(at={@At(value="HEAD")}, method={"onEntityCollision"}, cancellable=true)
    private void onGetVelocityMultiplier(class_2680 state, class_1937 world, class_2338 pos, class_1297 entity, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgi.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1690.field_1832.method_1434() || !\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgi.INSTANCE.onlySneak.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr())) {
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgi.INSTANCE.mode.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxV(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgh.Ignore)) {
                ci.cancel();
                entity.method_38785();
            } else if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgi.INSTANCE.mode.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxV(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgh.Custom)) {
                ci.cancel();
                entity.method_5844(state, new class_243(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgi.INSTANCE.xZSlow.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya() / 100.0, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgi.INSTANCE.ySlow.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya() / 100.0, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgi.INSTANCE.xZSlow.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya() / 100.0));
            }
        }
    }
}

