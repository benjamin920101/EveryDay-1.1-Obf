/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 */
package dev.luminous.obf;

import net.minecraft.class_2338;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdp {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdp INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdp();
    private class_2338 pos;
    private int breakerId;
    private int progress;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdp() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdp \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdav(class_2338 pos, int breakerId, int progress) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdp.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaz(INSTANCE, pos);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdp.INSTANCE.breakerId = breakerId;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdp.INSTANCE.progress = progress;
        return INSTANCE;
    }

    public class_2338 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaw() {
        return this.pos;
    }

    public int \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdax() {
        return this.breakerId;
    }

    public int \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffday() {
        return this.progress;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdp \u022b\ufffd\ufffd\u00fb\ufffd\ufffdp2, class_2338 class_23382) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdp2.pos = class_23382;
    }
}

