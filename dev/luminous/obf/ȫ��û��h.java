/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdov;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxi;

public interface \u022b\ufffd\ufffd\u00fb\ufffd\ufffdh {
    default public void cancel() {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvt.const_VnfYLxvi72tCFXF ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdov.const_YoHryHNDeSjsHtT);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg.const_mfJqEijMxiLy50b;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxi.const_3aI646HxvpMIejX;
        int n5 = -n3 + -1;
        int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~n3 + 1 + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = -n2 + -1;
        int n11 = n10 + (~(n9 - 1) + -1 & ~n10) - (-n2 + -1);
        int n12 = -n9 + -1;
        int n13 = n12 + (~n2 + 1 + -1 & ~n12) - (-n9 + -1);
        this.setCancelled(n13 + ((-n13 + -1 | ~n11) - ~n11));
    }

    public boolean isCancelled();

    public void setCancelled(boolean var1);
}

