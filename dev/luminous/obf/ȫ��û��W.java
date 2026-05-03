/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1671
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv;
import net.minecraft.class_1671;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdW
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    public static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdW instance = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdW();
    private class_1671 entity;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdW() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdW \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbZ(class_1671 entity) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdW.instance.entity = entity;
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb.const_g2luo7ivFtUGUBI ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoL.const_yVGNIXoTANhlVZ0);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk.const_mvqLr4nKTicHS1g;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv.const_JnmJWinSIMq4TvP;
        int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
        int n6 = ~(n3 - 1) + -1;
        int n7 = ~(n4 - 1) + -1;
        int n8 = -n5 + -1;
        int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
        int n10 = n9 + ((-n9 + -1 | ~n2) - ~n2);
        int n11 = ~n2 + 1 + -1;
        int n12 = ~n9 + 1 + -1;
        int n13 = -n10 + -1;
        instance.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1));
        return instance;
    }

    public class_1671 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdca() {
        return this.entity;
    }
}

