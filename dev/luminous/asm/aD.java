/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_364
 *  net.minecraft.class_4068
 *  net.minecraft.class_437
 *  net.minecraft.class_8030
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_364;
import net.minecraft.class_4068;
import net.minecraft.class_437;
import net.minecraft.class_8030;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_437.class})
public class aD {
    @Shadow
    public int field_22789;
    @Shadow
    public int field_22790;
    @Shadow
    protected class_310 field_22787;

    @Inject(method={"renderBackground"}, at={@At(value="HEAD")}, cancellable=true)
    public void renderInGameBackgroundHook(class_332 context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        ci.cancel();
        if (this.field_22787.field_1687 == null) {
            this.method_57728(context, delta);
        }
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.darkening.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            this.method_57735(context);
        }
        if (this.field_22787.field_1687 != null && \u022b\ufffd\ufffd\u00fb\ufffd\ufffddw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJX().tint.booleanValue) {
            context.method_25296(0, 0, this.field_22789, this.field_22790, \u022b\ufffd\ufffd\u00fb\ufffd\ufffddw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJX().tint.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJX().endColor.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB());
        }
    }

    @Shadow
    protected void method_57728(class_332 context, float delta) {
    }

    @Shadow
    protected void method_57735(class_332 context) {
    }

    @Shadow
    public void method_25419() {
    }

    @Shadow
    public class_8030 method_48202() {
        return null;
    }

    @Shadow
    protected <T extends class_364 & class_4068> T method_37063(T drawableElement) {
        return null;
    }
}

