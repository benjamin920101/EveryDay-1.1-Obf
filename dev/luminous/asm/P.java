/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.timeout.TimeoutException
 *  net.minecraft.class_2535
 *  net.minecraft.class_2547
 *  net.minecraft.class_2548
 *  net.minecraft.class_2596
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.timeout.TimeoutException;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2548;
import net.minecraft.class_2596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_2535.class})
public class P {
    @Inject(at={@At(value="HEAD")}, method={"handlePacket"}, cancellable=true)
    private static <T extends class_2547> void onHandlePacket(class_2596<T> packet, class_2547 listener, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdN event = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdN(packet);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            ci.cancel();
        }
    }

    @Inject(method={"send(Lnet/minecraft/network/packet/Packet;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSendPacketPre(class_2596<?> packet, CallbackInfo info) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdO event = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdO(packet);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdE()) {
            info.cancel();
        }
    }

    @Inject(method={"send(Lnet/minecraft/network/packet/Packet;)V"}, at={@At(value="RETURN")})
    private void onSendPacketPost(class_2596<?> packet, CallbackInfo info) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdP event = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdP(packet);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)event);
    }

    @Inject(method={"exceptionCaught"}, at={@At(value="HEAD")}, cancellable=true)
    private void exceptionCaught(ChannelHandlerContext context, Throwable throwable, CallbackInfo ci) {
        if (!(throwable instanceof TimeoutException) && !(throwable instanceof class_2548) && \u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.caughtException.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddz.INSTANCE.log.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbM.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdmt("\u00a74Caught exception \u00a77" + throwable.getMessage());
            }
            ci.cancel();
        }
    }
}

