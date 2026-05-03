/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddK
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  net.minecraft.class_310
 *  net.minecraft.class_329
 *  net.minecraft.class_332
 *  net.minecraft.class_3486
 *  net.minecraft.class_9779
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhx;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_3486;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_329.class})
public abstract class aj {
    @Final
    @Shadow
    private class_310 field_2035;
    @Unique
    final Color minColor = new Color(196, 0, 0);
    @Unique
    final Color maxColor = new Color(0, 227, 0);

    @Inject(method={"renderPortalOverlay"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderPortalOverlay(class_332 context, float nauseaStrength, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.portal.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            ci.cancel();
        }
    }

    @Inject(method={"renderStatusEffectOverlay"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderStatusEffectOverlay(CallbackInfo info) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.potionsIcon.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            info.cancel();
        }
    }

    @Inject(method={"renderMainHud"}, at={@At(value="TAIL")})
    private void onRenderMainHud(class_332 context, class_9779 tickCounter, CallbackInfo ci) {
        class_1657 player;
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddK.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffddK.INSTANCE.armor.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && (player = this.method_1737()) != null) {
            int t2;
            int x2 = context.method_51421() / 2 + 91;
            int y2 = context.method_51443() - 28 - \u022b\ufffd\ufffd\u00fb\ufffd\ufffddK.INSTANCE.armorOffset.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyc();
            if (this.field_2035.field_1761.method_2908()) {
                y2 -= 16;
            }
            if ((t2 = this.method_1744(this.method_1734())) == 0) {
                y2 -= 10;
            }
            int maxAir = player.method_5748();
            int air = Math.min(player.method_5669(), maxAir);
            if (player.method_5777(class_3486.field_15517) || air < maxAir) {
                int w2 = this.method_1733(t2) - 1;
                y2 += w2 * 10;
            }
            for (class_1799 armor : this.field_2035.field_1724.method_31548().field_7548) {
                x2 -= 20;
                if (armor.method_7960()) continue;
                context.method_51448().method_22903();
                int damage = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbs.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhF(armor);
                context.method_51427(armor, x2, y2);
                context.method_51431(this.field_2035.field_1772, armor, x2, y2);
                if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddK.INSTANCE.durability.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                    if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddK.INSTANCE.font.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbU.small.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdzv(context.method_51448(), damage + "%", (double)(x2 + 1), (double)((float)y2 - \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbU.small.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdzH() / 2.0f), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiO(this.minColor, this.maxColor, (float)damage / 100.0f).getRGB(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddK.INSTANCE.shadow.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr());
                    } else {
                        String string = damage + "%";
                        float f2 = x2 + 2;
                        float f3 = y2;
                        Objects.requireNonNull(this.field_2035.field_1772);
                        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbC.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjT(context, string, f2, f3 - 9.0f / 4.0f, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiO(this.minColor, this.maxColor, (float)damage / 100.0f).getRGB(), 0.5f, \u022b\ufffd\ufffd\u00fb\ufffd\ufffddK.INSTANCE.shadow.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr());
                    }
                }
                context.method_51448().method_22909();
            }
        }
    }

    @Shadow
    private int method_1733(int t2) {
        return 0;
    }

    @Shadow
    private int method_1744(class_1309 livingEntity) {
        return 0;
    }

    @Shadow
    private class_1657 method_1737() {
        return null;
    }

    @Shadow
    private class_1309 method_1734() {
        return null;
    }

    @Shadow
    public abstract void method_1753(class_332 var1, class_9779 var2);

    @Inject(at={@At(value="HEAD")}, method={"render"})
    public void renderStart(class_332 context, class_9779 tickCounter, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdU.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbV(context));
    }

    @Inject(at={@At(value="TAIL")}, method={"render"})
    public void renderHook(class_332 context, class_9779 tickCounter, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.MODULE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoV(context);
    }

    @Inject(method={"clear"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/hud/ChatHud;clear(Z)V")}, cancellable=true)
    private void onClear(CallbackInfo info) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.keepHistory.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            info.cancel();
        }
    }

    @ModifyArg(method={"renderHotbar"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lnet/minecraft/util/Identifier;IIII)V", ordinal=1), index=1)
    private int selectedSlotX(int x2) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdKV()) {
            double hotbarX = \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.animation.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddP(x2, \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.hotbarTime.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyc(), (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbd)((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.animEase.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxR()));
            return (int)hotbarX;
        }
        return x2;
    }

    @Inject(method={"renderCrosshair"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderCrosshairBegin(class_332 context, class_9779 tickCounter, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhx.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhx.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbok(context);
            ci.cancel();
        }
    }
}

