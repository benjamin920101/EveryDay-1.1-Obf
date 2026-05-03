/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhZ;
import java.util.function.BooleanSupplier;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdij
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhZ {
    private final String defaultValue;
    private String value;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdij(String name, String value) {
        super(name);
        this.value = value;
        this.defaultValue = value;
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdij(String name, String value, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.value = value;
        this.defaultValue = value;
    }

    public String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyy() {
        return this.value;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyz(String text) {
        this.value = text;
    }

    public String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyA() {
        return this.defaultValue;
    }
}

