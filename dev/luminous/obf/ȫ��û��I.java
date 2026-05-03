/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 */
package dev.luminous.obf;

import net.minecraft.class_1309;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI instance = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI();
    private class_1309 entity;
    private double x;
    private double y;
    private double z;
    private float yRot;
    private float xRot;
    private long lastLerp;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbs(class_1309 entity, double x2, double y2, double z2, float yRot, float xRot, long lastLerp) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI.instance.entity = entity;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbA(instance, x2);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI.instance.y = y2;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI.instance.z = z2;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI.instance.yRot = yRot;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI.instance.xRot = xRot;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI.instance.lastLerp = lastLerp;
        return instance;
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbt() {
        return this.x;
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbu() {
        return this.y;
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbv() {
        return this.z;
    }

    public class_1309 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbw() {
        return this.entity;
    }

    public float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbx() {
        return this.yRot;
    }

    public float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdby() {
        return this.xRot;
    }

    public long \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbz() {
        return this.lastLerp;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdI \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI2, double d2) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdI2.x = d2;
    }
}

