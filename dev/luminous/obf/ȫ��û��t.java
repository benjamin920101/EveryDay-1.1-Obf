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
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdt {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdt INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdt();
    private class_1657 player;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdt() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdt \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaH(class_1657 player) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdt.INSTANCE.player = player;
        return INSTANCE;
    }

    public class_1657 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaI() {
        return this.player;
    }
}

