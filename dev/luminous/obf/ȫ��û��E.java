/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwS;
import net.minecraft.class_1268;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdE
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdE INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdE();
    public class_1268 hand;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdE() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdE \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbn(class_1268 hand) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdE.INSTANCE.hand = hand;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdE.INSTANCE.stage = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Pre;
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsE.const_htVYNLq1DawWSEc ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoV.const_IBirQqYLcOv5guN);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwS.const_C5C0vqG1VjUVFI7 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvm.const_GHQ1Mef2VqjYLlO);
        int n4 = -n2 + -1;
        INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1)));
        return INSTANCE;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdE \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbo(class_1268 hand) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdE.INSTANCE.hand = hand;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdE.INSTANCE.stage = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Post;
        return INSTANCE;
    }
}

