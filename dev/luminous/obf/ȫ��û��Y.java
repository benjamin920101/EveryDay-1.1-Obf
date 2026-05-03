/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_238
 *  net.minecraft.class_4587
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbA;
import java.awt.Color;
import net.minecraft.class_238;
import net.minecraft.class_4587;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdY {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdY INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdY();
    public class_4587 matrixStack;
    public float tickDelta;

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdY \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcd(class_4587 matrixStack, float tickDelta) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdY.INSTANCE.matrixStack = matrixStack;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdY.INSTANCE.tickDelta = tickDelta;
        return INSTANCE;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdce(class_238 box, Color color) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjD(this.matrixStack, box, color);
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcf(class_238 box, Color color) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjC(this.matrixStack, box, color);
    }
}

