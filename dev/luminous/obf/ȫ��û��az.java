/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.class_1293
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_1937
 */
package dev.luminous.obf;

import com.mojang.authlib.GameProfile;
import dev.luminous.asm.m;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyd;
import java.util.ArrayList;
import net.minecraft.class_1293;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1937;

public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaz
extends class_1657 {
    private final boolean onGround;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaz(class_1657 player) {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwH.const_79Dq8G5oelzfLeY ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV.const_SDyictUKfTC5qxs);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoA.const_uRJvFeo4b4S7Ogh;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnv.const_abCAavVsW74PkYz;
        int n5 = -n3 + -1;
        int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~n3 + 1 + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = -n2 + -1;
        int n11 = n10 + (~(n9 - 1) + -1 & ~n10) - (-n2 + -1);
        int n12 = -n9 + -1;
        int n13 = n12 + (~(n2 - 1) + -1 & ~n12) - (-n9 + -1);
        int n14 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqn.const_btTDRIVb9AgSV0o;
        int n15 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrB.const_QfajMwGNy5jJhWi;
        int n16 = n15 + ((-n15 + -1 | ~n14) - ~n14);
        int n17 = ~(n14 - 1) + -1;
        int n18 = ~n15 + 1 + -1;
        int n19 = -n16 + -1;
        int n20 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxY.const_mJlzeHS3ZYWgJRR;
        int n21 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK.const_ngkajEjotIxzpH5;
        int n22 = -n20 + -1;
        int n23 = n22 + (~n21 + 1 + -1 & ~n22) - (-n20 + -1);
        int n24 = -n21 + -1;
        int n25 = n24 + (~n20 + 1 + -1 & ~n24) - (-n21 + -1);
        int n26 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_neynpnYEnb2zeWv;
        int n27 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrX.const_JAQXyrPU9Md84J6;
        int n28 = -n26 + -1;
        int n29 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc.const_x7PlFnYgN63eZ6V;
        int n30 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqG.const_Fds8b3ZWnI8nKmL;
        int n31 = -n29 + -1;
        int n32 = n31 + (~n30 + 1 + -1 & ~n31) - (-n29 + -1);
        int n33 = -n30 + -1;
        int n34 = n33 + (~n29 + 1 + -1 & ~n33) - (-n30 + -1);
        int n35 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxB.const_ysER5RGQ4azMww6;
        int n36 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnj.const_tPBbbEgW5yJVrz5;
        int n37 = -n35 + -1;
        int n38 = n37 + (~n36 + 1 + -1 & ~n37) - (-n35 + -1);
        int n39 = -n36 + -1;
        int n40 = n39 + (~n35 + 1 + -1 & ~n39) - (-n36 + -1);
        int n41 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtt.const_tFhqyDvlbKQFYUI;
        int n42 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmw.const_WoSRCfvr6ed9Sa4;
        int n43 = -n41 + -1;
        int n44 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb.const_eeOvLJ2VboGTbTT;
        int n45 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnp.const_cw6vAlGVFOgjBwW;
        int n46 = -n44 + -1;
        int n47 = n46 + (~(n45 - 1) + -1 & ~n46) - (-n44 + -1);
        int n48 = -n45 + -1;
        int n49 = n48 + (~(n44 - 1) + -1 & ~n48) - (-n45 + -1);
        int n50 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC.const_DLnP3k7I7uQSWDd;
        int n51 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqm.const_aTdFF9C9yNkj7eA;
        int n52 = -n50 + -1;
        this(player, n13 + ((-n13 + -1 | ~n11) - ~n11), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS.const_j84Oj9Dvne2OwUT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe.const_LbitU1EdsxtYaKS ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrv.const_Ew8VMBYF6OotJG1 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv.const_YLGgGczO7JaYRB5)), (int)((long)(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1)) ^ (long)(n25 + ((-n25 + -1 | ~n23) - ~n23))), (int)((long)(n27 + ((-n27 + -1 | ~n26) - ~n26) - (n28 + (n27 & ~n28) - (-n26 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqR.const_bHTi4JZS4YJpL3v ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoi.const_3645uAVMzEFowjl))), (boolean)((long)(n34 + ((-n34 + -1 | ~n32) - ~n32)) ^ (long)(n40 + ((-n40 + -1 | ~n38) - ~n38))), (boolean)((long)(n42 + ((-n42 + -1 | ~n41) - ~n41) - (n43 + (n42 & ~n43) - (-n41 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnB.const_vbmaDYjonID2eoV ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl.const_dATzYUq0QbNY1tJ))), (boolean)((long)(n49 + ((-n49 + -1 | ~n47) - ~n47)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf.const_CV7DtsIAGmHbg0o ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoW.const_6FaEaQ9sDiXKDIE))), (boolean)((long)(n51 + ((-n51 + -1 | ~n50) - ~n50) - (n52 + (n51 & ~n52) - (-n50 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoi.const_Z1xbDPaQvrWKmWa ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtQ.const_e31bygpTtqy1PWn))));
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaz(class_1657 player, boolean effect) {
        super((class_1937)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1687, player.method_24515(), player.method_36454(), new GameProfile(player.method_7334().getId(), player.method_7334().getName()));
        this.method_5719((class_1297)player);
        this.field_6014 = player.field_6014;
        this.field_5969 = player.field_5969;
        this.field_6036 = player.field_6036;
        this.field_6283 = player.field_6283;
        this.field_6241 = player.field_6241;
        this.field_6251 = player.field_6251;
        this.field_6279 = player.field_6279;
        this.field_42108.method_48567(player.field_42108.method_48566());
        this.field_42108.field_42111 = player.field_42108.method_48569();
        ((m)((Object)this)).setLeaningPitch(((m)player).getLeaningPitch());
        ((m)((Object)this)).setLastLeaningPitch(((m)player).getLeaningPitch());
        this.field_5957 = player.method_5799();
        this.method_5660(player.method_5715());
        this.method_18380(player.method_18376());
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyd.const_G1zCBdwrYNqCtOn ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS.const_wdYd0JurQ4nufu2);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnw.const_OjJDYLD4Is2Nbbj ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvc.const_yjyK4o3D1YGiJ46);
        int n4 = -n2 + -1;
        int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
        this.method_5729(n7 + ((-n7 + -1 | ~n5) - ~n5), player.method_6128());
        this.onGround = player.method_24828();
        this.method_24830(this.onGround);
        this.method_18799(player.method_18798());
        this.method_31548().method_7377(player.method_31548());
        if (effect) {
            for (class_1293 se : new ArrayList(player.method_6026())) {
                this.method_6092(se);
            }
        }
        this.method_52544(player.method_6067());
        this.method_6033(player.method_6032());
        this.method_5857(player.method_5829());
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaz(class_1657 player, boolean effect, double maxMotionY, int ticks, int simulation, boolean step, boolean doubleStep, boolean jump, boolean inBlockPause) {
        this(player, effect);
        if (ticks > 0) {
            this.method_33574(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbh.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfR(player, maxMotionY, ticks, simulation, step, doubleStep, jump, inBlockPause));
        }
    }

    public boolean method_24828() {
        return this.onGround;
    }

    public boolean method_7325() {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq.const_greiTz4dQ7wwNfd;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO.const_0DgQOMLrQiB2OBT;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        return (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM.const_zjaru9F5C1qh3ww ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxN.const_cds1BbFtAr8qYa6)) ^ (long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1))) != 0;
    }

    public boolean method_7337() {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw.const_w4LJ6MlgFOTcLj7;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq.const_dB4araCRYmPuSjp;
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        return (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF.const_yjDdalWktF2OMa5 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrC.const_OLRHqdXwTeLnrud)) ^ (long)(n7 + ((-n7 + -1 | ~n5) - ~n5))) != 0;
    }
}

