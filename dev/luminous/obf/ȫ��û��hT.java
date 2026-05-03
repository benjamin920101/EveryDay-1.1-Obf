/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297
 *  net.minecraft.class_1667
 *  net.minecraft.class_1683
 *  net.minecraft.class_1684
 *  net.minecraft.class_1753
 *  net.minecraft.class_1764
 *  net.minecraft.class_1771
 *  net.minecraft.class_1776
 *  net.minecraft.class_1779
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1803
 *  net.minecraft.class_1823
 *  net.minecraft.class_1828
 *  net.minecraft.class_1835
 *  net.minecraft.class_1890
 *  net.minecraft.class_1893
 *  net.minecraft.class_2246
 *  net.minecraft.class_2338
 *  net.minecraft.class_238
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_243
 *  net.minecraft.class_3532
 *  net.minecraft.class_3959
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.class_3965
 *  net.minecraft.class_4587
 *  net.minecraft.class_6880
 */
package dev.luminous.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdig;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdma;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdme;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdms;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdni;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdns;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdny;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdob;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdog;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdol;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdop;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdos;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdot;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdou;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdox;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdph;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdql;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdse;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdso;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdss;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdth;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdti;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdto;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdts;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdty;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdub;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdud;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdue;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdug;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdur;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdus;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdye;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyf;
import java.awt.Color;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1667;
import net.minecraft.class_1683;
import net.minecraft.class_1684;
import net.minecraft.class_1753;
import net.minecraft.class_1764;
import net.minecraft.class_1771;
import net.minecraft.class_1776;
import net.minecraft.class_1779;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1803;
import net.minecraft.class_1823;
import net.minecraft.class_1828;
import net.minecraft.class_1835;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_6880;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffddq {
    static class_4587 matrixStack;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig hand;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig pearl;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig arrow;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig xp;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT() {
        super(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbva(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdol.const_9aLs3K7QhgqGdN6))))), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddp.Render);
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwi.const_w6b7svrshCqTQ4y;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ.const_3RDtS96alVC6cSL;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduT.const_j77VO7rvaIyembo;
        int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoW.const_RkoOlJCN6hLWe9q;
        int n10 = n9 + ((-n9 + -1 | ~n8) - ~n8);
        int n11 = ~n8 + 1 + -1;
        int n12 = ~(n9 - 1) + -1;
        int n13 = -n10 + -1;
        int n14 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ.const_2VO7RbettOhWIbJ;
        int n15 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG.const_ivEXAoNJhw6kw49;
        int n16 = n15 + ((-n15 + -1 | ~n14) - ~n14);
        int n17 = ~n14 + 1 + -1;
        int n18 = ~(n15 - 1) + -1;
        int n19 = -n16 + -1;
        int n20 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxJ.const_6e7URNUbrWXRvRI ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsx.const_AYoI9yqwLisrOxt);
        int n21 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwe.const_J7OqmijDrbnZlyk ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvs.const_oNB76Z9WabjnGOj);
        int n22 = -n20 + -1;
        int n23 = n22 + (~(n21 - 1) + -1 & ~n22) - (-n20 + -1);
        int n24 = -n21 + -1;
        int n25 = n24 + (~n20 + 1 + -1 & ~n24) - (-n21 + -1);
        int n26 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmq.const_tl7RBnDgXOeYqSd ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxN.const_cl6ob8ebNniPB5B);
        int n27 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj.const_OpccqnNj2D64G58;
        int n28 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdob.const_AUVY9NleMbhJ04I;
        int n29 = -n27 + -1;
        int n30 = n28 + ((-n28 + -1 | ~n27) - ~n27) - (n29 + (n28 & ~n29) - (-n27 + -1));
        int n31 = -n26 + -1;
        int n32 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdma.const_YQbFRnnMWm6r2Bo;
        int n33 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqe.const_61GIf2XIQLBYj4N;
        int n34 = -n32 + -1;
        int n35 = n34 + (~(n33 - 1) + -1 & ~n34) - (-n32 + -1);
        int n36 = -n33 + -1;
        int n37 = n36 + (~n32 + 1 + -1 & ~n36) - (-n33 + -1);
        this.hand = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbva(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta.const_gocdlnDqknJbvIi))))), new Color((int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ.const_dlEVi4gDlrMBcuZ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxT.const_9aUB6xSofq2Qbq6))), (int)((long)(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1)) ^ (long)(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1))), n25 + ((-n25 + -1 | ~n23) - ~n23), n30 + ((-n30 + -1 | ~n26) - ~n26) - (n31 + (n30 & ~n31) - (-n26 + -1)))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF((boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduN.const_y2WV1SeZFKNDSQs ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb.const_NrLNLNBg2oF878s)) ^ (long)(n37 + ((-n37 + -1 | ~n35) - ~n35)))));
        int n38 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduL.const_BiPFXvFATyAMr1E ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqP.const_gWg4PuxizEaWvaS);
        int n39 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_Mw2VTTdWsd0m89t ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwp.const_nloOlmnLJj9iNav);
        int n40 = n39 + ((-n39 + -1 | ~n38) - ~n38);
        int n41 = ~n38 + 1 + -1;
        int n42 = ~n39 + 1 + -1;
        int n43 = -n40 + -1;
        int n44 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM.const_gG76gAj4I92FSQ8 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT.const_XC4aqMlz7efcIeS);
        int n45 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnI.const_QiYiIMtBKcQUU8o;
        int n46 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduV.const_1oe0ZSD9VJjEjaB;
        int n47 = -n45 + -1;
        int n48 = n46 + ((-n46 + -1 | ~n45) - ~n45) - (n47 + (n46 & ~n47) - (-n45 + -1));
        int n49 = -n44 + -1;
        int n50 = n49 + (~n48 + 1 + -1 & ~n49) - (-n44 + -1);
        int n51 = -n48 + -1;
        int n52 = n51 + (~n44 + 1 + -1 & ~n51) - (-n48 + -1);
        int n53 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduw.const_c9P9FeoFfKSevqv;
        int n54 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpU.const_rkQpW82WIbWV5Fu;
        int n55 = -n53 + -1;
        int n56 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwV.const_0hvmE1rhqdGeVdJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK.const_92NWMJwRbDoTtDv);
        int n57 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoW.const_yybNeovWE6Jzlqq ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu.const_lOwVdAAYbUaiXle);
        int n58 = -n56 + -1;
        int n59 = n58 + (~n57 + 1 + -1 & ~n58) - (-n56 + -1);
        int n60 = -n57 + -1;
        int n61 = n60 + (~(n56 - 1) + -1 & ~n60) - (-n57 + -1);
        int n62 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyd.const_tQ3zL7HATBjgaVq;
        int n63 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtW.const_OQRnUV1gVr346l0;
        int n64 = n63 + ((-n63 + -1 | ~n62) - ~n62);
        int n65 = ~n62 + 1 + -1;
        int n66 = ~n63 + 1 + -1;
        int n67 = -n64 + -1;
        this.pearl = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbva(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvi(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsr.const_tqAq72DTywkzFnS))))), new Color(n43 + (n41 + ((-n41 + -1 | ~n42) - ~n42) & ~n43) - (-n40 + -1), n52 + ((-n52 + -1 | ~n50) - ~n50), (int)((long)(n54 + ((-n54 + -1 | ~n53) - ~n53) - (n55 + (n54 & ~n55) - (-n53 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvg.const_30yAKvM1Ab7O3IO ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS.const_DzFBqt09uTeoiaq))), n61 + ((-n61 + -1 | ~n59) - ~n59))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF((boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS.const_SaYlDL97z8GgyVa ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf.const_X5r2IEGZDnyq9h0)) ^ (long)(n67 + (n65 + ((-n65 + -1 | ~n66) - ~n66) & ~n67) - (-n64 + -1)))));
        int n68 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdth.const_236kaN6dp6iHlB6;
        int n69 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvd.const_fee9FdrSYvaP1S6;
        int n70 = -n68 + -1;
        int n71 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqB.const_KWNpIUpBUS4etwT;
        int n72 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnh.const_FyFNdNueTtfNOJ6;
        int n73 = -n71 + -1;
        int n74 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst.const_al8dv1u03X2g8YS;
        int n75 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduo.const_IlIG4D1oJDqO4lP;
        int n76 = n75 + ((-n75 + -1 | ~n74) - ~n74);
        int n77 = ~n74 + 1 + -1;
        int n78 = ~n75 + 1 + -1;
        int n79 = -n76 + -1;
        int n80 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnc.const_t5NfGoAYWey6WxB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo.const_DJ94aox7RlV9Qml);
        int n81 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrk.const_g4RNssZWlgaD3q9 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo.const_Q8JqQgekaVSM9rr);
        int n82 = n81 + ((-n81 + -1 | ~n80) - ~n80);
        int n83 = ~(n80 - 1) + -1;
        int n84 = ~(n81 - 1) + -1;
        int n85 = -n82 + -1;
        int n86 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnP.const_uqOBDWio690dkSm ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmR.const_Dd5g6rUN9CFdyBB);
        int n87 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxU.const_rdT4tq5ylzR14aS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw.const_xBhz9ryCybjS2Vc);
        int n88 = -n86 + -1;
        int n89 = n88 + (~(n87 - 1) + -1 & ~n88) - (-n86 + -1);
        int n90 = -n87 + -1;
        int n91 = n90 + (~(n86 - 1) + -1 & ~n90) - (-n87 + -1);
        this.arrow = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbva(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxg.const_yQVtGujj2vWUJYO))))), new Color((int)((long)(n69 + ((-n69 + -1 | ~n68) - ~n68) - (n70 + (n69 & ~n70) - (-n68 + -1))) ^ (long)(n72 + ((-n72 + -1 | ~n71) - ~n71) - (n73 + (n72 & ~n73) - (-n71 + -1)))), (int)((long)(n79 + (n77 + ((-n77 + -1 | ~n78) - ~n78) & ~n79) - (-n76 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdty.const_vKQbT2CGrSsVw4O ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw.const_15rL2neLJY1trI4))), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq.const_ytLo9t9AdlDcY26 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwd.const_vrY3wCBfYgGV2oD)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxw.const_HAJcRseAVD0xwKb ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ.const_Lb4v0fWbHWJoeQ4))), n85 + (n83 + ((-n83 + -1 | ~n84) - ~n84) & ~n85) - (-n82 + -1))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(n91 + ((-n91 + -1 | ~n89) - ~n89)));
        int n92 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdue.const_Jl4Uc5St41qkqaO ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG.const_HDoQHBzgw9tInKZ);
        int n93 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxl.const_OWMao58KyYWR0GU;
        int n94 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu.const_HIZ7gm32VJAycea;
        int n95 = -n93 + -1;
        int n96 = n94 + ((-n94 + -1 | ~n93) - ~n93) - (n95 + (n94 & ~n95) - (-n93 + -1));
        int n97 = -n92 + -1;
        int n98 = n97 + (~n96 + 1 + -1 & ~n97) - (-n92 + -1);
        int n99 = -n96 + -1;
        int n100 = n99 + (~(n92 - 1) + -1 & ~n99) - (-n96 + -1);
        int n101 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvn.const_LBYTQOkjN4ErvzA ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmw.const_AdSeY6NIxouAYZJ);
        int n102 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxT.const_FNLmFveIVH2unnS;
        int n103 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsb.const_tn4kHPPt7oHuoM3;
        int n104 = n103 + ((-n103 + -1 | ~n102) - ~n102);
        int n105 = ~(n102 - 1) + -1;
        int n106 = ~n103 + 1 + -1;
        int n107 = -n104 + -1;
        int n108 = n107 + (n105 + ((-n105 + -1 | ~n106) - ~n106) & ~n107) - (-n104 + -1);
        int n109 = -n101 + -1;
        int n110 = n109 + (~(n108 - 1) + -1 & ~n109) - (-n101 + -1);
        int n111 = -n108 + -1;
        int n112 = n111 + (~(n101 - 1) + -1 & ~n111) - (-n108 + -1);
        int n113 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc.const_tOWCGie3WwH6ltK ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqc.const_r4BX2glj2ywDd9c);
        int n114 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdql.const_TAcjTwVDN9vRjlG;
        int n115 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf.const_HrlLQDQt3r5YwSF;
        int n116 = -n114 + -1;
        int n117 = n115 + ((-n115 + -1 | ~n114) - ~n114) - (n116 + (n115 & ~n116) - (-n114 + -1));
        int n118 = n117 + ((-n117 + -1 | ~n113) - ~n113);
        int n119 = ~(n113 - 1) + -1;
        int n120 = ~n117 + 1 + -1;
        int n121 = -n118 + -1;
        int n122 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl.const_iVbKGdY3vyda4pa ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX.const_58H5W7lY9GkAG7y);
        int n123 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT.const_0K7nQmj4871j1oe ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlY.const_Mq2YoGh0xYltndO);
        int n124 = -n122 + -1;
        int n125 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW.const_gGT2DboFoGWZxEe ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlE.const_I2ArYZaboMwlZr4);
        int n126 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnx.const_aHwrfLQrOrgg9vO ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM.const_lMlLt1IjY8e5RJJ);
        int n127 = n126 + ((-n126 + -1 | ~n125) - ~n125);
        int n128 = ~n125 + 1 + -1;
        int n129 = ~(n126 - 1) + -1;
        int n130 = -n127 + -1;
        this.xp = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbva(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpJ.const_HIuAVwVN7NjjPAS))))), new Color(n100 + ((-n100 + -1 | ~n98) - ~n98), n112 + ((-n112 + -1 | ~n110) - ~n110), n121 + (n119 + ((-n119 + -1 | ~n120) - ~n120) & ~n121) - (-n118 + -1), n123 + ((-n123 + -1 | ~n122) - ~n122) - (n124 + (n123 & ~n124) - (-n122 + -1)))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(n130 + (n128 + ((-n128 + -1 | ~n129) - ~n129) & ~n130) - (-n127 + -1)));
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGv(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbva(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdos.const_eaDVSOV4BOybqDD))))));
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGR(class_4587 matrixStack) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdHa()) {
            return;
        }
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.matrixStack = matrixStack;
        if (this.pearl.booleanValue || this.arrow.booleanValue || \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbve(this.xp)) {
            RenderSystem.disableDepthTest();
            for (class_1297 en : \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.THREAD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdsZ()) {
                if (en instanceof class_1684 && this.pearl.booleanValue) {
                    this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuT(en, this.pearl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB());
                }
                if (en instanceof class_1667 && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvf((\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT)this).booleanValue) {
                    this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuT(en, this.arrow.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB());
                }
                if (!(en instanceof class_1683) || !\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvg((\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT)this).booleanValue) continue;
                this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuT(en, this.xp.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB());
            }
            RenderSystem.enableDepthTest();
        }
        if (this.hand.booleanValue) {
            class_1268 hand;
            if (!\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1690.method_31044().method_31034()) {
                return;
            }
            class_1799 mainHand = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_6047();
            class_1799 offHand = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_6079();
            if (mainHand.method_7909() instanceof class_1753 || mainHand.method_7909() instanceof class_1764 || this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuV(mainHand.method_7909()) || \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgX.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
                hand = class_1268.field_5808;
            } else if (offHand.method_7909() instanceof class_1753 || offHand.method_7909() instanceof class_1764 || \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvj(this, offHand.method_7909())) {
                hand = class_1268.field_5810;
            } else {
                return;
            }
            RenderSystem.disableDepthTest();
            boolean prev_bob = (Boolean)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1690.method_42448().method_41753();
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1690.method_42448().method_41748((Object)((boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpG.const_ILlmrTJ9vEWQP1e ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvt.const_QDuScvdyQNqLbf6)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdox.const_klvuN8r5e19ALDA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxL.const_prOQLdxv3KngGtt)))));
            int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnx.const_OGsOqDFFiXbxxCC;
            int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL.const_Wpyltx2VIzIYVWV;
            int n4 = -n2 + -1;
            int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-n2 + -1);
            int n6 = -n3 + -1;
            int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
            double x2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.field_6014, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_23317(), mc.method_60646().method_60637((boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdol.const_lm4ahyim7NTet3N ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp.const_QKSmaQHlh6b0oll)) ^ (long)(n7 + ((-n7 + -1 | ~n5) - ~n5)))));
            int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlR.const_i6hFtJkBWXeUbFb;
            int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxa.const_N31YHSNgX3osNen;
            int n10 = -n8 + -1;
            int n11 = n10 + (~n9 + 1 + -1 & ~n10) - (-n8 + -1);
            int n12 = -n9 + -1;
            int n13 = n12 + (~n8 + 1 + -1 & ~n12) - (-n9 + -1);
            int n14 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxV.const_DJgWr9794h6SVpC;
            int n15 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvs.const_8ECQ6BwT4cBUiLd;
            int n16 = -n14 + -1;
            int n17 = n16 + (~(n15 - 1) + -1 & ~n16) - (-n14 + -1);
            int n18 = -n15 + -1;
            int n19 = n18 + (~n14 + 1 + -1 & ~n18) - (-n15 + -1);
            double y2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.field_6036, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_23318(), mc.method_60646().method_60637((boolean)((long)(n13 + ((-n13 + -1 | ~n11) - ~n11)) ^ (long)(n19 + ((-n19 + -1 | ~n17) - ~n17)))));
            int n20 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_DJBjTmXn24QFt98 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdon.const_BlxHHwyKLk7BehA);
            int n21 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlF.const_i2njRdmUbkV0nGx;
            int n22 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxa.const_JhnuFWSIHor1NOr;
            int n23 = n22 + ((-n22 + -1 | ~n21) - ~n21);
            int n24 = ~n21 + 1 + -1;
            int n25 = ~n22 + 1 + -1;
            int n26 = -n23 + -1;
            int n27 = n26 + (n24 + ((-n24 + -1 | ~n25) - ~n25) & ~n26) - (-n23 + -1);
            int n28 = n27 + ((-n27 + -1 | ~n20) - ~n20);
            int n29 = ~(n20 - 1) + -1;
            int n30 = ~(n27 - 1) + -1;
            int n31 = -n28 + -1;
            double z2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.field_5969, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_23321(), mc.method_60646().method_60637(n31 + (n29 + ((-n29 + -1 | ~n30) - ~n30) & ~n31) - (-n28 + -1)));
            if (offHand.method_7909() instanceof class_1764 && class_1890.method_8225((class_6880)((class_6880)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1687.method_30349().method_30530(class_1893.field_9108.method_58273()).method_40264(class_1893.field_9108).get()), (class_1799)offHand) != 0 || mainHand.method_7909() instanceof class_1764 && class_1890.method_8225((class_6880)((class_6880)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1687.method_30349().method_30530(class_1893.field_9108.method_58273()).method_40264(class_1893.field_9108).get()), (class_1799)mainHand) != 0) {
                int n32 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC.const_BGtjlWWxD47UYgN;
                int n33 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf.const_JnLFaOwBT11DAwo;
                int n34 = n33 + ((-n33 + -1 | ~n32) - ~n32);
                int n35 = ~(n32 - 1) + -1;
                int n36 = ~(n33 - 1) + -1;
                int n37 = -n34 + -1;
                int n38 = n37 + (n35 + ((-n35 + -1 | ~n36) - ~n36) & ~n37) - (-n34 + -1);
                int n39 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoU.const_Nn28GLv9AeIWAgs;
                int n40 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvh.const_7gwLV4TlHgyt2w8;
                int n41 = -n39 + -1;
                int n42 = n41 + (~n40 + 1 + -1 & ~n41) - (-n39 + -1);
                int n43 = -n40 + -1;
                int n44 = n43 + (~(n39 - 1) + -1 & ~n43) - (-n40 + -1);
                int n45 = n44 + ((-n44 + -1 | ~n42) - ~n42);
                int n46 = -n38 + -1;
                this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuU(hand == class_1268.field_5810 ? offHand.method_7909() : mainHand.method_7909(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_36454() - Float.intBitsToFloat(n45 + ((-n45 + -1 | ~n38) - ~n38) - (n46 + (n45 & ~n46) - (-n38 + -1))), x2, y2, z2);
                this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuU(hand == class_1268.field_5810 ? offHand.method_7909() : mainHand.method_7909(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_36454(), x2, y2, z2);
                int n47 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnw.const_4OsQVVQM9ZZg6C0;
                int n48 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdot.const_wwJC72ji6MmeITI;
                int n49 = n48 + ((-n48 + -1 | ~n47) - ~n47);
                int n50 = ~(n47 - 1) + -1;
                int n51 = ~n48 + 1 + -1;
                int n52 = -n49 + -1;
                int n53 = n52 + (n50 + ((-n50 + -1 | ~n51) - ~n51) & ~n52) - (-n49 + -1);
                int n54 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdye.const_D6h1FdVmgBmYAdg;
                int n55 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ.const_984potooGLaod5J;
                int n56 = -n54 + -1;
                int n57 = n55 + ((-n55 + -1 | ~n54) - ~n54) - (n56 + (n55 & ~n56) - (-n54 + -1));
                int n58 = -n53 + -1;
                this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuU(hand == class_1268.field_5810 ? offHand.method_7909() : mainHand.method_7909(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_36454() + Float.intBitsToFloat(n57 + ((-n57 + -1 | ~n53) - ~n53) - (n58 + (n57 & ~n58) - (-n53 + -1))), x2, y2, z2);
            } else {
                this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuU(hand == class_1268.field_5810 ? offHand.method_7909() : mainHand.method_7909(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_36454(), x2, y2, z2);
            }
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1690.method_42448().method_41748((Object)prev_bob);
            RenderSystem.enableDepthTest();
        }
    }

    private void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuT(class_1297 e2, Color color) {
        double motionX = e2.method_18798().field_1352;
        double motionY = e2.method_18798().field_1351;
        double motionZ = e2.method_18798().field_1350;
        if (motionX == Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqU.const_dbew2eAtYjsLbgq ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxO.const_s7vTWyrFtY7BJGq ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx.const_SaRSEjGYrCySUYL ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmy.const_LGTb6rBgAB5tqdI)) && motionY == Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmF.const_3oKUVi62bbSqAwA ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdre.const_qONwLwNEddFDNTI ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK.const_oxBtWG9yx50zsdD ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdse.const_KB9wn2t4A5dxa7v)) && motionZ == Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoB.const_bq864xDBS7nS60J ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvR.const_8DCnmUCbd1SRjbQ ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmz.const_BQywN1NJUE3DjBI ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmF.const_OithYPapMiy9I8G))) {
            return;
        }
        double x2 = e2.method_23317();
        double y2 = e2.method_23318();
        double z2 = e2.method_23321();
        for (int i2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrX.const_Mwggyd0LAJSr7qH ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqU.const_RdiKvbNJo3vtJlm)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqY.const_cimJIw4KibT3nQY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh.const_Q4AxmMNzL3CW4Pp))); i2 < (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnz.const_lLzSvxTUp0yvBDJ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU.const_1EeeNG8YJCivN1k)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT.const_wuQ9QrgVnymJA4r ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY.const_8MCWuNyImQeZ2jd))); ++i2) {
            class_243 lastPos = new class_243(x2, y2, z2);
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1687.method_8320(new class_2338((int)(x2 += motionX), (int)(y2 += motionY), (int)(z2 += motionZ))).method_26204() == class_2246.field_10382) {
                motionX *= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmC.const_OwSTVLw7dLavOmZ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsn.const_CHVsGkLxvVoGA5b ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffduL.const_a0GqY1rNNdClV2E ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduE.const_dGH0vl0BZdBtqNb));
                motionY *= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdts.const_LpSQ6keQ3SPINWJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduA.const_x1JnWu4rOOJnV2p ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdog.const_lGLiwem4BvBd4Dl ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu.const_84RINyE63QxDeIl));
                motionZ *= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA.const_aAGwWoWVLSdTv8l ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb.const_vgjkvOoQnbdIAIW ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdme.const_FFJNqz4wQ4nXqeW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsF.const_bTbQ1NFNPYSBHu0));
            } else {
                motionX *= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwd.const_dziVQTBIFS1jaDn ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw.const_8RTXJZvF1dq8bvi ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrA.const_TbBjHF4GBCZyoDv ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl.const_fQgqAJBqrzZJbSo));
                motionY *= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpX.const_F6qqiWvyiacOptj ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdst.const_27GtOMkOjCnMqOH ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxE.const_BBzWvGHw2VVB0Df ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsK.const_biGG2cWnFNb2n7a));
                motionZ *= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduG.const_EVvVDJeOYSSQsN4 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrX.const_82yx0QMA9wXwB44 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqt.const_FwWZ7nv4s6AwI62 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtj.const_LLxG7VYQbLGQjjo));
            }
            motionY = e2 instanceof class_1667 ? (motionY -= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_a0dlOMrTvqNaKL9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnZ.const_F4kJ19Wg38lewS3 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffduU.const_aSN6B5YglNTnC3f ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxs.const_bDIlVSA4L3ASYwN))) : (motionY -= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR.const_RlZ5JgTO9bbsBd2 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxQ.const_7K6YHHNwp3dtQjN ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpk.const_rapL7pYIbiCxleV ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvZ.const_prxYNlA9Vv4t1QG)));
            class_243 pos = new class_243(x2, y2, z2);
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1687.method_17742(new class_3959(lastPos, pos, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724)) != null && (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1687.method_17742(new class_3959(lastPos, pos, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724)).method_17783() == class_239.class_240.field_1331 || \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1687.method_17742(new class_3959(lastPos, pos, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724)).method_17783() == class_239.class_240.field_1332) || y2 <= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwE.const_5BqOBYAVW4ngtET ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS.const_qjDVFggTdUz4XPM ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv.const_aMielNUdV7Dz0T8 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwI.const_YtdOd71E6d7oG6v))) break;
            int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj.const_8PL1Lg0GU9lGgoC;
            int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt.const_wIsj9Nax2WBtU2S;
            int n4 = -n2 + -1;
            int n5 = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
            int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv.const_eu4PVOawbeVliPW;
            int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_ZotU3wWxCrvniz5;
            int n8 = -n6 + -1;
            int n9 = n8 + (~(n7 - 1) + -1 & ~n8) - (-n6 + -1);
            int n10 = -n7 + -1;
            int n11 = n10 + (~n6 + 1 + -1 & ~n10) - (-n7 + -1);
            int n12 = n11 + ((-n11 + -1 | ~n9) - ~n9);
            int n13 = -n5 + -1;
            int n14 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdss.const_I7yf6cSfGv3raNu;
            int n15 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD.const_t2RYjw7xqSvLrgi;
            int n16 = -n14 + -1;
            int n17 = n15 + ((-n15 + -1 | ~n14) - ~n14) - (n16 + (n15 & ~n16) - (-n14 + -1));
            int n18 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS.const_YCoNU0XGIUw9Vvt;
            int n19 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdny.const_VgHN4LY8MIdFTdw;
            int n20 = n19 + ((-n19 + -1 | ~n18) - ~n18);
            int n21 = ~n18 + 1 + -1;
            int n22 = ~(n19 - 1) + -1;
            int n23 = -n20 + -1;
            int n24 = n23 + (n21 + ((-n21 + -1 | ~n22) - ~n22) & ~n23) - (-n20 + -1);
            int n25 = -n17 + -1;
            int n26 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlH.const_I6NyyNbjtj7vXFQ;
            int n27 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf.const_hnlljpSIQJj6CDL;
            int n28 = n27 + ((-n27 + -1 | ~n26) - ~n26);
            int n29 = ~(n26 - 1) + -1;
            int n30 = ~(n27 - 1) + -1;
            int n31 = -n28 + -1;
            int n32 = n31 + (n29 + ((-n29 + -1 | ~n30) - ~n30) & ~n31) - (-n28 + -1);
            int n33 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta.const_ayQzkWwKO4VkiBc;
            int n34 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxj.const_L7qYgB1QJ9VplJz;
            int n35 = -n33 + -1;
            int n36 = n34 + ((-n34 + -1 | ~n33) - ~n33) - (n35 + (n34 & ~n35) - (-n33 + -1));
            int n37 = n36 + ((-n36 + -1 | ~n32) - ~n32);
            int n38 = ~n32 + 1 + -1;
            int n39 = ~(n36 - 1) + -1;
            int n40 = -n37 + -1;
            int n41 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxc.const_XIeDfrOAb8QiIG7;
            int n42 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtz.const_a0WBHWvLvOu2cjr;
            int n43 = -n41 + -1;
            int n44 = n43 + (~n42 + 1 + -1 & ~n43) - (-n41 + -1);
            int n45 = -n42 + -1;
            int n46 = n45 + (~(n41 - 1) + -1 & ~n45) - (-n42 + -1);
            int n47 = n46 + ((-n46 + -1 | ~n44) - ~n44);
            int n48 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwN.const_WiTyRKnLTo0eU0J;
            int n49 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp.const_UjFFGRP29EaBaW0;
            int n50 = -n48 + -1;
            int n51 = n49 + ((-n49 + -1 | ~n48) - ~n48) - (n50 + (n49 & ~n50) - (-n48 + -1));
            int n52 = n51 + ((-n51 + -1 | ~n47) - ~n47);
            int n53 = ~n47 + 1 + -1;
            int n54 = ~n51 + 1 + -1;
            int n55 = -n52 + -1;
            int alpha = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfw(Float.intBitsToFloat(n12 + ((-n12 + -1 | ~n5) - ~n5) - (n13 + (n12 & ~n13) - (-n5 + -1))) * ((float)(i2 + (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo.const_GjeM9JBp6ewqVmr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk.const_pipAuNailoQ12dC)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrN.const_o9TLLb9sfOROtT6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM.const_qUeGYdcKX67609o)))) / Float.intBitsToFloat(n24 + ((-n24 + -1 | ~n17) - ~n17) - (n25 + (n24 & ~n25) - (-n17 + -1)))), Float.intBitsToFloat(n40 + (n38 + ((-n38 + -1 | ~n39) - ~n39) & ~n40) - (-n37 + -1)), Float.intBitsToFloat(n55 + (n53 + ((-n53 + -1 | ~n54) - ~n54) & ~n55) - (-n52 + -1)));
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjJ(lastPos, pos, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiR(color, alpha));
        }
    }

    private void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuU(class_1792 item, float yaw, double x2, double y2, double z2) {
        float f2;
        y2 = y2 + (double)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_18381(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_18376()) - Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyf.const_pOYtLi9MNQgDiTl ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT.const_WKqsBTZAbFKPYBI ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt.const_QSekXNSOSFRSp2r ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnI.const_OuIbwhJDTjH3sBw));
        if (item == \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_6047().method_7909()) {
            int n2 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoU.const_2JZFDVvzSdpWWOf ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmq.const_G4Ty8mK3W6JT6WI);
            int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdog.const_S2SLjFNvvF9mRDN ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA.const_sPmAUWFJtUSYVjg);
            int n4 = -n2 + -1;
            int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
            int n6 = -n3 + -1;
            int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
            int n8 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC.const_6D0eMJgqnEuqxir ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr.const_vRFcG2qFQYioWx7);
            int n9 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvK.const_gl8wUUBnHQhmwbk ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrj.const_89IJGqObr3zdWX9);
            int n10 = -n8 + -1;
            int n11 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtm.const_472WVyDo4R2DVig;
            int n12 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS.const_NEeObJy9YAyyCbS;
            int n13 = -n11 + -1;
            int n14 = n13 + (~n12 + 1 + -1 & ~n13) - (-n11 + -1);
            int n15 = -n12 + -1;
            int n16 = n15 + (~n11 + 1 + -1 & ~n15) - (-n12 + -1);
            int n17 = n16 + ((-n16 + -1 | ~n14) - ~n14);
            int n18 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpE.const_q2NoDA4bOiueiNr;
            int n19 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv.const_qj6JRRwjSZ5eyoq;
            int n20 = -n18 + -1;
            int n21 = n20 + (~n19 + 1 + -1 & ~n20) - (-n18 + -1);
            int n22 = -n19 + -1;
            int n23 = n22 + (~n18 + 1 + -1 & ~n22) - (-n19 + -1);
            int n24 = n23 + ((-n23 + -1 | ~n21) - ~n21);
            int n25 = -n17 + -1;
            int n26 = n25 + (~n24 + 1 + -1 & ~n25) - (-n17 + -1);
            int n27 = -n24 + -1;
            int n28 = n27 + (~n17 + 1 + -1 & ~n27) - (-n24 + -1);
            x2 -= (double)(class_3532.method_15362((float)(yaw / Float.intBitsToFloat(n7 + ((-n7 + -1 | ~n5) - ~n5)) * Float.intBitsToFloat(n9 + ((-n9 + -1 | ~n8) - ~n8) - (n10 + (n9 & ~n10) - (-n8 + -1))))) * Float.intBitsToFloat(n28 + ((-n28 + -1 | ~n26) - ~n26)));
            int n29 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsu.const_V5ZKIpn7UihWFkz;
            int n30 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ.const_jx9rjY17B8Y8Qpo;
            int n31 = n30 + ((-n30 + -1 | ~n29) - ~n29);
            int n32 = ~n29 + 1 + -1;
            int n33 = ~n30 + 1 + -1;
            int n34 = -n31 + -1;
            int n35 = n34 + (n32 + ((-n32 + -1 | ~n33) - ~n33) & ~n34) - (-n31 + -1);
            int n36 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl.const_rGvJY1q89BfAJGj ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqc.const_4N3TvdWweoDTkgN);
            int n37 = n36 + ((-n36 + -1 | ~n35) - ~n35);
            int n38 = ~(n35 - 1) + -1;
            int n39 = ~n36 + 1 + -1;
            int n40 = -n37 + -1;
            int n41 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi.const_vZBw4P0FBpYZrq4 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduS.const_J5Z4bTG1oZ9aOLi);
            int n42 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb.const_G5v5jGTtVnGPh1L ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxw.const_zZNkDa8MD3IkvUb);
            int n43 = n42 + ((-n42 + -1 | ~n41) - ~n41);
            int n44 = ~n41 + 1 + -1;
            int n45 = ~(n42 - 1) + -1;
            int n46 = -n43 + -1;
            int n47 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB.const_GNpYyKLEe5oq4WV;
            int n48 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt.const_zM3r5IS3PyJWQhW;
            int n49 = n48 + ((-n48 + -1 | ~n47) - ~n47);
            int n50 = ~n47 + 1 + -1;
            int n51 = ~(n48 - 1) + -1;
            int n52 = -n49 + -1;
            int n53 = n52 + (n50 + ((-n50 + -1 | ~n51) - ~n51) & ~n52) - (-n49 + -1);
            int n54 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ.const_h75liiyqQ9rUvoi;
            int n55 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV.const_LNeDB78OLygoZM5;
            int n56 = -n54 + -1;
            int n57 = n56 + (~n55 + 1 + -1 & ~n56) - (-n54 + -1);
            int n58 = -n55 + -1;
            int n59 = n58 + (~n54 + 1 + -1 & ~n58) - (-n55 + -1);
            int n60 = n59 + ((-n59 + -1 | ~n57) - ~n57);
            int n61 = -n53 + -1;
            int n62 = n61 + (~(n60 - 1) + -1 & ~n61) - (-n53 + -1);
            int n63 = -n60 + -1;
            int n64 = n63 + (~(n53 - 1) + -1 & ~n63) - (-n60 + -1);
            z2 -= (double)(class_3532.method_15374((float)(yaw / Float.intBitsToFloat(n40 + (n38 + ((-n38 + -1 | ~n39) - ~n39) & ~n40) - (-n37 + -1)) * Float.intBitsToFloat(n46 + (n44 + ((-n44 + -1 | ~n45) - ~n45) & ~n46) - (-n43 + -1)))) * Float.intBitsToFloat(n64 + ((-n64 + -1 | ~n62) - ~n62)));
        } else {
            int n65 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrP.const_h1SMqYyHQmjeegv;
            int n66 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsO.const_IN64XiEiA0SLROY;
            int n67 = -n65 + -1;
            int n68 = n67 + (~(n66 - 1) + -1 & ~n67) - (-n65 + -1);
            int n69 = -n66 + -1;
            int n70 = n69 + (~n65 + 1 + -1 & ~n69) - (-n66 + -1);
            int n71 = n70 + ((-n70 + -1 | ~n68) - ~n68);
            int n72 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpD.const_9nLviw9jieDGxYt ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY.const_W6W4oBvPpCTHCB5);
            int n73 = n72 + ((-n72 + -1 | ~n71) - ~n71);
            int n74 = ~n71 + 1 + -1;
            int n75 = ~n72 + 1 + -1;
            int n76 = -n73 + -1;
            int n77 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxB.const_PqqwK0B7JnBtCOO;
            int n78 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY.const_bLLqVgwDFAF2SvT;
            int n79 = n78 + ((-n78 + -1 | ~n77) - ~n77);
            int n80 = ~(n77 - 1) + -1;
            int n81 = ~(n78 - 1) + -1;
            int n82 = -n79 + -1;
            int n83 = n82 + (n80 + ((-n80 + -1 | ~n81) - ~n81) & ~n82) - (-n79 + -1);
            int n84 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_XQ8iILq2w2HGA7S;
            int n85 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsi.const_OoXGg6V8rzZtd4o;
            int n86 = -n84 + -1;
            int n87 = n86 + (~(n85 - 1) + -1 & ~n86) - (-n84 + -1);
            int n88 = -n85 + -1;
            int n89 = n88 + (~n84 + 1 + -1 & ~n88) - (-n85 + -1);
            int n90 = n89 + ((-n89 + -1 | ~n87) - ~n87);
            int n91 = -n83 + -1;
            int n92 = n91 + (~n90 + 1 + -1 & ~n91) - (-n83 + -1);
            int n93 = -n90 + -1;
            int n94 = n93 + (~n83 + 1 + -1 & ~n93) - (-n90 + -1);
            int n95 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdub.const_sBoSw9etH03PDg3;
            int n96 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvQ.const_aoy1bWIodanoVtC;
            int n97 = -n95 + -1;
            int n98 = n96 + ((-n96 + -1 | ~n95) - ~n95) - (n97 + (n96 & ~n97) - (-n95 + -1));
            int n99 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvx.const_svyoH2zn65dWMAk ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxG.const_GtFwmjBRtbIdhhe);
            int n100 = -n98 + -1;
            x2 += (double)(class_3532.method_15362((float)(yaw / Float.intBitsToFloat(n76 + (n74 + ((-n74 + -1 | ~n75) - ~n75) & ~n76) - (-n73 + -1)) * Float.intBitsToFloat(n94 + ((-n94 + -1 | ~n92) - ~n92)))) * Float.intBitsToFloat(n99 + ((-n99 + -1 | ~n98) - ~n98) - (n100 + (n99 & ~n100) - (-n98 + -1))));
            int n101 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr.const_miMInqRgVLkTYOx;
            int n102 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoq.const_JrQQJFJqjhu8thP;
            int n103 = -n101 + -1;
            int n104 = n102 + ((-n102 + -1 | ~n101) - ~n101) - (n103 + (n102 & ~n103) - (-n101 + -1));
            int n105 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC.const_CeOuO9FsUawb7AT;
            int n106 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT.const_OeOdIQDXFJXivrF;
            int n107 = -n105 + -1;
            int n108 = n106 + ((-n106 + -1 | ~n105) - ~n105) - (n107 + (n106 & ~n107) - (-n105 + -1));
            int n109 = n108 + ((-n108 + -1 | ~n104) - ~n104);
            int n110 = ~n104 + 1 + -1;
            int n111 = ~(n108 - 1) + -1;
            int n112 = -n109 + -1;
            int n113 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtD.const_x4KlizC42O9ni9S ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc.const_xovYNcGBVyUnQo2);
            int n114 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmf.const_ALqDl2SD2AUvkGd ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqE.const_TH2tXNLkBiSBPWl);
            int n115 = -n113 + -1;
            int n116 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqT.const_I4CSvNRIbAlvNhN;
            int n117 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK.const_9e8uCA68bG5xrCN;
            int n118 = -n116 + -1;
            int n119 = n117 + ((-n117 + -1 | ~n116) - ~n116) - (n118 + (n117 & ~n118) - (-n116 + -1));
            int n120 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnm.const_otCiYyEHiL9BpNV;
            int n121 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxl.const_DynbMOGUXlUIaDd;
            int n122 = n121 + ((-n121 + -1 | ~n120) - ~n120);
            int n123 = ~n120 + 1 + -1;
            int n124 = ~(n121 - 1) + -1;
            int n125 = -n122 + -1;
            int n126 = n125 + (n123 + ((-n123 + -1 | ~n124) - ~n124) & ~n125) - (-n122 + -1);
            int n127 = -n119 + -1;
            z2 += (double)(class_3532.method_15374((float)(yaw / Float.intBitsToFloat(n112 + (n110 + ((-n110 + -1 | ~n111) - ~n111) & ~n112) - (-n109 + -1)) * Float.intBitsToFloat(n114 + ((-n114 + -1 | ~n113) - ~n113) - (n115 + (n114 & ~n115) - (-n113 + -1))))) * Float.intBitsToFloat(n126 + ((-n126 + -1 | ~n119) - ~n119) - (n127 + (n126 & ~n127) - (-n119 + -1))));
        }
        float maxDist = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuW(item);
        int n128 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmw.const_YWkJXddnv6ijdbJ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC.const_Y7LQFGbs0PqDlT1);
        int n129 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtB.const_EpimgDxPv4Gnr99;
        int n130 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY.const_XYyeNBKrBZp1K9l;
        int n131 = -n129 + -1;
        int n132 = n131 + (~(n130 - 1) + -1 & ~n131) - (-n129 + -1);
        int n133 = -n130 + -1;
        int n134 = n133 + (~n129 + 1 + -1 & ~n133) - (-n130 + -1);
        int n135 = n134 + ((-n134 + -1 | ~n132) - ~n132);
        int n136 = -n128 + -1;
        int n137 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnX.const_NEJctGYvNUfr1AJ;
        int n138 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI.const_rOzLLO7dYGQAagi;
        int n139 = -n137 + -1;
        int n140 = n139 + (~n138 + 1 + -1 & ~n139) - (-n137 + -1);
        int n141 = -n138 + -1;
        int n142 = n141 + (~n137 + 1 + -1 & ~n141) - (-n138 + -1);
        int n143 = n142 + ((-n142 + -1 | ~n140) - ~n140);
        int n144 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_B7bnS29PUOasGgt ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwQ.const_e9NDKJwnEqYjiAq);
        int n145 = -n143 + -1;
        int n146 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpr.const_SYLt7jy4XrDpAdY;
        int n147 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnX.const_y7OgbWkhWIkSGxr;
        int n148 = n147 + ((-n147 + -1 | ~n146) - ~n146);
        int n149 = ~(n146 - 1) + -1;
        int n150 = ~(n147 - 1) + -1;
        int n151 = -n148 + -1;
        int n152 = n151 + (n149 + ((-n149 + -1 | ~n150) - ~n150) & ~n151) - (-n148 + -1);
        int n153 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_qQKqaqHSJJWlPFY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlO.const_Do7arCnOtmTgekL);
        int n154 = n153 + ((-n153 + -1 | ~n152) - ~n152);
        int n155 = ~(n152 - 1) + -1;
        int n156 = ~n153 + 1 + -1;
        int n157 = -n154 + -1;
        int n158 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwe.const_DWed4gY0vZrVGSX;
        int n159 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpJ.const_gBNuaj4kIVq4Alz;
        int n160 = n159 + ((-n159 + -1 | ~n158) - ~n158);
        int n161 = ~(n158 - 1) + -1;
        int n162 = ~n159 + 1 + -1;
        int n163 = -n160 + -1;
        int n164 = n163 + (n161 + ((-n161 + -1 | ~n162) - ~n162) & ~n163) - (-n160 + -1);
        int n165 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmq.const_g9sC64Yk9L9WNGT ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtQ.const_xOi4rZJVqCi1r93);
        int n166 = n165 + ((-n165 + -1 | ~n164) - ~n164);
        int n167 = ~(n164 - 1) + -1;
        int n168 = ~n165 + 1 + -1;
        int n169 = -n166 + -1;
        double motionX = -class_3532.method_15374((float)(yaw / Float.intBitsToFloat(n135 + ((-n135 + -1 | ~n128) - ~n128) - (n136 + (n135 & ~n136) - (-n128 + -1))) * Float.intBitsToFloat(n144 + ((-n144 + -1 | ~n143) - ~n143) - (n145 + (n144 & ~n145) - (-n143 + -1))))) * class_3532.method_15362((float)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_36455() / Float.intBitsToFloat(n157 + (n155 + ((-n155 + -1 | ~n156) - ~n156) & ~n157) - (-n154 + -1)) * Float.intBitsToFloat(n169 + (n167 + ((-n167 + -1 | ~n168) - ~n168) & ~n169) - (-n166 + -1)))) * maxDist;
        int n170 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ.const_gHGGQAEQbbrjXHS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpr.const_KlGPbq9RSe1nTJK);
        int n171 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrN.const_Du5xTwYhutowO2F;
        int n172 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvi.const_Q62wWV6D4eFJQgv;
        int n173 = -n171 + -1;
        int n174 = n172 + ((-n172 + -1 | ~n171) - ~n171) - (n173 + (n172 & ~n173) - (-n171 + -1));
        int n175 = -n170 + -1;
        int n176 = n175 + (~n174 + 1 + -1 & ~n175) - (-n170 + -1);
        int n177 = -n174 + -1;
        int n178 = n177 + (~n170 + 1 + -1 & ~n177) - (-n174 + -1);
        int n179 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpN.const_jaTYqoieXb6rqag ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlP.const_nX9FJqwY1agkf6e);
        int n180 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc.const_t3hliWyYbDy6OnW;
        int n181 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdto.const_WWgr7b0fvATjala;
        int n182 = n181 + ((-n181 + -1 | ~n180) - ~n180);
        int n183 = ~n180 + 1 + -1;
        int n184 = ~(n181 - 1) + -1;
        int n185 = -n182 + -1;
        int n186 = n185 + (n183 + ((-n183 + -1 | ~n184) - ~n184) & ~n185) - (-n182 + -1);
        int n187 = -n179 + -1;
        int n188 = n187 + (~(n186 - 1) + -1 & ~n187) - (-n179 + -1);
        int n189 = -n186 + -1;
        int n190 = n189 + (~(n179 - 1) + -1 & ~n189) - (-n186 + -1);
        double motionY = -class_3532.method_15374((float)((\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_36455() - (float)this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuY(item)) / Float.intBitsToFloat(n178 + ((-n178 + -1 | ~n176) - ~n176)) * Float.intBitsToFloat(n190 + ((-n190 + -1 | ~n188) - ~n188)))) * maxDist;
        int n191 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG.const_cxFibF9YE2jHc35;
        int n192 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj.const_YjDqabM1A9i5bg9;
        int n193 = -n191 + -1;
        int n194 = n193 + (~(n192 - 1) + -1 & ~n193) - (-n191 + -1);
        int n195 = -n192 + -1;
        int n196 = n195 + (~(n191 - 1) + -1 & ~n195) - (-n192 + -1);
        int n197 = n196 + ((-n196 + -1 | ~n194) - ~n194);
        int n198 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtd.const_FAp1JfW7kiH38P4;
        int n199 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI.const_Nk9bDqjNdlinELx;
        int n200 = -n198 + -1;
        int n201 = n199 + ((-n199 + -1 | ~n198) - ~n198) - (n200 + (n199 & ~n200) - (-n198 + -1));
        int n202 = -n197 + -1;
        int n203 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF.const_ejL7Qy3thyTiLmj;
        int n204 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo.const_YYui2nOy9ZrEKDe;
        int n205 = n204 + ((-n204 + -1 | ~n203) - ~n203);
        int n206 = ~(n203 - 1) + -1;
        int n207 = ~(n204 - 1) + -1;
        int n208 = -n205 + -1;
        int n209 = n208 + (n206 + ((-n206 + -1 | ~n207) - ~n207) & ~n208) - (-n205 + -1);
        int n210 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduS.const_IJu4FGYURyLVqDT ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvn.const_gi2umTFOut4FO1V);
        int n211 = -n209 + -1;
        int n212 = n211 + (~n210 + 1 + -1 & ~n211) - (-n209 + -1);
        int n213 = -n210 + -1;
        int n214 = n213 + (~(n209 - 1) + -1 & ~n213) - (-n210 + -1);
        int n215 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj.const_bJZVZaQJJGSeIeS;
        int n216 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrR.const_TPLJsdo1lgbBMcI;
        int n217 = n216 + ((-n216 + -1 | ~n215) - ~n215);
        int n218 = ~(n215 - 1) + -1;
        int n219 = ~(n216 - 1) + -1;
        int n220 = -n217 + -1;
        int n221 = n220 + (n218 + ((-n218 + -1 | ~n219) - ~n219) & ~n220) - (-n217 + -1);
        int n222 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv.const_7Db7m4WiCV9twer;
        int n223 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO.const_ZJ31xqaL6PcomeT;
        int n224 = -n222 + -1;
        int n225 = n223 + ((-n223 + -1 | ~n222) - ~n222) - (n224 + (n223 & ~n224) - (-n222 + -1));
        int n226 = -n221 + -1;
        int n227 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduh.const_RAgYISecWYGFsnw;
        int n228 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxO.const_EoeYwZUunQ9o4gB;
        int n229 = n228 + ((-n228 + -1 | ~n227) - ~n227);
        int n230 = ~(n227 - 1) + -1;
        int n231 = ~(n228 - 1) + -1;
        int n232 = -n229 + -1;
        int n233 = n232 + (n230 + ((-n230 + -1 | ~n231) - ~n231) & ~n232) - (-n229 + -1);
        int n234 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduB.const_PvJZmE62gMaDTwW;
        int n235 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk.const_AkaTg7oBOg1QEPe;
        int n236 = -n234 + -1;
        int n237 = n235 + ((-n235 + -1 | ~n234) - ~n234) - (n236 + (n235 & ~n236) - (-n234 + -1));
        int n238 = -n233 + -1;
        double motionZ = class_3532.method_15362((float)(yaw / Float.intBitsToFloat(n201 + ((-n201 + -1 | ~n197) - ~n197) - (n202 + (n201 & ~n202) - (-n197 + -1))) * Float.intBitsToFloat(n214 + ((-n214 + -1 | ~n212) - ~n212)))) * class_3532.method_15362((float)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_36455() / Float.intBitsToFloat(n225 + ((-n225 + -1 | ~n221) - ~n221) - (n226 + (n225 & ~n226) - (-n221 + -1))) * Float.intBitsToFloat(n237 + ((-n237 + -1 | ~n233) - ~n233) - (n238 + (n237 & ~n238) - (-n233 + -1))))) * maxDist;
        int n239 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK.const_2qSjolJpa7Rieao;
        int n240 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduq.const_pt45O5SAnJYei3L;
        int n241 = -n239 + -1;
        int n242 = n240 + ((-n240 + -1 | ~n239) - ~n239) - (n241 + (n240 & ~n241) - (-n239 + -1));
        int n243 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduO.const_JocvcjtHTTtWi8A ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsD.const_A2vwq2NWBWQRrws);
        int n244 = -n242 + -1;
        int n245 = n244 + (~n243 + 1 + -1 & ~n244) - (-n242 + -1);
        int n246 = -n243 + -1;
        int n247 = n246 + (~n242 + 1 + -1 & ~n246) - (-n243 + -1);
        float power = (float)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_6048() / Float.intBitsToFloat(n247 + ((-n247 + -1 | ~n245) - ~n245));
        int n248 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnj.const_tKO7WirL12QzpU8 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC.const_BD5jr4OLSw1JAiG);
        int n249 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtR.const_6igDx1UravO0Sp0;
        int n250 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnS.const_JQFQhbYPv7qT1ny;
        int n251 = n250 + ((-n250 + -1 | ~n249) - ~n249);
        int n252 = ~(n249 - 1) + -1;
        int n253 = ~(n250 - 1) + -1;
        int n254 = -n251 + -1;
        int n255 = n254 + (n252 + ((-n252 + -1 | ~n253) - ~n253) & ~n254) - (-n251 + -1);
        int n256 = -n248 + -1;
        int n257 = n256 + (~n255 + 1 + -1 & ~n256) - (-n248 + -1);
        int n258 = -n255 + -1;
        int n259 = n258 + (~n248 + 1 + -1 & ~n258) - (-n255 + -1);
        int n260 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtn.const_QL4z7ZmsFi43aiU;
        int n261 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdug.const_VjiWaeLFlB6iFFz;
        int n262 = -n260 + -1;
        int n263 = n262 + (~(n261 - 1) + -1 & ~n262) - (-n260 + -1);
        int n264 = -n261 + -1;
        int n265 = n264 + (~n260 + 1 + -1 & ~n264) - (-n261 + -1);
        int n266 = n265 + ((-n265 + -1 | ~n263) - ~n263);
        int n267 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq.const_EFQsz4CyqwLndAh;
        int n268 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdql.const_C03G3AbG9lSMejE;
        int n269 = -n267 + -1;
        int n270 = n268 + ((-n268 + -1 | ~n267) - ~n267) - (n269 + (n268 & ~n269) - (-n267 + -1));
        int n271 = -n266 + -1;
        power = (power * power + power * Float.intBitsToFloat(n259 + ((-n259 + -1 | ~n257) - ~n257))) / Float.intBitsToFloat(n270 + ((-n270 + -1 | ~n266) - ~n266) - (n271 + (n270 & ~n271) - (-n266 + -1)));
        int n272 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH.const_ieFABXzdGlIbMbX;
        int n273 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl.const_r8XsQQBmGyQArrn;
        int n274 = -n272 + -1;
        int n275 = n274 + (~(n273 - 1) + -1 & ~n274) - (-n272 + -1);
        int n276 = -n273 + -1;
        int n277 = n276 + (~(n272 - 1) + -1 & ~n276) - (-n273 + -1);
        int n278 = n277 + ((-n277 + -1 | ~n275) - ~n275);
        int n279 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvZ.const_leNJkjHu1L73ql4;
        int n280 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtc.const_4lBGq1U9JSSXhyA;
        int n281 = n280 + ((-n280 + -1 | ~n279) - ~n279);
        int n282 = ~(n279 - 1) + -1;
        int n283 = ~n280 + 1 + -1;
        int n284 = -n281 + -1;
        int n285 = n284 + (n282 + ((-n282 + -1 | ~n283) - ~n283) & ~n284) - (-n281 + -1);
        int n286 = -n278 + -1;
        int n287 = n286 + (~n285 + 1 + -1 & ~n286) - (-n278 + -1);
        int n288 = -n285 + -1;
        int n289 = n288 + (~n278 + 1 + -1 & ~n288) - (-n285 + -1);
        if (power > Float.intBitsToFloat(n289 + ((-n289 + -1 | ~n287) - ~n287))) {
            int n290 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxO.const_HnIRWeIOI8mO2Dh;
            int n291 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT.const_lYIsgG4dyQF9b3U;
            int n292 = -n290 + -1;
            int n293 = n291 + ((-n291 + -1 | ~n290) - ~n290) - (n292 + (n291 & ~n292) - (-n290 + -1));
            int n294 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnO.const_wrQ3STaxVnx3kVF;
            int n295 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT.const_nnS1vX6sv5WPLWT;
            int n296 = -n294 + -1;
            int n297 = n296 + (~n295 + 1 + -1 & ~n296) - (-n294 + -1);
            int n298 = -n295 + -1;
            int n299 = n298 + (~n294 + 1 + -1 & ~n298) - (-n295 + -1);
            int n300 = n299 + ((-n299 + -1 | ~n297) - ~n297);
            int n301 = -n293 + -1;
            int n302 = n301 + (~n300 + 1 + -1 & ~n301) - (-n293 + -1);
            int n303 = -n300 + -1;
            int n304 = n303 + (~n293 + 1 + -1 & ~n303) - (-n300 + -1);
            power = Float.intBitsToFloat(n304 + ((-n304 + -1 | ~n302) - ~n302));
        }
        float distance = class_3532.method_15355((float)((float)(motionX * motionX + motionY * motionY + motionZ * motionZ)));
        motionX /= (double)distance;
        motionY /= (double)distance;
        motionZ /= (double)distance;
        if (item instanceof class_1753) {
            int n305 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs.const_DIMwiuq6AtHTJbr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwC.const_Mfgfjo46duJm5zu);
            int n306 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxN.const_5BRgVYP3C0qqcgV;
            int n307 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxU.const_jNWgYikaN6CkMoD;
            int n308 = -n306 + -1;
            int n309 = n308 + (~n307 + 1 + -1 & ~n308) - (-n306 + -1);
            int n310 = -n307 + -1;
            int n311 = n310 + (~n306 + 1 + -1 & ~n310) - (-n307 + -1);
            int n312 = n311 + ((-n311 + -1 | ~n309) - ~n309);
            int n313 = -n305 + -1;
            f2 = power * Float.intBitsToFloat(n312 + ((-n312 + -1 | ~n305) - ~n305) - (n313 + (n312 & ~n313) - (-n305 + -1)));
        } else if (item instanceof class_1764) {
            int n314 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta.const_Be6aTblUPTEiRnS;
            int n315 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdql.const_p2lbt2mdvL01DQB;
            int n316 = n315 + ((-n315 + -1 | ~n314) - ~n314);
            int n317 = ~(n314 - 1) + -1;
            int n318 = ~n315 + 1 + -1;
            int n319 = -n316 + -1;
            int n320 = n319 + (n317 + ((-n317 + -1 | ~n318) - ~n318) & ~n319) - (-n316 + -1);
            int n321 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdub.const_9N6VAGvTQSteXN2;
            int n322 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduP.const_mgN9gcwayh5MZlG;
            int n323 = n322 + ((-n322 + -1 | ~n321) - ~n321);
            int n324 = ~n321 + 1 + -1;
            int n325 = ~(n322 - 1) + -1;
            int n326 = -n323 + -1;
            int n327 = n326 + (n324 + ((-n324 + -1 | ~n325) - ~n325) & ~n326) - (-n323 + -1);
            int n328 = -n320 + -1;
            int n329 = n328 + (~n327 + 1 + -1 & ~n328) - (-n320 + -1);
            int n330 = -n327 + -1;
            int n331 = n330 + (~n320 + 1 + -1 & ~n330) - (-n327 + -1);
            f2 = Float.intBitsToFloat(n331 + ((-n331 + -1 | ~n329) - ~n329));
        } else {
            int n332 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmd.const_QjWGYlhGqw8bVZu ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwK.const_1wia6ACXqVmjowj);
            int n333 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlD.const_SrbbXDQ6lLvrmR8 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpw.const_BUAt1SL2tejL79O);
            int n334 = -n332 + -1;
            int n335 = n334 + (~n333 + 1 + -1 & ~n334) - (-n332 + -1);
            int n336 = -n333 + -1;
            int n337 = n336 + (~(n332 - 1) + -1 & ~n336) - (-n333 + -1);
            f2 = Float.intBitsToFloat(n337 + ((-n337 + -1 | ~n335) - ~n335));
        }
        float pow = f2 * this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuX(item);
        motionX *= (double)pow;
        motionY *= (double)pow;
        motionZ *= (double)pow;
        motionX += \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_18798().method_10216();
        motionY += \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_18798().method_10214();
        motionZ += \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_18798().method_10215();
        int n338 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo.const_QfBV9CckvEqmYuV;
        int n339 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI.const_6dfxdlF3iaGn9Rj;
        int n340 = n339 + ((-n339 + -1 | ~n338) - ~n338);
        int n341 = ~n338 + 1 + -1;
        int n342 = ~n339 + 1 + -1;
        int n343 = -n340 + -1;
        int i2 = (int)((long)(n343 + (n341 + ((-n341 + -1 | ~n342) - ~n342) & ~n343) - (-n340 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdou.const_wbSlg0X9qw7A4ev ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl.const_6r1ogCclLgfaexX)));
        while (true) {
            class_3965 bhr;
            int n344 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlS.const_GQWhsaEeCNcnXvv ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtZ.const_oqPADnY43lKjOWW);
            int n345 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtq.const_8ZxVrSYd02T6Un1;
            int n346 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduH.const_8mVo6RwaLrmObjf;
            int n347 = n346 + ((-n346 + -1 | ~n345) - ~n345);
            int n348 = ~n345 + 1 + -1;
            int n349 = ~(n346 - 1) + -1;
            int n350 = -n347 + -1;
            int n351 = n350 + (n348 + ((-n348 + -1 | ~n349) - ~n349) & ~n350) - (-n347 + -1);
            int n352 = n351 + ((-n351 + -1 | ~n344) - ~n344);
            int n353 = ~(n344 - 1) + -1;
            int n354 = ~(n351 - 1) + -1;
            int n355 = -n352 + -1;
            if (i2 >= n355 + (n353 + ((-n353 + -1 | ~n354) - ~n354) & ~n355) - (-n352 + -1)) break;
            class_243 lastPos = new class_243(x2, y2, z2);
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1687.method_8320(new class_2338((int)(x2 += motionX), (int)(y2 += motionY), (int)(z2 += motionZ))).method_26204() == class_2246.field_10382) {
                motionX *= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI.const_BLq4gaAdqpLBil5 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT.const_twDkOSWIaNDVSg9 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnO.const_gGFA4DdOQ90AlC9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG.const_ybmBYdQSR0LplPF));
                motionY *= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvJ.const_Ak2wwmpRlnLvFVV ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdue.const_309DpFebvmPxCd3 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsR.const_TJBjFtGACgNTUnX ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo.const_gJRTDAkU1Adl6Pp));
                motionZ *= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS.const_oqDKEFDitHqJDFN ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdyf.const_4QjZGjqUJ1QDeX3 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoV.const_vBwaObIxIptvyjg ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvf.const_ComLYlS7dT7dT8K));
            } else {
                motionX *= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF.const_FYlEnL1teUwBFqG ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtP.const_xbOizZrIFjnFBpj ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt.const_7glAOBTQbgQWVwf ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqX.const_mtQBFN2SWPtPw3Y));
                motionY *= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdph.const_FDlGXjrYkBUj7Cf ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS.const_V2xSDeBdBjC2Nz1 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY.const_toMqlSzCYnOtjYl ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsr.const_ecOb6yzUJeVJU45));
                motionZ *= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV.const_JeByn3sQaQN4Fyw ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdty.const_4rKWllXgeOq9gRA ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpd.const_Wbn7IzJ5dSNUPiS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdyc.const_1xgQWTrDgGgRtnn));
            }
            motionY = item instanceof class_1753 ? (motionY -= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx.const_ONKmEmY69bF7Wol ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX.const_CVPDAO4myjGOvWS ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmB.const_TfVOg9bZg8x9IoI ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrm.const_dkN9nLwgcGaj1UQ))) : (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724.method_6047().method_7909() instanceof class_1764 ? (motionY -= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdso.const_Bplh69kC7eiPl1O ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduK.const_QBdqWjaO0Vq0qrJ ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta.const_mhdbSwv92XOVqAp ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF.const_nnXjNlxdLwVfQgK))) : (motionY -= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnh.const_7hbCtNX8993PQSQ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj.const_a0OG9eqhTwdauJL ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdur.const_gAUVA2g7yFnLTS0 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl.const_wDbeaUbfUFo3LTo))));
            class_243 pos = new class_243(x2, y2, z2);
            for (class_1297 ent : \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.THREAD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdsZ()) {
                if (ent instanceof class_1667 || ent.equals((Object)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724) || !ent.method_5829().method_994(new class_238(x2 - Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdns.const_Zeg3JdzTz7LTzYb ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt.const_UjSwIW5kjPg1VaA ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT.const_yjWweePW4hfVdQ7 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduk.const_rlrvOUrkY1vBWnI)), y2 - Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru.const_uLWilGcZy1Qg8n9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpc.const_9dwNNF76dVluVEe ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt.const_OB3DgYTxk3BLXO8 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp.const_etebV6lVUnigm9q)), z2 - Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc.const_pGOSdrLTtJmwQqe ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdom.const_2WAfe7ooL2kIJvD ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvt.const_F6WI1ATl12wg5Qg ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrd.const_YO3WHVCKm2x3FDq)), x2 + Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI.const_lqsADILJYr74ibi ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrF.const_dwAI6iHV0HvG6AJ ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM.const_7NvClSHcyW66yYI ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduZ.const_7TRiQ6wjVvO7OVG)), y2 + Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmf.const_Q43xcKtdDr96iL1 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq.const_tHSriR29uOVaE1z ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdot.const_xv1cMBTRP7jGRWl ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvM.const_C3F69x4ZGbLfOjd)), z2 + Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduR.const_aDNYmnhu2TCWMuE ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvm.const_4X7ngABHDayFzQK ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxB.const_9dDiKIyYVCclVHz ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf.const_1cBlyTQANQjTI1B))))) continue;
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjD(matrixStack, ent.method_5829(), this.hand.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB());
                break;
            }
            if ((bhr = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1687.method_17742(new class_3959(lastPos, pos, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.mc.field_1724))) != null && bhr.method_17783() == class_239.class_240.field_1332) {
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvk(matrixStack, new class_238(bhr.method_17777()), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvh(this).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB());
                break;
            }
            if (y2 <= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsE.const_eJyyIRapWWrliIu ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwo.const_7FDRVes9qaII9LK ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwQ.const_HgtvvrkVYUcplvY ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxU.const_zG3UlA9hChW2nlj))) break;
            if (motionX != Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwS.const_Gaq99L7IySJLad4 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwP.const_tcg9D4zba3BqejL ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwc.const_ZPfxry6Fb87674v ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv.const_jaTAdiEFVLe4PEi)) || motionY != Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_n6u66mXayAMl9wF ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsD.const_AnOiwFHQo7oSTGq ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW.const_GlrbwgWw9Fif7LT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtA.const_vJ4HORx1bjjaFny)) || motionZ != Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxG.const_r2jCAgTLGJu2gWo ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvs.const_atl3186AVVdQa0l ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdur.const_FalZVoI9DUGJdeo ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsH.const_DezpJc5SrUqlIYl))) {
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjJ(lastPos, pos, this.hand.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB());
            }
            ++i2;
        }
    }

    private boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuV(class_1792 item) {
        int n2;
        if (item instanceof class_1776 || item instanceof class_1835 || item instanceof class_1779 || item instanceof class_1823 || item instanceof class_1771 || item instanceof class_1828 || item instanceof class_1803) {
            int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnh.const_rWoRQRIbWNcd3S7 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoP.const_djzAyF7lYqmqIBK);
            int n4 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqN.const_Ab67baNWJ2ilYro;
            int n5 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvd.const_QW8HlnvKOT7QNYZ;
            int n6 = -n4 + -1;
            int n7 = n6 + (~n5 + 1 + -1 & ~n6) - (-n4 + -1);
            int n8 = -n5 + -1;
            int n9 = n8 + (~n4 + 1 + -1 & ~n8) - (-n5 + -1);
            int n10 = n9 + ((-n9 + -1 | ~n7) - ~n7);
            int n11 = -n3 + -1;
            int n12 = n11 + (~(n10 - 1) + -1 & ~n11) - (-n3 + -1);
            int n13 = -n10 + -1;
            int n14 = n13 + (~(n3 - 1) + -1 & ~n13) - (-n10 + -1);
            n2 = n14 + ((-n14 + -1 | ~n12) - ~n12);
        } else {
            int n15 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdur.const_pZ2Y0O7of6h7w1Z ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrH.const_oqA9SnqFplD9ccU);
            int n16 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW.const_xsU6FE4utQOAVFO ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtW.const_M7VU7nG2iO3a8bQ);
            int n17 = -n15 + -1;
            int n18 = n17 + (~n16 + 1 + -1 & ~n17) - (-n15 + -1);
            int n19 = -n16 + -1;
            int n20 = n19 + (~n15 + 1 + -1 & ~n19) - (-n16 + -1);
            n2 = n20 + ((-n20 + -1 | ~n18) - ~n18);
        }
        return n2 != 0;
    }

    private float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuW(class_1792 item) {
        float f2;
        if (item instanceof class_1753) {
            int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI.const_C6SVtTb0IANjnv2;
            int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN.const_tTl6t9oNUXyGZNy;
            int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
            int n5 = ~n2 + 1 + -1;
            int n6 = ~(n3 - 1) + -1;
            int n7 = -n4 + -1;
            int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
            int n9 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoF.const_KnthMZAmjXpjW2r ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_dWRslUlWPgOv5O0);
            int n10 = n9 + ((-n9 + -1 | ~n8) - ~n8);
            int n11 = ~n8 + 1 + -1;
            int n12 = ~n9 + 1 + -1;
            int n13 = -n10 + -1;
            f2 = Float.intBitsToFloat(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1));
        } else {
            int n14 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvq.const_RY5AbOevDImyN0o;
            int n15 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI.const_udeNN12DClu1Sk5;
            int n16 = -n14 + -1;
            int n17 = n16 + (~n15 + 1 + -1 & ~n16) - (-n14 + -1);
            int n18 = -n15 + -1;
            int n19 = n18 + (~n14 + 1 + -1 & ~n18) - (-n15 + -1);
            int n20 = n19 + ((-n19 + -1 | ~n17) - ~n17);
            int n21 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW.const_teueT5B4Ta678j1 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqz.const_nmvtwbtK30rIA1N);
            int n22 = -n20 + -1;
            int n23 = n22 + (~(n21 - 1) + -1 & ~n22) - (-n20 + -1);
            int n24 = -n21 + -1;
            int n25 = n24 + (~(n20 - 1) + -1 & ~n24) - (-n21 + -1);
            f2 = Float.intBitsToFloat(n25 + ((-n25 + -1 | ~n23) - ~n23));
        }
        return f2;
    }

    private float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuX(class_1792 item) {
        if (item instanceof class_1828 || item instanceof class_1803) {
            int n2 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduq.const_HZK4cmrGG90mt4v ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxc.const_ycSWJacw9teJ2in);
            int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdti.const_7AgOWQb8Nz2vd6v;
            int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsF.const_JSONygwErDrMeYY;
            int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
            int n6 = ~n3 + 1 + -1;
            int n7 = ~(n4 - 1) + -1;
            int n8 = -n5 + -1;
            int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
            int n10 = -n2 + -1;
            return Float.intBitsToFloat(n9 + ((-n9 + -1 | ~n2) - ~n2) - (n10 + (n9 & ~n10) - (-n2 + -1)));
        }
        if (item instanceof class_1779) {
            int n11 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmX.const_DHpy5hZKFkXW18r ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwP.const_j4Fn1bYrDoUSJkx);
            int n12 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM.const_iV9GWlJTepWVbS0 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtX.const_LFdgpQkNhMqG1GV);
            int n13 = -n11 + -1;
            return Float.intBitsToFloat(n12 + ((-n12 + -1 | ~n11) - ~n11) - (n13 + (n12 & ~n13) - (-n11 + -1)));
        }
        if (item instanceof class_1835) {
            int n14 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtU.const_qbJQu3vGXbyZgUJ;
            int n15 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpH.const_6TTcdYAvt79VgIk;
            int n16 = -n14 + -1;
            int n17 = n15 + ((-n15 + -1 | ~n14) - ~n14) - (n16 + (n15 & ~n16) - (-n14 + -1));
            int n18 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf.const_ThJ7ddGyjadMbj8;
            int n19 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT.const_1LgkntACd0IqQ33;
            int n20 = -n18 + -1;
            int n21 = n20 + (~n19 + 1 + -1 & ~n20) - (-n18 + -1);
            int n22 = -n19 + -1;
            int n23 = n22 + (~(n18 - 1) + -1 & ~n22) - (-n19 + -1);
            int n24 = n23 + ((-n23 + -1 | ~n21) - ~n21);
            int n25 = n24 + ((-n24 + -1 | ~n17) - ~n17);
            int n26 = ~(n17 - 1) + -1;
            int n27 = ~(n24 - 1) + -1;
            int n28 = -n25 + -1;
            return Float.intBitsToFloat(n28 + (n26 + ((-n26 + -1 | ~n27) - ~n27) & ~n28) - (-n25 + -1));
        }
        int n29 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvh.const_4NKrtiISBZ1rYqd ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvo.const_k55FcNTQgvAdOqe);
        int n30 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwC.const_nHL6K3JXjvDO936;
        int n31 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdti.const_1WgNBI9r9tlPYAT;
        int n32 = -n30 + -1;
        int n33 = n32 + (~(n31 - 1) + -1 & ~n32) - (-n30 + -1);
        int n34 = -n31 + -1;
        int n35 = n34 + (~(n30 - 1) + -1 & ~n34) - (-n31 + -1);
        int n36 = n35 + ((-n35 + -1 | ~n33) - ~n33);
        int n37 = n36 + ((-n36 + -1 | ~n29) - ~n29);
        int n38 = ~(n29 - 1) + -1;
        int n39 = ~n36 + 1 + -1;
        int n40 = -n37 + -1;
        return Float.intBitsToFloat(n40 + (n38 + ((-n38 + -1 | ~n39) - ~n39) & ~n40) - (-n37 + -1));
    }

    private int \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuY(class_1792 item) {
        if (item instanceof class_1828 || item instanceof class_1803 || item instanceof class_1779) {
            int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpt.const_FbpwSBK5wIek1KC;
            int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmn.const_Q1SOZLqVeiQ62jL;
            int n4 = -n2 + -1;
            return (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS.const_TI7baS4jwQ2VOjA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_YV2NQhJuQivOXIs)) ^ (long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))));
        }
        int n5 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC.const_TybOC9C2Cpy1daY ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvT.const_evjHHH5OCAqQF2L);
        int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdud.const_q2gd1QayWArIY7O;
        int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvG.const_dElISUl2DrojjUo;
        int n8 = -n6 + -1;
        int n9 = n7 + ((-n7 + -1 | ~n6) - ~n6) - (n8 + (n7 & ~n8) - (-n6 + -1));
        int n10 = -n5 + -1;
        return n9 + ((-n9 + -1 | ~n5) - ~n5) - (n10 + (n9 & ~n10) - (-n5 + -1));
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuZ(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN.const_gjW2grA8U6AnUW9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdus.const_8wtrkrZs6QhKVjn);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ.const_NE7ESfLrQdQz7SL;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdma.const_gDnoDvpeXHZx2iO;
        int n5 = -n3 + -1;
        int n6 = n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1));
        int n7 = -n2 + -1;
        int n8 = n6 + ((-n6 + -1 | ~n2) - ~n2) - (n7 + (n6 & ~n7) - (-n2 + -1));
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduu.const_GN18jTNSCo6XERa ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs.const_plYrGXvFhkDGV91)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_HCOYL2cS7nfLgyQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxa.const_072NKpjJ8DDDakj)));
            int n10 = n9 + ((-n9 + -1 | ~c2) - ~c2);
            int n11 = ~c2 + 1 + -1;
            int n12 = ~n9 + 1 + -1;
            int n13 = -n10 + -1;
            stringBuilder.append((char)(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1)));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbva(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon.const_jYh8tMnTpSWGyvv ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsD.const_osWdR6SDGAUH03Y);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG.const_c2vbV3YdgbRJQaf ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyb.const_nVnfnITbj7eiJo3);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO.const_gqrzdRsYW3Qvd9z ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdni.const_WoVLOVGSaDn1eG2);
            int n10 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnH.const_k0IHcaNb2rtztSp ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvf.const_51QCv7RoDx2BIJd);
            int n11 = -n9 + -1;
            int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
            int n13 = -c2 + -1;
            stringBuilder.append((char)(n12 + ((-n12 + -1 | ~c2) - ~c2) - (n13 + (n12 & ~n13) - (-c2 + -1))));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvb(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD.const_wTvAhtpG8d5Vgli ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwU.const_bGqnFz9MYza9BPT);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmp.const_YRzimqT3Xh8wBd6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvx.const_QTumW44JuvrGFZt);
        int n4 = -n2 + -1;
        int n5 = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru.const_vOgKqDOfvnooPJo;
            int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdop.const_7vW5mMeGQcSe6lm;
            int n8 = -n6 + -1;
            int n9 = n8 + (~(n7 - 1) + -1 & ~n8) - (-n6 + -1);
            int n10 = -n7 + -1;
            int n11 = n10 + (~n6 + 1 + -1 & ~n10) - (-n7 + -1);
            int n12 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqA.const_3jawVdPARnGBLSB;
            int n13 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrx.const_wid9ZMz9iOc3OXu;
            int n14 = n13 + ((-n13 + -1 | ~n12) - ~n12);
            int n15 = ~(n12 - 1) + -1;
            int n16 = ~(n13 - 1) + -1;
            int n17 = -n14 + -1;
            int n18 = (int)((long)(n11 + ((-n11 + -1 | ~n9) - ~n9)) ^ (long)(n17 + (n15 + ((-n15 + -1 | ~n16) - ~n16) & ~n17) - (-n14 + -1)));
            int n19 = -c2 + -1;
            int n20 = n19 + (~n18 + 1 + -1 & ~n19) - (-c2 + -1);
            int n21 = -n18 + -1;
            int n22 = n21 + (~(c2 - '\u0001') + -1 & ~n21) - (-n18 + -1);
            stringBuilder.append((char)(n22 + ((-n22 + -1 | ~n20) - ~n20)));
            ++n5;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvc(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux.const_sAiLlaR7Zb7gbc4 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsF.const_uBqrcKjhrja4VqA);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvh.const_gKmyx5nwo3gqVLv ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpV.const_iBBMYnvgHhrXQqL);
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
        int n8 = n7 + ((-n7 + -1 | ~n5) - ~n5);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx.const_IJFFWDk1YNHShFW;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdms.const_fKJSqvI7rcpGVt7;
            int n11 = -n9 + -1;
            int n12 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtN.const_O7TdxlqsYaAIzyj ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_uiC6JIzoJRBoJQ4)) ^ (long)(n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1))));
            int n13 = -c2 + -1;
            stringBuilder.append((char)(n12 + ((-n12 + -1 | ~c2) - ~c2) - (n13 + (n12 & ~n13) - (-c2 + -1))));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvd(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO.const_z82dCrTXm7DeOx6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmm.const_nAbnya2jASl4sWc)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqH.const_jB9y7iweDdgdcIA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr.const_vC91r41qdJvk5Qv)));
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl.const_LJuBJoSOsvfaDrB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoa.const_OagSSVXqNN97iXn);
            int n4 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnx.const_NRBzDvdgo9grgCC;
            int n5 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxK.const_ImtFQ3RuroTrEkf;
            int n6 = -n4 + -1;
            int n7 = n6 + (~n5 + 1 + -1 & ~n6) - (-n4 + -1);
            int n8 = -n5 + -1;
            int n9 = n8 + (~(n4 - 1) + -1 & ~n8) - (-n5 + -1);
            int n10 = n9 + ((-n9 + -1 | ~n7) - ~n7);
            int n11 = -n3 + -1;
            int n12 = n11 + (~(n10 - 1) + -1 & ~n11) - (-n3 + -1);
            int n13 = -n10 + -1;
            int n14 = n13 + (~n3 + 1 + -1 & ~n13) - (-n10 + -1);
            int n15 = n14 + ((-n14 + -1 | ~n12) - ~n12);
            int n16 = n15 + ((-n15 + -1 | ~c2) - ~c2);
            int n17 = ~c2 + 1 + -1;
            int n18 = ~n15 + 1 + -1;
            int n19 = -n16 + -1;
            stringBuilder.append((char)(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1)));
            ++n2;
        }
        return stringBuilder.toString();
    }

    public static boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbve(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdig \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig2.booleanValue;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT2.arrow;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT2.xp;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT2.hand;
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvi(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvd(string);
    }

    private static boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT2, class_1792 class_17922) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhT2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbuV(class_17922);
    }

    private static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbvk(class_4587 class_45872, class_238 class_2383, Color color) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbA.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjD(class_45872, class_2383, color);
    }
}

