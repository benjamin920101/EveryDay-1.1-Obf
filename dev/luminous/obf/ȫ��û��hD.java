/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq
 *  net.minecraft.class_1657
 *  net.minecraft.class_1934
 *  net.minecraft.class_238
 *  net.minecraft.class_243
 *  net.minecraft.class_2703
 *  net.minecraft.class_2703$class_2705
 *  net.minecraft.class_2703$class_5893
 *  net.minecraft.class_4587
 *  net.minecraft.class_742
 *  net.minecraft.class_7828
 */
package dev.luminous.obf;

import com.google.common.collect.Maps;
import dev.luminous.asm.e;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdby;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdig;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdma;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdna;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdni;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdno;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdny;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdop;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdry;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdte;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdti;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdug;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxy;
import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_1934;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2703;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_7828;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffddq {
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig box;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig fill;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig text;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig chamsFill;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig chamsLine;
    final Map<UUID, class_1657> playerCache;
    final Map<UUID, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdby> logoutCache;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif health;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif totem;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif message;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD() {
        super(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduU.const_n5MyxQZGAQFJDjN))))), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddp.Render);
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv.const_JWrkjewMbFYyaIZ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb.const_jw7daY4y9dte2kx);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr.const_wUEDuajtMOjVv16 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrz.const_118ICK1FZQ2bsq2);
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
        int n8 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmV.const_L4boFQ32FVq4i17 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA.const_6pP2aXczOELNqWC);
        int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_nvBeNYf12XrTNU2;
        int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl.const_VfHhAoewnLXOJFy;
        int n11 = n10 + ((-n10 + -1 | ~n9) - ~n9);
        int n12 = ~n9 + 1 + -1;
        int n13 = ~n10 + 1 + -1;
        int n14 = -n11 + -1;
        int n15 = n14 + (n12 + ((-n12 + -1 | ~n13) - ~n13) & ~n14) - (-n11 + -1);
        int n16 = -n8 + -1;
        int n17 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ.const_tfX4sr9hFyEsYTD ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvZ.const_d2OtAdfoHzpSV9Q);
        int n18 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmy.const_rGRrnGZWagF98VJ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnM.const_Jhkvi5Ba4xAc2LM);
        int n19 = n18 + ((-n18 + -1 | ~n17) - ~n17);
        int n20 = ~(n17 - 1) + -1;
        int n21 = ~(n18 - 1) + -1;
        int n22 = -n19 + -1;
        int n23 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxB.const_SgIvAdNsTdtIvYI;
        int n24 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxY.const_LlGM4jwwP1d8JjN;
        int n25 = n24 + ((-n24 + -1 | ~n23) - ~n23);
        int n26 = ~(n23 - 1) + -1;
        int n27 = ~(n24 - 1) + -1;
        int n28 = -n25 + -1;
        this.box = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqi(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtB.const_34QorFiZwP8I2ys))))), new Color((int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmB.const_XlExo8fYq4eGQ3v ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpk.const_LLoQLcolSSsN2XR)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq.const_pZAyzaB6OKKq8A3 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpU.const_a8otns21yLFZsII))), n7 + ((-n7 + -1 | ~n5) - ~n5), n15 + ((-n15 + -1 | ~n8) - ~n8) - (n16 + (n15 & ~n16) - (-n8 + -1)), n22 + (n20 + ((-n20 + -1 | ~n21) - ~n21) & ~n22) - (-n19 + -1))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl.const_VyyQF3aGV1Yah7D ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrA.const_Y7GUn1wjGLoD5nb)) ^ (long)(n28 + (n26 + ((-n26 + -1 | ~n27) - ~n27) & ~n28) - (-n25 + -1)))));
        int n29 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv.const_bdGJZMuF9vbgpqy ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_nOPCvLeLYb0dk1a);
        int n30 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN.const_DHjWqIunz08yBxW;
        int n31 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh.const_er1N6VvDO7DV1Ie;
        int n32 = n31 + ((-n31 + -1 | ~n30) - ~n30);
        int n33 = ~n30 + 1 + -1;
        int n34 = ~(n31 - 1) + -1;
        int n35 = -n32 + -1;
        int n36 = n35 + (n33 + ((-n33 + -1 | ~n34) - ~n34) & ~n35) - (-n32 + -1);
        int n37 = n36 + ((-n36 + -1 | ~n29) - ~n29);
        int n38 = ~(n29 - 1) + -1;
        int n39 = ~(n36 - 1) + -1;
        int n40 = -n37 + -1;
        int n41 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwG.const_5yqwFLGnb6djrwh;
        int n42 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrC.const_gb4eFQAl6A17M1p;
        int n43 = -n41 + -1;
        int n44 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre.const_9SYHk4PnQG3IVL2;
        int n45 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmR.const_E01umgRutR4Kfi2;
        int n46 = -n44 + -1;
        int n47 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmU.const_FWWDti5UFRWnnpW;
        int n48 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpU.const_xJSalAuFvjxL81B;
        int n49 = n48 + ((-n48 + -1 | ~n47) - ~n47);
        int n50 = ~(n47 - 1) + -1;
        int n51 = ~n48 + 1 + -1;
        int n52 = -n49 + -1;
        int n53 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqW.const_AYDkQHxbCdryoFF;
        int n54 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ.const_c9U9VxAj4voVgtN;
        int n55 = -n53 + -1;
        int n56 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduE.const_WOig89xvwQdujp6 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdop.const_1xGG4sBBpaQn675);
        int n57 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp.const_rRd3hBgJ4raY2dT ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmS.const_8DoBvJD9PeqQsWQ);
        int n58 = n57 + ((-n57 + -1 | ~n56) - ~n56);
        int n59 = ~(n56 - 1) + -1;
        int n60 = ~n57 + 1 + -1;
        int n61 = -n58 + -1;
        int n62 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS.const_1a1BPv7l3zO6rLj ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtI.const_SyYiN9AOvPeFs7y);
        int n63 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdug.const_jVzCZtbSoy1ORq5;
        int n64 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduE.const_fx7qCePv5jikrOt;
        int n65 = n64 + ((-n64 + -1 | ~n63) - ~n63);
        int n66 = ~n63 + 1 + -1;
        int n67 = ~(n64 - 1) + -1;
        int n68 = -n65 + -1;
        int n69 = n68 + (n66 + ((-n66 + -1 | ~n67) - ~n67) & ~n68) - (-n65 + -1);
        int n70 = -n62 + -1;
        int n71 = n70 + (~(n69 - 1) + -1 & ~n70) - (-n62 + -1);
        int n72 = -n69 + -1;
        int n73 = n72 + (~(n62 - 1) + -1 & ~n72) - (-n69 + -1);
        this.fill = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl.const_dZcXgdBM3aF8bQj))))), new Color(n40 + (n38 + ((-n38 + -1 | ~n39) - ~n39) & ~n40) - (-n37 + -1), (int)((long)(n42 + ((-n42 + -1 | ~n41) - ~n41) - (n43 + (n42 & ~n43) - (-n41 + -1))) ^ (long)(n45 + ((-n45 + -1 | ~n44) - ~n44) - (n46 + (n45 & ~n46) - (-n44 + -1)))), (int)((long)(n52 + (n50 + ((-n50 + -1 | ~n51) - ~n51) & ~n52) - (-n49 + -1)) ^ (long)(n54 + ((-n54 + -1 | ~n53) - ~n53) - (n55 + (n54 & ~n55) - (-n53 + -1)))), n61 + (n59 + ((-n59 + -1 | ~n60) - ~n60) & ~n61) - (-n58 + -1))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(n73 + ((-n73 + -1 | ~n71) - ~n71)));
        int n74 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt.const_Zy4mBte32V6Wt3w;
        int n75 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx.const_VBo54syfb8nAnRy;
        int n76 = -n74 + -1;
        int n77 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD.const_zAGl9TqkTGHVQjh ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmu.const_4VaL45iG11d28OR);
        int n78 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_74UA510AWVin2XB ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtU.const_qvP6FdF3lRrZAl9);
        int n79 = -n77 + -1;
        int n80 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW.const_riObGyNDLOb1AQd ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtF.const_HSicmp9Yj9TESUO);
        int n81 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH.const_BS0Wa16eAgIkbaO ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG.const_VeOI2W2IbDrcCor);
        int n82 = -n80 + -1;
        this.text = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdni.const_q6TqO5qF9c6D1Fo))))), new Color((int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvf.const_kJ4RSKSPI4vG2tr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG.const_0IY7afeVXwzhzh2)) ^ (long)(n75 + ((-n75 + -1 | ~n74) - ~n74) - (n76 + (n75 & ~n76) - (-n74 + -1)))), n78 + ((-n78 + -1 | ~n77) - ~n77) - (n79 + (n78 & ~n79) - (-n77 + -1)), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwZ.const_WLvqa6ttvrTB8vR ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW.const_FgpdmPy7gRUwTtA)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpp.const_rGXAdpoGtOOG67L ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtj.const_6qHvqpIOL9ACKJg))), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo.const_v2h9PakJ4nAuDin ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdti.const_C9jlQRfaBIY8T7t)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq.const_4qc82Pp5djd6kTy ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmg.const_gdeVAjDIlYOX4kQ))))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(n81 + ((-n81 + -1 | ~n80) - ~n80) - (n82 + (n81 & ~n82) - (-n80 + -1))));
        int n83 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj.const_UnaIrUTIqooF4aU ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmp.const_1Gf1IDgTDKeWira);
        int n84 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM.const_yBFtd6noEwA7pbC;
        int n85 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc.const_R9JOota63qjvNyd;
        int n86 = -n84 + -1;
        int n87 = n85 + ((-n85 + -1 | ~n84) - ~n84) - (n86 + (n85 & ~n86) - (-n84 + -1));
        int n88 = n87 + ((-n87 + -1 | ~n83) - ~n83);
        int n89 = ~(n83 - 1) + -1;
        int n90 = ~(n87 - 1) + -1;
        int n91 = -n88 + -1;
        int n92 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr.const_gAOedrJK6NIBdas;
        int n93 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu.const_OVH46ua7vXDVVuz;
        int n94 = -n92 + -1;
        int n95 = n94 + (~n93 + 1 + -1 & ~n94) - (-n92 + -1);
        int n96 = -n93 + -1;
        int n97 = n96 + (~(n92 - 1) + -1 & ~n96) - (-n93 + -1);
        int n98 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrD.const_F26wFd02wb9V7s8 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmR.const_GViX2yvJ1C2MbIe);
        int n99 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM.const_eg7BwICt0bn6MIv ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtR.const_bEs4cbbp9ZxJcBv);
        int n100 = -n98 + -1;
        int n101 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvB.const_hH229atgLDVTV6J ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduF.const_J1LjqLoA3Tr9f6W);
        int n102 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsX.const_vWMyB1Aqqrg85YW;
        int n103 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvR.const_9vf0XG96dntAZNv;
        int n104 = n103 + ((-n103 + -1 | ~n102) - ~n102);
        int n105 = ~n102 + 1 + -1;
        int n106 = ~(n103 - 1) + -1;
        int n107 = -n104 + -1;
        int n108 = n107 + (n105 + ((-n105 + -1 | ~n106) - ~n106) & ~n107) - (-n104 + -1);
        int n109 = n108 + ((-n108 + -1 | ~n101) - ~n101);
        int n110 = ~n101 + 1 + -1;
        int n111 = ~n108 + 1 + -1;
        int n112 = -n109 + -1;
        int n113 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx.const_MQqoogxphn1bxry ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxm.const_eACto2cFfqc6B64);
        int n114 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxt.const_AXBNLL4qalpGzzZ;
        int n115 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduT.const_votQ0yeB3bjGHG7;
        int n116 = n115 + ((-n115 + -1 | ~n114) - ~n114);
        int n117 = ~(n114 - 1) + -1;
        int n118 = ~n115 + 1 + -1;
        int n119 = -n116 + -1;
        int n120 = n119 + (n117 + ((-n117 + -1 | ~n118) - ~n118) & ~n119) - (-n116 + -1);
        int n121 = -n113 + -1;
        int n122 = n121 + (~(n120 - 1) + -1 & ~n121) - (-n113 + -1);
        int n123 = -n120 + -1;
        int n124 = n123 + (~n113 + 1 + -1 & ~n123) - (-n120 + -1);
        this.chamsFill = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduq.const_jb6jFnHI7qM1QHs))))), new Color(n91 + (n89 + ((-n89 + -1 | ~n90) - ~n90) & ~n91) - (-n88 + -1), (int)((long)(n97 + ((-n97 + -1 | ~n95) - ~n95)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI.const_bhhUrJpSo14OGdL ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdma.const_Ow1hol9wNBnY011))), n99 + ((-n99 + -1 | ~n98) - ~n98) - (n100 + (n99 & ~n100) - (-n98 + -1)), n112 + (n110 + ((-n110 + -1 | ~n111) - ~n111) & ~n112) - (-n109 + -1))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(n124 + ((-n124 + -1 | ~n122) - ~n122)));
        int n125 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmx.const_ZpU1wlJ4q3VbJno ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqV.const_y2Q6KHr2dvttnW6);
        int n126 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnV.const_o6nFqPP2eekCWZW;
        int n127 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY.const_moYoSiN10js4omj;
        int n128 = n127 + ((-n127 + -1 | ~n126) - ~n126);
        int n129 = ~n126 + 1 + -1;
        int n130 = ~n127 + 1 + -1;
        int n131 = -n128 + -1;
        int n132 = n131 + (n129 + ((-n129 + -1 | ~n130) - ~n130) & ~n131) - (-n128 + -1);
        int n133 = -n125 + -1;
        int n134 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxL.const_PlrPkrwxjeJ8L7j ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ.const_RvnLR6W7NROTJbz);
        int n135 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU.const_EsHRLBOjNqrj07E;
        int n136 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpg.const_VFeStOcYtooMdNt;
        int n137 = -n135 + -1;
        int n138 = n136 + ((-n136 + -1 | ~n135) - ~n135) - (n137 + (n136 & ~n137) - (-n135 + -1));
        int n139 = -n134 + -1;
        int n140 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxf.const_CruN8cECa1oq6t0;
        int n141 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpz.const_ewir902QQepG0DF;
        int n142 = -n140 + -1;
        int n143 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF.const_2BRh4akBOrnrOzH ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnQ.const_I4grLSwtPbLOMvG);
        int n144 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsa.const_ykdvFK9Wq7vVSe8;
        int n145 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxi.const_ArtLgaLghAhIcvn;
        int n146 = -n144 + -1;
        int n147 = n146 + (~n145 + 1 + -1 & ~n146) - (-n144 + -1);
        int n148 = -n145 + -1;
        int n149 = n148 + (~(n144 - 1) + -1 & ~n148) - (-n145 + -1);
        int n150 = n149 + ((-n149 + -1 | ~n147) - ~n147);
        int n151 = -n143 + -1;
        int n152 = n151 + (~n150 + 1 + -1 & ~n151) - (-n143 + -1);
        int n153 = -n150 + -1;
        int n154 = n153 + (~n143 + 1 + -1 & ~n153) - (-n150 + -1);
        this.chamsLine = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO.const_zSsJsHIEmUpj7Yd))))), new Color(n132 + ((-n132 + -1 | ~n125) - ~n125) - (n133 + (n132 & ~n133) - (-n125 + -1)), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlY.const_dlsDPJNyBY4JIKO ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrH.const_YrENXtboqlGVI5m)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdny.const_tbvT7aMnG9r8jkD ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ.const_S11K6qNprps4m77))), n138 + ((-n138 + -1 | ~n134) - ~n134) - (n139 + (n138 & ~n139) - (-n134 + -1)), (int)((long)(n141 + ((-n141 + -1 | ~n140) - ~n140) - (n142 + (n141 & ~n142) - (-n140 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdry.const_lONrI6swg2DHQEv ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmn.const_62iCNc6NUCqpgLt))))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(n154 + ((-n154 + -1 | ~n152) - ~n152)));
        this.playerCache = Maps.newConcurrentMap();
        this.logoutCache = Maps.newConcurrentMap();
        int n155 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX.const_T2aKgAWIvSKDnQi ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsd.const_CWklANgBr1LTLlN);
        int n156 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi.const_D3vgQbHS7FxGRel ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrU.const_2HxaSkveAarFoio);
        int n157 = -n155 + -1;
        int n158 = n157 + (~n156 + 1 + -1 & ~n157) - (-n155 + -1);
        int n159 = -n156 + -1;
        int n160 = n159 + (~(n155 - 1) + -1 & ~n159) - (-n156 + -1);
        this.health = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpX.const_41llg7iImDeEVHo))))), n160 + ((-n160 + -1 | ~n158) - ~n158)));
        int n161 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtU.const_txA9gunGpfqDrdj;
        int n162 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxy.const_SynB379oy20ErLD;
        int n163 = -n161 + -1;
        int n164 = n163 + (~n162 + 1 + -1 & ~n163) - (-n161 + -1);
        int n165 = -n162 + -1;
        int n166 = n165 + (~(n161 - 1) + -1 & ~n165) - (-n162 + -1);
        int n167 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ.const_FOgIZUzXCh16oFr;
        int n168 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsI.const_7J6VIJOoLRJgPI2;
        int n169 = -n167 + -1;
        int n170 = n169 + (~(n168 - 1) + -1 & ~n169) - (-n167 + -1);
        int n171 = -n168 + -1;
        int n172 = n171 + (~(n167 - 1) + -1 & ~n171) - (-n168 + -1);
        this.totem = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmC.const_l0i2awdz4teVrZO))))), (boolean)((long)(n166 + ((-n166 + -1 | ~n164) - ~n164)) ^ (long)(n172 + ((-n172 + -1 | ~n170) - ~n170)))));
        int n173 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_q2Q3M1pvBI1dl0A;
        int n174 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoU.const_Rt9rDN2gVl3ODyp;
        int n175 = -n173 + -1;
        int n176 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduy.const_bhlWiW1VuwntekY;
        int n177 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsj.const_2Dzb7rwt4zQmjEO;
        int n178 = -n176 + -1;
        int n179 = n178 + (~n177 + 1 + -1 & ~n178) - (-n176 + -1);
        int n180 = -n177 + -1;
        int n181 = n180 + (~(n176 - 1) + -1 & ~n180) - (-n177 + -1);
        this.message = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduo.const_HvJG97zpdoaLh7z))))), (boolean)((long)(n174 + ((-n174 + -1 | ~n173) - ~n173) - (n175 + (n174 & ~n175) - (-n173 + -1))) ^ (long)(n181 + ((-n181 + -1 | ~n179) - ~n179)))));
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGv(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxy.const_AiajSDnH4iSaFhI))))));
    }

    @\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpU(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdN event) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdHa()) {
            return;
        }
        Object object = event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbR();
        if (object instanceof class_2703) {
            class_2703 packet = (class_2703)object;
            if (packet.method_46327().contains(class_2703.class_5893.field_29136)) {
                for (class_2703.class_2705 addedPlayer : packet.method_46330()) {
                    if (addedPlayer.comp_1110() == class_1934.field_9219) continue;
                    for (UUID uuid : this.logoutCache.keySet()) {
                        if (!uuid.equals(addedPlayer.comp_1107().getId())) continue;
                        class_1657 player = this.logoutCache.get((Object)uuid).player;
                        if (this.message.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                            mc.execute(() -> this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGI("\u00a7f" + player.method_5477().getString() + " \u00a7rLogged back at \u00a7f" + player.method_31477() + ", " + player.method_31478() + ", " + player.method_31479()));
                        }
                        this.logoutCache.remove(uuid);
                    }
                }
            }
        } else {
            object = event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbR();
            if (object instanceof class_7828) {
                List profileIds;
                class_7828 class_78282 = (class_7828)object;
                try {
                    List addedPlayer;
                    profileIds = addedPlayer = class_78282.comp_1105();
                }
                catch (Throwable throwable) {
                    throw new MatchException(throwable.toString(), throwable);
                }
                for (UUID uuid2 : profileIds) {
                    for (UUID uuid : this.playerCache.keySet()) {
                        if (!uuid.equals(uuid2)) continue;
                        class_1657 player = this.playerCache.get(uuid);
                        if (this.logoutCache.containsKey(uuid) || player == null) continue;
                        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdby modelPlayer = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdby(player);
                        if (this.message.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                            mc.execute(() -> this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGI("\u00a7f" + player.method_5477().getString() + " \u00a7rLogged out at \u00a7f" + player.method_31477() + ", " + player.method_31478() + ", " + player.method_31479()));
                        }
                        this.logoutCache.put(uuid, modelPlayer);
                    }
                }
            }
        }
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGL() {
        this.playerCache.clear();
        this.logoutCache.clear();
    }

    @\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpV(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaq event) {
        this.playerCache.clear();
        for (class_742 player : \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.THREAD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdta()) {
            if (player == null || player.equals((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.mc.field_1724)) continue;
            this.playerCache.put(player.method_7334().getId(), (class_1657)player);
        }
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGR(class_4587 matrixStack) {
        for (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdby data : this.logoutCache.values()) {
            class_1657 player = data.player;
            class_238 box = ((e)player).getDimensions().method_30757(player.method_19538());
            if (this.box.booleanValue) {
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjD(matrixStack, box, this.box.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB());
            }
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqf(this.fill)) {
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjC(matrixStack, box, this.fill.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB());
            }
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqe((\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD)this).booleanValue || this.chamsLine.booleanValue) {
                data.render(matrixStack, this.chamsFill, this.chamsLine);
            }
            if (!this.text.booleanValue) continue;
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjy(player.method_5477().getString() + (String)(this.health.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() ? String.valueOf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddM.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdQr(player)) + " " + \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpW(player.method_6032() + player.method_6067()) : \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqk(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqW.const_9g6fJOcsqpIrPe2)))))) + (String)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbql(this.totem) && \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.POP.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdpE(player) > 0 ? String.valueOf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddM.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdQs(\u022b\ufffd\ufffd\u00fb\ufffd\ufffda.POP.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdpE(player))) + " -" + \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.POP.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdpE(player) : \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI.const_AHe82UQGbwbTSng)))))), new class_243(player.method_23317(), ((e)player).getDimensions().method_30757((class_243)player.method_19538()).field_1325 + Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnp.const_VaFBlhiVCOWWFdD ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwL.const_bQfaXQgXCehFVcE ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr.const_91YiJ90WZXFqzVg ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdte.const_dDJYLbLEyvh4MQW)), player.method_23321()), this.text.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB());
        }
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpW(double value) {
        BigDecimal bd = new BigDecimal(value);
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpG.const_weZ2nW8i3bDRbqx ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdry.const_WyQnWtfhKU72JI4);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduy.const_dha0GvS8or4fSra;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl.const_ItwJryW7NVECw1o;
        int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
        int n6 = ~(n3 - 1) + -1;
        int n7 = ~(n4 - 1) + -1;
        int n8 = -n5 + -1;
        int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
        int n10 = -n2 + -1;
        bd = bd.setScale(n9 + ((-n9 + -1 | ~n2) - ~n2) - (n10 + (n9 & ~n10) - (-n2 + -1)), RoundingMode.HALF_UP);
        return bd.floatValue();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpZ(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC.const_zPDisEE6IBCIVj6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm.const_bgfbWYvDKL7zCVt)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvP.const_Eug7yKVkly1oHeH ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwg.const_S6V3tq7dUWJG017)));
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsR.const_EHDnbOlombostdW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG.const_8NLhVybrZgybmN9);
            int n4 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduo.const_atXsg9e0RVET16B;
            int n5 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo.const_jvrDRoOCJmDlcGj;
            int n6 = -n4 + -1;
            int n7 = n6 + (~n5 + 1 + -1 & ~n6) - (-n4 + -1);
            int n8 = -n5 + -1;
            int n9 = n8 + (~(n4 - 1) + -1 & ~n8) - (-n5 + -1);
            int n10 = n9 + ((-n9 + -1 | ~n7) - ~n7);
            int n11 = -n3 + -1;
            int n12 = n11 + (~n10 + 1 + -1 & ~n11) - (-n3 + -1);
            int n13 = -n10 + -1;
            int n14 = n13 + (~(n3 - 1) + -1 & ~n13) - (-n10 + -1);
            int n15 = n14 + ((-n14 + -1 | ~n12) - ~n12);
            int n16 = n15 + ((-n15 + -1 | ~c2) - ~c2);
            int n17 = ~c2 + 1 + -1;
            int n18 = ~(n15 - 1) + -1;
            int n19 = -n16 + -1;
            stringBuilder.append((char)(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1)));
            ++n2;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqa(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK.const_ByC2n3lHDyddSjd;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI.const_7FFv24KTreLmkhz;
        int n4 = -n2 + -1;
        int n5 = (int)((long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl.const_YMarTsuChn4lvo5 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru.const_e4IhrYviyqxyjQJ)));
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF.const_qFOn4NTH9OiVXvL;
            int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqR.const_LqVlFqj37RSYlxN;
            int n8 = n7 + ((-n7 + -1 | ~n6) - ~n6);
            int n9 = ~n6 + 1 + -1;
            int n10 = ~(n7 - 1) + -1;
            int n11 = -n8 + -1;
            int n12 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtO.const_KGu8y7NlP6DWt7M;
            int n13 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdna.const_FP9eBQFIBnWZaf2;
            int n14 = n13 + ((-n13 + -1 | ~n12) - ~n12);
            int n15 = ~n12 + 1 + -1;
            int n16 = ~n13 + 1 + -1;
            int n17 = -n14 + -1;
            int n18 = (int)((long)(n11 + (n9 + ((-n9 + -1 | ~n10) - ~n10) & ~n11) - (-n8 + -1)) ^ (long)(n17 + (n15 + ((-n15 + -1 | ~n16) - ~n16) & ~n17) - (-n14 + -1)));
            int n19 = -c2 + -1;
            int n20 = n19 + (~(n18 - 1) + -1 & ~n19) - (-c2 + -1);
            int n21 = -n18 + -1;
            int n22 = n21 + (~c2 + 1 + -1 & ~n21) - (-n18 + -1);
            stringBuilder.append((char)(n22 + ((-n22 + -1 | ~n20) - ~n20)));
            ++n5;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqb(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvo.const_ljPTa9Iar46Zztc ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwg.const_WvR9DMGgFqjUtSE);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA.const_2HPDBaphafG7yiX ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnn.const_2lFOFCLeVoBF2dd);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnX.const_da65eVkDStPq734;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduO.const_ew7vg2gtPCtPpVi;
            int n11 = n10 + ((-n10 + -1 | ~n9) - ~n9);
            int n12 = ~(n9 - 1) + -1;
            int n13 = ~(n10 - 1) + -1;
            int n14 = -n11 + -1;
            int n15 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsQ.const_6W9j6TH4NKgWvaw ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsQ.const_zVaAP7k72L2kt2b)) ^ (long)(n14 + (n12 + ((-n12 + -1 | ~n13) - ~n13) & ~n14) - (-n11 + -1)));
            int n16 = -c2 + -1;
            stringBuilder.append((char)(n15 + ((-n15 + -1 | ~c2) - ~c2) - (n16 + (n15 & ~n16) - (-c2 + -1))));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqc(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV.const_jXvSy9lMrdbgnAL ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk.const_SY22yzX72Fgv2Sl)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoK.const_Pyo4jvGvzrowW9E ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxw.const_Ub810TPrPl5v5dB)));
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrt.const_9gj4rnDlrjWTuY2;
            int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsP.const_0Nw7deDJdCKJTeG;
            int n5 = -n3 + -1;
            int n6 = n5 + (~(n4 - 1) + -1 & ~n5) - (-n3 + -1);
            int n7 = -n4 + -1;
            int n8 = n7 + (~(n3 - 1) + -1 & ~n7) - (-n4 + -1);
            int n9 = (int)((long)(n8 + ((-n8 + -1 | ~n6) - ~n6)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmY.const_asKFUSaM0exIzt5 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvG.const_uRdeWWlwvYDejV1)));
            int n10 = -c2 + -1;
            stringBuilder.append((char)(n9 + ((-n9 + -1 | ~c2) - ~c2) - (n10 + (n9 & ~n10) - (-c2 + -1))));
            ++n2;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqd(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduN.const_FyiUjgWliwOdihG ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf.const_iL1BN3VtJmy9Al4);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM.const_hJstri5wlpBwLIt ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtr.const_dm8DW4Wk9AC4QvJ);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnU.const_8Wtf4DLlwIl16LI ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK.const_aGj5CoPokgWrywj);
            int n10 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdno.const_qpWJih6NHqc9qzc ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmh.const_ROlvjLSlOgedqid);
            int n11 = -n9 + -1;
            int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
            int n13 = -c2 + -1;
            stringBuilder.append((char)(n12 + ((-n12 + -1 | ~c2) - ~c2) - (n13 + (n12 & ~n13) - (-c2 + -1))));
            ++n8;
        }
        return stringBuilder.toString();
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD2.chamsFill;
    }

    public static boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdig \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig2.booleanValue;
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqg(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqa(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqh(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpZ(string);
    }

    private static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqi(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdig \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig2, boolean bl) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(bl);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqj(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbpZ(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqk(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqa(string);
    }

    private static boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbql(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
    }
}

