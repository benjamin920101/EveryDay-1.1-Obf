/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_437
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdss;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdue;
import net.minecraft.class_437;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdM
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdM INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdM();
    public class_437 screen;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdM() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdM \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbQ(class_437 screen) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdM.INSTANCE.screen = screen;
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdss.const_CXv4E1B6bKO6RN9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduL.const_9BTt4Or7tF2VnY5);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdue.const_IuBF4wJnlek8Hrp;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT.const_DYA2zl7bO4IoTNo;
        int n5 = -n3 + -1;
        int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~n3 + 1 + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = -n2 + -1;
        INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF(n9 + ((-n9 + -1 | ~n2) - ~n2) - (n10 + (n9 & ~n10) - (-n2 + -1)));
        return INSTANCE;
    }
}

