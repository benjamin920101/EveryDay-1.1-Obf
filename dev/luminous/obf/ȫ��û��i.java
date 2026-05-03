/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdk;

public interface \u022b\ufffd\ufffd\u00fb\ufffd\ufffdi {
    public void registerLambdaFactory(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdk var1);

    public <T> T post(T var1);

    public <T extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdh> T post(T var1);

    public void subscribe(Object var1);

    public void subscribe(Class<?> var1);

    public void subscribe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdj var1);

    public void unsubscribe(Object var1);

    public void unsubscribe(Class<?> var1);

    public void unsubscribe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdj var1);
}

