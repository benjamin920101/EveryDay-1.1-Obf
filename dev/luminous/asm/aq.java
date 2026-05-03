/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1011
 *  net.minecraft.class_1043
 *  net.minecraft.class_1291
 *  net.minecraft.class_1293
 *  net.minecraft.class_1294
 *  net.minecraft.class_1309
 *  net.minecraft.class_2874
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_638
 *  net.minecraft.class_6880
 *  net.minecraft.class_746
 *  net.minecraft.class_757
 *  net.minecraft.class_765
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs;
import java.awt.Color;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_2874;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_757;
import net.minecraft.class_765;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_765.class})
public class aq {
    @Final
    @Shadow
    private class_1043 field_4138;
    @Final
    @Shadow
    private class_1011 field_4133;
    @Shadow
    private boolean field_4135;
    @Shadow
    private float field_21528;
    @Final
    @Shadow
    private class_757 field_4134;
    @Final
    @Shadow
    private class_310 field_4137;

    @Shadow
    private static void method_46557(Vector3f vec) {
        vec.set(class_3532.method_15363((float)vec.x, (float)0.0f, (float)1.0f), class_3532.method_15363((float)vec.y, (float)0.0f, (float)1.0f), class_3532.method_15363((float)vec.z, (float)0.0f, (float)1.0f));
    }

    @Shadow
    public static float method_23284(class_2874 type, int lightLevel) {
        float f2 = (float)lightLevel / 15.0f;
        float g2 = f2 / (4.0f - 3.0f * f2);
        return class_3532.method_16439((float)type.comp_656(), (float)g2, (float)1.0f);
    }

    @Redirect(method={"update"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/network/ClientPlayerEntity;hasStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Z", ordinal=0, remap=false), require=0)
    private boolean nightVisionHook(class_746 instance, class_6880<class_1291> registryEntry) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.fullBright.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            return true;
        }
        return instance.method_6059(registryEntry);
    }

    @Inject(method={"update"}, at={@At(value="HEAD")}, cancellable=true)
    public void updateHook(float delta, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.worldColor.booleanValue) {
            ci.cancel();
            if (this.field_4135) {
                this.field_4135 = false;
                this.field_4137.method_16011().method_15396("lightTex");
                class_638 clientWorld = this.field_4137.field_1687;
                if (clientWorld != null) {
                    float f2 = clientWorld.method_23783(1.0f);
                    float g2 = clientWorld.method_23789() > 0 ? 1.0f : f2 * 0.95f + 0.05f;
                    float h2 = ((Double)this.field_4137.field_1690.method_42472().method_41753()).floatValue();
                    float i2 = this.method_42597(delta) * h2;
                    float j2 = this.method_42596((class_1309)this.field_4137.field_1724, i2, delta) * h2;
                    Vector3f vector3f = new Vector3f(f2, f2, 1.0f).lerp((Vector3fc)new Vector3f(1.0f, 1.0f, 1.0f), 0.35f);
                    float m2 = this.field_21528 + 1.5f;
                    Vector3f vector3f2 = new Vector3f();
                    for (int n2 = 0; n2 < 16; ++n2) {
                        for (int o2 = 0; o2 < 16; ++o2) {
                            float p2 = aq.method_23284(clientWorld.method_8597(), n2) * g2;
                            float q2 = aq.method_23284(clientWorld.method_8597(), o2) * m2;
                            float s2 = q2 * ((q2 * 0.6f + 0.4f) * 0.6f + 0.4f);
                            float t2 = q2 * (q2 * q2 * 0.6f + 0.4f);
                            vector3f2.set(q2, s2, t2);
                            boolean bl = clientWorld.method_28103().method_28114();
                            if (bl) {
                                vector3f2.lerp((Vector3fc)new Vector3f(0.99f, 1.12f, 1.0f), 0.25f);
                                aq.method_46557(vector3f2);
                            } else {
                                Vector3f vector3f3 = new Vector3f((Vector3fc)vector3f).mul(p2);
                                vector3f2.add((Vector3fc)vector3f3);
                                vector3f2.lerp((Vector3fc)new Vector3f(0.75f, 0.75f, 0.75f), 0.04f);
                                if (this.field_4134.method_3195(delta) > 0.0f) {
                                    float u2 = this.field_4134.method_3195(delta);
                                    Vector3f vector3f4 = new Vector3f((Vector3fc)vector3f2).mul(0.7f, 0.6f, 0.6f);
                                    vector3f2.lerp((Vector3fc)vector3f4, u2);
                                }
                            }
                            float v2 = Math.max(vector3f2.x(), Math.max(vector3f2.y(), vector3f2.z()));
                            if (v2 < 1.0f) {
                                this.field_4133.method_4305(o2, n2, new Color(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.worldColor.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getBlue(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.worldColor.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getGreen(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.worldColor.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRed(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhs.INSTANCE.worldColor.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getAlpha()).getRGB());
                                continue;
                            }
                            if (!bl) {
                                if (j2 > 0.0f) {
                                    vector3f2.add(-j2, -j2, -j2);
                                }
                                aq.method_46557(vector3f2);
                            }
                            v2 = ((Double)this.field_4137.field_1690.method_42473().method_41753()).floatValue();
                            Vector3f vector3f5 = new Vector3f(this.method_23795(vector3f2.x), this.method_23795(vector3f2.y), this.method_23795(vector3f2.z));
                            vector3f2.lerp((Vector3fc)vector3f5, Math.max(0.0f, v2 - i2));
                            vector3f2.lerp((Vector3fc)new Vector3f(0.75f, 0.75f, 0.75f), 0.04f);
                            aq.method_46557(vector3f2);
                            vector3f2.mul(255.0f);
                            int x2 = (int)vector3f2.x();
                            int y2 = (int)vector3f2.y();
                            int z2 = (int)vector3f2.z();
                            this.field_4133.method_4305(o2, n2, 0xFF000000 | z2 << 16 | y2 << 8 | x2);
                        }
                    }
                    this.field_4138.method_4524();
                    this.field_4137.method_16011().method_15407();
                }
            }
        }
    }

    @Inject(method={"getDarknessFactor(F)F"}, at={@At(value="HEAD")}, cancellable=true)
    private void getDarknessFactor(float tickDelta, CallbackInfoReturnable<Float> info) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhG.INSTANCE.darkness.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            info.setReturnValue((Object)Float.valueOf(0.0f));
        }
    }

    @Shadow
    private float method_23795(float x2) {
        float f2 = 1.0f - x2;
        return 1.0f - f2 * f2 * f2 * f2;
    }

    @Shadow
    private float method_42597(float delta) {
        class_1293 statusEffectInstance = this.field_4137.field_1724.method_6112(class_1294.field_38092);
        return statusEffectInstance != null ? statusEffectInstance.method_55653((class_1309)this.field_4137.field_1724, delta) : 0.0f;
    }

    @Shadow
    private float method_42596(class_1309 entity, float factor, float delta) {
        float f2 = 0.45f * factor;
        return Math.max(0.0f, class_3532.method_15362((float)(((float)entity.field_6012 - delta) * (float)Math.PI * 0.025f)) * f2);
    }
}

