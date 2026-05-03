/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.BaritoneAPI
 *  baritone.api.IBaritone
 *  baritone.api.pathing.calc.IPathingControlManager
 *  baritone.api.pathing.goals.Goal
 *  baritone.api.pathing.goals.GoalBlock
 *  baritone.api.pathing.goals.GoalXZ
 *  baritone.api.process.IBaritoneProcess
 *  baritone.api.process.ICustomGoalProcess
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 */
package dev.luminous.obf;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.pathing.calc.IPathingControlManager;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.process.IBaritoneProcess;
import baritone.api.process.ICustomGoalProcess;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdii;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdma;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdme;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdms;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdns;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdot;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdov;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdow;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdox;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdps;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdra;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdss;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdty;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdub;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdum;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyd;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffddq {
    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu INSTANCE;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii rangeConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJK(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduD.const_dyAtclgtt6G1lhQ))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_IoWx8NlqQGY3CPB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqv.const_tg4YDBsWKJGgd5g ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdub.const_oQHFBfGqTKCqGVD ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduQ.const_2OTGDTFBbe6AIns)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom.const_tAr6x39xGFicyC1 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsX.const_vV8ZTewYjR88rgi ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk.const_GdF9tdGnKBMXSTJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr.const_sAT69aRd1HQhLlt)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvO.const_caaEEqsV3OiB9t9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn.const_sZDOTmBcSH9lWZi ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvE.const_n0JDiOtGdrRlD47 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv.const_RegDLJ7cMnwVWUn))));
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif placeConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif breakConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif sprintConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif inventoryConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif vinesConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif jump256Config;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif waterBucketFallConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif parkourConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif parkourPlaceConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif parkourAscendConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif diagonalAscendConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif diagonalDescendConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif mineDownConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif legitMineConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif logOnArrivalConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif freeLookConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif antiCheatConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif strictLiquidConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif censorCoordsConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif censorCommandsConfig;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif chatControl;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif debugConfig;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu() {
        super(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi.const_NS0WGG4WrHwP23c))))), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddp.Client);
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxW.const_LaNfogvIV47cAtZ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduS.const_iNDeE0debnQMOH9);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT.const_P2qGim1N7y6Zy2l ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY.const_q5cP7rJntdxLQTT);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        this.placeConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlR.const_yR26P5LA4r5inRF))))), n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)));
        int n8 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqa.const_dr1GixIjnab7yrd ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI.const_GeWOJ5e1Q8IaE61);
        int n9 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduU.const_pb2FlQdcuolxTOW ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvO.const_etivFvIIqIYLqoJ);
        int n10 = n9 + ((-n9 + -1 | ~n8) - ~n8);
        int n11 = ~n8 + 1 + -1;
        int n12 = ~(n9 - 1) + -1;
        int n13 = -n10 + -1;
        this.breakConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxR.const_gVD19GLdGdSlEMp))))), n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1)));
        int n14 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpM.const_IEJVVBUJe31gYFA ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr.const_UeIzSTIybFrXAjc);
        int n15 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc.const_wDAgF7G4IOzprBU;
        int n16 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwf.const_j5LFyuAl69G14v7;
        int n17 = -n15 + -1;
        int n18 = n16 + ((-n16 + -1 | ~n15) - ~n15) - (n17 + (n16 & ~n17) - (-n15 + -1));
        int n19 = n18 + ((-n18 + -1 | ~n14) - ~n14);
        int n20 = ~(n14 - 1) + -1;
        int n21 = ~n18 + 1 + -1;
        int n22 = -n19 + -1;
        this.sprintConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwz.const_KHj1Gr1Fp9gND8D))))), n22 + (n20 + ((-n20 + -1 | ~n21) - ~n21) & ~n22) - (-n19 + -1)));
        int n23 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvA.const_tjncINxFLfjCw9V;
        int n24 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdov.const_CFg3RG1r6wdk1in;
        int n25 = -n23 + -1;
        this.inventoryConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJL(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtQ.const_wR9CQQtAY6riDpw))))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrE.const_z2yc7VIySh9bJIb ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmv.const_GbqGaGVLk1qTtow)) ^ (long)(n24 + ((-n24 + -1 | ~n23) - ~n23) - (n25 + (n24 & ~n25) - (-n23 + -1))))));
        int n26 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC.const_2mQzn9fDBnrdaR1;
        int n27 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsH.const_roybd2bqNn2P32f;
        int n28 = -n26 + -1;
        int n29 = n28 + (~n27 + 1 + -1 & ~n28) - (-n26 + -1);
        int n30 = -n27 + -1;
        int n31 = n30 + (~n26 + 1 + -1 & ~n30) - (-n27 + -1);
        int n32 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmD.const_ceJGbALO9BAgTWJ;
        int n33 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV.const_Nknon65iPgSVn4l;
        int n34 = -n32 + -1;
        this.vinesConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre.const_wm6fGc4GAbijqy7))))), (boolean)((long)(n31 + ((-n31 + -1 | ~n29) - ~n29)) ^ (long)(n33 + ((-n33 + -1 | ~n32) - ~n32) - (n34 + (n33 & ~n34) - (-n32 + -1))))));
        int n35 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwY.const_bqnDN2OVxg1Ug1F ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm.const_n3uWNdfw22tmyrU);
        int n36 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvJ.const_GonSfaB0bQqy19v ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnk.const_LFSoajWsiJcYe3t);
        int n37 = -n35 + -1;
        int n38 = n37 + (~(n36 - 1) + -1 & ~n37) - (-n35 + -1);
        int n39 = -n36 + -1;
        int n40 = n39 + (~(n35 - 1) + -1 & ~n39) - (-n36 + -1);
        this.jump256Config = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvt.const_DMIfdIL9bNIA2Ul))))), n40 + ((-n40 + -1 | ~n38) - ~n38)));
        int n41 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg.const_Rey6sBcyLfSPFzG;
        int n42 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqx.const_qx94AiIIgvljjNY;
        int n43 = -n41 + -1;
        int n44 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtb.const_PLO8PP1yOTyDaT6;
        int n45 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA.const_ePFYDaLGX6DZ70n;
        int n46 = -n44 + -1;
        int n47 = n46 + (~n45 + 1 + -1 & ~n46) - (-n44 + -1);
        int n48 = -n45 + -1;
        int n49 = n48 + (~n44 + 1 + -1 & ~n48) - (-n45 + -1);
        this.waterBucketFallConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmF.const_snchQrqKvqdg49N))))), (boolean)((long)(n42 + ((-n42 + -1 | ~n41) - ~n41) - (n43 + (n42 & ~n43) - (-n41 + -1))) ^ (long)(n49 + ((-n49 + -1 | ~n47) - ~n47)))));
        int n50 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnz.const_yiLVxqY0D1yMPfm ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqV.const_D6oUUwqbMrwMjWB);
        int n51 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsE.const_IHAL2KmO1O4kOOg ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf.const_rfAxZpbsQKMae6V);
        int n52 = n51 + ((-n51 + -1 | ~n50) - ~n50);
        int n53 = ~(n50 - 1) + -1;
        int n54 = ~n51 + 1 + -1;
        int n55 = -n52 + -1;
        this.parkourConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvJ.const_mvGyGo6nlvmwNBW))))), n55 + (n53 + ((-n53 + -1 | ~n54) - ~n54) & ~n55) - (-n52 + -1)));
        int n56 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu.const_AAg6odSABW7Jk9p;
        int n57 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmO.const_hTQYaaad87IjndO;
        int n58 = n57 + ((-n57 + -1 | ~n56) - ~n56);
        int n59 = ~n56 + 1 + -1;
        int n60 = ~(n57 - 1) + -1;
        int n61 = -n58 + -1;
        int n62 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduX.const_q6EMmUgwxnSRBJF;
        int n63 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvX.const_FZGGiCV5m8qsvI6;
        int n64 = -n62 + -1;
        int n65 = n64 + (~n63 + 1 + -1 & ~n64) - (-n62 + -1);
        int n66 = -n63 + -1;
        int n67 = n66 + (~n62 + 1 + -1 & ~n66) - (-n63 + -1);
        this.parkourPlaceConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV.const_YuQyuF4bt1X2Qej))))), (boolean)((long)(n61 + (n59 + ((-n59 + -1 | ~n60) - ~n60) & ~n61) - (-n58 + -1)) ^ (long)(n67 + ((-n67 + -1 | ~n65) - ~n65)))));
        int n68 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp.const_ojP5Q9JvGpruJLB;
        int n69 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpg.const_78jtVSiqQK5yiIV;
        int n70 = n69 + ((-n69 + -1 | ~n68) - ~n68);
        int n71 = ~(n68 - 1) + -1;
        int n72 = ~n69 + 1 + -1;
        int n73 = -n70 + -1;
        int n74 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdma.const_8azqLT2Av161Glj;
        int n75 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM.const_Yv4JLyB9yWcxDNj;
        int n76 = -n74 + -1;
        int n77 = n76 + (~(n75 - 1) + -1 & ~n76) - (-n74 + -1);
        int n78 = -n75 + -1;
        int n79 = n78 + (~n74 + 1 + -1 & ~n78) - (-n75 + -1);
        this.parkourAscendConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy.const_YeBzvihFjmAQtQ4))))), (boolean)((long)(n73 + (n71 + ((-n71 + -1 | ~n72) - ~n72) & ~n73) - (-n70 + -1)) ^ (long)(n79 + ((-n79 + -1 | ~n77) - ~n77)))));
        int n80 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqV.const_rJQM6jDNmsbKoWa;
        int n81 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtW.const_fwX3lo884WvJWgv;
        int n82 = -n80 + -1;
        this.diagonalAscendConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJN(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJM(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI.const_FBQoDCFTcGjNeRe))))), (boolean)((long)(n81 + ((-n81 + -1 | ~n80) - ~n80) - (n82 + (n81 & ~n82) - (-n80 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlJ.const_ydBClFQtSAJLJYF ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf.const_fSkw9IRwNA4BDpe)))));
        int n83 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrw.const_VA2hGbaYh9TIJ9e ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrA.const_ZakdNteyMCFFDWG);
        int n84 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoE.const_zx7p0waitDDUsyt ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp.const_QBGCzXSblWIgvr0);
        int n85 = -n83 + -1;
        int n86 = n85 + (~(n84 - 1) + -1 & ~n85) - (-n83 + -1);
        int n87 = -n84 + -1;
        int n88 = n87 + (~n83 + 1 + -1 & ~n87) - (-n84 + -1);
        this.diagonalDescendConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwf.const_ppMgOrVjqyqvjVg))))), n88 + ((-n88 + -1 | ~n86) - ~n86)));
        int n89 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM.const_gefwXJKiyVPyqDw;
        int n90 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwN.const_oVjnpUtnlWQw6FF;
        int n91 = n90 + ((-n90 + -1 | ~n89) - ~n89);
        int n92 = ~(n89 - 1) + -1;
        int n93 = ~n90 + 1 + -1;
        int n94 = -n91 + -1;
        this.mineDownConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqv.const_Tq79L0xGDDdSJOr))))), (boolean)((long)(n94 + (n92 + ((-n92 + -1 | ~n93) - ~n93) & ~n94) - (-n91 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpt.const_WlB1AwkrrvOLf2N ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi.const_vzLbDtiVAEO6VyO)))));
        this.legitMineConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT.const_6IG4OrI5uOywY1J))))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdum.const_NGYI45AZtVhrNbs ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK.const_FkfWddO3EaZ86I1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpV.const_B6eaLiIdMuB9tWz ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoJ.const_71zXvrPPBLiBoV9)))));
        int n95 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ.const_1vrW4n6w2SgA2zj;
        int n96 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdot.const_HfX9AHmPdhvsjAF;
        int n97 = n96 + ((-n96 + -1 | ~n95) - ~n95);
        int n98 = ~n95 + 1 + -1;
        int n99 = ~n96 + 1 + -1;
        int n100 = -n97 + -1;
        this.logOnArrivalConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM.const_ivZG6PJIjYN1jTr))))), (boolean)((long)(n100 + (n98 + ((-n98 + -1 | ~n99) - ~n99) & ~n100) - (-n97 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtj.const_oOPyq7wSkq9Nb6l ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwB.const_YXqiT4YsAlgnj1D)))));
        int n101 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW.const_y8pq3H4dLz9Rvvt ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdra.const_oqLVjSj90CbPfR8);
        int n102 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsi.const_FwTnQeEjvWkaTVP ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD.const_Q9GGKiH3nJonnbF);
        int n103 = -n101 + -1;
        int n104 = n103 + (~(n102 - 1) + -1 & ~n103) - (-n101 + -1);
        int n105 = -n102 + -1;
        int n106 = n105 + (~n101 + 1 + -1 & ~n105) - (-n102 + -1);
        this.freeLookConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsJ.const_RPd2n92OmqLwq2q))))), n106 + ((-n106 + -1 | ~n104) - ~n104)));
        int n107 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ.const_L02FNu6ojm9wPKy ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnz.const_Gawi1kQvaaORb42);
        int n108 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf.const_9b7tiFMC5VOYoQT ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI.const_DFbFItVfPCD4UrW);
        int n109 = -n107 + -1;
        int n110 = n109 + (~(n108 - 1) + -1 & ~n109) - (-n107 + -1);
        int n111 = -n108 + -1;
        int n112 = n111 + (~(n107 - 1) + -1 & ~n111) - (-n108 + -1);
        this.antiCheatConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV.const_DyQJJILlybQhC7o))))), n112 + ((-n112 + -1 | ~n110) - ~n110)));
        int n113 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwN.const_G8oggrLqaDqZOOf;
        int n114 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz.const_JWbjfKJSTOEozTq;
        int n115 = -n113 + -1;
        int n116 = n115 + (~(n114 - 1) + -1 & ~n115) - (-n113 + -1);
        int n117 = -n114 + -1;
        int n118 = n117 + (~n113 + 1 + -1 & ~n117) - (-n114 + -1);
        this.strictLiquidConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlL.const_BBwMJy9G0JSoEbI))))), (boolean)((long)(n118 + ((-n118 + -1 | ~n116) - ~n116)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduN.const_dTWaaIAuLkbzFfh ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtr.const_Qkjv4oYJABH9rWc)))));
        int n119 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwl.const_j5gg7kgZIRIWsvD;
        int n120 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvV.const_STXlJ2hxV2Nn7VU;
        int n121 = -n119 + -1;
        int n122 = n121 + (~n120 + 1 + -1 & ~n121) - (-n119 + -1);
        int n123 = -n120 + -1;
        int n124 = n123 + (~n119 + 1 + -1 & ~n123) - (-n120 + -1);
        int n125 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdox.const_DXena9bjns99ww8;
        int n126 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsj.const_ZTyAvnN2aIid42O;
        int n127 = -n125 + -1;
        this.censorCoordsConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdms.const_6KNEe7xB6YgbN91))))), (boolean)((long)(n124 + ((-n124 + -1 | ~n122) - ~n122)) ^ (long)(n126 + ((-n126 + -1 | ~n125) - ~n125) - (n127 + (n126 & ~n127) - (-n125 + -1))))));
        int n128 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxq.const_4K0jNF93vSYARiL;
        int n129 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduF.const_NoGD9wCYNnzNbol;
        int n130 = -n128 + -1;
        int n131 = n130 + (~n129 + 1 + -1 & ~n130) - (-n128 + -1);
        int n132 = -n129 + -1;
        int n133 = n132 + (~(n128 - 1) + -1 & ~n132) - (-n129 + -1);
        this.censorCommandsConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF.const_dOBCSTxx19trf4P))))), (boolean)((long)(n133 + ((-n133 + -1 | ~n131) - ~n131)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO.const_AgOBkRILy1aqtRn ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr.const_1ocSbd3ieMsHed2)))));
        int n134 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtN.const_HSovYFnvQDdQoAK;
        int n135 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf.const_v2gJ9iKqtDbVwvg;
        int n136 = -n134 + -1;
        this.chatControl = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoL.const_1Mljhk1TNkY9FzS))))), (boolean)((long)(n135 + ((-n135 + -1 | ~n134) - ~n134) - (n136 + (n135 & ~n136) - (-n134 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtd.const_62bjNhyzlgryX26 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpa.const_sN9YC9Wja2TBTbL)))));
        int n137 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ.const_uWoFDLIuC7UJJ30 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrZ.const_yJvtvaL5Xm20sVT);
        int n138 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi.const_jelMxGuWVYiZ1ns;
        int n139 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_iHw2jUy5TMRrGsx;
        int n140 = -n138 + -1;
        int n141 = n140 + (~(n139 - 1) + -1 & ~n140) - (-n138 + -1);
        int n142 = -n139 + -1;
        int n143 = n142 + (~n138 + 1 + -1 & ~n142) - (-n139 + -1);
        int n144 = n143 + ((-n143 + -1 | ~n141) - ~n141);
        int n145 = -n137 + -1;
        this.debugConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt.const_psyvIM51OLTLW4Z))))), n144 + ((-n144 + -1 | ~n137) - ~n137) - (n145 + (n144 & ~n145) - (-n137 + -1))));
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.subscribe((Object)this);
        INSTANCE = this;
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGv(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv.const_ZFS70w1o2JVJfNu))))));
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJw() {
        ICustomGoalProcess customGoalProcess;
        class_2350 direction = \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.mc.field_1724.method_5735();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk.const_7i7F4a4QBJwZlnj;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmL.const_ObOmTzSfLHKijeJ;
        int n4 = -n2 + -1;
        int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
        int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwi.const_xRBQdyBToEbDNAa;
        int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG.const_r1xIWEOSDGqd1rq;
        int n10 = n9 + ((-n9 + -1 | ~n8) - ~n8);
        int n11 = ~n8 + 1 + -1;
        int n12 = ~n9 + 1 + -1;
        int n13 = -n10 + -1;
        int x2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.mc.field_1724.method_31477() + direction.method_10163().method_10263() * (int)((long)(n7 + ((-n7 + -1 | ~n5) - ~n5)) ^ (long)(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1)));
        int n14 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpK.const_fG4ABQ4BSSlo1Nz ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqe.const_gODdKlBuEyo6cLK);
        int n15 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmE.const_qrbToPNgDvuIVge ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ.const_DoGduMfGkJKWnZ7);
        int n16 = -n14 + -1;
        int n17 = n16 + (~(n15 - 1) + -1 & ~n16) - (-n14 + -1);
        int n18 = -n15 + -1;
        int n19 = n18 + (~(n14 - 1) + -1 & ~n18) - (-n15 + -1);
        int z2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.mc.field_1724.method_31479() + direction.method_10163().method_10260() * (n19 + ((-n19 + -1 | ~n17) - ~n17));
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJA();
        IBaritone baritone = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (baritone != null && (customGoalProcess = baritone.getCustomGoalProcess()) != null) {
            customGoalProcess.setGoalAndPath((Goal)new GoalXZ(x2, z2));
        }
    }

    public static boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJx() {
        int n2;
        IBaritone baritone = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (baritone != null && baritone.getPathingBehavior() != null && baritone.getPathingBehavior().isPathing()) {
            int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdms.const_2DlbBWyAdGwyINQ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduB.const_QeCqGWQtTEAjtcS);
            int n4 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl.const_dOJgDzG6oAX9W72;
            int n5 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtS.const_tPU5gLqbKdlhEOu;
            int n6 = n5 + ((-n5 + -1 | ~n4) - ~n4);
            int n7 = ~(n4 - 1) + -1;
            int n8 = ~n5 + 1 + -1;
            int n9 = -n6 + -1;
            int n10 = n9 + (n7 + ((-n7 + -1 | ~n8) - ~n8) & ~n9) - (-n6 + -1);
            int n11 = n10 + ((-n10 + -1 | ~n3) - ~n3);
            int n12 = ~n3 + 1 + -1;
            int n13 = ~(n10 - 1) + -1;
            int n14 = -n11 + -1;
            n2 = n14 + (n12 + ((-n12 + -1 | ~n13) - ~n13) & ~n14) - (-n11 + -1);
        } else {
            int n15 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqQ.const_KhxAIOIy6Tn6Uq9;
            int n16 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj.const_VQtdbgLqDIKGqpG;
            int n17 = -n15 + -1;
            int n18 = n17 + (~(n16 - 1) + -1 & ~n17) - (-n15 + -1);
            int n19 = -n16 + -1;
            int n20 = n19 + (~(n15 - 1) + -1 & ~n19) - (-n16 + -1);
            n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ.const_JMqyWyuUterUHY4 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxU.const_Qq0JSjBdq35bjaj)) ^ (long)(n20 + ((-n20 + -1 | ~n18) - ~n18)));
        }
        return n2 != 0;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJy(class_2338 pos) {
        IBaritone baritone = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (baritone != null) {
            ICustomGoalProcess customGoalProcess = baritone.getCustomGoalProcess();
            if (customGoalProcess == null) {
                return;
            }
            customGoalProcess.setGoalAndPath((Goal)new GoalBlock(pos.method_10263(), pos.method_10264(), pos.method_10260()));
        }
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJz(class_2248 block) {
        IBaritone baritone = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (baritone != null) {
            int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoL.const_qHjPlOmI4X7lAde ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqV.const_pmFjTVJDw4D1Rn5);
            int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA.const_owGY7M0MamjAv1e;
            int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnB.const_0SayIWeYn5aVW8H;
            int n5 = -n3 + -1;
            int n6 = n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1));
            int n7 = -n2 + -1;
            class_2248[] class_2248Array = new class_2248[n6 + ((-n6 + -1 | ~n2) - ~n2) - (n7 + (n6 & ~n7) - (-n2 + -1))];
            int n8 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdty.const_wRi0gdLg1bSnd8S ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrP.const_dGOXy6aqAJtjzD5);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn.const_bwTE6QSwKGWqv7B;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF.const_14uTIjyfmTnq12y;
            int n11 = -n9 + -1;
            int n12 = n11 + (~(n10 - 1) + -1 & ~n11) - (-n9 + -1);
            int n13 = -n10 + -1;
            int n14 = n13 + (~(n9 - 1) + -1 & ~n13) - (-n10 + -1);
            int n15 = n14 + ((-n14 + -1 | ~n12) - ~n12);
            int n16 = -n8 + -1;
            int n17 = n16 + (~(n15 - 1) + -1 & ~n16) - (-n8 + -1);
            int n18 = -n15 + -1;
            int n19 = n18 + (~(n8 - 1) + -1 & ~n18) - (-n15 + -1);
            class_2248Array[n19 + ((-n19 + -1 | n17 ^ 0xFFFFFFFF) - (n17 ^ 0xFFFFFFFF))] = block;
            baritone.getMineProcess().mine(class_2248Array);
        }
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJA() {
        IBaritone baritone = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (baritone != null && baritone.getPathingBehavior() != null) {
            baritone.getPathingBehavior().cancelEverything();
        }
    }

    public static boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJB() {
        IBaritone baritone = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (baritone != null) {
            ICustomGoalProcess customGoalProcess = baritone.getCustomGoalProcess();
            if (customGoalProcess != null && customGoalProcess.isActive()) {
                int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmH.const_i36eoLbB3pBIyJ6;
                int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmP.const_yg4hqnovTeC6LX7;
                int n4 = -n2 + -1;
                return (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxP.const_9DDSPiJt4fSW81A ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyd.const_SUtrqIgVAnaiXg7)) ^ (long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1)))) != 0;
            }
            IPathingControlManager controlManager = baritone.getPathingControlManager();
            if (controlManager != null && controlManager.mostRecentInControl().isPresent()) {
                return ((IBaritoneProcess)controlManager.mostRecentInControl().get()).isActive();
            }
        }
        int n5 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM.const_tyOYrspf8822NVb;
        int n6 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqV.const_M7AJWZiKlewdEZc;
        int n7 = -n5 + -1;
        int n8 = n7 + (~(n6 - 1) + -1 & ~n7) - (-n5 + -1);
        int n9 = -n6 + -1;
        int n10 = n9 + (~(n5 - 1) + -1 & ~n9) - (-n6 + -1);
        int n11 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwI.const_xeRjnrF4YpLxjV2;
        int n12 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlF.const_Ylv1e3OXCm1mGG8;
        int n13 = -n11 + -1;
        return (int)((long)(n10 + ((-n10 + -1 | ~n8) - ~n8)) ^ (long)(n12 + ((-n12 + -1 | ~n11) - ~n11) - (n13 + (n12 & ~n13) - (-n11 + -1)))) != 0;
    }

    @\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaq event) {
        BaritoneAPI.getSettings().blockReachDistance.value = Float.valueOf(this.rangeConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb());
        BaritoneAPI.getSettings().allowPlace.value = this.placeConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().allowBreak.value = this.breakConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().allowSprint.value = \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJI(this));
        BaritoneAPI.getSettings().allowInventory.value = this.inventoryConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().allowVines.value = this.vinesConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().allowJumpAt256.value = \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJS(this.jump256Config);
        BaritoneAPI.getSettings().allowWaterBucketFall.value = this.waterBucketFallConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().allowParkour.value = this.parkourConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().allowParkourAscend.value = \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJT(this.parkourAscendConfig);
        BaritoneAPI.getSettings().allowParkourPlace.value = this.parkourPlaceConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().allowDiagonalAscend.value = this.diagonalAscendConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().allowDiagonalDescend.value = this.diagonalDescendConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().allowDownward.value = this.mineDownConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().legitMine.value = this.legitMineConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().disconnectOnArrival.value = this.logOnArrivalConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().freeLook.value = this.freeLookConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().antiCheatCompatibility.value = this.antiCheatConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().strictLiquidCheck.value = this.strictLiquidConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().censorCoordinates.value = this.censorCoordsConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().censorRanCommands.value = this.censorCommandsConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().chatControl.value = \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJJ(this).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        BaritoneAPI.getSettings().chatDebug.value = this.debugConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGG() {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpN.const_D67Vbq8GFjWJ4A4 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdov.const_7SnLqbjIVVS0DnJ);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwn.const_iFg6xuGlIYlQDlA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmx.const_fqQV9LhYkD1uHBs);
        int n4 = -n2 + -1;
        this.state = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH() {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf.const_1BKjaEGAItC2I2I;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwI.const_lPgFjGWuD1ggTGm;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        this.state = (int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsz.const_V2olglbiqAa2ZZh ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxd.const_y1jler9GByDejIA)));
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq.const_ej7owfWJjTqFx5j ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq.const_D8LWbl1yjV2ToFe);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwy.const_LH1dbwapodfT9W5;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwu.const_vHabpl7e85wKjva;
        int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
        int n6 = ~n3 + 1 + -1;
        int n7 = ~n4 + 1 + -1;
        int n8 = -n5 + -1;
        int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
        int n10 = n9 + ((-n9 + -1 | ~n2) - ~n2);
        int n11 = ~n2 + 1 + -1;
        int n12 = ~(n9 - 1) + -1;
        int n13 = -n10 + -1;
        return n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1);
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtZ.const_mDiFWyL9aHFLLtK;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdme.const_yhcVVXjOLBFNrDT;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdow.const_PW7ySnF9aLa7xQi;
        int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpG.const_Yq0rI8dTr6hdPav;
        int n10 = -n8 + -1;
        int n11 = n10 + (~n9 + 1 + -1 & ~n10) - (-n8 + -1);
        int n12 = -n9 + -1;
        int n13 = n12 + (~n8 + 1 + -1 & ~n12) - (-n9 + -1);
        int n14 = (int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)(n13 + ((-n13 + -1 | ~n11) - ~n11)));
        while (n14 < string.length()) {
            char c2 = string.charAt(n14);
            int n15 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsD.const_JbwR51JhUgONoAE ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB.const_nyx9Gy416AbwdBb);
            int n16 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb.const_JdQO43tg5WTBj0b ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA.const_6k4LbDnTB7gStpS);
            int n17 = -n15 + -1;
            int n18 = n17 + (~(n16 - 1) + -1 & ~n17) - (-n15 + -1);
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

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM.const_yaBVLK9j1fDSX4B ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxj.const_7sVO9w9yAKJJLAI);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvJ.const_I5q0ONSk9tbMMDo ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe.const_3DLjIqAlqGv5oPa);
        int n4 = -n2 + -1;
        int n5 = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            int n6 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxU.const_x43gWWA4DC4akQn ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdns.const_y4G6qiLaIkDvIOD)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwR.const_Ii6YLJKQJJ24vrt ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM.const_Xo5hzEjwf65EOa9)));
            int n7 = -c2 + -1;
            stringBuilder.append((char)(n6 + ((-n6 + -1 | ~c2) - ~c2) - (n7 + (n6 & ~n7) - (-c2 + -1))));
            ++n5;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsX.const_D20vmU96JDE4f20 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj.const_OTCVR0JRTbLViU8);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdss.const_7qLSeMIoPQdn3yD;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlO.const_Vika6DeXxeoUAWh;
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
            int n15 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX.const_Ngmg2eSwWWkBBF1;
            int n16 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvf.const_uBN7IfelhqCDesZ;
            int n17 = -n15 + -1;
            int n18 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg.const_hYo7wbAXpa8LN9T;
            int n19 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf.const_OFbESjaPFaOI6vO;
            int n20 = -n18 + -1;
            int n21 = (int)((long)(n16 + ((-n16 + -1 | ~n15) - ~n15) - (n17 + (n16 & ~n17) - (-n15 + -1))) ^ (long)(n19 + ((-n19 + -1 | ~n18) - ~n18) - (n20 + (n19 & ~n20) - (-n18 + -1))));
            int n22 = -c2 + -1;
            int n23 = n22 + (~n21 + 1 + -1 & ~n22) - (-c2 + -1);
            int n24 = -n21 + -1;
            int n25 = n24 + (~c2 + 1 + -1 & ~n24) - (-n21 + -1);
            stringBuilder.append((char)(n25 + ((-n25 + -1 | ~n23) - ~n23)));
            ++n14;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_raBa9u7n2iLgHV7 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpM.const_w0b5dV19dau548l)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdox.const_tE49BpPPsKGgadQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlU.const_dEdu1KJhaPVCdba)));
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnb.const_dIR9i5cYjDSVfls;
            int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdps.const_gnboZHdnjZ8GlLW;
            int n5 = -n3 + -1;
            int n6 = (int)((long)(n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT.const_li2Fy1HqyDzxINV ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdox.const_DToBrIoweAZy6oC)));
            int n7 = -c2 + -1;
            stringBuilder.append((char)(n6 + ((-n6 + -1 | ~c2) - ~c2) - (n7 + (n6 & ~n7) - (-c2 + -1))));
            ++n2;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJH(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmY.const_RWVDNxqjx6Rv1ut ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtm.const_mbw7QOoMLxQQw2k);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwz.const_grp79xB4Ql0tnNo ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvO.const_yWzpz1FD1WVNy7N);
        int n4 = -n2 + -1;
        int n5 = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            int n6 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC.const_Kh2Vtso5VJht2gu ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ.const_ERDOUGGlRtJFeT9);
            int n7 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwG.const_wKDOMDNwapij1dq ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl.const_cF6manqea4wmSnv);
            int n8 = n7 + ((-n7 + -1 | ~n6) - ~n6);
            int n9 = ~(n6 - 1) + -1;
            int n10 = ~n7 + 1 + -1;
            int n11 = -n8 + -1;
            int n12 = n11 + (n9 + ((-n9 + -1 | ~n10) - ~n10) & ~n11) - (-n8 + -1);
            int n13 = -c2 + -1;
            int n14 = n13 + (~(n12 - 1) + -1 & ~n13) - (-c2 + -1);
            int n15 = -n12 + -1;
            int n16 = n15 + (~c2 + 1 + -1 & ~n15) - (-n12 + -1);
            stringBuilder.append((char)(n16 + ((-n16 + -1 | ~n14) - ~n14)));
            ++n5;
        }
        return stringBuilder.toString();
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJI(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu2.sprintConfig;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJJ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddu \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu2.chatControl;
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJK(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJL(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJF(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJM(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJG(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJN(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJO(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJP(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJE(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJQ(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJD(string);
    }

    private static boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
    }

    private static boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
    }

    private static boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJT(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
    }
}

