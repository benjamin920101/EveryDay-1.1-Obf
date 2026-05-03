/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw;
import net.minecraft.class_1268;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdD
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdD INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdD();
    public class_1268 hand;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdD() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdD \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbl(class_1268 hand) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdD.INSTANCE.hand = hand;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdD.INSTANCE.stage = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Pre;
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpz.const_meLdI9Tfjtf4LjG;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqY.const_bKw11Ff1oZeJ5J6;
        int n4 = -n2 + -1;
        int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF((boolean)((long)(n7 + ((-n7 + -1 | ~n5) - ~n5)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw.const_6FoojYEZNsgbPaQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz.const_wvwRg2o4erQC3Vp))));
        return INSTANCE;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdD \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbm(class_1268 hand) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdD.INSTANCE.hand = hand;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdD.INSTANCE.stage = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Post;
        return INSTANCE;
    }
}

