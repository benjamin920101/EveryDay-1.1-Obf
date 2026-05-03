/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 */
package dev.luminous.obf;

import net.minecraft.class_2248;
import net.minecraft.class_2338;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdS {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdS INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdS();
    public class_2338 blockPos;
    public class_2248 block;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdS() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdS \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbT(class_2338 blockPos, class_2248 block) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdS.INSTANCE.blockPos = blockPos;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdS.INSTANCE.block = block;
        return INSTANCE;
    }
}

