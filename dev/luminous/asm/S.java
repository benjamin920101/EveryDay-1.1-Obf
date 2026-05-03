/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_3965
 *  net.minecraft.class_636
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Constant
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyConstant
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdr;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_636.class})
public class S {
    @Shadow
    private class_1799 field_3718;

    @ModifyVariable(method={"isCurrentlyBreaking"}, at=@At(value="STORE"))
    private class_1799 stack(class_1799 stack) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbfi() ? this.field_3718 : stack;
    }

    @ModifyConstant(method={"updateBlockBreakingProgress"}, constant={@Constant(intValue=5)})
    private int MiningCooldownFix(int value) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbfj() ? 0 : value;
    }

    @Inject(method={"interactItem"}, at={@At(value="HEAD")}, cancellable=true)
    private void hookInteractItem(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdE event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbn(hand);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            cir.setReturnValue((Object)class_1269.field_5811);
        }
    }

    @Inject(method={"interactItem"}, at={@At(value="RETURN")})
    private void hookInteractItemReturn(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbo(hand));
    }

    @Inject(method={"interactBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void hookInteractBlock(class_746 player, class_1268 hand, class_3965 hitResult, CallbackInfoReturnable<class_1269> cir) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdD event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbl(hand);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            cir.setReturnValue((Object)class_1269.field_5811);
        }
    }

    @Inject(method={"interactBlock"}, at={@At(value="RETURN")})
    private void hookInteractBlockReturn(class_746 player, class_1268 hand, class_3965 hitResult, CallbackInfoReturnable<class_1269> cir) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbm(hand));
    }

    @Inject(method={"cancelBlockBreaking"}, at={@At(value="HEAD")}, cancellable=true)
    private void hookCancelBlockBreaking(CallbackInfo callbackInfo) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbfh()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"attackBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void onAttackBlock(class_2338 pos, class_2350 direction, CallbackInfoReturnable<Boolean> cir) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdr event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdr.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaE(pos, direction);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            cir.setReturnValue((Object)false);
        }
    }
}

