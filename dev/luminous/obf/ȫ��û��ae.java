/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdma;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdub;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxM;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdae
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdae INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdae();
    public String defaultMessage;
    public String message;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdae() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdae \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcu(String message) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdae.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcv(INSTANCE, message);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdae.INSTANCE.message = message;
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdub.const_GE7nFxkNGLvqOiS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduM.const_OcVkNgraJvqLTFN);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdma.const_KDOyr7QLLde4wy0;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxM.const_HAa4ZogXFn4VnLr;
        int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
        int n6 = ~(n3 - 1) + -1;
        int n7 = ~(n4 - 1) + -1;
        int n8 = -n5 + -1;
        int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
        int n10 = n9 + ((-n9 + -1 | ~n2) - ~n2);
        int n11 = ~n2 + 1 + -1;
        int n12 = ~n9 + 1 + -1;
        int n13 = -n10 + -1;
        INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1));
        return INSTANCE;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcv(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdae \u022b\ufffd\ufffd\u00fb\ufffd\ufffdae2, String string) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdae2.defaultMessage = string;
    }
}

