/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  net.minecraft.class_1058
 *  net.minecraft.class_1087
 *  net.minecraft.class_2350
 *  net.minecraft.class_2680
 *  net.minecraft.class_5819
 *  net.minecraft.class_777
 *  net.minecraft.class_806
 *  net.minecraft.class_809
 *  org.jetbrains.annotations.Nullable
 */
package dev.luminous.obf;

import com.google.common.collect.ImmutableList;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxo;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_5819;
import net.minecraft.class_777;
import net.minecraft.class_806;
import net.minecraft.class_809;
import org.jetbrains.annotations.Nullable;

public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbB
implements class_1087 {
    private class_1087 flattenedItem;
    private final List<class_777> nullQuadList = new ObjectArrayList();

    public void setItem(class_1087 model) {
        this.flattenedItem = model;
    }

    private boolean isCorrectDirectionForType(class_2350 direction) {
        int n2;
        if (direction == class_2350.field_11035) {
            int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxo.const_QozNzxqI27NMMaW;
            n2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm.const_1JqWY7VrqgeS67d;
            n2 = n2 + ((-n2 + -1 | ~n3) - ~n3);
            n2 = ~n3 + 1 + -1;
            n2 = ~(n4 - 1) + -1;
            n2 = -n5 + -1;
            n2 = (int)((long)(n2 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n2) - (-n5 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk.const_Bn6fNGjAayR55ZS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk.const_SslkLND6l1dWyX9)));
        } else {
            int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ.const_xqTmcYDqDHlsNJT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr.const_RbotSx9fw5FwMkv);
            n2 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrc.const_07kNrQFuoMI1qgS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduG.const_o5qQQnK2S5gBiIZ);
            n2 = -n9 + -1;
            n2 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n2 + (n10 & ~n2) - (-n9 + -1));
        }
        return n2 != 0;
    }

    public List<class_777> method_4707(@Nullable class_2680 state, @Nullable class_2350 face, class_5819 random) {
        if (face != null) {
            return this.isCorrectDirectionForType(face) ? this.flattenedItem.method_4707(state, face, random) : ImmutableList.of();
        }
        this.nullQuadList.clear();
        List realList = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbB.Bl102DGjgT(this).method_4707(state, null, random);
        for (class_777 quad : realList) {
            if (!this.isCorrectDirectionForType(quad.method_3358())) continue;
            this.nullQuadList.add(quad);
        }
        return this.nullQuadList;
    }

    public boolean method_4708() {
        return this.flattenedItem.method_4708();
    }

    public boolean method_4712() {
        return this.flattenedItem.method_4712();
    }

    public boolean method_24304() {
        return this.flattenedItem.method_24304();
    }

    public boolean method_4713() {
        return this.flattenedItem.method_4713();
    }

    public class_1058 method_4711() {
        return this.flattenedItem.method_4711();
    }

    public class_809 method_4709() {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbB.V6JRInSFFQ(this).method_4709();
    }

    public class_806 method_4710() {
        return this.flattenedItem.method_4710();
    }

    public static class_1087 Bl102DGjgT(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbB \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbB2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbB2.flattenedItem;
    }

    public static class_1087 V6JRInSFFQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbB \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbB2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbB2.flattenedItem;
    }
}

