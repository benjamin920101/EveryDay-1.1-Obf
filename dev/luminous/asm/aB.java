/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.llamalad7.mixinextras.sugar.ref.LocalIntRef
 *  net.minecraft.class_355
 *  net.minecraft.class_640
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfC;
import java.util.Comparator;
import java.util.List;
import net.minecraft.class_355;
import net.minecraft.class_640;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_355.class})
public abstract class aB {
    @Final
    @Shadow
    private static Comparator<class_640> field_2156;

    @Shadow
    protected abstract List<class_640> method_48213();

    @Inject(method={"collectPlayerEntries"}, at={@At(value="HEAD")}, cancellable=true)
    private void collectPlayerEntriesHook(CallbackInfoReturnable<List<class_640>> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfC.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            cir.setReturnValue(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1724.field_3944.method_45732().stream().sorted(field_2156).limit(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfC.INSTANCE.size.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyc()).toList());
        }
    }

    @Inject(method={"render"}, at={@At(value="INVOKE", target="Ljava/lang/Math;min(II)I", shift=At.Shift.BEFORE)})
    private void hookRender(CallbackInfo ci, @Local(ordinal=5) LocalIntRef o2, @Local(ordinal=6) LocalIntRef p2) {
        int totalPlayers = this.method_48213().size();
        int newP = 1;
        int newO = (totalPlayers + newP - 1) / newP;
        while (newO > \u022b\ufffd\ufffd\u00fb\ufffd\ufffdfC.INSTANCE.columns.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyc()) {
            newO = (totalPlayers + ++newP - 1) / newP;
        }
        o2.set(newO);
        p2.set(newP);
    }
}

