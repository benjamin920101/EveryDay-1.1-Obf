/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz
 *  net.minecraft.class_2561
 *  net.minecraft.class_303
 *  net.minecraft.class_303$class_7590
 *  net.minecraft.class_310
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 *  net.minecraft.class_338
 *  net.minecraft.class_5481
 *  net.minecraft.class_7469
 *  net.minecraft.class_7591
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import com.llamalad7.mixinextras.sugar.Local;
import dev.luminous.asm.a;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdas;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdat;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_2561;
import net.minecraft.class_303;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_338;
import net.minecraft.class_5481;
import net.minecraft.class_7469;
import net.minecraft.class_7591;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_338.class})
public abstract class K
implements \u022b\ufffd\ufffd\u00fb\ufffd\ufffdas {
    @Unique
    private int nextMessageId = 0;
    @Unique
    private boolean nextSync;
    @Unique
    private int chatLineIndex;
    @Final
    @Shadow
    private List<class_303.class_7590> field_2064;
    @Shadow
    @Final
    private List<class_303> field_2061;

    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    public void onInit(class_310 client, CallbackInfo ci) {
        ((a)((Object)this)).setMessages(new CopyOnWriteArrayList<class_303.class_7590>());
        ((a)((Object)this)).setVisibleMessages(new CopyOnWriteArrayList<class_303.class_7590>());
    }

    @Override
    public void alienClient$addMessage(class_2561 message, int id) {
        this.nextMessageId = id;
        this.nextSync = true;
        this.method_1812(message);
        this.nextSync = false;
        this.nextMessageId = 0;
    }

    @Override
    public void alienClient$addMessage(class_2561 message) {
        this.nextSync = true;
        this.method_1812(message);
        this.nextSync = false;
    }

    @Override
    public void alienClient$addMessageOutSync(class_2561 message, int id) {
        this.nextMessageId = id;
        this.method_1812(message);
        this.nextMessageId = 0;
    }

    @Inject(method={"addVisibleMessage"}, at={@At(value="INVOKE", target="Ljava/util/List;add(ILjava/lang/Object;)V", ordinal=0, shift=At.Shift.AFTER)})
    private void onAddMessageAfterNewChatHudLineVisible(class_303 message, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdat line = (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdat)this.field_2064.getFirst();
        if (line != null) {
            line.alienClient$setMessageId(this.nextMessageId);
            line.alienClient$setSync(this.nextSync);
            line.alienClient$setFade(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.animationTime.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyc()));
        }
    }

    @Inject(method={"addMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V"}, at={@At(value="INVOKE", target="Ljava/util/List;add(ILjava/lang/Object;)V", ordinal=0, shift=At.Shift.AFTER)})
    private void onAddMessageAfterNewChatHudLine(class_303 message, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdat line = (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdat)this.field_2061.getFirst();
        if (line != null) {
            line.alienClient$setMessageId(this.nextMessageId);
            line.alienClient$setSync(this.nextSync);
            line.alienClient$setFade(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.animationTime.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyc()));
        }
    }

    @Inject(at={@At(value="HEAD")}, method={"addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V"})
    private void onAddMessage(class_2561 message, class_7469 signatureData, class_7591 indicator, CallbackInfo ci) {
        if (this.nextMessageId != 0) {
            this.field_2064.removeIf(msg -> ((\u022b\ufffd\ufffd\u00fb\ufffd\ufffdat)msg).alienClient$getMessageId() == this.nextMessageId);
            this.field_2061.removeIf(msg -> ((\u022b\ufffd\ufffd\u00fb\ufffd\ufffdat)msg).alienClient$getMessageId() == this.nextMessageId);
        }
    }

    @Redirect(method={"addVisibleMessage"}, at=@At(value="INVOKE", target="Ljava/util/List;size()I", ordinal=2, remap=false), require=0)
    public int chatLinesSize(List<class_303.class_7590> list) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.infiniteChat.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() ? -2147483647 : list.size();
    }

    @Redirect(method={"render"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gui/DrawContext;drawTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/OrderedText;III)I"), require=0)
    private int drawStringWithShadow(class_332 drawContext, class_327 textRenderer, class_5481 text, int x2, int y2, int color) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdat line = (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdat)this.field_2064.get(this.chatLineIndex);
        if (line != null) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbf fadeUtils = line.alienClient$getFade();
            double ease = fadeUtils == null ? 0.0 : fadeUtils.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdft((\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbd)((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.ease.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxR()));
            double fade = 1.0 - ease;
            x2 += (int)(fade * \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.animateOffset.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya());
            double c2 = Math.max(10.0, (double)(color >> 24 & 0xFF) * ease);
            if (line.alienClient$getSync()) {
                return drawContext.method_35720(textRenderer, text, x2, y2, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.color.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.fade.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() ? (int)c2 : color >> 24 & 0xFF).getRGB());
            }
            return drawContext.method_35720(textRenderer, text, x2, y2, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiS(color, \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.fade.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() ? (int)c2 : color >> 24 & 0xFF));
        }
        return drawContext.method_35720(textRenderer, text, x2, y2, color);
    }

    @Inject(method={"render"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/hud/ChatHudLine$Visible;addedTime()I")})
    public void getChatLineIndex(CallbackInfo ci, @Local(ordinal=13) int chatLineIndex) {
        this.chatLineIndex = chatLineIndex;
    }

    @ModifyVariable(method={"render"}, at=@At(value="STORE"))
    private class_7591 removeMessageIndicator(class_7591 messageIndicator) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.hideIndicator.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            return null;
        }
        return messageIndicator;
    }

    @Shadow
    public abstract void method_1812(class_2561 var1);

    @Shadow
    public int method_1811() {
        return 0;
    }
}

