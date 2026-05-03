/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1799
 *  net.minecraft.class_4587
 */
package dev.luminous.obf;

import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_4587;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdB {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdB INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdB();
    private class_1268 hand;
    private class_1799 item;
    private float ep;
    private class_4587 stack;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdB() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdB \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbf(class_1268 hand, class_1799 item, float equipProgress, class_4587 stack) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdB.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbk(INSTANCE, hand);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdB.INSTANCE.item = item;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdB.INSTANCE.ep = equipProgress;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdB.INSTANCE.stack = stack;
        return INSTANCE;
    }

    public class_1268 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbg() {
        return this.hand;
    }

    public class_1799 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbh() {
        return this.item;
    }

    public float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbi() {
        return this.ep;
    }

    public class_4587 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbj() {
        return this.stack;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbk(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdB \u022b\ufffd\ufffd\u00fb\ufffd\ufffdB2, class_1268 class_12682) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdB2.hand = class_12682;
    }
}

