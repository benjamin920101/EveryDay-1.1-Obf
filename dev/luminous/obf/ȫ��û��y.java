/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdov;
import net.minecraft.class_1297;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy();
    private class_1297 entity;
    private double x;
    private double y;
    private double z;
    private boolean explosion;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaQ(class_1297 entity, double x2, double y2, double z2, boolean explosion) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdba(INSTANCE, entity);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy.INSTANCE.x = x2;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy.INSTANCE.y = y2;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy.INSTANCE.z = z2;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy.INSTANCE.explosion = explosion;
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmH.const_qxjLObYvu0HJ6a9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK.const_PoGzGDPSd5d2gOv);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY.const_6ZqUc0Gr6byBSlL;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdov.const_PdNyM14C6Li7lpn;
        int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
        int n6 = ~n3 + 1 + -1;
        int n7 = ~(n4 - 1) + -1;
        int n8 = -n5 + -1;
        int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
        int n10 = -n2 + -1;
        int n11 = n10 + (~(n9 - 1) + -1 & ~n10) - (-n2 + -1);
        int n12 = -n9 + -1;
        int n13 = n12 + (~n2 + 1 + -1 & ~n12) - (-n9 + -1);
        INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF(n13 + ((-n13 + -1 | ~n11) - ~n11));
        return INSTANCE;
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaR() {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbc(this);
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaS() {
        return this.y;
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaT() {
        return this.z;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaU(double x2) {
        this.x = x2;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaV(double y2) {
        this.y = y2;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaW(double z2) {
        this.z = z2;
    }

    public class_1297 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaX() {
        return this.entity;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaY(class_1297 entity) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbb(this, entity);
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaZ() {
        return this.explosion;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdba(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdy \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy2, class_1297 class_12972) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy2.entity = class_12972;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdy \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy2, class_1297 class_12972) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy2.entity = class_12972;
    }

    public static double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdy \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdy2.x;
    }
}

