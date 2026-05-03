/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC;
import net.minecraft.class_1297;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdw
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdw INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdw();
    private class_1297 entity;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdw() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdw \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaM(class_1297 entity) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdw.INSTANCE.entity = entity;
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT.const_dDV6ImkTNLWmu5g ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx.const_DnWd6TngtbbrVEi);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC.const_eqM0miqAeHYp6e3 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC.const_yfGFSyzV5g0FiIU);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1));
        return INSTANCE;
    }

    public class_1297 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaN() {
        return this.entity;
    }
}

