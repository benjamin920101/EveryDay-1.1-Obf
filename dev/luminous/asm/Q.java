/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1255
 *  net.minecraft.class_1297
 *  net.minecraft.class_243
 *  net.minecraft.class_2535
 *  net.minecraft.class_2547
 *  net.minecraft.class_2596
 *  net.minecraft.class_2600
 *  net.minecraft.class_2602
 *  net.minecraft.class_2645
 *  net.minecraft.class_2649
 *  net.minecraft.class_2678
 *  net.minecraft.class_2708
 *  net.minecraft.class_2709
 *  net.minecraft.class_2793
 *  net.minecraft.class_2828$class_2830
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 *  net.minecraft.class_8588
 *  net.minecraft.class_8673
 *  net.minecraft.class_8675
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

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdad;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdae;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdag;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdeO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdy;
import net.minecraft.class_1255;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2596;
import net.minecraft.class_2600;
import net.minecraft.class_2602;
import net.minecraft.class_2645;
import net.minecraft.class_2649;
import net.minecraft.class_2678;
import net.minecraft.class_2708;
import net.minecraft.class_2709;
import net.minecraft.class_2793;
import net.minecraft.class_2828;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_8588;
import net.minecraft.class_8673;
import net.minecraft.class_8675;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_634.class})
public abstract class Q
extends class_8673 {
    @Shadow
    private class_638 field_3699;
    @Unique
    private boolean alien$worldNotNull;
    @Unique
    private boolean ignore;

    protected Q(class_310 client, class_2535 connection, class_8675 connectionState) {
        super(client, connection, connectionState);
    }

    @Inject(method={"onEnterReconfiguration"}, at={@At(value="INVOKE", target="Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/util/thread/ThreadExecutor;)V", shift=At.Shift.AFTER)})
    private void onEnterReconfiguration(class_8588 packet, CallbackInfo info) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdA.INSTANCE);
    }

    @Inject(method={"onGameJoin"}, at={@At(value="HEAD")})
    private void onGameJoinHead(class_2678 packet, CallbackInfo info) {
        this.alien$worldNotNull = this.field_3699 != null;
    }

    @Inject(method={"onGameJoin"}, at={@At(value="TAIL")})
    private void onGameJoinTail(class_2678 packet, CallbackInfo info) {
        if (this.alien$worldNotNull) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdA.INSTANCE);
        }
    }

    @Shadow
    public abstract void method_45729(String var1);

    @Inject(method={"onInventory"}, at={@At(value="INVOKE", target="Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/util/thread/ThreadExecutor;)V", shift=At.Shift.AFTER)}, cancellable=true)
    public void onInventoryS2CPacket(class_2649 packet, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdF event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbp(packet);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            ci.cancel();
        }
    }

    @Inject(method={"sendChatMessage"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSendChatMessage(String message, CallbackInfo ci) {
        if (this.ignore) {
            return;
        }
        if (message.startsWith(\u022b\ufffd\ufffd\u00fb\ufffd\ufffda.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffda())) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.COMMAND.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdmz(message.split(" "));
            ci.cancel();
        } else {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdae event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdae.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcu(message);
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
            if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
                ci.cancel();
            } else if (!event.message.equals(event.defaultMessage)) {
                this.ignore = true;
                this.method_45729(event.message);
                this.ignore = false;
                ci.cancel();
            }
        }
    }

    @Inject(method={"onCloseScreen"}, at={@At(value="INVOKE", target="Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/util/thread/ThreadExecutor;)V", shift=At.Shift.AFTER)}, cancellable=true)
    public void onCloseScreen(class_2645 packet, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdad event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdad.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdct();
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            ci.cancel();
        }
    }

    @Redirect(method={"onEntityVelocityUpdate"}, at=@At(value="INVOKE", target="Lnet/minecraft/entity/Entity;setVelocityClient(DDD)V"), require=0)
    private void velocityHook(class_1297 instance, double x2, double y2, double z2) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaQ(instance, x2, y2, z2, false);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (!event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            instance.method_5750(event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaR(), event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaS(), event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaT());
        }
    }

    @Redirect(method={"onExplosion"}, at=@At(value="INVOKE", target="Lnet/minecraft/util/math/Vec3d;add(DDD)Lnet/minecraft/util/math/Vec3d;"), require=0)
    private class_243 velocityHook2(class_243 instance, double x2, double y2, double z2) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy event = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaQ((class_1297)this.field_45588.field_1724, x2, y2, z2, true);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (!event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            return instance.method_1031(event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaR(), event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaS(), event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaT());
        }
        return instance;
    }

    @Inject(method={"onPlayerPositionLook"}, at={@At(value="INVOKE", target="Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/util/thread/ThreadExecutor;)V", shift=At.Shift.AFTER)}, cancellable=true)
    public void onPlayerPositionLook(class_2708 packet, CallbackInfo ci) {
        boolean noRotate;
        boolean bl = noRotate = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdeO.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdeO.INSTANCE.s2CRotate.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.SERVER.playerNull.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfX(0.25);
        if (noRotate) {
            double i2;
            double h2;
            double g2;
            double f2;
            double e2;
            double d2;
            ci.cancel();
            class_2600.method_11074((class_2596)packet, (class_2547)((class_2602)class_634.class.cast((Object)this)), (class_1255)this.field_45588);
            class_746 playerEntity = this.field_45588.field_1724;
            class_243 vec3d = playerEntity.method_18798();
            boolean bl2 = packet.method_11733().contains(class_2709.field_12400);
            boolean bl22 = packet.method_11733().contains(class_2709.field_12398);
            boolean bl3 = packet.method_11733().contains(class_2709.field_12403);
            if (bl2) {
                d2 = vec3d.method_10216();
                e2 = playerEntity.method_23317() + packet.method_11734();
                playerEntity.field_6038 += packet.method_11734();
                playerEntity.field_6014 += packet.method_11734();
            } else {
                d2 = 0.0;
                playerEntity.field_6038 = e2 = packet.method_11734();
                playerEntity.field_6014 = e2;
            }
            if (bl22) {
                f2 = vec3d.method_10214();
                g2 = playerEntity.method_23318() + packet.method_11735();
                playerEntity.field_5971 += packet.method_11735();
                playerEntity.field_6036 += packet.method_11735();
            } else {
                f2 = 0.0;
                playerEntity.field_5971 = g2 = packet.method_11735();
                playerEntity.field_6036 = g2;
            }
            if (bl3) {
                h2 = vec3d.method_10215();
                i2 = playerEntity.method_23321() + packet.method_11738();
                playerEntity.field_5989 += packet.method_11738();
                playerEntity.field_5969 += packet.method_11738();
            } else {
                h2 = 0.0;
                playerEntity.field_5989 = i2 = packet.method_11738();
                playerEntity.field_5969 = i2;
            }
            playerEntity.method_5814(e2, g2, i2);
            playerEntity.method_18800(d2, f2, h2);
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdeO.INSTANCE.applyYaw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                float yaw = packet.method_11736();
                float pitch = packet.method_11739();
                if (packet.method_11733().contains(class_2709.field_12397)) {
                    pitch += \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.ROTATION.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdqK();
                }
                if (packet.method_11733().contains(class_2709.field_12401)) {
                    yaw += \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.ROTATION.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdqI();
                }
                this.field_45589.method_10743((class_2596)new class_2793(packet.method_11737()));
                this.field_45589.method_10743((class_2596)new class_2828.class_2830(playerEntity.method_23317(), playerEntity.method_23318(), playerEntity.method_23321(), yaw, pitch, false));
            } else {
                this.field_45589.method_10743((class_2596)new class_2793(packet.method_11737()));
                this.field_45589.method_10743((class_2596)new class_2828.class_2830(playerEntity.method_23317(), playerEntity.method_23318(), playerEntity.method_23321(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.ROTATION.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdqI(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.ROTATION.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdqK(), false));
            }
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdag.INSTANCE);
        }
    }
}

