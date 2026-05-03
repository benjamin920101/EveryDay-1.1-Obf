/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 *  net.minecraft.class_2338
 *  net.minecraft.class_243
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdum;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwL;
import net.minecraft.class_1309;
import net.minecraft.class_2338;
import net.minecraft.class_243;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbe
implements \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw {
    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfk(class_2338 pos, class_1309 target, class_1309 predict) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbe.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfm(target, predict, pos.method_46558());
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfl(class_243 pos, class_1309 entity, class_1309 predict, float power) {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwL.const_BcAT2vJikdHVWwG;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpY.const_KbcDwISyVEYxTbO;
        int n4 = -n2 + -1;
        int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        int n8 = n7 + ((-n7 + -1 | ~n5) - ~n5);
        int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ.const_nlo2oisd259n5OQ;
        int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdum.const_uIGBwxyFA63NQMd;
        int n11 = -n9 + -1;
        int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
        int n13 = -n8 + -1;
        int n14 = n13 + (~n12 + 1 + -1 & ~n13) - (-n8 + -1);
        int n15 = -n12 + -1;
        int n16 = n15 + (~n8 + 1 + -1 & ~n15) - (-n12 + -1);
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaG.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddY(entity, predict, pos, power * Float.intBitsToFloat(n16 + ((-n16 + -1 | ~n14) - ~n14)));
    }

    private static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfm(class_1309 class_13092, class_1309 class_13093, class_243 class_2432) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaG.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddV(class_13092, class_13093, class_2432);
    }
}

