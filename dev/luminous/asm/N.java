/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz
 *  net.minecraft.class_2561
 *  net.minecraft.class_332
 *  net.minecraft.class_342
 *  net.minecraft.class_4717
 *  net.minecraft.class_5481
 *  org.apache.commons.lang3.StringUtils
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_4717;
import net.minecraft.class_5481;
import org.apache.commons.lang3.StringUtils;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_4717.class})
public abstract class N {
    @Final
    @Shadow
    class_342 field_21599;
    @Shadow
    private CompletableFuture<Suggestions> field_21611;
    @Final
    @Shadow
    private List<class_5481> field_21607;
    @Unique
    private boolean showOutline = false;

    @Shadow
    public abstract void method_23920(boolean var1);

    @Inject(at={@At(value="HEAD")}, method={"render"})
    private void onRender(class_332 context, int mouseX, int mouseY, CallbackInfo ci) {
        if (this.showOutline) {
            int x2 = this.field_21599.method_46426() - 3;
            int y2 = this.field_21599.method_46427() - 3;
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjr(context.method_51448(), x2, y2, this.field_21599.method_25368() + 1, 1.0f, \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.color.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB());
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjr(context.method_51448(), x2, y2 + this.field_21599.method_25364() + 1, this.field_21599.method_25368() + 1, 1.0f, \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.color.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB());
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjr(context.method_51448(), x2, y2, 1.0f, this.field_21599.method_25364() + 1, \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.color.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB());
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjr(context.method_51448(), x2 + this.field_21599.method_25368() + 1, y2, 1.0f, this.field_21599.method_25364() + 2, \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.color.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB());
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Inject(at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/widget/TextFieldWidget;getCursor()I", ordinal=0)}, method={"refresh()V"})
    private void onRefresh(CallbackInfo ci) {
        int cursorPos;
        String string2;
        String prefix = \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffda();
        String string = this.field_21599.method_1882();
        this.showOutline = string.startsWith(prefix);
        if (string.isEmpty() || !prefix.startsWith(string2 = string.substring(0, cursorPos = this.field_21599.method_1881())) && !string2.startsWith(prefix)) return;
        int j2 = 0;
        Matcher matcher = Pattern.compile("(\\s+)").matcher(string2);
        while (matcher.find()) {
            j2 = matcher.end();
        }
        SuggestionsBuilder builder = new SuggestionsBuilder(string2, j2);
        if (string2.length() < prefix.length()) {
            if (!prefix.startsWith(string2)) return;
            builder.suggest(prefix);
        } else {
            if (!string2.startsWith(prefix)) return;
            int count = StringUtils.countMatches((CharSequence)string2, (CharSequence)" ");
            List<String> seperated = Arrays.asList(string2.split(" "));
            if (count == 0) {
                for (Object strObj : \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.COMMAND.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdmy().keySet().toArray()) {
                    String str = (String)strObj;
                    builder.suggest(\u022b\ufffd\ufffd\u00fb\ufffd\ufffda.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffda() + str + " ");
                }
            } else {
                if (seperated.isEmpty()) {
                    return;
                }
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcn c2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.COMMAND.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdmx(seperated.getFirst().substring(prefix.length()));
                if (c2 == null) {
                    this.field_21607.add(class_2561.method_30163((String)(" \u00a74no commands found: \u00a7f" + seperated.getFirst().substring(prefix.length()))).method_30937());
                    return;
                }
                String[] suggestions = c2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffduf(count, seperated);
                if (suggestions == null || suggestions.length == 0) {
                    return;
                }
                for (String str : suggestions) {
                    builder.suggest(str + " ");
                }
            }
        }
        this.field_21611 = builder.buildFuture();
        this.method_23920(false);
    }
}

