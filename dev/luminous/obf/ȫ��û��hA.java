/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq
 *  net.minecraft.class_1922
 *  net.minecraft.class_238
 *  net.minecraft.class_239
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_265
 *  net.minecraft.class_286
 *  net.minecraft.class_287
 *  net.minecraft.class_289
 *  net.minecraft.class_290
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_3965
 *  net.minecraft.class_4587
 *  net.minecraft.class_757
 *  net.minecraft.class_9801
 *  org.joml.Matrix4f
 */
package dev.luminous.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdig;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdms;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdol;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdox;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdql;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdto;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdty;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdui;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdun;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdww;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyc;
import java.awt.Color;
import net.minecraft.class_1922;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_265;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_9801;
import org.joml.Matrix4f;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffddq {
    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA INSTANCE;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif depth;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig fill;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig boxColor;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA() {
        super(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbph(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpi(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduA.const_bV9FTd0nYp1DbTA))))), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddp.Render);
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnb.const_X12jGGPbI6uMauY ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ.const_B76fLGUriFQQHAV);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsQ.const_hbnSdbZQdnrToV2 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtN.const_vIzGeMT2fN9FyXq);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        this.depth = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbph(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpi(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwh.const_JaF34gXEzSSroBk))))), n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)));
        int n8 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM.const_TtyFTOQudQnOyJN ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpw.const_XQg6wVrpKWmOdPR);
        int n9 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA.const_WUe9QMBSH92O0qy ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpN.const_iq8r27jWstBAo0B);
        int n10 = n9 + ((-n9 + -1 | ~n8) - ~n8);
        int n11 = ~(n8 - 1) + -1;
        int n12 = ~(n9 - 1) + -1;
        int n13 = -n10 + -1;
        int n14 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM.const_aADgBIsZkH8iYjT;
        int n15 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_ADvxD3yqEORGfT1;
        int n16 = -n14 + -1;
        int n17 = n16 + (~(n15 - 1) + -1 & ~n16) - (-n14 + -1);
        int n18 = -n15 + -1;
        int n19 = n18 + (~(n14 - 1) + -1 & ~n18) - (-n15 + -1);
        int n20 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxH.const_PHrSeen8vHXzRRg;
        int n21 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoI.const_rjG6dk2YPoGob4i;
        int n22 = -n20 + -1;
        int n23 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS.const_roKWBlPNfadUG7F ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq.const_njADjSp1Hqewvmb);
        int n24 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA.const_B7sI1W92pEiDRB6;
        int n25 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL.const_enkpKtWBdyDvnFY;
        int n26 = n25 + ((-n25 + -1 | ~n24) - ~n24);
        int n27 = ~n24 + 1 + -1;
        int n28 = ~n25 + 1 + -1;
        int n29 = -n26 + -1;
        int n30 = n29 + (n27 + ((-n27 + -1 | ~n28) - ~n28) & ~n29) - (-n26 + -1);
        int n31 = -n23 + -1;
        int n32 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxf.const_2kqll1Vthbx4Reg ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnh.const_XONTbdFvOwIKxeg);
        int n33 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdty.const_6MGFMKqVcy1skVS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ.const_RnDgVO17eItOhNR);
        int n34 = -n32 + -1;
        int n35 = n34 + (~n33 + 1 + -1 & ~n34) - (-n32 + -1);
        int n36 = -n33 + -1;
        int n37 = n36 + (~n32 + 1 + -1 & ~n36) - (-n33 + -1);
        this.fill = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbph(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpi(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlM.const_SIZRGt7MYNOev3R))))), new Color(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1), (int)((long)(n19 + ((-n19 + -1 | ~n17) - ~n17)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF.const_GGH3YNjhVJeyOlR ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX.const_cN7I124PV7jgXuC))), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtV.const_TsV1N0xlt76Mmjh ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrn.const_N2v2OTJuBbuwjms)) ^ (long)(n21 + ((-n21 + -1 | ~n20) - ~n20) - (n22 + (n21 & ~n22) - (-n20 + -1)))), n30 + ((-n30 + -1 | ~n23) - ~n23) - (n31 + (n30 & ~n31) - (-n23 + -1)))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(n37 + ((-n37 + -1 | ~n35) - ~n35)));
        int n38 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtr.const_9ZRl6McNdInBkba;
        int n39 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdox.const_B5e6JqoPW4ApYVj;
        int n40 = -n38 + -1;
        int n41 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwd.const_ogYOTGDyD4x672V;
        int n42 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI.const_BebSa9YzZrojd8r;
        int n43 = n42 + ((-n42 + -1 | ~n41) - ~n41);
        int n44 = ~(n41 - 1) + -1;
        int n45 = ~(n42 - 1) + -1;
        int n46 = -n43 + -1;
        int n47 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsQ.const_QRuI1Mi2n64Qlsn;
        int n48 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx.const_yB4vtucWsumapTU;
        int n49 = -n47 + -1;
        int n50 = n49 + (~n48 + 1 + -1 & ~n49) - (-n47 + -1);
        int n51 = -n48 + -1;
        int n52 = n51 + (~(n47 - 1) + -1 & ~n51) - (-n48 + -1);
        int n53 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvz.const_oY8AWbGKihJROXt;
        int n54 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq.const_djqnO2Fjc26Em9G;
        int n55 = n54 + ((-n54 + -1 | ~n53) - ~n53);
        int n56 = ~n53 + 1 + -1;
        int n57 = ~n54 + 1 + -1;
        int n58 = -n55 + -1;
        int n59 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrx.const_val2hNwNrpn7U5j ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnK.const_Yj0pOVRId12U8K6);
        int n60 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqd.const_MrdAid9gVJjYtv0;
        int n61 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsr.const_qoINEPoNtBbLK4e;
        int n62 = n61 + ((-n61 + -1 | ~n60) - ~n60);
        int n63 = ~(n60 - 1) + -1;
        int n64 = ~(n61 - 1) + -1;
        int n65 = -n62 + -1;
        int n66 = n65 + (n63 + ((-n63 + -1 | ~n64) - ~n64) & ~n65) - (-n62 + -1);
        int n67 = -n59 + -1;
        int n68 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdms.const_anAjrvanajQyoXG;
        int n69 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqV.const_J4nvmZIpEpbepd4;
        int n70 = n69 + ((-n69 + -1 | ~n68) - ~n68);
        int n71 = ~(n68 - 1) + -1;
        int n72 = ~(n69 - 1) + -1;
        int n73 = -n70 + -1;
        int n74 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk.const_xJnqvUdSQmBPuDW;
        int n75 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwn.const_DPZiJQOepibbYqa;
        int n76 = n75 + ((-n75 + -1 | ~n74) - ~n74);
        int n77 = ~n74 + 1 + -1;
        int n78 = ~n75 + 1 + -1;
        int n79 = -n76 + -1;
        this.boxColor = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpl(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpi(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpj.const_odWPbLvD3gN0kt5))))), new Color((int)((long)(n39 + ((-n39 + -1 | ~n38) - ~n38) - (n40 + (n39 & ~n40) - (-n38 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj.const_GMAGgwcCqL6g5De ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwP.const_JBw4TE2KUa9eHYl))), (int)((long)(n46 + (n44 + ((-n44 + -1 | ~n45) - ~n45) & ~n46) - (-n43 + -1)) ^ (long)(n52 + ((-n52 + -1 | ~n50) - ~n50))), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq.const_g9tnrl1Xj6P6U9N ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrz.const_Tz84oqmX8E1xl9i)) ^ (long)(n58 + (n56 + ((-n56 + -1 | ~n57) - ~n57) & ~n58) - (-n55 + -1))), n66 + ((-n66 + -1 | ~n59) - ~n59) - (n67 + (n66 & ~n67) - (-n59 + -1)))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF((boolean)((long)(n73 + (n71 + ((-n71 + -1 | ~n72) - ~n72) & ~n73) - (-n70 + -1)) ^ (long)(n79 + (n77 + ((-n77 + -1 | ~n78) - ~n78) & ~n79) - (-n76 + -1)))));
        INSTANCE = this;
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGv(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbph(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpi(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvg.const_4cB3tjhG6nfGsqt))))));
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGR(class_4587 matrixStack) {
        class_239 class_2392;
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.mc.field_1765.method_17783() == class_239.class_240.field_1332 && (class_2392 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.mc.field_1765) instanceof class_3965) {
            class_3965 hitResult = (class_3965)class_2392;
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpj((\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA)this).booleanValue || this.boxColor.booleanValue) {
                class_287 bufferBuilder;
                float b2;
                float g2;
                float r2;
                float a2;
                Color color;
                class_265 shape = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.mc.field_1687.method_8320(hitResult.method_17777()).method_26218((class_1922)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.mc.field_1687, hitResult.method_17777());
                if (shape == null) {
                    return;
                }
                if (shape.method_1110()) {
                    return;
                }
                class_238 box = shape.method_1107().method_996(hitResult.method_17777()).method_1014(Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwT.const_WLJI2QkhwBo1dmE ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH.const_CSn34iLfCSiOpj7 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoG.const_ryimMFD64KnGFXB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqN.const_ZAiXGYzJeLgrkWA)));
                box = box.method_997(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.mc.field_1773.method_19418().method_19326().method_22882());
                RenderSystem.enableBlend();
                if (!this.depth.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.enableDepthTest();
                }
                Matrix4f matrix = matrixStack.method_23760().method_23761();
                if (this.fill.booleanValue) {
                    color = this.fill.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB();
                    int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrc.const_SutnvV8TCKJ9i5r;
                    int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduB.const_SYqIaF7B1C2PiF1;
                    int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
                    int n5 = ~n2 + 1 + -1;
                    int n6 = ~n3 + 1 + -1;
                    int n7 = -n4 + -1;
                    int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
                    int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxU.const_16O9Ko2vWJHGeqz;
                    int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg.const_rDYrpjxhYgFqb8K;
                    int n11 = -n9 + -1;
                    int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
                    int n13 = n12 + ((-n12 + -1 | ~n8) - ~n8);
                    int n14 = ~(n8 - 1) + -1;
                    int n15 = ~(n12 - 1) + -1;
                    int n16 = -n13 + -1;
                    a2 = (float)color.getAlpha() / Float.intBitsToFloat(n16 + (n14 + ((-n14 + -1 | ~n15) - ~n15) & ~n16) - (-n13 + -1));
                    int n17 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq.const_lrwBzFVIYqpLS4n ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwZ.const_z924bSdUVAZajK1);
                    int n18 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoR.const_0dAwHDp1laGawAF ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv.const_qNwa79rr2DvD1vb);
                    int n19 = -n17 + -1;
                    r2 = (float)color.getRed() / Float.intBitsToFloat(n18 + ((-n18 + -1 | ~n17) - ~n17) - (n19 + (n18 & ~n19) - (-n17 + -1)));
                    int n20 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqM.const_2wuk3Omo7ZmyQIN ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk.const_wy41AhJ6AgEyGti);
                    int n21 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdql.const_T1JhYldVOty2g9B ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduL.const_r2S6yu7nTONVctA);
                    int n22 = -n20 + -1;
                    g2 = (float)color.getGreen() / Float.intBitsToFloat(n21 + ((-n21 + -1 | ~n20) - ~n20) - (n22 + (n21 & ~n22) - (-n20 + -1)));
                    int n23 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmH.const_n10zf1rUn1laeZp ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwB.const_fdcEXjvb1nyYodZ);
                    int n24 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ.const_ii1Qi6nA1NESm2g;
                    int n25 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdol.const_OQJJLwYFn2Ow6Fc;
                    int n26 = -n24 + -1;
                    int n27 = n25 + ((-n25 + -1 | ~n24) - ~n24) - (n26 + (n25 & ~n26) - (-n24 + -1));
                    int n28 = -n23 + -1;
                    b2 = (float)color.getBlue() / Float.intBitsToFloat(n27 + ((-n27 + -1 | ~n23) - ~n23) - (n28 + (n27 & ~n28) - (-n23 + -1)));
                    RenderSystem.setShader(class_757::method_34540);
                    bufferBuilder = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    class_286.method_43433((class_9801)bufferBuilder.method_60800());
                }
                if (this.depth.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                    RenderSystem.disableDepthTest();
                }
                if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpk(this.boxColor)) {
                    color = this.boxColor.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB();
                    int n29 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqW.const_wjw9gSCe2iaAolS;
                    int n30 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT.const_MwYOFeG8ulYdOER;
                    int n31 = -n29 + -1;
                    int n32 = n30 + ((-n30 + -1 | ~n29) - ~n29) - (n31 + (n30 & ~n31) - (-n29 + -1));
                    int n33 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng.const_BVyP3kSgVQSljaU ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT.const_dWdqdrfB7QviCcj);
                    int n34 = -n32 + -1;
                    int n35 = n34 + (~(n33 - 1) + -1 & ~n34) - (-n32 + -1);
                    int n36 = -n33 + -1;
                    int n37 = n36 + (~n32 + 1 + -1 & ~n36) - (-n33 + -1);
                    a2 = (float)color.getAlpha() / Float.intBitsToFloat(n37 + ((-n37 + -1 | ~n35) - ~n35));
                    int n38 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW.const_PrRkfFalL3gubYU;
                    int n39 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO.const_ky77692DVLwBgFX;
                    int n40 = -n38 + -1;
                    int n41 = n39 + ((-n39 + -1 | ~n38) - ~n38) - (n40 + (n39 & ~n40) - (-n38 + -1));
                    int n42 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpb.const_Qrxv3Wmee0O10gN;
                    int n43 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvV.const_VNF9bIHpwAwr6lN;
                    int n44 = -n42 + -1;
                    int n45 = n44 + (~(n43 - 1) + -1 & ~n44) - (-n42 + -1);
                    int n46 = -n43 + -1;
                    int n47 = n46 + (~(n42 - 1) + -1 & ~n46) - (-n43 + -1);
                    int n48 = n47 + ((-n47 + -1 | ~n45) - ~n45);
                    int n49 = n48 + ((-n48 + -1 | ~n41) - ~n41);
                    int n50 = ~n41 + 1 + -1;
                    int n51 = ~n48 + 1 + -1;
                    int n52 = -n49 + -1;
                    r2 = (float)color.getRed() / Float.intBitsToFloat(n52 + (n50 + ((-n50 + -1 | ~n51) - ~n51) & ~n52) - (-n49 + -1));
                    int n53 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpY.const_uaABn2xaXbaTrDn;
                    int n54 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrh.const_sWbD1mGSBqDd0eq;
                    int n55 = -n53 + -1;
                    int n56 = n54 + ((-n54 + -1 | ~n53) - ~n53) - (n55 + (n54 & ~n55) - (-n53 + -1));
                    int n57 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpy.const_RGWGN2tAnHdnn8p;
                    int n58 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpb.const_ON9GNoovII8xWbl;
                    int n59 = -n57 + -1;
                    int n60 = n59 + (~(n58 - 1) + -1 & ~n59) - (-n57 + -1);
                    int n61 = -n58 + -1;
                    int n62 = n61 + (~n57 + 1 + -1 & ~n61) - (-n58 + -1);
                    int n63 = n62 + ((-n62 + -1 | ~n60) - ~n60);
                    int n64 = -n56 + -1;
                    g2 = (float)color.getGreen() / Float.intBitsToFloat(n63 + ((-n63 + -1 | ~n56) - ~n56) - (n64 + (n63 & ~n64) - (-n56 + -1)));
                    int n65 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdww.const_lCqDQA3TSNvrjwq;
                    int n66 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpH.const_hAvqrB7hapPu68y;
                    int n67 = -n65 + -1;
                    int n68 = n66 + ((-n66 + -1 | ~n65) - ~n65) - (n67 + (n66 & ~n67) - (-n65 + -1));
                    int n69 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsA.const_eYOPi9xt4vKl4UE;
                    int n70 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdun.const_7tFe4Dl2VWQXlrL;
                    int n71 = -n69 + -1;
                    int n72 = n70 + ((-n70 + -1 | ~n69) - ~n69) - (n71 + (n70 & ~n71) - (-n69 + -1));
                    int n73 = -n68 + -1;
                    b2 = (float)color.getBlue() / Float.intBitsToFloat(n72 + ((-n72 + -1 | ~n68) - ~n68) - (n73 + (n72 & ~n73) - (-n68 + -1)));
                    RenderSystem.setShader(class_757::method_34540);
                    bufferBuilder = class_289.method_1348().method_60827(class_293.class_5596.field_29344, class_290.field_1576);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1322, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1322, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1320, (float)box.field_1325, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1324).method_22915(r2, g2, b2, a2);
                    bufferBuilder.method_22918(matrix, (float)box.field_1323, (float)box.field_1325, (float)box.field_1321).method_22915(r2, g2, b2, a2);
                    class_286.method_43433((class_9801)bufferBuilder.method_60800());
                }
                RenderSystem.enableDepthTest();
                RenderSystem.disableBlend();
            }
        }
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpe(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoM.const_A4aMQl5eNeanQFk;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduc.const_IBgNEZe3Ery4Pyr;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt.const_qaGRpKGoVnZehaT;
        int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvE.const_7FWQq185ofIX9B7;
        int n10 = n9 + ((-n9 + -1 | ~n8) - ~n8);
        int n11 = ~n8 + 1 + -1;
        int n12 = ~(n9 - 1) + -1;
        int n13 = -n10 + -1;
        int n14 = (int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1)));
        while (n14 < string.length()) {
            char c2 = string.charAt(n14);
            int n15 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxf.const_e16Fi7QFagXdSJg;
            int n16 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduX.const_oawSkMKXd35YoNP;
            int n17 = -n15 + -1;
            int n18 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO.const_FGJSnhCd2Iotiqf ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx.const_4V5LAajmUgL8Vhe)) ^ (long)(n16 + ((-n16 + -1 | ~n15) - ~n15) - (n17 + (n16 & ~n17) - (-n15 + -1))));
            int n19 = -c2 + -1;
            stringBuilder.append((char)(n18 + ((-n18 + -1 | ~c2) - ~c2) - (n19 + (n18 & ~n19) - (-c2 + -1))));
            ++n14;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpf(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp.const_9176BI9qQerd6t1 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlY.const_8juWLl0OlJmPBDH);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG.const_baT4xBQo5gd9S1W;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS.const_BLbiOi8Czw3wLry;
        int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
        int n6 = ~(n3 - 1) + -1;
        int n7 = ~n4 + 1 + -1;
        int n8 = -n5 + -1;
        int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
        int n10 = -n2 + -1;
        int n11 = n10 + (~n9 + 1 + -1 & ~n10) - (-n2 + -1);
        int n12 = -n9 + -1;
        int n13 = n12 + (~n2 + 1 + -1 & ~n12) - (-n9 + -1);
        int n14 = n13 + ((-n13 + -1 | ~n11) - ~n11);
        while (n14 < string.length()) {
            char c2 = string.charAt(n14);
            int n15 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF.const_7dEbrqdvhn9weYS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ.const_rfHQEUaGKht4da7);
            int n16 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpE.const_7zOkBi0l6i2ItaD ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpn.const_ukDglFOvWgA9XLl);
            int n17 = n16 + ((-n16 + -1 | ~n15) - ~n15);
            int n18 = ~(n15 - 1) + -1;
            int n19 = ~n16 + 1 + -1;
            int n20 = -n17 + -1;
            int n21 = n20 + (n18 + ((-n18 + -1 | ~n19) - ~n19) & ~n20) - (-n17 + -1);
            int n22 = -c2 + -1;
            int n23 = n22 + (~n21 + 1 + -1 & ~n22) - (-c2 + -1);
            int n24 = -n21 + -1;
            int n25 = n24 + (~c2 + 1 + -1 & ~n24) - (-n21 + -1);
            stringBuilder.append((char)(n25 + ((-n25 + -1 | ~n23) - ~n23)));
            ++n14;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpg(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp.const_SSwBWOrThC291tc ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvx.const_q2LENJOS12AbyRe)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxD.const_Xj2QYZtmd0svELI ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyc.const_sHLHsa3DSxFbNn0)));
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW.const_GB4vVOboyrLfV7v ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxY.const_92IgQwLYavbVBFV);
            int n4 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu.const_e506kOuOBUzJzMQ;
            int n5 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt.const_WnWpEEnqxsTQuyj;
            int n6 = -n4 + -1;
            int n7 = n6 + (~(n5 - 1) + -1 & ~n6) - (-n4 + -1);
            int n8 = -n5 + -1;
            int n9 = n8 + (~(n4 - 1) + -1 & ~n8) - (-n5 + -1);
            int n10 = n9 + ((-n9 + -1 | ~n7) - ~n7);
            int n11 = -n3 + -1;
            int n12 = n10 + ((-n10 + -1 | ~n3) - ~n3) - (n11 + (n10 & ~n11) - (-n3 + -1));
            int n13 = -c2 + -1;
            stringBuilder.append((char)(n12 + ((-n12 + -1 | ~c2) - ~c2) - (n13 + (n12 & ~n13) - (-c2 + -1))));
            ++n2;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbph(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI.const_KTup6JoL5SyJbNa ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnP.const_tAaPO4l7ragmUIN);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR.const_AuqWon0JiT2VD5g ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsA.const_jARgirjdfaiydLn);
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
        int n8 = n7 + ((-n7 + -1 | ~n5) - ~n5);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdox.const_BiITVTGQHuvA2L5 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdui.const_OVttGqfSVj3WjSd);
            int n10 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnA.const_N93wbweYiawRYDW ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtz.const_9drzNQra2jPPAOm);
            int n11 = -n9 + -1;
            int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
            int n13 = n12 + ((-n12 + -1 | ~c2) - ~c2);
            int n14 = ~c2 + 1 + -1;
            int n15 = ~n12 + 1 + -1;
            int n16 = -n13 + -1;
            stringBuilder.append((char)(n16 + (n14 + ((-n14 + -1 | ~n15) - ~n15) & ~n16) - (-n13 + -1)));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpi(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvQ.const_LGvROhCqzviKezg ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK.const_aenmFyo6dlttYUk);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvR.const_49NPTq2tcj6MH9g ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT.const_areyvsnbysbZr9w);
        int n4 = -n2 + -1;
        int n5 = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe.const_cbDlMIoGz7TV1TZ;
            int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpK.const_P9Q9yOnJlqJUlYV;
            int n8 = -n6 + -1;
            int n9 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmS.const_j1DsHSMmWslb2bA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdto.const_QC9ttgGAGzWugMY)) ^ (long)(n7 + ((-n7 + -1 | ~n6) - ~n6) - (n8 + (n7 & ~n8) - (-n6 + -1))));
            int n10 = n9 + ((-n9 + -1 | ~c2) - ~c2);
            int n11 = ~(c2 - '\u0001') + -1;
            int n12 = ~(n9 - 1) + -1;
            int n13 = -n10 + -1;
            stringBuilder.append((char)(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1)));
            ++n5;
        }
        return stringBuilder.toString();
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA2.fill;
    }

    public static boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpk(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdig \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig2.booleanValue;
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpl(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbph(string);
    }
}

