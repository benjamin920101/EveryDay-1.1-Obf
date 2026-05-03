/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ
 *  net.minecraft.class_1703
 *  net.minecraft.class_1735
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2561
 *  net.minecraft.class_332
 *  net.minecraft.class_3936
 *  net.minecraft.class_437
 *  net.minecraft.class_465
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3936;
import net.minecraft.class_437;
import net.minecraft.class_465;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_465.class})
public abstract class ah<T extends class_1703>
extends class_437
implements class_3936<T> {
    @Unique
    private static final class_1799[] ITEMS = new class_1799[27];
    @Shadow
    @Nullable
    protected class_1735 field_2787;
    @Shadow
    protected int field_2776;
    @Shadow
    protected int field_2800;

    protected ah(class_2561 title) {
        super(title);
    }

    @Inject(method={"mouseClicked"}, at={@At(value="HEAD")}, cancellable=true)
    private void mouseClicked(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
        class_1799 itemStack;
        if (button == 2 && this.field_2787 != null && !this.field_2787.method_7677().method_7960() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1724.field_7512.method_34255().method_7960() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaMh((class_1799)(itemStack = this.field_2787.method_7677())) || itemStack.method_7909() == class_1802.field_8466 && \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.PLAYER.known)) {
            cir.setReturnValue((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaMj((class_1799)this.field_2787.method_7677(), (class_1799[])ITEMS, (boolean)false));
        }
    }

    @Inject(method={"render"}, at={@At(value="RETURN")})
    private void onRender(class_332 context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ.INSTANCE.toolTips.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && this.field_2787 != null && !this.field_2787.method_7677().method_7960() && this.field_22787.field_1724.field_7498.method_34255().method_7960() && (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaMh((class_1799)this.field_2787.method_7677()) || this.field_2787.method_7677().method_7909() == class_1802.field_8466 && \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.PLAYER.known)) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaMf((class_332)context, (int)mouseX, (int)mouseY, (class_1799)this.field_2787.method_7677());
        }
    }

    @Shadow
    public abstract void method_25420(class_332 var1, int var2, int var3, float var4);
}

