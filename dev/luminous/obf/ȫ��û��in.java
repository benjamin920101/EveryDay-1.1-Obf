/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_293
 *  net.minecraft.class_2960
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdik;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdim;
import java.util.function.Consumer;
import net.minecraft.class_293;
import net.minecraft.class_2960;

public interface \u022b\ufffd\ufffd\u00fb\ufffd\ufffdin {
    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdin getInstance() {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiG.INSTANCE;
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdim manage(class_2960 var1);

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdim manage(class_2960 var1, Consumer<\u022b\ufffd\ufffd\u00fb\ufffd\ufffdim> var2);

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdik manageCoreShader(class_2960 var1);

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdik manageCoreShader(class_2960 var1, class_293 var2);

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdik manageCoreShader(class_2960 var1, class_293 var2, Consumer<\u022b\ufffd\ufffd\u00fb\ufffd\ufffdik> var3);
}

