/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddt
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgP
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgq
 *  net.minecraft.class_1313
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_638
 *  net.minecraft.class_742
 *  net.minecraft.class_744
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import com.mojang.authlib.GameProfile;
import dev.luminous.asm.b;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdak;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdal;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgq;
import net.minecraft.class_1313;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_744;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_746.class})
public abstract class R
extends class_742 {
    @Shadow
    public class_744 field_3913;
    @Final
    @Shadow
    protected class_310 field_3937;
    @Unique
    private float preYaw;
    @Unique
    private float prePitch;
    @Unique
    private boolean rotation = false;
    @Shadow
    private double field_3926;
    @Shadow
    private double field_3940;
    @Shadow
    private double field_3924;
    @Shadow
    private int field_3923;
    @Shadow
    private float field_3941;
    @Shadow
    private float field_3925;

    public R(class_638 world, GameProfile profile) {
        super(world, profile);
    }

    @Inject(method={"pushOutOfBlocks"}, at={@At(value="HEAD")}, cancellable=true)
    private void onPushOutOfBlocksHook(double x2, double d2, CallbackInfo info) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgP.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgP.INSTANCE.blockPush.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            info.cancel();
        }
    }

    @Redirect(method={"tickMovement"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z"), require=0)
    private boolean tickMovementHook(class_746 player) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgq.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaUH()) {
            return false;
        }
        return player.method_6115();
    }

    @Inject(at={@At(value="HEAD")}, method={"tickNausea"}, cancellable=true)
    private void updateNausea(CallbackInfo ci) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdKU()) {
            ci.cancel();
        }
    }

    @Inject(method={"move"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/network/AbstractClientPlayerEntity;move(Lnet/minecraft/entity/MovementType;Lnet/minecraft/util/math/Vec3d;)V")}, cancellable=true)
    public void onMoveHook(class_1313 movementType, class_243 movement, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdK event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdK.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbJ(movement.field_1352, movement.field_1351, movement.field_1350);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            ci.cancel();
        } else if (event.modify) {
            ci.cancel();
            super.method_5784(movementType, new class_243(event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbK(), event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbM(), event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbO()));
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdL.INSTANCE);
        }
    }

    @Inject(method={"move"}, at={@At(value="TAIL")})
    public void onMoveReturnHook(class_1313 movementType, class_243 movement, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdL.INSTANCE);
    }

    @Shadow
    public abstract float method_5695(float var1);

    @Shadow
    public abstract float method_5705(float var1);

    @Inject(method={"tick"}, at={@At(value="HEAD")})
    private void tickHead(CallbackInfo ci) {
        block2: {
            try {
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdak.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcN(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Pre));
            }
            catch (Exception e2) {
                e2.printStackTrace();
                if (!\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.debug.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) break block2;
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbM.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdmt("\u00a74An error has occurred (ClientPlayerEntity.tick() [HEAD]) Message: [" + e2.getMessage() + "]");
            }
        }
    }

    @Inject(method={"tick"}, at={@At(value="RETURN")})
    private void tickReturn(CallbackInfo ci) {
        block2: {
            try {
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdak.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcN(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Post));
            }
            catch (Exception e2) {
                e2.printStackTrace();
                if (!\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.debug.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) break block2;
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbM.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdmt("\u00a74An error has occurred (ClientPlayerEntity.tick() [RETURN]) Message: [" + e2.getMessage() + "]");
            }
        }
    }

    @Inject(method={"sendMovementPackets"}, at={@At(value="HEAD")})
    private void onSendMovementPacketsHead(CallbackInfo info) {
        this.rotation();
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfc.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdfc.INSTANCE.positionSync.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && this.field_3923 >= \u022b\ufffd\ufffd\u00fb\ufffd\ufffdfc.INSTANCE.positionDelay.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyc() - 1) {
            ((b)((Object)this)).setTicksSinceLastPositionPacketSent(50);
        }
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb.snapBack) {
            ((b)((Object)this)).setTicksSinceLastPositionPacketSent(50);
            ((b)((Object)this)).setLastYaw(999.0f);
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcb.snapBack = false;
            return;
        }
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddt.INSTANCE.fullPackets.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            boolean bl3;
            double d2 = this.method_23317() - this.field_3926;
            double e2 = this.method_23318() - this.field_3940;
            double f2 = this.method_23321() - this.field_3924;
            double g2 = this.method_36454() - this.field_3941;
            double h2 = this.method_36455() - this.field_3925;
            boolean bl = bl3 = g2 != 0.0 || h2 != 0.0;
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddt.INSTANCE.force.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() || !(class_3532.method_41190((double)d2, (double)e2, (double)f2) > class_3532.method_33723((double)2.0E-4)) && this.field_3923 >= 19 || bl3) {
                ((b)((Object)this)).setTicksSinceLastPositionPacketSent(50);
                ((b)((Object)this)).setLastYaw(999.0f);
            }
        }
    }

    @Inject(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/network/ClientPlayNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V", ordinal=0)})
    private void onTickHasVehicleBeforeSendPackets(CallbackInfo info) {
        this.rotation();
    }

    @Unique
    private void rotation() {
        this.rotation = true;
        this.preYaw = this.method_36454();
        this.prePitch = this.method_36455();
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaf event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaf.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcw(this.method_36454(), this.method_36455());
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.ROTATION.rotationYaw = event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcx();
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.ROTATION.rotationPitch = event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcz();
        this.method_36456(event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcx());
        this.method_36457(event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcz());
    }

    @Inject(method={"sendMovementPackets"}, at={@At(value="TAIL")})
    private void onSendMovementPacketsTail(CallbackInfo info) {
        if (this.rotation) {
            this.method_36456(this.preYaw);
            this.method_36457(this.prePitch);
            this.rotation = false;
        }
    }

    @Inject(method={"tick"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/network/ClientPlayNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V", ordinal=1, shift=At.Shift.AFTER)})
    private void onTickHasVehicleAfterSendPackets(CallbackInfo info) {
        if (this.rotation) {
            this.method_36456(this.preYaw);
            this.method_36457(this.prePitch);
            this.rotation = false;
        }
    }

    @Inject(method={"tickMovement"}, at={@At(value="HEAD")})
    private void tickMovement(CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdal.INSTANCE);
    }
}

