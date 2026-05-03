/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 */
package dev.luminous.obf;

import net.minecraft.class_1297;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdx {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdx INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdx();
    private class_1297 entity;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdx() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdx \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaO(class_1297 player) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdx.INSTANCE.entity = player;
        return INSTANCE;
    }

    public class_1297 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaP() {
        return this.entity;
    }
}

