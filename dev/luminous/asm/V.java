/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_310
 *  net.minecraft.class_412
 *  net.minecraft.class_437
 *  net.minecraft.class_639
 *  net.minecraft.class_642
 *  net.minecraft.class_9112
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdah;
import net.minecraft.class_310;
import net.minecraft.class_412;
import net.minecraft.class_437;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_9112;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_412.class})
public abstract class V {
    @Inject(method={"connect(Lnet/minecraft/client/gui/screen/Screen;Lnet/minecraft/client/MinecraftClient;Lnet/minecraft/client/network/ServerAddress;Lnet/minecraft/client/network/ServerInfo;ZLnet/minecraft/client/network/CookieStorage;)V"}, at={@At(value="HEAD")})
    private static void tryConnectEvent(class_437 screen, class_310 client, class_639 address, class_642 info, boolean quickPlay, class_9112 cookieStorage, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdah.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcC(address, info));
    }

    @Inject(method={"connect(Lnet/minecraft/client/MinecraftClient;Lnet/minecraft/client/network/ServerAddress;Lnet/minecraft/client/network/ServerInfo;Lnet/minecraft/client/network/CookieStorage;)V"}, at={@At(value="HEAD")})
    private void tryConnectEvent(class_310 client, class_639 address, class_642 info, class_9112 cookieStorage, CallbackInfo ci) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.post((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdah.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcC(address, info));
    }
}

