/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI;
import net.minecraft.class_1297;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ instance = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ();
    private class_1297 entity;
    private double cursorDeltaX;
    private double cursorDeltaY;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbB(class_1297 entity, double cursorDeltaX, double cursorDeltaY) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ.instance.entity = entity;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbF(instance, cursorDeltaX);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ.instance.cursorDeltaY = cursorDeltaY;
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoJ.const_DLwnXLjpZOwQcBf ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_yJSnln9MQW7t5iY);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtX.const_KoGfDYX5k74OPlw ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI.const_wn2W8GO7NawM7aR);
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        instance.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdF(n7 + ((-n7 + -1 | ~n5) - ~n5));
        return instance;
    }

    public class_1297 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbC() {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbH(this);
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbD() {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbG(this);
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbE() {
        return this.cursorDeltaY;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ2, double d2) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbI(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ2, d2);
    }

    public static double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ2.cursorDeltaX;
    }

    public static class_1297 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ2.entity;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbI(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ2, double d2) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdJ2.cursorDeltaX = d2;
    }
}

