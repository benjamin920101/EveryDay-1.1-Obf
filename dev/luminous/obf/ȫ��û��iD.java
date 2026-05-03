/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1044
 *  net.minecraft.class_276
 *  net.minecraft.class_280
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdip;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwY;
import java.util.function.IntSupplier;
import net.minecraft.class_1044;
import net.minecraft.class_276;
import net.minecraft.class_280;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiD
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiB
implements \u022b\ufffd\ufffd\u00fb\ufffd\ufffdip {
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiD(String name) {
        super(name);
    }

    @Override
    public void set(class_1044 texture) {
        this.set(() -> ((class_1044)texture).method_4624());
    }

    @Override
    public void set(class_276 textureFbo) {
        this.set(() -> ((class_276)textureFbo).method_30277());
    }

    @Override
    public void set(int textureName) {
        this.set(() -> textureName);
    }

    @Override
    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyL(Object value) {
        this.set((IntSupplier)value);
    }

    @Override
    public void set(IntSupplier value) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiK[] targets = this.targets;
        if (targets.length > 0 && this.cachedValue != value) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiK[] \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiKArray = targets;
            int n2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiKArray.length;
            int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnp.const_Y7didslRzueZ5JA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvJ.const_j18dd5DdHeOLn0i);
            int n4 = -((int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwY.const_3S1M76OpxKd7TOS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoc.const_a7e89DuxJykyF3i)) + -1;
            for (int i2 = (v1436013) + ((-(v1436013) + -1 | (v1436007) ^ 0xFFFFFFFF) - ((v1436007) ^ 0xFFFFFFFF)) - ((v1436049) + ((v1436013) & ((v1436049) ^ 0xFFFFFFFF)) - (-(v1436007) + -1)); i2 < n2; ++i2) {
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiK target = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiKArray[i2];
                ((class_280)target).method_1269(this.name, value);
            }
            this.cachedValue = value;
        }
    }
}

