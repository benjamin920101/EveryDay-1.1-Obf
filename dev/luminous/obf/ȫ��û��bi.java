/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdms;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdps;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyd;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbi {
    private long startTime = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtc.const_Y4LF5rjGRi1al6S ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh.const_pt4OAvCq9vBg2Q3 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwb.const_HiNwUlApW9JTW6U ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK.const_494L97SyaiBoA1S);

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbi() {
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfV();
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfV() {
        this.startTime = System.currentTimeMillis();
    }

    public long \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfW() {
        return System.currentTimeMillis() - this.startTime;
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfX(double s2) {
        return this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdga((long)s2 * (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwQ.const_0tbiDn304d1kGh4 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_gZOXHsackeb1QTB ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdms.const_0ATbIVwzqKcG4oY ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwE.const_VT82tJWl4NXwaTO)));
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfY(double ms) {
        return this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdga((long)ms);
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfZ(long ms) {
        this.startTime = System.currentTimeMillis() - ms;
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdga(long ms) {
        int n2;
        if (System.currentTimeMillis() - this.startTime >= ms) {
            n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwf.const_YAiQO1OVpulbtZI ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux.const_7vCkI1dE6wB6ama)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM.const_jr84geNEjNgorJW ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdps.const_X1GdO4nQ2eOcaaW)));
        } else {
            int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyd.const_VUViMIBQyrQoE2C ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrc.const_eaVQmRxYL4QBdie);
            int n4 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrX.const_L8R0lnqj2SpIUS0 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmV.const_yyHZeiFdxeF2mjK);
            int n5 = -n3 + -1;
            n2 = n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1));
        }
        return n2 != 0;
    }
}

