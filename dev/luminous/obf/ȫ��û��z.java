/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 *  net.minecraft.class_243
 *  net.minecraft.class_3532
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdno;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwp;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_3532;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdz
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdz instance = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdz();
    public class_1309 shooter;
    public float pitch;
    public float yaw;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdz() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdz \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbd(class_1309 shooter, float yaw, float pitch) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdz.instance.shooter = shooter;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdz.instance.yaw = yaw;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdz.instance.pitch = pitch;
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduk.const_GD7g7Pi2bDNnO2j ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ.const_HIYIWgUOa9NRooE);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdno.const_ebij287lott4brs ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqn.const_cg2WIJwifzbpICZ);
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        instance.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF(n7 + ((-n7 + -1 | ~n5) - ~n5));
        return instance;
    }

    public final class_243 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbe() {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY.const_T4tkntIG7n0HHFe;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpk.const_CqllFPJcBGhP5XY;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        int n9 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi.const_LAoQAncCGNtUfB0 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz.const_CJkdxS99sbjU4CN);
        int n10 = -n8 + -1;
        float f2 = this.pitch * Float.intBitsToFloat(n9 + ((-n9 + -1 | ~n8) - ~n8) - (n10 + (n9 & ~n10) - (-n8 + -1)));
        int n11 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwp.const_WWpE5kVHyLziOaN;
        int n12 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlS.const_gGrTLZJ49BoxOy8;
        int n13 = -n11 + -1;
        int n14 = n12 + ((-n12 + -1 | ~n11) - ~n11) - (n13 + (n12 & ~n13) - (-n11 + -1));
        int n15 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpH.const_73wgaG6FhIIospC;
        int n16 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtE.const_BrwwNGlvSpnJZvI;
        int n17 = n16 + ((-n16 + -1 | ~n15) - ~n15);
        int n18 = ~n15 + 1 + -1;
        int n19 = ~n16 + 1 + -1;
        int n20 = -n17 + -1;
        int n21 = n20 + (n18 + ((-n18 + -1 | ~n19) - ~n19) & ~n20) - (-n17 + -1);
        int n22 = -n14 + -1;
        int n23 = n22 + (~n21 + 1 + -1 & ~n22) - (-n14 + -1);
        int n24 = -n21 + -1;
        int n25 = n24 + (~(n14 - 1) + -1 & ~n24) - (-n21 + -1);
        float g2 = -this.yaw * Float.intBitsToFloat(n25 + ((-n25 + -1 | ~n23) - ~n23));
        float h2 = class_3532.method_15362((float)g2);
        float i2 = class_3532.method_15374((float)g2);
        float j2 = class_3532.method_15362((float)f2);
        float k2 = class_3532.method_15374((float)f2);
        return new class_243((double)(i2 * j2), (double)(-k2), (double)(h2 * j2));
    }
}

