/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG;
import net.minecraft.class_1297;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaj
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaj INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaj();
    private class_1297 entity;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaj() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaj \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcL(class_1297 entity) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaj.INSTANCE.entity = entity;
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG.const_wmQw8LueierVQhW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnW.const_yYwrC3q0ESoHNVn);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlL.const_WldIcyAW59ADlo2 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnK.const_jY2YMPrTQviji5q);
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF(n7 + ((-n7 + -1 | ~n5) - ~n5));
        return INSTANCE;
    }

    public class_1297 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcM() {
        return this.entity;
    }
}

