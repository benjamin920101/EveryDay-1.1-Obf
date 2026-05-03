/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_303$class_7590
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 */
package dev.luminous.asm;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdat;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbf;
import net.minecraft.class_303;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value={class_303.class_7590.class})
public class M
implements \u022b\ufffd\ufffd\u00fb\ufffd\ufffdat {
    @Unique
    private int id = 0;
    @Unique
    private boolean sync = false;
    @Unique
    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbf fade;

    @Override
    public int alienClient$getMessageId() {
        return this.id;
    }

    @Override
    public void alienClient$setMessageId(int id) {
        this.id = id;
    }

    @Override
    public boolean alienClient$getSync() {
        return this.sync;
    }

    @Override
    public void alienClient$setSync(boolean sync) {
        this.sync = sync;
    }

    @Override
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbf alienClient$getFade() {
        return this.fade;
    }

    @Override
    public void alienClient$setFade(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbf fade) {
        this.fade = fade;
    }
}

