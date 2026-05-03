/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_332
 */
package dev.luminous.obf;

import net.minecraft.class_332;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdX {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdX INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdX();
    public class_332 drawContext;
    public float tickDelta;

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdX \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcb(class_332 drawContext, float tickDelta) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdX.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcc().drawContext = drawContext;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdX.INSTANCE.tickDelta = tickDelta;
        return INSTANCE;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdX \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcc() {
        return INSTANCE;
    }
}

