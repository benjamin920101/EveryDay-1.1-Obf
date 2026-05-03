/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdn {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdn INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdn();
    public float lightLevel;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdn() {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduv.const_iEkTwpvx0E1bDjH;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtK.const_jOUs3TJGT1Njfy6;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN.const_1vJ6GWkW6rGJbFB;
        int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv.const_1WXfoK9s2J2oWLM;
        int n11 = -n9 + -1;
        int n12 = n11 + (~n10 + 1 + -1 & ~n11) - (-n9 + -1);
        int n13 = -n10 + -1;
        int n14 = n13 + (~n9 + 1 + -1 & ~n13) - (-n10 + -1);
        int n15 = n14 + ((-n14 + -1 | ~n12) - ~n12);
        int n16 = n15 + ((-n15 + -1 | ~n8) - ~n8);
        int n17 = ~n8 + 1 + -1;
        int n18 = ~(n15 - 1) + -1;
        int n19 = -n16 + -1;
        this.lightLevel = Float.intBitsToFloat(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1));
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdn \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdat() {
        int n2 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB.const_wsy73BWSeyhrxdq ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmq.const_LAOhaFj1ltv6vj7);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmw.const_oFIpeKEMBIti5pe ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtu.const_DEYoJZoIYyyb7Ae);
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdn.INSTANCE.lightLevel = Float.intBitsToFloat(n7 + ((-n7 + -1 | ~n5) - ~n5));
        return INSTANCE;
    }
}

