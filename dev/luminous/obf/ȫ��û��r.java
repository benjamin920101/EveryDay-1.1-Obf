/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdye;
import net.minecraft.class_2338;
import net.minecraft.class_2350;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdr
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private class_2338 pos;
    private class_2350 direction;
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdr INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdr();

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdr() {
    }

    public class_2350 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaC() {
        return this.direction;
    }

    public class_2338 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaD() {
        return this.pos;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdr \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaE(class_2338 pos, class_2350 direction) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdr.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaF(INSTANCE, pos);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdr.INSTANCE.direction = direction;
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmD.const_v9gyvVcIN3z5Shw ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdye.const_bYEtHtt1yhpOmGY);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpJ.const_lobceuoain74tXo;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdye.const_yFkYJrAvweUj1lO;
        int n5 = -n3 + -1;
        int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~(n3 - 1) + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = -n2 + -1;
        int n11 = n10 + (~(n9 - 1) + -1 & ~n10) - (-n2 + -1);
        int n12 = -n9 + -1;
        int n13 = n12 + (~n2 + 1 + -1 & ~n12) - (-n9 + -1);
        INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF(n13 + ((-n13 + -1 | ~n11) - ~n11));
        return INSTANCE;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdr \u022b\ufffd\ufffd\u00fb\ufffd\ufffdr2, class_2338 class_23382) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdr2.pos = class_23382;
    }
}

