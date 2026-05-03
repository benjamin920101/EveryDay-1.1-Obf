/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz
 *  net.minecraft.class_1041
 *  net.minecraft.class_1074
 *  net.minecraft.class_1132
 *  net.minecraft.class_1268
 *  net.minecraft.class_155
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_239
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_310
 *  net.minecraft.class_329
 *  net.minecraft.class_3965
 *  net.minecraft.class_4093
 *  net.minecraft.class_437
 *  net.minecraft.class_542
 *  net.minecraft.class_634
 *  net.minecraft.class_636
 *  net.minecraft.class_638
 *  net.minecraft.class_642
 *  net.minecraft.class_702
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdab;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffds;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdu;
import net.minecraft.class_1041;
import net.minecraft.class_1074;
import net.minecraft.class_1132;
import net.minecraft.class_1268;
import net.minecraft.class_155;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_329;
import net.minecraft.class_3965;
import net.minecraft.class_4093;
import net.minecraft.class_437;
import net.minecraft.class_542;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_642;
import net.minecraft.class_702;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_310.class})
public abstract class au
extends class_4093<Runnable> {
    @Shadow
    @Final
    public class_329 field_1705;
    @Shadow
    public int field_1771;
    @Shadow
    public class_746 field_1724;
    @Shadow
    public class_239 field_1765;
    @Shadow
    public class_636 field_1761;
    @Final
    @Shadow
    public class_702 field_1713;
    @Shadow
    public class_638 field_1687;
    @Shadow
    private class_1132 field_1766;
    @Shadow
    @Final
    private class_1041 field_1704;

    public au(String string) {
        super(string);
    }

    @Inject(method={"onResolutionChanged"}, at={@At(value="TAIL")})
    private void captureResize(CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdab(this.field_1704));
    }

    @Redirect(method={"render"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/systems/RenderSystem;limitDisplayFPS(I)V"), require=0)
    public void fpsHook(int fps) {
        if (!\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.fuckFPSLimit.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            RenderSystem.limitDisplayFPS((int)fps);
        }
    }

    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    void postWindowInit(class_542 args, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbU.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdob();
    }

    @Inject(method={"setScreen"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSetScreen(class_437 screen, CallbackInfo info) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdM event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdM.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbQ(screen);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            info.cancel();
        }
    }

    @Inject(method={"doAttack"}, at={@At(value="INVOKE", target="Lnet/minecraft/util/hit/HitResult;getType()Lnet/minecraft/util/hit/HitResult$Type;", shift=At.Shift.BEFORE)})
    public void onAttack(CallbackInfoReturnable<Boolean> cir) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaJ());
    }

    @Inject(method={"doAttack"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/network/ClientPlayerEntity;swingHand(Lnet/minecraft/util/Hand;)V", shift=At.Shift.AFTER)})
    public void onAttackPost(CallbackInfoReturnable<Boolean> cir) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaK());
    }

    @Inject(method={"disconnect(Lnet/minecraft/client/gui/screen/Screen;)V"}, at={@At(value="HEAD")})
    private void onDisconnect(class_437 screen, CallbackInfo info) {
        if (this.field_1687 != null) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdA.INSTANCE);
        }
    }

    @Inject(method={"disconnect(Lnet/minecraft/client/gui/screen/Screen;)V"}, at={@At(value="HEAD")})
    private void clearTitleMixin(class_437 screen, CallbackInfo info) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.titleFix.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            this.field_1705.method_34003();
            this.field_1705.method_1742();
        }
    }

    @Inject(method={"handleBlockBreaking"}, at={@At(value="HEAD")}, cancellable=true)
    private void handleBlockBreaking(boolean breaking, CallbackInfo ci) {
        if (this.field_1771 <= 0 && this.field_1724.method_6115() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhf.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbfk()) {
            if (breaking && this.field_1765 != null && this.field_1765.method_17783() == class_239.class_240.field_1332) {
                class_2350 direction;
                class_3965 blockHitResult = (class_3965)this.field_1765;
                class_2338 blockPos = blockHitResult.method_17777();
                if (!this.field_1687.method_8320(blockPos).method_26215() && this.field_1761.method_2902(blockPos, direction = blockHitResult.method_17780())) {
                    this.field_1713.method_3054(blockPos, direction);
                    this.field_1724.method_6104(class_1268.field_5808);
                }
            } else {
                this.field_1761.method_2925();
            }
            ci.cancel();
        }
    }

    @Inject(at={@At(value="HEAD")}, method={"tick()V"})
    public void tickHead(CallbackInfo info) {
        block2: {
            try {
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffds.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Pre));
            }
            catch (Exception e2) {
                e2.printStackTrace();
                if (!\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.debug.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) break block2;
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbM.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdmt("\u00a74An error has occurred (MinecraftClient.tick() [HEAD]) Message: [" + e2.getMessage() + "]");
            }
        }
    }

    @Inject(at={@At(value="TAIL")}, method={"tick()V"})
    public void tickTail(CallbackInfo info) {
        block2: {
            try {
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffds.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Post));
            }
            catch (Exception e2) {
                e2.printStackTrace();
                if (!\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.debug.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) break block2;
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbM.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdmt("\u00a74An error has occurred (MinecraftClient.tick() [TAIL]) Message: [" + e2.getMessage() + "]");
            }
        }
    }

    @Overwrite
    private String method_24287() {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE == null) {
            return "EveryDay: Loading..";
        }
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.titleOverride.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.windowTitle.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyy();
        }
        StringBuilder stringBuilder = new StringBuilder(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.windowTitle.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyy());
        stringBuilder.append(" ");
        stringBuilder.append(class_155.method_16673().method_48019());
        class_634 clientPlayNetworkHandler = this.method_1562();
        if (clientPlayNetworkHandler != null && clientPlayNetworkHandler.method_48296().method_10758()) {
            stringBuilder.append(" - ");
            class_642 serverInfo = this.method_1558();
            if (this.field_1766 != null && !this.field_1766.method_3860()) {
                stringBuilder.append(class_1074.method_4662((String)"title.singleplayer", (Object[])new Object[0]));
            } else if (serverInfo != null && serverInfo.method_52811()) {
                stringBuilder.append(class_1074.method_4662((String)"title.multiplayer.realms", (Object[])new Object[0]));
            } else if (!(this.field_1766 != null || serverInfo != null && serverInfo.method_2994())) {
                stringBuilder.append(class_1074.method_4662((String)"title.multiplayer.other", (Object[])new Object[0]));
            } else {
                stringBuilder.append(class_1074.method_4662((String)"title.multiplayer.lan", (Object[])new Object[0]));
            }
        }
        return stringBuilder.toString();
    }

    @Shadow
    public class_634 method_1562() {
        return null;
    }

    @Shadow
    public class_642 method_1558() {
        return null;
    }
}

