/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 */
package dev.luminous.obf;

import net.minecraft.class_1657;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdan {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdan INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdan();
    private class_1657 player;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdan() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdan \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcU(class_1657 player) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdan.INSTANCE.player = player;
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdan.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcW();
    }

    public class_1657 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcV() {
        return this.player;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdan \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcW() {
        return INSTANCE;
    }
}

