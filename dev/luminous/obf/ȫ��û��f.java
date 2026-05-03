/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.METHOD})
public @interface \u022b\ufffd\ufffd\u00fb\ufffd\ufffdf {
    public int priority() default 0;
}

