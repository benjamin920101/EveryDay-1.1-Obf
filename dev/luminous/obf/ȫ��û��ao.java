/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;
import java.awt.Color;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    private static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao instance = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao();
    public double velocityX;
    public double velocityY;
    public double velocityZ;
    public Color color;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcX(double velocityX, double velocityY, double velocityZ) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao.instance.velocityX = velocityX;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao.instance.velocityY = velocityY;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcY(instance, velocityZ);
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcZ();
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcY(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdao \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao2, double d2) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao2.velocityZ = d2;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdao \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcZ() {
        return instance;
    }
}

