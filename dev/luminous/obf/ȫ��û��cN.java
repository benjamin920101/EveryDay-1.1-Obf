/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ
 *  net.minecraft.class_1263
 *  net.minecraft.class_1277
 *  net.minecraft.class_1733
 *  net.minecraft.class_1747
 *  net.minecraft.class_1767
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2248
 *  net.minecraft.class_2480
 *  net.minecraft.class_2960
 *  net.minecraft.class_332
 *  net.minecraft.class_3872
 *  net.minecraft.class_3872$class_3931
 *  net.minecraft.class_437
 *  net.minecraft.class_495
 *  net.minecraft.class_757
 *  net.minecraft.class_9334
 */
package dev.luminous.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdna;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdof;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdph;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdti;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdug;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdui;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdul;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdum;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdup;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdus;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdww;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxx;
import java.awt.Color;
import net.minecraft.class_1263;
import net.minecraft.class_1277;
import net.minecraft.class_1733;
import net.minecraft.class_1747;
import net.minecraft.class_1767;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2248;
import net.minecraft.class_2480;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3872;
import net.minecraft.class_437;
import net.minecraft.class_495;
import net.minecraft.class_757;
import net.minecraft.class_9334;

public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcN
extends class_495 {
    private final class_2960 TEXTURE;
    private final class_1799[] contents;
    private final class_1799 storageBlock;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcN(class_1799 storageBlock, class_1799[] contents) {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG.const_bF9T0PWv5wdMBQC ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdww.const_ZiIoDiAeODDTFnV);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC.const_Y13AfT2riegwihS;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxW.const_gC8dRYDJALVqaoK;
        int n5 = -n3 + -1;
        int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~(n3 - 1) + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = n9 + ((-n9 + -1 | ~n2) - ~n2);
        int n11 = ~(n2 - 1) + -1;
        int n12 = ~n9 + 1 + -1;
        int n13 = -n10 + -1;
        super(new class_1733(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1724.method_31548(), (class_1263)new class_1277(contents)), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1724.method_31548(), storageBlock.method_7964());
        this.TEXTURE = class_2960.method_60654((String)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcN.qwKTRIMBHT(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcN.wtQLtLhOPN(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcN.DSaFphqJDG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcN.SBSOWLAT2o(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcN.d4d2sKFc6l(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxE.const_8Y1pQYUys9JNtQh))))));
        this.contents = contents;
        this.storageBlock = storageBlock;
    }

    public static Color getShulkerColor(class_1799 shulkerItem) {
        class_1747 blockItem;
        class_2248 block;
        class_1792 class_17922 = shulkerItem.method_7909();
        if (class_17922 instanceof class_1747 && (block = (blockItem = (class_1747)class_17922).method_7711()) instanceof class_2480) {
            class_2480 shulkerBlock = (class_2480)block;
            class_1767 dye = shulkerBlock.method_10528();
            if (dye == null) {
                return Color.WHITE;
            }
            int color = dye.method_7787();
            return new Color(color);
        }
        return Color.WHITE;
    }

    public boolean method_25402(double mouseX, double mouseY, int button) {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtF.const_gvNPxbwaIe3HonK;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrC.const_ux4xAy0xqe769ni;
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
        int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC.const_9nvnBsrYeygL3el;
        int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduO.const_aFeGFgjocLwhoHQ;
        int n10 = -n8 + -1;
        if (button == (int)((long)(n7 + ((-n7 + -1 | ~n5) - ~n5)) ^ (long)(n9 + ((-n9 + -1 | ~n8) - ~n8) - (n10 + (n9 & ~n10) - (-n8 + -1)))) && this.field_2787 != null && !this.field_2787.method_7677().method_7960() && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1724.field_7512.method_34255().method_7960()) {
            class_1799 itemStack = this.field_2787.method_7677();
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaMh((class_1799)itemStack) || itemStack.method_7909() == class_1802.field_8466) {
                int n11 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdof.const_DQpTgtnGkbhu3Xq;
                int n12 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsm.const_Z0bMFPxUiOqbLEF;
                int n13 = -n11 + -1;
                int n14 = n13 + (~(n12 - 1) + -1 & ~n13) - (-n11 + -1);
                int n15 = -n12 + -1;
                int n16 = n15 + (~(n11 - 1) + -1 & ~n15) - (-n12 + -1);
                return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdfQ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaMj((class_1799)this.field_2787.method_7677(), (class_1799[])this.contents, (boolean)((long)(n16 + ((-n16 + -1 | ~n14) - ~n14)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ.const_JnpD2tDqL4TiwdK ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr.const_OWFTy4g69HIkS9g))));
            }
            if (itemStack.method_57824(class_9334.field_49606) != null || itemStack.method_57824(class_9334.field_49653) != null) {
                this.method_25419();
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.method_1507((class_437)new class_3872(class_3872.class_3931.method_17562((class_1799)itemStack)));
                int n17 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp.const_IBPZBAfL9N4FoLD ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxC.const_7lA2aXWabFNLorF);
                int n18 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC.const_LWwn7zAXDK6Tir6;
                int n19 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG.const_pHvx2QIl2WXNIwP;
                int n20 = n19 + ((-n19 + -1 | ~n18) - ~n18);
                int n21 = ~n18 + 1 + -1;
                int n22 = ~n19 + 1 + -1;
                int n23 = -n20 + -1;
                int n24 = n23 + (n21 + ((-n21 + -1 | ~n22) - ~n22) & ~n23) - (-n20 + -1);
                int n25 = n24 + ((-n24 + -1 | ~n17) - ~n17);
                int n26 = ~(n17 - 1) + -1;
                int n27 = ~(n24 - 1) + -1;
                int n28 = -n25 + -1;
                return n28 + (n26 + ((-n26 + -1 | ~n27) - ~n27) & ~n28) - (-n25 + -1);
            }
        }
        int n29 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsa.const_fgoDnTYAeOI8ges ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL.const_JXNJ8nB76Jbu7Wb);
        int n30 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl.const_A74pCyvIbJh4Xtj ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoC.const_lDAdUjjtAQe13we);
        int n31 = -n29 + -1;
        int n32 = n31 + (~n30 + 1 + -1 & ~n31) - (-n29 + -1);
        int n33 = -n30 + -1;
        int n34 = n33 + (~(n29 - 1) + -1 & ~n33) - (-n30 + -1);
        return n34 + ((-n34 + -1 | ~n32) - ~n32);
    }

    public boolean method_25406(double mouseX, double mouseY, int button) {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX.const_6JNk7ALd16UtIiW;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduP.const_VewpP9VWko14PT9;
        int n4 = -n2 + -1;
        return (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdug.const_YnGlLoGGjmQd6mY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtu.const_IvVxrHwLKywqEfq)) ^ (long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1)))) != 0;
    }

    public boolean method_25404(int keyCode, int scanCode, int modifiers) {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr.const_WNmJjnwQsVzwS7G ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrU.const_iQ4AqQZBgsw4PHn);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdph.const_y8NnsROIMMVNLGQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmB.const_hlhvyZx1tzb4Ads);
        int n4 = -n2 + -1;
        if (keyCode == n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1)) || \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1690.field_1822.method_1417(keyCode, scanCode)) {
            this.method_25419();
            int n5 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL.const_GyotrKNDhlx0ODZ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdng.const_PtEWEQe259kWfHQ);
            int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsS.const_GyJlr3uq6tVyPoQ;
            int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduq.const_t6mLfPxtfVQblOW;
            int n8 = n7 + ((-n7 + -1 | ~n6) - ~n6);
            int n9 = ~n6 + 1 + -1;
            int n10 = ~n7 + 1 + -1;
            int n11 = -n8 + -1;
            int n12 = n11 + (n9 + ((-n9 + -1 | ~n10) - ~n10) & ~n11) - (-n8 + -1);
            int n13 = -n5 + -1;
            int n14 = n13 + (~n12 + 1 + -1 & ~n13) - (-n5 + -1);
            int n15 = -n12 + -1;
            int n16 = n15 + (~(n5 - 1) + -1 & ~n15) - (-n12 + -1);
            return n16 + ((-n16 + -1 | ~n14) - ~n14);
        }
        int n17 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlO.const_tmh98ad4n7tWjh7 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrN.const_eWlLCx89TMu3lKn);
        int n18 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ.const_M65Yh1sBILAYddN;
        int n19 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdul.const_psWtFwRGWezTFeq;
        int n20 = n19 + ((-n19 + -1 | ~n18) - ~n18);
        int n21 = ~(n18 - 1) + -1;
        int n22 = ~n19 + 1 + -1;
        int n23 = -n20 + -1;
        int n24 = n23 + (n21 + ((-n21 + -1 | ~n22) - ~n22) & ~n23) - (-n20 + -1);
        int n25 = -n17 + -1;
        int n26 = n25 + (~(n24 - 1) + -1 & ~n25) - (-n17 + -1);
        int n27 = -n24 + -1;
        int n28 = n27 + (~n17 + 1 + -1 & ~n27) - (-n24 + -1);
        return n28 + ((-n28 + -1 | ~n26) - ~n26);
    }

    public boolean method_16803(int keyCode, int scanCode, int modifiers) {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre.const_Pr9m9VJN9PWgrtQ;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ.const_bRFfIFFQVSpnXx0;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        if (keyCode == (int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtz.const_PI9GLQ7kqqwNntZ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT.const_1dyu7F2iSi6WGqm)))) {
            this.method_25419();
            int n8 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpc.const_VNA3l7e9Q2dv4WD ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdus.const_SS5jWICJuiaGsaS);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrs.const_gDV741TgTkSFLgT;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF.const_1sJQK8N9zCLITaF;
            int n11 = -n9 + -1;
            int n12 = n11 + (~(n10 - 1) + -1 & ~n11) - (-n9 + -1);
            int n13 = -n10 + -1;
            int n14 = n13 + (~n9 + 1 + -1 & ~n13) - (-n10 + -1);
            int n15 = n14 + ((-n14 + -1 | ~n12) - ~n12);
            int n16 = -n8 + -1;
            return n15 + ((-n15 + -1 | ~n8) - ~n8) - (n16 + (n15 & ~n16) - (-n8 + -1));
        }
        int n17 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv.const_LKbtdidq7eznjhY;
        int n18 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdti.const_iQO1hVEEX92rtvQ;
        int n19 = n18 + ((-n18 + -1 | ~n17) - ~n17);
        int n20 = ~(n17 - 1) + -1;
        int n21 = ~(n18 - 1) + -1;
        int n22 = -n19 + -1;
        return (int)((long)(n22 + (n20 + ((-n20 + -1 | ~n21) - ~n21) & ~n22) - (-n19 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY.const_xfSMmO1V1wBv6yo ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtV.const_iIl460TjiZadbdt))) != 0;
    }

    protected void method_2389(class_332 context, float delta, int mouseX, int mouseY) {
        Color color = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcN.getShulkerColor(this.storageBlock);
        RenderSystem.setShader(class_757::method_34542);
        int n2 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq.const_ayQTh1nNTyE69Rb ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoE.const_IziJn3g7zlc6or8);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV.const_WlzQoUcY4o4oB8a ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM.const_Wcyr1W2zyi45aP6);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        int n8 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw.const_amGj7a5BZDprIl8 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlR.const_BBJDYyUjFQO19ea);
        int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnm.const_gBViTlrTUAzHrxw;
        int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb.const_b2hSd5VWjbbVa5w;
        int n11 = -n9 + -1;
        int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
        int n13 = n12 + ((-n12 + -1 | ~n8) - ~n8);
        int n14 = ~(n8 - 1) + -1;
        int n15 = ~(n12 - 1) + -1;
        int n16 = -n13 + -1;
        int n17 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp.const_at06bXeJAITsyLe;
        int n18 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdng.const_vm11YBMZH5ccJ2h;
        int n19 = -n17 + -1;
        int n20 = n19 + (~n18 + 1 + -1 & ~n19) - (-n17 + -1);
        int n21 = -n18 + -1;
        int n22 = n21 + (~n17 + 1 + -1 & ~n21) - (-n18 + -1);
        int n23 = n22 + ((-n22 + -1 | ~n20) - ~n20);
        int n24 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwh.const_ggv627cYxmv7GSt ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlU.const_GCSwOo7FWyy3wPr);
        int n25 = n24 + ((-n24 + -1 | ~n23) - ~n23);
        int n26 = ~n23 + 1 + -1;
        int n27 = ~(n24 - 1) + -1;
        int n28 = -n25 + -1;
        int n29 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtH.const_drCI5PY9OILtjQC;
        int n30 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ.const_q4C4LdjvdQWAKwY;
        int n31 = -n29 + -1;
        int n32 = n31 + (~n30 + 1 + -1 & ~n31) - (-n29 + -1);
        int n33 = -n30 + -1;
        int n34 = n33 + (~(n29 - 1) + -1 & ~n33) - (-n30 + -1);
        int n35 = n34 + ((-n34 + -1 | ~n32) - ~n32);
        int n36 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF.const_aOT7RuXypYKECe9 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoE.const_fRVav97YlGC88LF);
        int n37 = -n35 + -1;
        RenderSystem.setShaderColor((float)((float)color.getRed() / Float.intBitsToFloat(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1))), (float)((float)color.getGreen() / Float.intBitsToFloat(n16 + (n14 + ((-n14 + -1 | ~n15) - ~n15) & ~n16) - (-n13 + -1))), (float)((float)color.getBlue() / Float.intBitsToFloat(n28 + (n26 + ((-n26 + -1 | ~n27) - ~n27) & ~n28) - (-n25 + -1))), (float)((float)color.getAlpha() / Float.intBitsToFloat(n36 + ((-n36 + -1 | ~n35) - ~n35) - (n37 + (n36 & ~n37) - (-n35 + -1)))));
        int i2 = (this.field_22789 - this.field_2792) / (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo.const_QNXeCRa6boMDKRh ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW.const_9SrCSO16Y2lWbwG)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon.const_bAtX7avUOU1YPoV ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM.const_wmxg4xRJ71WasAF)));
        int n38 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdna.const_9q6sriGpQgXfk1X ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsJ.const_ByInBEoPgAF2Tqk);
        int n39 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduh.const_LiCpewrV6Q4NOVo ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqd.const_Cx637JTyGIWJSTm);
        int n40 = -n38 + -1;
        int n41 = n40 + (~(n39 - 1) + -1 & ~n40) - (-n38 + -1);
        int n42 = -n39 + -1;
        int n43 = n42 + (~n38 + 1 + -1 & ~n42) - (-n39 + -1);
        int j2 = (this.field_22790 - this.field_2779) / (n43 + ((-n43 + -1 | ~n41) - ~n41));
        int n44 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_YKHZvmxqaVdb8rY ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxq.const_2pUVVdBBGGnH10a);
        int n45 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwo.const_VdVy3GFS2QLWm82 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF.const_UCiHDylBZDD28ke);
        int n46 = -n44 + -1;
        int n47 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxk.const_Jrbm2zbNCFVH1wR ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlE.const_q5vvjSAPCK5PJYu);
        int n48 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX.const_YtQSBGS8iy2eSKO ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw.const_Jdz4N7B3urZTTcQ);
        int n49 = -n47 + -1;
        int n50 = n49 + (~n48 + 1 + -1 & ~n49) - (-n47 + -1);
        int n51 = -n48 + -1;
        int n52 = n51 + (~n47 + 1 + -1 & ~n51) - (-n48 + -1);
        context.method_25302(this.TEXTURE, i2, j2, n45 + ((-n45 + -1 | ~n44) - ~n44) - (n46 + (n45 & ~n46) - (-n44 + -1)), n52 + ((-n52 + -1 | ~n50) - ~n50), this.field_2792, this.field_2779);
        int n53 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtB.const_t8sXDAyMEof132a ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ.const_STcDbVgQhoZwVQI);
        int n54 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduA.const_FNrFGwB93an276t;
        int n55 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdup.const_NV1I97PJqLfQ8WG;
        int n56 = n55 + ((-n55 + -1 | ~n54) - ~n54);
        int n57 = ~(n54 - 1) + -1;
        int n58 = ~(n55 - 1) + -1;
        int n59 = -n56 + -1;
        int n60 = n59 + (n57 + ((-n57 + -1 | ~n58) - ~n58) & ~n59) - (-n56 + -1);
        int n61 = -n53 + -1;
        int n62 = n61 + (~n60 + 1 + -1 & ~n61) - (-n53 + -1);
        int n63 = -n60 + -1;
        int n64 = n63 + (~n53 + 1 + -1 & ~n63) - (-n60 + -1);
        int n65 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoG.const_BjCdMobRcdPwtHw;
        int n66 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvZ.const_5ONoDF8i40HDL5V;
        int n67 = n66 + ((-n66 + -1 | ~n65) - ~n65);
        int n68 = ~n65 + 1 + -1;
        int n69 = ~(n66 - 1) + -1;
        int n70 = -n67 + -1;
        int n71 = n70 + (n68 + ((-n68 + -1 | ~n69) - ~n69) & ~n70) - (-n67 + -1);
        int n72 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp.const_DCL9jxKah9tDpJM;
        int n73 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_4pTDtAhYDeo25Bo;
        int n74 = -n72 + -1;
        int n75 = n74 + (~(n73 - 1) + -1 & ~n74) - (-n72 + -1);
        int n76 = -n73 + -1;
        int n77 = n76 + (~n72 + 1 + -1 & ~n76) - (-n73 + -1);
        int n78 = n77 + ((-n77 + -1 | ~n75) - ~n75);
        int n79 = -n71 + -1;
        int n80 = n79 + (~(n78 - 1) + -1 & ~n79) - (-n71 + -1);
        int n81 = -n78 + -1;
        int n82 = n81 + (~n71 + 1 + -1 & ~n81) - (-n78 + -1);
        int n83 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK.const_cd4In4Wbegps86T ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC.const_vVdNHR88aErv12w);
        int n84 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC.const_kZrKSJpIRYvTBeP ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF.const_FsFkD3dsVGLalOf);
        int n85 = -n83 + -1;
        int n86 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoL.const_itVyAwRAEvVSL4e;
        int n87 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm.const_627Ae7tGDkI0lWa;
        int n88 = -n86 + -1;
        int n89 = n87 + ((-n87 + -1 | ~n86) - ~n86) - (n88 + (n87 & ~n88) - (-n86 + -1));
        int n90 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlN.const_XKVoUaYEjJVLR5t ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnU.const_Ko2mY1Ot5Qt9krV);
        int n91 = -n89 + -1;
        RenderSystem.setShaderColor((float)Float.intBitsToFloat(n64 + ((-n64 + -1 | ~n62) - ~n62)), (float)Float.intBitsToFloat(n82 + ((-n82 + -1 | ~n80) - ~n80)), (float)Float.intBitsToFloat(n84 + ((-n84 + -1 | ~n83) - ~n83) - (n85 + (n84 & ~n85) - (-n83 + -1))), (float)Float.intBitsToFloat(n90 + ((-n90 + -1 | ~n89) - ~n89) - (n91 + (n90 & ~n91) - (-n89 + -1))));
    }

    private static /* bridge */ /* synthetic */ String qwKTRIMBHT(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxj.const_OT9vjqnqOPlFRlq;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdum.const_NvWqpxwNimilI6C;
        int n4 = -n2 + -1;
        int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
        int n8 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnm.const_ON6vu2B2bmaM46T ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmO.const_QWQNOljy4509RIr)) ^ (long)(n7 + ((-n7 + -1 | ~n5) - ~n5)));
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux.const_WxYnWB0dn6j7JWv;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxq.const_2hTegUzbs4QryCQ;
            int n11 = -n9 + -1;
            int n12 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpV.const_9A8zOabPBTVTx4n ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqB.const_HgbKH2zkdqOfXtY)) ^ (long)(n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1))));
            int n13 = -c2 + -1;
            stringBuilder.append((char)(n12 + ((-n12 + -1 | ~c2) - ~c2) - (n13 + (n12 & ~n13) - (-c2 + -1))));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String wtQLtLhOPN(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxx.const_G2woNrA91yJBV9t ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_PYQAqqJQbAT4kn4);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq.const_K7V6Lg75UxiYZBr;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnj.const_uwVaEOYn2qDTYNB;
        int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
        int n6 = ~n3 + 1 + -1;
        int n7 = ~n4 + 1 + -1;
        int n8 = -n5 + -1;
        int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
        int n10 = -n2 + -1;
        int n11 = n10 + (~(n9 - 1) + -1 & ~n10) - (-n2 + -1);
        int n12 = -n9 + -1;
        int n13 = n12 + (~(n2 - 1) + -1 & ~n12) - (-n9 + -1);
        int n14 = n13 + ((-n13 + -1 | ~n11) - ~n11);
        while (n14 < string.length()) {
            char c2 = string.charAt(n14);
            int n15 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY.const_V19KqcaJXqSlr0l ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtu.const_XZ6ja6w4Lty8v6v)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS.const_mvG32Z1ujWiIpxy ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmO.const_w44t6SYMoA10byL)));
            int n16 = -c2 + -1;
            int n17 = n16 + (~(n15 - 1) + -1 & ~n16) - (-c2 + -1);
            int n18 = -n15 + -1;
            int n19 = n18 + (~c2 + 1 + -1 & ~n18) - (-n15 + -1);
            stringBuilder.append((char)(n19 + ((-n19 + -1 | ~n17) - ~n17)));
            ++n14;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String DSaFphqJDG(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsA.const_XpodWlI58dh7Axw ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC.const_hDiW2l77BQAYzOo);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpt.const_0QD9fIDs2VBk7bF;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwT.const_qdxlydFlaYV4MIq;
        int n5 = -n3 + -1;
        int n6 = n5 + (~(n4 - 1) + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~n3 + 1 + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = n9 + ((-n9 + -1 | ~n2) - ~n2);
        int n11 = ~(n2 - 1) + -1;
        int n12 = ~(n9 - 1) + -1;
        int n13 = -n10 + -1;
        int n14 = n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1);
        while (n14 < string.length()) {
            char c2 = string.charAt(n14);
            int n15 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb.const_A2WBoFWiLGTAhTO ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduI.const_OWTND2UBYvoqo46);
            int n16 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnV.const_Y1V1q1oTLVGuEyH ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnB.const_Mj3VzL31aefwiL6);
            int n17 = -n15 + -1;
            int n18 = n17 + (~n16 + 1 + -1 & ~n17) - (-n15 + -1);
            int n19 = -n16 + -1;
            int n20 = n19 + (~(n15 - 1) + -1 & ~n19) - (-n16 + -1);
            int n21 = n20 + ((-n20 + -1 | ~n18) - ~n18);
            int n22 = n21 + ((-n21 + -1 | ~c2) - ~c2);
            int n23 = ~c2 + 1 + -1;
            int n24 = ~(n21 - 1) + -1;
            int n25 = -n22 + -1;
            stringBuilder.append((char)(n25 + (n23 + ((-n23 + -1 | ~n24) - ~n24) & ~n25) - (-n22 + -1)));
            ++n14;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String SBSOWLAT2o(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrw.const_AnSO9GtjYP69oo4 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsn.const_VT73etUdNIWqn3G)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrZ.const_dEjWAhGPKdD7Btz ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpz.const_m2WCAnbAXHTFob7)));
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnO.const_CEn1nZe7u81MO2D ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduw.const_oKadadoWIKnnvOn);
            int n4 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdui.const_Yw8UplEvyN9f7si;
            int n5 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl.const_QwrJWSO62qkYb4W;
            int n6 = -n4 + -1;
            int n7 = n5 + ((-n5 + -1 | ~n4) - ~n4) - (n6 + (n5 & ~n6) - (-n4 + -1));
            int n8 = n7 + ((-n7 + -1 | ~n3) - ~n3);
            int n9 = ~n3 + 1 + -1;
            int n10 = ~n7 + 1 + -1;
            int n11 = -n8 + -1;
            int n12 = n11 + (n9 + ((-n9 + -1 | ~n10) - ~n10) & ~n11) - (-n8 + -1);
            int n13 = -c2 + -1;
            int n14 = n13 + (~n12 + 1 + -1 & ~n13) - (-c2 + -1);
            int n15 = -n12 + -1;
            int n16 = n15 + (~c2 + 1 + -1 & ~n15) - (-n12 + -1);
            stringBuilder.append((char)(n16 + ((-n16 + -1 | ~n14) - ~n14)));
            ++n2;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String d4d2sKFc6l(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtr.const_jbkindyGnrqe2dt;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxk.const_oYTsIrT9ueeCge4;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        int n8 = (int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrm.const_jSqT4iYdie5t7Hl ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduT.const_YLgDdJWoySyw7qR)));
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdof.const_YTqLTWYNeaQDSmu ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ.const_CarIl1VkBC1Y2CX);
            int n10 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxR.const_vdPvimYWj1sQ1tq;
            int n11 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT.const_ouhh9DSVpQLoizB;
            int n12 = n11 + ((-n11 + -1 | ~n10) - ~n10);
            int n13 = ~n10 + 1 + -1;
            int n14 = ~n11 + 1 + -1;
            int n15 = -n12 + -1;
            int n16 = n15 + (n13 + ((-n13 + -1 | ~n14) - ~n14) & ~n15) - (-n12 + -1);
            int n17 = -n9 + -1;
            int n18 = n16 + ((-n16 + -1 | ~n9) - ~n9) - (n17 + (n16 & ~n17) - (-n9 + -1));
            int n19 = n18 + ((-n18 + -1 | ~c2) - ~c2);
            int n20 = ~(c2 - '\u0001') + -1;
            int n21 = ~(n18 - 1) + -1;
            int n22 = -n19 + -1;
            stringBuilder.append((char)(n22 + (n20 + ((-n20 + -1 | ~n21) - ~n21) & ~n22) - (-n19 + -1)));
            ++n8;
        }
        return stringBuilder.toString();
    }
}

