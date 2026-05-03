/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 *  net.minecraft.class_1671
 *  net.minecraft.class_2394
 *  net.minecraft.class_2398
 *  net.minecraft.class_243
 *  net.minecraft.class_3417
 *  net.minecraft.class_3419
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdz;
import net.minecraft.class_1309;
import net.minecraft.class_1671;
import net.minecraft.class_2394;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_1671.class})
public class ad
implements \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw {
    @Shadow
    private int field_7613;

    @Inject(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/entity/projectile/FireworkRocketEntity;updateRotation()V", shift=At.Shift.AFTER)}, cancellable=true)
    private void hookTickPre(CallbackInfo ci) {
        class_1671 rocketEntity = (class_1671)class_1671.class.cast(this);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdW removeFireworkEvent = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdW.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbZ(rocketEntity);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)removeFireworkEvent);
        if (removeFireworkEvent.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            ci.cancel();
            if (this.field_7613 == 0 && !rocketEntity.method_5701()) {
                ad.mc.field_1687.method_43128(null, rocketEntity.method_23317(), rocketEntity.method_23318(), rocketEntity.method_23321(), class_3417.field_14702, class_3419.field_15256, 3.0f, 1.0f);
            }
            ++this.field_7613;
            if (ad.mc.field_1687.field_9236) {
                ad.mc.field_1687.method_8406((class_2394)class_2398.field_11248, rocketEntity.method_23317(), rocketEntity.method_23318(), rocketEntity.method_23321(), ad.mc.field_1687.field_9229.method_43059() * 0.05, -rocketEntity.method_18798().field_1351 * 0.5, ad.mc.field_1687.field_9229.method_43059() * 0.05);
            }
        }
    }

    @Redirect(method={"tick"}, at=@At(value="INVOKE", target="Lnet/minecraft/entity/LivingEntity;getRotationVector()Lnet/minecraft/util/math/Vec3d;"), require=0)
    public class_243 hook(class_1309 instance) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdz event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbd(instance, instance.method_36454(), instance.method_36455());
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            return event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbe();
        }
        return instance.method_5720();
    }
}

