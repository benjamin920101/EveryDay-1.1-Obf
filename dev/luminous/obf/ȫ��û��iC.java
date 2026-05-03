/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1044
 *  net.minecraft.class_276
 *  net.minecraft.class_5944
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS;
import net.minecraft.class_1044;
import net.minecraft.class_276;
import net.minecraft.class_5944;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiC
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiB {
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiC(String name) {
        super(name);
    }

    @Override
    public void set(class_1044 texture) {
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyL(texture);
    }

    @Override
    public void set(class_276 textureFbo) {
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyL(textureFbo);
    }

    @Override
    public void set(int textureName) {
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyL(textureName);
    }

    @Override
    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyL(Object value) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiK[] targets = this.targets;
        if (targets.length > 0 && this.cachedValue != value) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiK[] \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiKArray = targets;
            int n2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiKArray.length;
            int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpa.const_52p11jjUIaQVO4N ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS.const_erVLr1wRFN2wzxg);
            int n4 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmh.const_wOloDGnOCBD6aob;
            int n5 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG.const_LJyJeKILVCW1CwL;
            int n6 = n5 + ((-n5 + -1 | ~n4) - ~n4);
            int n7 = ~(n4 - 1) + -1;
            int n8 = ~(n5 - 1) + -1;
            int n9 = -n6 + -1;
            int n10 = n9 + (n7 + ((-n7 + -1 | ~n8) - ~n8) & ~n9) - (-n6 + -1);
            int n11 = ~(n3 - 1) + -1;
            int n12 = ~n10 + 1 + -1;
            int n13 = -(n10 + ((-n10 + -1 | ~n3) - ~n3)) + -1;
            for (int i2 = (v1435952) + ((v1435924) + ((-(v1435924) + -1 | (v1435932) ^ 0xFFFFFFFF) - ((v1435932) ^ 0xFFFFFFFF)) & ((v1435952) ^ 0xFFFFFFFF)) - (-(v1435906) + -1); i2 < n2; ++i2) {
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiK target = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiKArray[i2];
                ((class_5944)target).method_34583(this.name, value);
            }
            this.cachedValue = value;
        }
    }
}

