/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  by.radioegor146.nativeobfuscator.Native
 *  com.mojang.blaze3d.systems.RenderSystem
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq
 *  net.minecraft.class_1297
 *  net.minecraft.class_286
 *  net.minecraft.class_287
 *  net.minecraft.class_289
 *  net.minecraft.class_290
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_4587
 *  net.minecraft.class_757
 *  net.minecraft.class_9801
 */
package dev.luminous.obf;

import by.radioegor146.nativeobfuscator.Native;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdna;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdne;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdog;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdok;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdth;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdub;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdui;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdus;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdya;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyc;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import net.minecraft.class_1297;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_9801;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Native
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx
implements \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw {
    private static float prevCircleStep;
    private static float circleStep;

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjc(class_4587 matrix, class_1297 target, Color color) {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT.const_xF2mbVQmL89CWCl ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsv.const_Y9eSwkzoqaJJS9O);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlJ.const_Qtd1r42kaIEg5Fj;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdog.const_VI2AUOl7906nlaH;
        int n5 = -n3 + -1;
        int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~(n3 - 1) + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = -n2 + -1;
        double cs = prevCircleStep + (circleStep - prevCircleStep) * mc.method_60646().method_60637(n9 + ((-n9 + -1 | ~n2) - ~n2) - (n10 + (n9 & ~n10) - (-n2 + -1)));
        double prevSinAnim = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdje(cs - Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwr.const_O1xqjQVkQJH3s13 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ.const_oFP6Ie01WZuBWLo ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng.const_triab6XNIdwLoxP ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI.const_2X1iqvinhnbjaq2)));
        double sinAnim = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdje(cs);
        int n11 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF.const_L1yOdDLtV0vg9Av ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnI.const_q5VN9eIKWf7W1HB);
        int n12 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoV.const_12iRGBTq2h9ZIdx;
        int n13 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp.const_6LID3BoQ2Gvyi7w;
        int n14 = -n12 + -1;
        int n15 = n13 + ((-n13 + -1 | ~n12) - ~n12) - (n14 + (n13 & ~n14) - (-n12 + -1));
        int n16 = -n11 + -1;
        int n17 = n16 + (~(n15 - 1) + -1 & ~n16) - (-n11 + -1);
        int n18 = -n15 + -1;
        int n19 = n18 + (~n11 + 1 + -1 & ~n18) - (-n15 + -1);
        double x2 = target.field_6014 + (target.method_23317() - target.field_6014) * (double)mc.method_60646().method_60637(n19 + ((-n19 + -1 | ~n17) - ~n17)) - \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.mc.method_1561().field_4686.method_19326().method_10216();
        int n20 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtz.const_FrAS6bDafcUh1EB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvT.const_bYdkyVT1mI1MxNe);
        int n21 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrc.const_9zLjAcWGgHmoWZs ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduV.const_YGT5cLjlDFGvYTa);
        int n22 = n21 + ((-n21 + -1 | ~n20) - ~n20);
        int n23 = ~(n20 - 1) + -1;
        int n24 = ~(n21 - 1) + -1;
        int n25 = -n22 + -1;
        double y2 = target.field_6036 + (target.method_23318() - target.field_6036) * (double)mc.method_60646().method_60637(n25 + (n23 + ((-n23 + -1 | ~n24) - ~n24) & ~n25) - (-n22 + -1)) - \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.mc.method_1561().field_4686.method_19326().method_10214() + prevSinAnim * (double)target.method_17682();
        int n26 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxV.const_yYjI7e3be9bYE7Q ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxT.const_jFO9l25ebHv1Wna);
        int n27 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ.const_6AXP7AuGLhHzHS2 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdth.const_X1h7FbaotV362wk);
        int n28 = -n26 + -1;
        int n29 = n28 + (~n27 + 1 + -1 & ~n28) - (-n26 + -1);
        int n30 = -n27 + -1;
        int n31 = n30 + (~(n26 - 1) + -1 & ~n30) - (-n27 + -1);
        double z2 = target.field_5969 + (target.method_23321() - target.field_5969) * (double)mc.method_60646().method_60637(n31 + ((-n31 + -1 | ~n29) - ~n29)) - \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.mc.method_1561().field_4686.method_19326().method_10215();
        int n32 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf.const_5brm666Wu7Qo7kq;
        int n33 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqh.const_biLranFdY1ywvob;
        int n34 = -n32 + -1;
        int n35 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxP.const_CCOa4NIBNdo9mC5;
        int n36 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdyc.const_A6Q4uqDWwlI6J1c;
        int n37 = -n35 + -1;
        double nextY = target.field_6036 + (target.method_23318() - target.field_6036) * (double)mc.method_60646().method_60637((boolean)((long)(n33 + ((-n33 + -1 | ~n32) - ~n32) - (n34 + (n33 & ~n34) - (-n32 + -1))) ^ (long)(n36 + ((-n36 + -1 | ~n35) - ~n35) - (n37 + (n36 & ~n37) - (-n35 + -1))))) - \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.mc.method_1561().field_4686.method_19326().method_10214() + sinAnim * (double)target.method_17682();
        matrix.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        class_289 tessellator = class_289.method_1348();
        class_287 bufferBuilder = tessellator.method_60827(class_293.class_5596.field_27380, class_290.field_1576);
        RenderSystem.setShader(class_757::method_34540);
        int n38 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlE.const_t4r9xWS4qDe3qKi;
        int n39 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtV.const_N98SgQKGx0bDLOf;
        int n40 = n39 + ((-n39 + -1 | ~n38) - ~n38);
        int n41 = ~n38 + 1 + -1;
        int n42 = ~n39 + 1 + -1;
        int n43 = -n40 + -1;
        int i2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX.const_62gaTCA1tA1jShG ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmj.const_vwLk4HfQDmakRRq)) ^ (long)(n43 + (n41 + ((-n41 + -1 | ~n42) - ~n42) & ~n43) - (-n40 + -1)));
        while (true) {
            int n44 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdus.const_4etK8FAPO8Vfql0 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ.const_ngLVwdSwNdO6hGP);
            int n45 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxO.const_7zNVoGpBLFJaOr3;
            int n46 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrU.const_i76THGjaUGPtsBs;
            int n47 = -n45 + -1;
            int n48 = n47 + (~n46 + 1 + -1 & ~n47) - (-n45 + -1);
            int n49 = -n46 + -1;
            int n50 = n49 + (~n45 + 1 + -1 & ~n49) - (-n46 + -1);
            int n51 = n50 + ((-n50 + -1 | ~n48) - ~n48);
            int n52 = n51 + ((-n51 + -1 | ~n44) - ~n44);
            int n53 = ~n44 + 1 + -1;
            int n54 = ~(n51 - 1) + -1;
            int n55 = -n52 + -1;
            if (i2 > n55 + (n53 + ((-n53 + -1 | ~n54) - ~n54) & ~n55) - (-n52 + -1)) break;
            float cos = (float)(x2 + Math.cos((double)i2 * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmm.const_1Te1TA4qaMZXZ4d ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqG.const_QONQkjtBfDnOrYD ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsZ.const_DVnZjoR1LpeQ4by ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtW.const_GBnV2y62JAKrnNu)) / Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoc.const_AR4LF8ItGY9Fbtl ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoL.const_w15zes7qqlXf1wV ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqT.const_DAJ5NqIElpvYxzJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpg.const_Jn4ROlBACOPT63f))) * (target.method_5829().field_1320 - target.method_5829().field_1323 + (target.method_5829().field_1324 - target.method_5829().field_1321)) * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtH.const_bn0daqxtNLDeLXS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoJ.const_4cCk1hRe5GuAd5I ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV.const_OzImMD5TwjTYQTh ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdya.const_2OrFczsLwJQ9X7v)));
            float sin = (float)(z2 + Math.sin((double)i2 * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ.const_ZFTbDIHk22CT51t ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwZ.const_O28kDnj2F69FVg7 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtR.const_OlwIQh6ukDC5tiS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtq.const_U6Oey9q4TqEyAbr)) / Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC.const_NAXeSnJ6h6JirbB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdok.const_n1ORJ1gyWnfK7oo ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoY.const_7XViXrdYUbNw5sb ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdub.const_a8clCSHBRZW8Yd6))) * (target.method_5829().field_1320 - target.method_5829().field_1323 + (target.method_5829().field_1324 - target.method_5829().field_1321)) * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvy.const_YSFhiA1xA4En4bs ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD.const_OTiIAZSTGwA9AQ1 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr.const_4gMtgAqqqAwwVqN ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpi.const_12yGS7EyaBtenjC)));
            bufferBuilder.method_22918(matrix.method_23760().method_23761(), cos, (float)nextY, sin).method_39415(color.getRGB());
            int n56 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvB.const_eIYjrbAwjwWx6YT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdya.const_SRB66xpVDEDuM6W);
            int n57 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm.const_cdgewAbT6Mkxx3T ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK.const_nlDFKS6dktdJ4gG);
            int n58 = n57 + ((-n57 + -1 | ~n56) - ~n56);
            int n59 = ~(n56 - 1) + -1;
            int n60 = ~n57 + 1 + -1;
            int n61 = -n58 + -1;
            bufferBuilder.method_22918(matrix.method_23760().method_23761(), cos, (float)y2, sin).method_39415(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiR(color, n61 + (n59 + ((-n59 + -1 | ~n60) - ~n60) & ~n61) - (-n58 + -1)).getRGB());
            ++i2;
        }
        class_286.method_43433((class_9801)bufferBuilder.method_60800());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
        matrix.method_22909();
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjd() {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.mc.field_1724 != null) {
            ArrayList<String> user = new ArrayList<String>();
            ArrayList<CallSite> cccUser = new ArrayList<CallSite>();
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdji(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduH.const_CLkXkDauex9ejcO))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdji(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdna.const_0OqUy1EAiO12gBR))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdji(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX.const_E8KYSO2ebdSYIo1))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdji(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduS.const_BOtCJjreOtluaRW))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdji(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX.const_CacyQbiwqEzOOGW))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdji(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw.const_RwbBdIDtt0C2Mie))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdji(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtH.const_7QgNF7N0tmGBik0))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdji(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrP.const_gGJozi7FLDblGlL))))));
            for (String tempName : user) {
                cccUser.add((CallSite)((Object)("||" + tempName)));
            }
            if (!user.contains(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.mc.field_1724.method_5477().getString()) && !cccUser.contains(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbx.mc.field_1724.method_5477().getString())) {
                int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmz.const_SBjOf5x4xYB8msh ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoC.const_4e6MyNpEO1rnbSI);
                int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlH.const_lTWAF2AodI3ZG8v;
                int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqG.const_ReN3jJ47SaB4FDE;
                int n5 = -n3 + -1;
                int n6 = n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1));
                int n7 = n6 + ((-n6 + -1 | ~n2) - ~n2);
                int n8 = ~n2 + 1 + -1;
                int n9 = ~n6 + 1 + -1;
                int n10 = -n7 + -1;
                int i2 = n10 + (n8 + ((-n8 + -1 | ~n9) - ~n9) & ~n10) - (-n7 + -1);
                while (true) {
                    for (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq module : \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.MODULE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoO()) {
                        module.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
                    }
                    double d2 = Math.tan(Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy.const_GdDi6U4UecLBoZG ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA.const_WneFN7ui8IT0vUM ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnN.const_TJvBnGqiFoWnI5W ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr.const_PVJz9ypYb18Qvjq)));
                }
            }
        }
        prevCircleStep = circleStep;
        int n11 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduX.const_frUVNwuWZ9EqVIn;
        int n12 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY.const_JGem3frgNHNwr2w;
        int n13 = -n11 + -1;
        int n14 = n12 + ((-n12 + -1 | ~n11) - ~n11) - (n13 + (n12 & ~n13) - (-n11 + -1));
        int n15 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl.const_cDL6gSir1oizyWs;
        int n16 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsE.const_NS12c4NQDjEBlse;
        int n17 = -n15 + -1;
        int n18 = n17 + (~(n16 - 1) + -1 & ~n17) - (-n15 + -1);
        int n19 = -n16 + -1;
        int n20 = n19 + (~n15 + 1 + -1 & ~n19) - (-n16 + -1);
        int n21 = n20 + ((-n20 + -1 | ~n18) - ~n18);
        int n22 = -n14 + -1;
        circleStep += Float.intBitsToFloat(n21 + ((-n21 + -1 | ~n14) - ~n14) - (n22 + (n21 & ~n22) - (-n14 + -1)));
    }

    private static double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdje(double input) {
        return Math.abs(Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf.const_Lr5mZGR8It49A3g ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmF.const_F4UGXSaYt1LJBGv ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwW.const_mJSoNitsBPnVY4a ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT.const_nBG10wpUvHy1UVa)) + Math.sin(input)) / Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf.const_P9cpix26GPHlAjQ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvG.const_7i2y7Mane3LDA8I ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsZ.const_6200JwjbpOBzIKe ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnv.const_BNyy7vDYpXg7h3F));
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjf(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdne.const_btagvy002Cp3wAF ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb.const_rWXnTLDj2VcvwwO);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmp.const_r0aYlLmqXVJOb0r ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsB.const_m3qn1VPaPTta9hQ);
        int n4 = -n2 + -1;
        int n5 = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpW.const_cnogGYTiYFMmnUY;
            int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo.const_1PVb2ZQ0ycMwAA8;
            int n8 = n7 + ((-n7 + -1 | ~n6) - ~n6);
            int n9 = ~(n6 - 1) + -1;
            int n10 = ~(n7 - 1) + -1;
            int n11 = -n8 + -1;
            int n12 = (int)((long)(n11 + (n9 + ((-n9 + -1 | ~n10) - ~n10) & ~n11) - (-n8 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN.const_NdwboW2xOW3KqlA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI.const_tnfnnuweh5ADFC4)));
            int n13 = -c2 + -1;
            int n14 = n13 + (~n12 + 1 + -1 & ~n13) - (-c2 + -1);
            int n15 = -n12 + -1;
            int n16 = n15 + (~c2 + 1 + -1 & ~n15) - (-n12 + -1);
            stringBuilder.append((char)(n16 + ((-n16 + -1 | ~n14) - ~n14)));
            ++n5;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjg(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoF.const_jmZJbGtcDGqlGNJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqR.const_CHalKiN2JHrP4Vt);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI.const_A9q7DLElc9rO7dB;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrh.const_eFIkJqT5yG11iFB;
        int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
        int n6 = ~(n3 - 1) + -1;
        int n7 = ~(n4 - 1) + -1;
        int n8 = -n5 + -1;
        int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
        int n10 = -n2 + -1;
        int n11 = n10 + (~(n9 - 1) + -1 & ~n10) - (-n2 + -1);
        int n12 = -n9 + -1;
        int n13 = n12 + (~n2 + 1 + -1 & ~n12) - (-n9 + -1);
        int n14 = n13 + ((-n13 + -1 | ~n11) - ~n11);
        while (n14 < string.length()) {
            char c2 = string.charAt(n14);
            int n15 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoF.const_Qtbt3JaPNQn6B04;
            int n16 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpj.const_BqJpBLbYYALeIGZ;
            int n17 = -n15 + -1;
            int n18 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlT.const_o3ygI1oveHJQpk3;
            int n19 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsZ.const_9tLI7q1a5aQI9Vb;
            int n20 = -n18 + -1;
            int n21 = (int)((long)(n16 + ((-n16 + -1 | ~n15) - ~n15) - (n17 + (n16 & ~n17) - (-n15 + -1))) ^ (long)(n19 + ((-n19 + -1 | ~n18) - ~n18) - (n20 + (n19 & ~n20) - (-n18 + -1))));
            int n22 = -c2 + -1;
            stringBuilder.append((char)(n21 + ((-n21 + -1 | ~c2) - ~c2) - (n22 + (n21 & ~n22) - (-c2 + -1))));
            ++n14;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjh(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlF.const_9Tr0TrfrioSb0W5 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_FO1Thdo6ih1HqtP);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF.const_BTkOXVUF7nGhtLL ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY.const_r96KF9CM6kMroBZ);
        int n4 = -n2 + -1;
        int n5 = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrj.const_aqY4uWhlV1duA2E;
            int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN.const_7V2plwY72J6gVSA;
            int n8 = n7 + ((-n7 + -1 | ~n6) - ~n6);
            int n9 = ~n6 + 1 + -1;
            int n10 = ~(n7 - 1) + -1;
            int n11 = -n8 + -1;
            int n12 = (int)((long)(n11 + (n9 + ((-n9 + -1 | ~n10) - ~n10) & ~n11) - (-n8 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxj.const_1ypAFh71hJ0NXB7 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ.const_X7lUgSw6SQQJqOk)));
            int n13 = -c2 + -1;
            int n14 = n13 + (~n12 + 1 + -1 & ~n13) - (-c2 + -1);
            int n15 = -n12 + -1;
            int n16 = n15 + (~c2 + 1 + -1 & ~n15) - (-n12 + -1);
            stringBuilder.append((char)(n16 + ((-n16 + -1 | ~n14) - ~n14)));
            ++n5;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdji(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmk.const_CFHQDLO8hvzq2ra ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM.const_YQUlbtjhqI8jS7l);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvE.const_epwuAqlUr16d1Y1;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk.const_6HcrOXvQGCDv93Z;
        int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
        int n6 = ~n3 + 1 + -1;
        int n7 = ~n4 + 1 + -1;
        int n8 = -n5 + -1;
        int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
        int n10 = n9 + ((-n9 + -1 | ~n2) - ~n2);
        int n11 = ~n2 + 1 + -1;
        int n12 = ~n9 + 1 + -1;
        int n13 = -n10 + -1;
        int n14 = n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1);
        while (n14 < string.length()) {
            char c2 = string.charAt(n14);
            int n15 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_vJv0MTQ47lxtvsF ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT.const_Sp49il4DrvKL9Mw);
            int n16 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdui.const_7bSyribJ1v2Zq7W;
            int n17 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB.const_EzwC8gTQJGTQiqw;
            int n18 = -n16 + -1;
            int n19 = n17 + ((-n17 + -1 | ~n16) - ~n16) - (n18 + (n17 & ~n18) - (-n16 + -1));
            int n20 = n19 + ((-n19 + -1 | ~n15) - ~n15);
            int n21 = ~n15 + 1 + -1;
            int n22 = ~(n19 - 1) + -1;
            int n23 = -n20 + -1;
            int n24 = n23 + (n21 + ((-n21 + -1 | ~n22) - ~n22) & ~n23) - (-n20 + -1);
            int n25 = -c2 + -1;
            stringBuilder.append((char)(n24 + ((-n24 + -1 | ~c2) - ~c2) - (n25 + (n24 & ~n25) - (-c2 + -1))));
            ++n14;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjj(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwd.const_riuYVAPLT20c5s9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlT.const_wOGFHhZYLin70iN);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvq.const_NgnvTWgECqOZqwv ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo.const_dSJWIGgJpze2L83);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqv.const_lTZFQYt9DiKnOd9;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduQ.const_Vx4lmrFRebZwJiu;
            int n11 = -n9 + -1;
            int n12 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoB.const_mXd71BOYgoQYRWX ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs.const_drqI6JW3EI41zEA)) ^ (long)(n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1))));
            int n13 = n12 + ((-n12 + -1 | ~c2) - ~c2);
            int n14 = ~c2 + 1 + -1;
            int n15 = ~n12 + 1 + -1;
            int n16 = -n13 + -1;
            stringBuilder.append((char)(n16 + (n14 + ((-n14 + -1 | ~n15) - ~n15) & ~n16) - (-n13 + -1)));
            ++n8;
        }
        return stringBuilder.toString();
    }
}

