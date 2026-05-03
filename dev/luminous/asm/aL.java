/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockOcclusionCache
 *  net.minecraft.class_1922
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_2680
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package dev.luminous.asm;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhV;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockOcclusionCache;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={BlockOcclusionCache.class}, remap=false)
public abstract class aL {
    @ModifyReturnValue(method={"shouldDrawSide"}, at={@At(value="RETURN")})
    private boolean shouldDrawSide(boolean original, class_2680 state, class_1922 view, class_2338 pos, class_2350 facing) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhV.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhV.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvD(state, view, pos, facing, original);
        }
        return original;
    }
}

