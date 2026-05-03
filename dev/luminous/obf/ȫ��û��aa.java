/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdug;
import net.minecraft.class_1297;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaa
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaa INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaa();
    private class_1297 entity;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaa() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaa \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdch(class_1297 entity) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaa.INSTANCE.entity = entity;
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsB.const_5SJrZoR9aQzBMnV;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp.const_OcjilWgr5dmj2cQ;
        int n4 = -n2 + -1;
        INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF((boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduX.const_1yWgobiX97h2xxD ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdug.const_wlVeg069JfLgQad)) ^ (long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1)))));
        return INSTANCE;
    }

    public class_1297 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdci() {
        return this.entity;
    }
}

