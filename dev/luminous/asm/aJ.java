/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdeK
 *  net.minecraft.class_1937
 *  net.minecraft.class_2246
 *  net.minecraft.class_2338
 *  net.minecraft.class_2680
 *  net.minecraft.class_2818
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffday;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdeK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_1937.class})
public abstract class aJ {
    @Inject(method={"getBlockState"}, at={@At(value="HEAD")}, cancellable=true)
    public void blockStateHook(class_2338 pos, CallbackInfoReturnable<class_2680> cir) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1687 != null && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1687.method_24794(pos)) {
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdeK.airList.contains(pos)) {
                cir.setReturnValue((Object)class_2246.field_10124.method_9564());
                return;
            }
            if (!\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.mioCompatible.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                class_2818 worldChunk;
                class_2680 tempState;
                boolean terrainIgnore = \u022b\ufffd\ufffd\u00fb\ufffd\ufffday.terrainIgnore;
                class_2338 modifyPos = \u022b\ufffd\ufffd\u00fb\ufffd\ufffday.modifyPos;
                class_2680 modifyBlockState = \u022b\ufffd\ufffd\u00fb\ufffd\ufffday.modifyBlockState;
                if (terrainIgnore || modifyPos != null) {
                    class_2818 worldChunk2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1687.method_8497(pos.method_10263() >> 4, pos.method_10260() >> 4);
                    class_2680 tempState2 = worldChunk2.method_8320(pos);
                    if (modifyPos != null && modifyBlockState != null && pos.equals((Object)modifyPos)) {
                        cir.setReturnValue((Object)modifyBlockState);
                        return;
                    }
                    if (terrainIgnore) {
                        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffda.HOLE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoN(tempState2.method_26204())) {
                            return;
                        }
                        cir.setReturnValue((Object)class_2246.field_10124.method_9564());
                    }
                } else if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf.INSTANCE.isActive && (tempState = (worldChunk = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1687.method_8497(pos.method_10263() >> 4, pos.method_10260() >> 4)).method_8320(pos)).method_26204() == class_2246.field_9987) {
                    cir.setReturnValue((Object)class_2246.field_10124.method_9564());
                }
            }
        }
    }
}

