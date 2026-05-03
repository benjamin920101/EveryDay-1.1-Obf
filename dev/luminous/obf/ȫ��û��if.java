/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdms;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdna;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdph;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdql;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdws;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxg;
import java.util.function.BooleanSupplier;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhZ {
    private final boolean defaultValue;
    private boolean value;
    private boolean hasParent;
    private boolean open;
    private Runnable task;
    private boolean injectTask;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(String name, boolean defaultValue) {
        super(name);
        this.hasParent = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdws.const_26Iwzetb4lFdM1b ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpg.const_iW1sOVMSYhAbWPV)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwn.const_vXioyaWhJioKFd4 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsh.const_UxdDnJvlV0iw44w)));
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsH.const_nYqAJAt59Nx2SJW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvn.const_k9OBYl7BTTItIea);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_LwVyNZus5WOON3m;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxM.const_6SVSd4IUH1TCYOo;
        int n5 = -n3 + -1;
        int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~(n3 - 1) + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = -n2 + -1;
        this.open = n9 + ((-n9 + -1 | ~n2) - ~n2) - (n10 + (n9 & ~n10) - (-n2 + -1));
        this.task = null;
        int n11 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe.const_GTSTU4B2FnKJKYV;
        int n12 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnm.const_TubZ2yO6eHfHZNF;
        int n13 = -n11 + -1;
        this.injectTask = (int)((long)(n12 + ((-n12 + -1 | ~n11) - ~n11) - (n13 + (n12 & ~n13) - (-n11 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb.const_26GtgQR9E4TFOdT ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvu.const_gLQKyDryNTpeVlT)));
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(String name, boolean defaultValue, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.hasParent = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj.const_uCNckFJOVSkD4Bn ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg.const_lLtDoZAAmW2pijh)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt.const_CbGdhqiH37dlsqf ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst.const_T1y146w2REglmgg)));
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdql.const_yiFLRIizJAQi3Wu;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdph.const_b4NQ9kDDwqXLklI;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM.const_hebLItSuGKVlbCv;
        int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmh.const_YVx59yighBlqJi6;
        int n10 = n9 + ((-n9 + -1 | ~n8) - ~n8);
        int n11 = ~n8 + 1 + -1;
        int n12 = ~n9 + 1 + -1;
        int n13 = -n10 + -1;
        this.open = (int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1)));
        this.task = null;
        int n14 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdna.const_Oav26mfjr9dFYiV ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvV.const_yfSCFYwPL1GCxJY);
        int n15 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoI.const_yd4WAMGsBsy5Fmj;
        int n16 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxg.const_YfIO9bTLimth507;
        int n17 = n16 + ((-n16 + -1 | ~n15) - ~n15);
        int n18 = ~(n15 - 1) + -1;
        int n19 = ~(n16 - 1) + -1;
        int n20 = -n17 + -1;
        int n21 = n20 + (n18 + ((-n18 + -1 | ~n19) - ~n19) & ~n20) - (-n17 + -1);
        int n22 = n21 + ((-n21 + -1 | ~n14) - ~n14);
        int n23 = ~n14 + 1 + -1;
        int n24 = ~(n21 - 1) + -1;
        int n25 = -n22 + -1;
        this.injectTask = n25 + (n23 + ((-n23 + -1 | ~n24) - ~n24) & ~n25) - (-n22 + -1);
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() {
        return this.value;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxs(boolean value) {
        this.value = value;
        if (this.injectTask) {
            this.task.run();
        }
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxt(boolean value) {
        this.value = value;
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu() {
        if (this.hasParent) {
            return this.open;
        }
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvc.const_eljSrDQtoV0Orcg ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD.const_dVxwDFGQwc2VJ60);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoy.const_T1JVORyiBRrTwWo;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdre.const_tNnQFJaWxQfw0Qo;
        int n5 = -n3 + -1;
        int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~(n3 - 1) + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = -n2 + -1;
        return n9 + ((-n9 + -1 | ~n2) - ~n2) - (n10 + (n9 & ~n10) - (-n2 + -1));
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxv(boolean open) {
        this.open = open;
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxw() {
        return this.hasParent;
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxx() {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI.const_OE9EMDGHaVCQ6Bj ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_Zto2rWoGISBg2HW);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdms.const_o5jQo5aZftJvnFj;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi.const_IICYsa6bHzStIaM;
        int n5 = -n3 + -1;
        int n6 = n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1));
        int n7 = n6 + ((-n6 + -1 | ~n2) - ~n2);
        int n8 = ~n2 + 1 + -1;
        int n9 = ~(n6 - 1) + -1;
        int n10 = -n7 + -1;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxA(this, n10 + (n8 + ((-n8 + -1 | ~n9) - ~n9) & ~n10) - (-n7 + -1));
        return this;
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxy(Runnable task) {
        this.task = task;
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrF.const_noywJ315bjpJ1Wd ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz.const_ViHb79TOZrc4ZyG);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN.const_BmQT6JII4x2F492 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoP.const_g9wiPATLefL4zCA);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        this.injectTask = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        return this;
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxz() {
        return this.defaultValue;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2, boolean bl) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2.hasParent = bl;
    }
}

