/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcS;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
final class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcR
extends Record {
    private final int u;
    private final int v;
    private final int width;
    private final int height;
    private final char value;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcS owner;

    \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcR(int u2, int v2, int width, int height, char value, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcS owner) {
        this.u = u2;
        this.v = v2;
        this.width = width;
        this.height = height;
        this.value = value;
        this.owner = owner;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcR.class, "u;v;width;height;value;owner", "u", "v", "width", "height", "value", "owner"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcR.class, "u;v;width;height;value;owner", "u", "v", "width", "height", "value", "owner"}, this);
    }

    @Override
    public final boolean equals(Object o2) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcR.class, "u;v;width;height;value;owner", "u", "v", "width", "height", "value", "owner"}, this, o2);
    }

    public int \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAk() {
        return this.u;
    }

    public int \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAl() {
        return this.v;
    }

    public int \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAm() {
        return this.width;
    }

    public int \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAn() {
        return this.height;
    }

    public char \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAo() {
        return this.value;
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcS \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAp() {
        return this.owner;
    }
}

