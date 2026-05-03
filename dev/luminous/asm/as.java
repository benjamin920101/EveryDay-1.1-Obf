/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_310
 *  net.minecraft.class_4587
 *  net.minecraft.class_4597
 *  net.minecraft.class_583
 *  net.minecraft.class_922
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArgs
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.invoke.arg.Args
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG;
import java.awt.Color;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_583;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value={class_922.class})
public abstract class as<T extends class_1309, M extends class_583<T>> {
    @Unique
    private class_1309 lastEntity;
    @Unique
    private float originalYaw;
    @Unique
    private float originalHeadYaw;
    @Unique
    private float originalBodyYaw;
    @Unique
    private float originalPitch;
    @Unique
    private float originalPrevYaw;
    @Unique
    private float originalPrevHeadYaw;
    @Unique
    private float originalPrevBodyYaw;

    @Inject(method={"render*"}, at={@At(value="HEAD")})
    public void onRenderPre(T livingEntity, float f2, float g2, class_4587 matrixStack, class_4597 vertexConsumerProvider, int i2, CallbackInfo ci) {
        if (class_310.method_1551().field_1724 != null && livingEntity == class_310.method_1551().field_1724 && \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.rotations.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            this.originalYaw = livingEntity.method_36454();
            this.originalHeadYaw = ((class_1309)livingEntity).field_6241;
            this.originalBodyYaw = ((class_1309)livingEntity).field_6283;
            this.originalPitch = livingEntity.method_36455();
            this.originalPrevYaw = ((class_1309)livingEntity).field_5982;
            this.originalPrevHeadYaw = ((class_1309)livingEntity).field_6259;
            this.originalPrevBodyYaw = ((class_1309)livingEntity).field_6220;
            livingEntity.method_36456(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdqE());
            ((class_1309)livingEntity).field_6241 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdqD();
            ((class_1309)livingEntity).field_6283 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdqE();
            livingEntity.method_36457(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdqC());
            ((class_1309)livingEntity).field_5982 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdqH();
            ((class_1309)livingEntity).field_6259 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdqG();
            ((class_1309)livingEntity).field_6220 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdqH();
            ((class_1309)livingEntity).field_6004 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdqF();
        }
        this.lastEntity = livingEntity;
    }

    @Inject(method={"render*"}, at={@At(value="TAIL")})
    public void onRenderPost(T livingEntity, float f2, float g2, class_4587 matrixStack, class_4597 vertexConsumerProvider, int i2, CallbackInfo ci) {
        if (class_310.method_1551().field_1724 != null && livingEntity == class_310.method_1551().field_1724 && \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.rotations.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            livingEntity.method_36456(this.originalYaw);
            ((class_1309)livingEntity).field_6241 = this.originalHeadYaw;
            ((class_1309)livingEntity).field_6283 = this.originalBodyYaw;
            livingEntity.method_36457(this.originalPitch);
            ((class_1309)livingEntity).field_5982 = this.originalPrevYaw;
            ((class_1309)livingEntity).field_6259 = this.originalPrevHeadYaw;
            ((class_1309)livingEntity).field_6220 = this.originalPrevBodyYaw;
            ((class_1309)livingEntity).field_6004 = this.originalPitch;
        }
    }

    @ModifyArgs(method={"render*"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/render/entity/model/EntityModel;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;III)V"))
    private void renderHook(Args args) {
        class_1657 pl;
        class_1309 class_13092;
        float alpha = -1.0f;
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.antiPlayerCollision.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && this.lastEntity != \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1724 && (class_13092 = this.lastEntity) instanceof class_1657 && !(pl = (class_1657)class_13092).method_5767()) {
            alpha = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfw((float)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1724.method_5707(this.lastEntity.method_19538()) / 3.0) + 0.2f, 0.0f, 1.0f);
        }
        if (alpha != -1.0f) {
            args.set(4, (Object)this.applyOpacity(0x26FFFFFF, alpha));
        }
    }

    @Unique
    int applyOpacity(int color_int, float opacity) {
        opacity = Math.min(1.0f, Math.max(0.0f, opacity));
        Color color = new Color(color_int);
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), (int)((float)color.getAlpha() * opacity)).getRGB();
    }
}

