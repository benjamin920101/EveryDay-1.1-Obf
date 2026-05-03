/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1297$class_5529
 */
package dev.luminous.obf;

import net.minecraft.class_1297;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdV {
    public static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdV instance = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdV();
    private class_1297 entity;
    private class_1297.class_5529 removalReason;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdV() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdV \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbW(class_1297 entity, class_1297.class_5529 removalReason) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdV.instance.entity = entity;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdV.instance.removalReason = removalReason;
        return instance;
    }

    public class_1297 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbX() {
        return this.entity;
    }

    public class_1297.class_5529 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbY() {
        return this.removalReason;
    }
}

