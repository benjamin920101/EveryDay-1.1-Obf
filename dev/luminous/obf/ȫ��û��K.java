/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdus;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdww;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdK
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdK instance = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdK();
    public boolean modify;
    private double x;
    private double y;
    private double z;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdK() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdK \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbJ(double x2, double y2, double z2) {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqm.const_OlTml2QTiBO33gV;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduH.const_jI2eTbTeSlx9due;
        int n4 = -n2 + -1;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdK.instance.modify = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtr.const_IL8WdI4kaHrol7B ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqL.const_7o04UBTWrnqvddd)) ^ (long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))));
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdK.instance.x = x2;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdK.instance.y = y2;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdK.instance.z = z2;
        int n5 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp.const_bogrlWaV4PtNj1G ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_qwdNDnevCLTsG9V);
        int n6 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG.const_jKuBy2KGnpFn7Ry ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpg.const_iHQ9J2qITuMVBmt);
        int n7 = -n5 + -1;
        instance.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF(n6 + ((-n6 + -1 | ~n5) - ~n5) - (n7 + (n6 & ~n7) - (-n5 + -1)));
        return instance;
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbK() {
        return this.x;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbL(double x2) {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdww.const_Ea91S0aEksZgl2Z ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmj.const_1SaqnX2NxWWmqzb);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvm.const_lrmLyOwsl4tSQsL;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdus.const_mOzVzirWDfKcbFe;
        int n5 = -n3 + -1;
        int n6 = n5 + (~(n4 - 1) + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~n3 + 1 + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = n9 + ((-n9 + -1 | ~n2) - ~n2);
        int n11 = ~(n2 - 1) + -1;
        int n12 = ~(n9 - 1) + -1;
        int n13 = -n10 + -1;
        this.modify = n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1);
        this.x = x2;
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbM() {
        return this.y;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbN(double y2) {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwb.const_Gf9VPaAjkTlqiso ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl.const_w0Je20ssyM3UbBA);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo.const_sFwZnd2ZOrwF4a7;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtI.const_WfaVDt4LqyTBXi4;
        int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
        int n6 = ~(n3 - 1) + -1;
        int n7 = ~(n4 - 1) + -1;
        int n8 = -n5 + -1;
        int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
        int n10 = -n2 + -1;
        int n11 = n10 + (~(n9 - 1) + -1 & ~n10) - (-n2 + -1);
        int n12 = -n9 + -1;
        int n13 = n12 + (~n2 + 1 + -1 & ~n12) - (-n9 + -1);
        this.modify = n13 + ((-n13 + -1 | ~n11) - ~n11);
        this.y = y2;
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbO() {
        return this.z;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbP(double z2) {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc.const_ZdBSQ1OVweICd04;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqA.const_Bn8tIBVEIW5e3LT;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        this.modify = (int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoh.const_zLBo0osj9571SNm ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvR.const_F3G7gNen9wAtjN7)));
        this.z = z2;
    }
}

