/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaf {
    public static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaf instance = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaf();
    private float yaw;
    private float pitch;

    private \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaf() {
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaf \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcw(float yaw, float pitch) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaf.instance.yaw = yaw;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaf.instance.pitch = pitch;
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaf.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcB();
    }

    public float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcx() {
        return this.yaw;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcy(float yaw) {
        this.yaw = yaw;
    }

    public float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcz() {
        return this.pitch;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcA(float pitch) {
        this.pitch = pitch;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaf \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcB() {
        return instance;
    }
}

