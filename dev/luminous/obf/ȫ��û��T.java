/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1113
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqL;
import net.minecraft.class_1113;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdT
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdT INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdT();
    public class_1113 sound;

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdT \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbU(class_1113 sound) {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqL.const_raC9H1kK3HL0USb ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpp.const_usT7lQ224yOVH6E);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpV.const_tv9Ou6TodQoC7WR ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj.const_3dhCwzWj31XUT5S);
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF(n7 + ((-n7 + -1 | ~n5) - ~n5));
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdT.INSTANCE.sound = sound;
        return INSTANCE;
    }
}

