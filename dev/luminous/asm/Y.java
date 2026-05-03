/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ
 *  net.minecraft.class_1747
 *  net.minecraft.class_1799
 *  net.minecraft.class_2480
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 *  net.minecraft.class_4587
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_2480;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_332.class})
public class Y {
    @Unique
    private static final class_1799[] ITEMS = new class_1799[27];
    @Final
    @Shadow
    private class_4587 field_44657;

    @Inject(method={"drawItemInSlot(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V"}, at={@At(value="TAIL")})
    public void onDrawItem(class_327 textRenderer, class_1799 stack, int x2, int y2, String countOverride, CallbackInfo ci) {
        class_1747 blockItem;
        class_1799[] class_1799Array;
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ.INSTANCE.icon.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && (class_1799Array = stack.method_7909()) instanceof class_1747 && (blockItem = (class_1747)class_1799Array).method_7711() instanceof class_2480) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaMi((class_1799)stack, (class_1799[])ITEMS);
            for (class_1799 itemStack : ITEMS) {
                if (itemStack.method_7960()) continue;
                this.field_44657.method_22903();
                this.field_44657.method_22905(0.5f, 0.5f, 1.0f);
                this.method_51427(itemStack, x2 * 2 + 20, y2 * 2 + 20);
                this.field_44657.method_22909();
                return;
            }
        }
    }

    @Shadow
    public void method_51427(class_1799 item, int x2, int y2) {
    }
}

