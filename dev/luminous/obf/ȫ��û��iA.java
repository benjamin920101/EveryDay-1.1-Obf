/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  net.minecraft.class_1041
 *  net.minecraft.class_276
 *  net.minecraft.class_279
 *  net.minecraft.class_310
 */
package dev.luminous.obf;

import com.mojang.logging.LogUtils;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdil;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdni;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdny;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdug;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdul;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF;
import net.minecraft.class_1041;
import net.minecraft.class_276;
import net.minecraft.class_279;
import net.minecraft.class_310;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiA
implements \u022b\ufffd\ufffd\u00fb\ufffd\ufffdil {
    private final String name;
    private class_276 wrapped;

    \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiA(String name) {
        this.name = name;
    }

    void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyB(class_279 shaderEffect) {
        if (shaderEffect == null) {
            this.wrapped = null;
        } else {
            this.wrapped = shaderEffect.method_1264(this.name);
            if (this.wrapped == null) {
                LogUtils.getLogger().warn(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtA.const_ayJOdsOyq4FiTCP))))), (Object)this.name, (Object)shaderEffect.method_1260());
            }
        }
    }

    public String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyC() {
        return this.name;
    }

    @Override
    public class_276 getFramebuffer() {
        return this.wrapped;
    }

    @Override
    public void beginWrite(boolean updateViewport) {
        if (this.wrapped != null) {
            this.wrapped.method_1235(updateViewport);
        }
    }

    @Override
    public void draw() {
        class_1041 window = class_310.method_1551().method_22683();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV.const_PdZL40L7yBpj1lE ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtb.const_JjDRfAWMVVladQT);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK.const_jnAZMlVOOQ9ruiR;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY.const_w0KgCIHuNNmNGTP;
        int n5 = -n3 + -1;
        int n6 = n5 + (~(n4 - 1) + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~n3 + 1 + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = -n2 + -1;
        int n11 = n10 + (~n9 + 1 + -1 & ~n10) - (-n2 + -1);
        int n12 = -n9 + -1;
        int n13 = n12 + (~(n2 - 1) + -1 & ~n12) - (-n9 + -1);
        this.draw(window.method_4489(), window.method_4506(), n13 + ((-n13 + -1 | ~n11) - ~n11));
    }

    @Override
    public void draw(int width, int height, boolean disableBlend) {
        if (this.wrapped != null) {
            this.wrapped.method_22594(width, height, disableBlend);
        }
    }

    @Override
    public void clear() {
        this.clear(class_310.field_1703);
    }

    @Override
    public void clear(boolean swallowErrors) {
        if (this.wrapped != null) {
            this.wrapped.method_1230(swallowErrors);
        }
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyD(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoN.const_XIDdRbstYxZD9E1 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvh.const_GVveNGBWg9lYw2v);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC.const_QbO7LwL0bYaoTAR ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF.const_JHz1rYLGLaGtq1Y);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduJ.const_wJjJDFtGcGbylMQ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC.const_S2Nq4njCXQCnVlX);
            int n10 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrE.const_FJAYTLT60SWG76q ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdni.const_gSBTbyj4e7o4m2A);
            int n11 = -n9 + -1;
            int n12 = n11 + (~(n10 - 1) + -1 & ~n11) - (-n9 + -1);
            int n13 = -n10 + -1;
            int n14 = n13 + (~(n9 - 1) + -1 & ~n13) - (-n10 + -1);
            int n15 = n14 + ((-n14 + -1 | ~n12) - ~n12);
            int n16 = -c2 + -1;
            stringBuilder.append((char)(n15 + ((-n15 + -1 | ~c2) - ~c2) - (n16 + (n15 & ~n16) - (-c2 + -1))));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyE(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlQ.const_FaHTXvtm2bkT9nf ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ.const_WkEXLFZExABrqY6);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT.const_1eib4jdjrtsKyQb ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsx.const_mg23gVqBtDm2RQm);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrm.const_wqEs6ffZ5qioJrr;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF.const_JKMKaoL13UVc9wo;
            int n11 = n10 + ((-n10 + -1 | ~n9) - ~n9);
            int n12 = ~n9 + 1 + -1;
            int n13 = ~n10 + 1 + -1;
            int n14 = -n11 + -1;
            int n15 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdul.const_4KmfaMDofb2lVe6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdny.const_bHsxiTd9OyuRpIN)) ^ (long)(n14 + (n12 + ((-n12 + -1 | ~n13) - ~n13) & ~n14) - (-n11 + -1)));
            int n16 = n15 + ((-n15 + -1 | ~c2) - ~c2);
            int n17 = ~(c2 - '\u0001') + -1;
            int n18 = ~n15 + 1 + -1;
            int n19 = -n16 + -1;
            stringBuilder.append((char)(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1)));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyF(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtA.const_T7KYtMdO9G72rak ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsi.const_2291NQIre4n1aeY);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO.const_9gaSolHQ3nmdsbT;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw.const_qtPviTU2mWTMBqQ;
        int n5 = -n3 + -1;
        int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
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
            int n15 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU.const_brenhLLv1vglyaC ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp.const_5qQqrdS2lsEs2ot);
            int n16 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp.const_eBq89rfaV97V2Rk ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq.const_4DnDcWtIetqanGN);
            int n17 = -n15 + -1;
            int n18 = n16 + ((-n16 + -1 | ~n15) - ~n15) - (n17 + (n16 & ~n17) - (-n15 + -1));
            int n19 = n18 + ((-n18 + -1 | ~c2) - ~c2);
            int n20 = ~c2 + 1 + -1;
            int n21 = ~(n18 - 1) + -1;
            int n22 = -n19 + -1;
            stringBuilder.append((char)(n22 + (n20 + ((-n20 + -1 | ~n21) - ~n21) & ~n22) - (-n19 + -1)));
            ++n14;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyG(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnX.const_xFi9xGNzQmCCTrS;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH.const_T04lQgY1bYnNyTF;
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        int n8 = (int)((long)(n7 + ((-n7 + -1 | ~n5) - ~n5)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoA.const_JGD40rl4zk2itL1 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsX.const_ijqYVXoUNLYbCwS)));
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqt.const_awAGyXP4j7wXZZa;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwl.const_wAIpUaglg3tRTdA;
            int n11 = -n9 + -1;
            int n12 = n11 + (~(n10 - 1) + -1 & ~n11) - (-n9 + -1);
            int n13 = -n10 + -1;
            int n14 = n13 + (~n9 + 1 + -1 & ~n13) - (-n10 + -1);
            int n15 = (int)((long)(n14 + ((-n14 + -1 | ~n12) - ~n12)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk.const_tBrjLuBggmy1PBn ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoM.const_HxJvvbS82Wsg67a)));
            int n16 = n15 + ((-n15 + -1 | ~c2) - ~c2);
            int n17 = ~c2 + 1 + -1;
            int n18 = ~n15 + 1 + -1;
            int n19 = -n16 + -1;
            stringBuilder.append((char)(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1)));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyH(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsY.const_IDZ1i4YXrWo6jwj ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq.const_YayEJTkBNrl7tFL);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf.const_8JtATFSnibwNgNc ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdug.const_qruk3pIVljuI1q9);
        int n4 = -n2 + -1;
        int n5 = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwS.const_4iuSATd4t6cjc11;
            int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwy.const_NwntrgSrPlOLJw8;
            int n8 = -n6 + -1;
            int n9 = n8 + (~(n7 - 1) + -1 & ~n8) - (-n6 + -1);
            int n10 = -n7 + -1;
            int n11 = n10 + (~(n6 - 1) + -1 & ~n10) - (-n7 + -1);
            int n12 = (int)((long)(n11 + ((-n11 + -1 | ~n9) - ~n9)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW.const_aWDbaeXE9BfIYb4 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmC.const_bg4ZriLBURGjYnh)));
            int n13 = -c2 + -1;
            stringBuilder.append((char)(n12 + ((-n12 + -1 | ~c2) - ~c2) - (n13 + (n12 & ~n13) - (-c2 + -1))));
            ++n5;
        }
        return stringBuilder.toString();
    }
}

