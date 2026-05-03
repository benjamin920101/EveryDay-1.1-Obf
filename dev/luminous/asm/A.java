/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 *  net.minecraft.class_1741
 *  net.minecraft.class_2960
 *  net.minecraft.class_4587
 *  net.minecraft.class_4597
 *  net.minecraft.class_572
 *  net.minecraft.class_6880
 *  net.minecraft.class_8053
 *  net.minecraft.class_970
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG;
import net.minecraft.class_1309;
import net.minecraft.class_1741;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_572;
import net.minecraft.class_6880;
import net.minecraft.class_8053;
import net.minecraft.class_970;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_970.class})
public class A<T extends class_1309, A extends class_572<T>> {
    @Inject(method={"renderArmorParts"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderArmorParts(class_4587 matrices, class_4597 vertexConsumers, int light, A model, int i2, class_2960 identifier, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.armorParts.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            ci.cancel();
        }
    }

    @Inject(method={"renderTrim"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderArmorTrim(class_6880<class_1741> armorMaterial, class_4587 matrices, class_4597 vertexConsumers, int light, class_8053 trim, A model, boolean leggings, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.armorTrim.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            ci.cancel();
        }
    }

    @Inject(method={"renderGlint"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderArmorGlint(class_4587 matrices, class_4597 vertexConsumers, int light, A model, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.armorGlint.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            ci.cancel();
        }
    }
}

