/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdc;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdu
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdc {
    public static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdu INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdu();

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdu \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaJ() {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdu.INSTANCE.stage = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Pre;
        return INSTANCE;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdu \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaK() {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdu.INSTANCE.stage = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdb.Post;
        return INSTANCE;
    }
}

