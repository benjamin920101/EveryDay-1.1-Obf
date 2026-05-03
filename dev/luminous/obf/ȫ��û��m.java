/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdm
extends RuntimeException {
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdm(Class<?> klass) {
        super("No registered lambda listener for '" + klass.getName() + "'.");
    }
}

