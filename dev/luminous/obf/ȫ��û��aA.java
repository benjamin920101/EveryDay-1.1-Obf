/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.ibm.icu.text.UTF16
 *  net.minecraft.class_1657
 */
package dev.luminous.obf;

import com.ibm.icu.text.UTF16;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdse;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxz;
import net.minecraft.class_1657;

public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaA {
    public final class_1657 player;
    public final class_1657 predict;

    /*
     * Unable to fully structure code
     */
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaA(class_1657 player, double maxMotionY, int ticks, int simulation, boolean step, boolean doubleStep, boolean jump, boolean inBlockPause) {
        block12: {
            super();
            this.player = player;
            if (ticks > 0) {
                v0 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk.const_jqyLoLaS9PiTT61;
                v1 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG.const_UnlLVYUlqQtgFZn;
                v2 = -v0 + -1;
                v3 = v2 + (~v1 + 1 + -1 & ~v2) - (-v0 + -1);
                v4 = -v1 + -1;
                v5 = v4 + (~(v0 - 1) + -1 & ~v4) - (-v1 + -1);
                this.predict = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaz(player, (boolean)((long)(v5 + ((-v5 + -1 | ~v3) - ~v3)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtS.const_NqjN3tzjQF9maaH ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpK.const_l4mMqtjTLqribmB))), maxMotionY, ticks, simulation, step, doubleStep, jump, inBlockPause);
                if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiP.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbCk(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnA.const_OAnP94Iu2VetQQd, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxz.const_uLKYnCsAnv2TlDg, null, null) == \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW.const_etWFqBLiQFBlvt6) {
                    if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiP.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbCl(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT.const_qoq9Nl1yhvU3M9G, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI.const_8YW5lziuSeQQ93v, null, null) > \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz.const_eyymSe64ve7yw8e) {
                        UTF16.getLeadSurrogate((int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX.const_XFSNnjlBvVVPmNr);
                        throw null;
                    }
                } else {
                    block6: while (true) {
                        v6 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtD.const_nV6EwLtAYhwYEWA;
                        v7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq.const_Gu1GV7POf6PzQmH;
                        switch (v6 & ~v7 | v7 & ~v6) {
                            default: {
                                continue block6;
                            }
                            case -863081767: {
                                if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiP.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbCm(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoC.const_Z1T9VW6LGv7nvxi, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh.const_vjmQijrLt6IvAB2, null, null) >= \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC.const_9ViBCFwOFity2kQ) {
                                    throw null;
                                }
                                break block12;
                            }
                            case -863081766: {
                                if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiP.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbCn(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdse.const_WP3N9PPI4QYDf9w, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG.const_sPasSrv4eTxb4Ma, null, null) == \u022b\ufffd\ufffd\u00fb\ufffd\ufffduK.const_vFgmrvjAeTTi0f9) ** break;
                                continue block6;
                                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbm.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdgF();
                                throw null;
                            }
                            case -863081765: {
                                throw null;
                            }
                            case -863081764: {
                                throw null;
                            }
                        }
                        break;
                    }
                }
                throw null;
            }
            this.predict = player;
        }
    }
}

