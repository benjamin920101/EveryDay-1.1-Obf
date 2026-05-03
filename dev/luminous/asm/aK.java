/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhQ
 *  net.minecraft.class_1297
 *  net.minecraft.class_279
 *  net.minecraft.class_4587
 *  net.minecraft.class_4597
 *  net.minecraft.class_761
 *  org.lwjgl.opengl.GL11
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw;
import net.minecraft.class_1297;
import net.minecraft.class_279;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_761;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_761.class})
public abstract class aK {
    @Unique
    boolean renderingChams = false;
    @Unique
    boolean renderingEntity = false;

    @Inject(method={"renderEntity"}, at={@At(value="HEAD")})
    private void injectChamsForEntity(class_1297 entity, double cameraX, double cameraY, double cameraZ, float tickDelta, class_4587 matrices, class_4597 vertexConsumers, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.INSTANCE.throughWall.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbnV(entity)) {
                if (this.renderingEntity) {
                    \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.method_22940().method_23000().method_22993();
                    this.renderingEntity = false;
                }
                GL11.glEnable((int)32823);
                GL11.glPolygonOffset((float)1.0f, (float)-1000000.0f);
                this.renderingChams = true;
            } else {
                this.renderingEntity = true;
            }
        }
    }

    @Inject(method={"renderEntity"}, at={@At(value="RETURN")})
    private void injectChamsForEntityPost(class_1297 entity, double cameraX, double cameraY, double cameraZ, float tickDelta, class_4587 matrices, class_4597 vertexConsumers, CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.INSTANCE.throughWall.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && this.renderingChams) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.method_22940().method_23000().method_22993();
            GL11.glPolygonOffset((float)1.0f, (float)1000000.0f);
            GL11.glDisable((int)32823);
            this.renderingChams = false;
        }
    }

    @Redirect(method={"render"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/gl/PostEffectProcessor;render(F)V", ordinal=0), require=0)
    void replaceShaderHook(class_279 instance, float tickDelta) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcf shaders = (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcf)((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhQ.INSTANCE.mode.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxR());
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhQ.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1687 != null) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.SHADER.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdrQ(shaders, \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.SHADER.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdrP(shaders));
        } else {
            instance.method_1258(tickDelta);
        }
    }

    @ModifyArg(method={"render"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/render/WorldRenderer;setupTerrain(Lnet/minecraft/client/render/Camera;Lnet/minecraft/client/render/Frustum;ZZ)V"), index=3)
    private boolean renderSetupTerrainModifyArg(boolean spectator) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() || spectator;
    }
}

