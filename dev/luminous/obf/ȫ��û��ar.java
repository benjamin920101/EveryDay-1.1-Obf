/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdri;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdud;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdar {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdar instance = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdar();
    private float yaw;
    private float pitch;
    private boolean modified;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdar() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdar \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddg(float yaw, float pitch) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdar.instance.yaw = yaw;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdar.instance.pitch = pitch;
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdri.const_TXH4GiJFLgiQV6b;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt.const_oLYKOIrhZz8qaOF;
        int n4 = -n2 + -1;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdar.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddp().modified = (int)((long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpp.const_Qlje7ONRZISurAj ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_vViob3HDkr6FNom)));
        return instance;
    }

    public float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddh() {
        return this.yaw;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddi(float yaw) {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu.const_GRd86g1Da8ksKTJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqv.const_yeoD4P2d1Vt6yZy);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduN.const_gLJs5dZrtwbGEbQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx.const_3oMfxBNYIfuXgDC);
        int n4 = -n2 + -1;
        this.modified = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddn(yaw);
    }

    public float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddj() {
        return this.pitch;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddk(float pitch) {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwR.const_eJO9TMjYbQYRSDi;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdud.const_4ZGE67EeanLTB48;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        this.modified = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK.const_IKxLeph90h1tNYg ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG.const_VWEJ4LruHNVTyNh)) ^ (long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)));
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddo(pitch);
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddl() {
        return this.modified;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddm(float yaw, float pitch) {
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddi(yaw);
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddk(pitch);
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddn(float yaw) {
        this.yaw = yaw;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddo(float pitch) {
        this.pitch = pitch;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdar \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddp() {
        return instance;
    }
}

