/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.class_1297
 *  net.minecraft.class_1511
 *  net.minecraft.class_1921
 *  net.minecraft.class_2338
 *  net.minecraft.class_2960
 *  net.minecraft.class_3532
 *  net.minecraft.class_4587
 *  net.minecraft.class_4588
 *  net.minecraft.class_4597
 *  net.minecraft.class_4608
 *  net.minecraft.class_5617$class_5618
 *  net.minecraft.class_5944
 *  net.minecraft.class_630
 *  net.minecraft.class_757
 *  net.minecraft.class_7833
 *  net.minecraft.class_892
 *  net.minecraft.class_895
 *  net.minecraft.class_897
 *  net.minecraft.class_918
 *  org.joml.Quaternionf
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdby;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_5617;
import net.minecraft.class_5944;
import net.minecraft.class_630;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import net.minecraft.class_892;
import net.minecraft.class_895;
import net.minecraft.class_897;
import net.minecraft.class_918;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_892.class})
public abstract class Z
extends class_897<class_1511> {
    @Mutable
    @Final
    @Shadow
    private static class_1921 field_21736;
    @Shadow
    @Final
    private static class_2960 field_4663;
    @Unique
    private static final class_2960 BLANK;
    @Unique
    private static final class_1921 END_CRYSTAL_BLANK;
    @Unique
    private static final class_1921 END_CRYSTAL_CUSTOM;
    @Final
    @Shadow
    private static float field_21002;
    @Final
    @Shadow
    private class_630 field_21003;
    @Final
    @Shadow
    private class_630 field_21004;
    @Final
    @Shadow
    private class_630 field_21005;

    protected Z(class_5617.class_5618 ctx) {
        super(ctx);
    }

    @Unique
    private float yOffset(int age, float tickDelta, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw module) {
        float f2 = ((float)age + tickDelta) * module.floatValue.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb();
        float g2 = class_3532.method_15374((float)(f2 * 0.2f)) / 2.0f + 0.5f;
        g2 = (g2 * g2 + g2) * 0.4f * module.bounceHeight.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb();
        return g2 - 1.4f + module.floatOffset.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb();
    }

    @Inject(method={"render(Lnet/minecraft/entity/decoration/EndCrystalEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"}, at={@At(value="HEAD")}, cancellable=true)
    public void render(class_1511 endCrystalEntity, float f2, float g2, class_4587 matrixStack, class_4597 vertexConsumerProvider, int i2, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw module = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.INSTANCE;
        if (module.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbnS()) {
            ci.cancel();
            int age = module.spinSync.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() ? module.age : endCrystalEntity.field_7034;
            float h2 = this.yOffset(age, g2, module);
            float j2 = ((float)age + g2) * 3.0f * module.spinValue.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb();
            matrixStack.method_22903();
            if (module.custom.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                class_5944 s2 = RenderSystem.getShader();
                if (module.depth.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                    RenderSystem.enableDepthTest();
                }
                RenderSystem.enableBlend();
                if (module.chamsTexture.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                    RenderSystem.setShaderTexture((int)0, (class_2960)field_4663);
                    RenderSystem.setShader(class_757::method_34543);
                } else {
                    RenderSystem.setShader(class_757::method_34540);
                }
                matrixStack.method_22903();
                matrixStack.method_22905(2.0f * module.scale.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb(), 2.0f * module.scale.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb(), 2.0f * module.scale.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb());
                matrixStack.method_46416(0.0f, -0.5f, 0.0f);
                matrixStack.method_22907(class_7833.field_40716.rotationDegrees(j2));
                matrixStack.method_46416(0.0f, 1.5f + h2 / 2.0f, 0.0f);
                matrixStack.method_22907(new Quaternionf().setAngleAxis(1.0471976f, field_21002, 0.0f, field_21002));
                if (module.outerFrame.booleanValue) {
                    \u022b\ufffd\ufffd\u00fb\ufffd\ufffdby.render(matrixStack, this.field_21004, module.fill, module.line, 1.0, module.chamsTexture.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr());
                }
                matrixStack.method_22905(0.875f, 0.875f, 0.875f);
                matrixStack.method_22907(new Quaternionf().setAngleAxis(1.0471976f, field_21002, 0.0f, field_21002));
                matrixStack.method_22907(class_7833.field_40716.rotationDegrees(j2));
                if (module.innerFrame.booleanValue) {
                    \u022b\ufffd\ufffd\u00fb\ufffd\ufffdby.render(matrixStack, this.field_21004, module.fill, module.line, 1.0, module.chamsTexture.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr());
                }
                matrixStack.method_22905(0.875f, 0.875f, 0.875f);
                matrixStack.method_22907(new Quaternionf().setAngleAxis(1.0471976f, field_21002, 0.0f, field_21002));
                matrixStack.method_22907(class_7833.field_40716.rotationDegrees(j2));
                if (module.core.booleanValue) {
                    \u022b\ufffd\ufffd\u00fb\ufffd\ufffdby.render(matrixStack, this.field_21003, module.fill, module.line, 1.0, module.chamsTexture.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr());
                }
                matrixStack.method_22909();
                RenderSystem.setShader(() -> s2);
                RenderSystem.disableBlend();
                RenderSystem.disableDepthTest();
            }
            class_4588 vertexConsumer = class_918.method_29711((class_4597)vertexConsumerProvider, (class_1921)(module.texture.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() ? END_CRYSTAL_CUSTOM : END_CRYSTAL_BLANK), (boolean)false, (boolean)module.glint.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr());
            matrixStack.method_22903();
            matrixStack.method_22905(2.0f * module.scale.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb(), 2.0f * module.scale.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb(), 2.0f * module.scale.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb());
            matrixStack.method_46416(0.0f, -0.5f, 0.0f);
            int k2 = class_4608.field_21444;
            if (endCrystalEntity.method_6836()) {
                this.field_21005.method_22698(matrixStack, vertexConsumer, i2, k2);
            }
            matrixStack.method_22907(class_7833.field_40716.rotationDegrees(j2));
            matrixStack.method_46416(0.0f, 1.5f + h2 / 2.0f, 0.0f);
            matrixStack.method_22907(new Quaternionf().setAngleAxis(1.0471976f, field_21002, 0.0f, field_21002));
            if (module.outerFrame.booleanValue) {
                this.field_21004.method_22699(matrixStack, vertexConsumer, i2, k2, module.outerFrame.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB());
            }
            matrixStack.method_22905(0.875f, 0.875f, 0.875f);
            matrixStack.method_22907(new Quaternionf().setAngleAxis(1.0471976f, field_21002, 0.0f, field_21002));
            matrixStack.method_22907(class_7833.field_40716.rotationDegrees(j2));
            if (module.innerFrame.booleanValue) {
                this.field_21004.method_22699(matrixStack, vertexConsumer, i2, k2, module.innerFrame.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB());
            }
            matrixStack.method_22905(0.875f, 0.875f, 0.875f);
            matrixStack.method_22907(new Quaternionf().setAngleAxis(1.0471976f, field_21002, 0.0f, field_21002));
            matrixStack.method_22907(class_7833.field_40716.rotationDegrees(j2));
            if (module.core.booleanValue) {
                this.field_21003.method_22699(matrixStack, vertexConsumer, i2, k2, module.core.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB());
            }
            matrixStack.method_22909();
            matrixStack.method_22909();
            class_2338 blockPos = endCrystalEntity.method_6838();
            if (blockPos != null) {
                float m2 = (float)blockPos.method_10263() + 0.5f;
                float n2 = (float)blockPos.method_10264() + 0.5f;
                float o2 = (float)blockPos.method_10260() + 0.5f;
                float p2 = (float)((double)m2 - endCrystalEntity.method_23317());
                float q2 = (float)((double)n2 - endCrystalEntity.method_23318());
                float r2 = (float)((double)o2 - endCrystalEntity.method_23321());
                matrixStack.method_46416(p2, q2, r2);
                class_895.method_3917((float)(-p2), (float)(-q2 + h2), (float)(-r2), (float)g2, (int)endCrystalEntity.field_7034, (class_4587)matrixStack, (class_4597)vertexConsumerProvider, (int)i2);
            }
            super.method_3936((class_1297)endCrystalEntity, f2, g2, matrixStack, vertexConsumerProvider, i2);
        }
    }

    static {
        BLANK = class_2960.method_60654((String)"textures/blank.png");
        END_CRYSTAL_BLANK = class_1921.method_23580((class_2960)BLANK);
        END_CRYSTAL_CUSTOM = class_1921.method_23580((class_2960)field_4663);
    }
}

