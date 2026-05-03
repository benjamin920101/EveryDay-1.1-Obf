/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz
 *  net.minecraft.class_124
 *  net.minecraft.class_309
 *  net.minecraft.class_333
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz;
import net.minecraft.class_124;
import net.minecraft.class_309;
import net.minecraft.class_333;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_309.class})
public class an
implements \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw {
    @Inject(method={"onKey"}, at={@At(value="HEAD")})
    private void onKey(long windowPointer, int key, int scanCode, int action, int modifiers, CallbackInfo ci) {
        block4: {
            try {
                if (action == 1) {
                    \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.MODULE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoR(key);
                }
                if (action == 0) {
                    \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.MODULE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoQ(key);
                }
            }
            catch (Exception e2) {
                e2.printStackTrace();
                if (!\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.debug.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) break block4;
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbM.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdmt(String.valueOf(class_124.field_1079) + "[ERROR] onKey " + e2.getMessage());
            }
        }
    }

    @Redirect(method={"onKey"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/util/NarratorManager;isActive()Z"), require=0)
    public boolean hook(class_333 instance) {
        return false;
    }
}

