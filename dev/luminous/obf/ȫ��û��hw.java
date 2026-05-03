/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq
 *  net.minecraft.class_1297
 *  net.minecraft.class_1308
 *  net.minecraft.class_1429
 *  net.minecraft.class_1511
 *  net.minecraft.class_1621
 *  net.minecraft.class_1646
 *  net.minecraft.class_1657
 *  net.minecraft.class_3989
 */
package dev.luminous.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdig;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdii;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdme;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdna;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdne;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdni;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdns;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdot;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdou;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdow;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdph;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdps;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdql;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdri;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdse;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdso;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdua;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdue;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdug;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdum;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdun;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdup;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdus;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdut;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdva;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdye;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyf;
import java.awt.Color;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1429;
import net.minecraft.class_1511;
import net.minecraft.class_1621;
import net.minecraft.class_1646;
import net.minecraft.class_1657;
import net.minecraft.class_3989;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffddq {
    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw INSTANCE;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif crystal;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif custom;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif depth;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif chamsTexture;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig fill;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig line;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig core;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig outerFrame;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig innerFrame;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif glint;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif texture;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif spinSync;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii scale;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii spinValue;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii bounceHeight;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii floatValue;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii floatOffset;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif throughWall;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif Crystals;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif Players;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif Mobs;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif Animals;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif Villagers;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif Slimes;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig hand;
    public int age;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw() {
        super(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtt.const_tgZvzUzoi17E3n0))))), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddp.Render);
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrd.const_zHs1iYGvhSnOKSG;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdyf.const_wDyGIT22rfwqlF4;
        int n4 = -n2 + -1;
        this.crystal = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpE.const_F2DALDrsnBXOum1))))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwy.const_RdEDOZ4yuIBO5VF ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdph.const_lwavnDG81I3bKpq)) ^ (long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxx());
        int n5 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw.const_iM1R9H9DGUIT2jL;
        int n6 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxd.const_DnC15AI4MhBLgjl;
        int n7 = n6 + ((-n6 + -1 | ~n5) - ~n5);
        int n8 = ~n5 + 1 + -1;
        int n9 = ~n6 + 1 + -1;
        int n10 = -n7 + -1;
        this.custom = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxY.const_3VAYlWKQLylTNNg))))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl.const_iNXwoSejeF2ln1F ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqB.const_yNg9y5ibxXmi90x)) ^ (long)(n10 + (n8 + ((-n8 + -1 | ~n9) - ~n9) & ~n10) - (-n7 + -1))), this.crystal::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxx());
        int n11 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq.const_4RfjOFOerT9Sij9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwn.const_DCWExF9isON7yoJ);
        int n12 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT.const_oJ7ApxgzgrQ9Z5Z;
        int n13 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg.const_bimSqA1Beioe29T;
        int n14 = -n12 + -1;
        int n15 = n13 + ((-n13 + -1 | ~n12) - ~n12) - (n14 + (n13 & ~n14) - (-n12 + -1));
        int n16 = -n11 + -1;
        this.depth = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtK.const_eJtY4Y1KZa17P6m))))), n15 + ((-n15 + -1 | ~n11) - ~n11) - (n16 + (n15 & ~n16) - (-n11 + -1)), () -> {
            int n2;
            if (this.crystal.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu() && this.custom.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu()) {
                int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwS.const_r4vOJewDSgvcQaB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwj.const_CD69UVPfzTZzVJ1);
                int n4 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp.const_8oIPv1M6fg4L2ZY;
                int n5 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmI.const_vDoQirYlEViKVGN;
                int n6 = -n4 + -1;
                int n7 = n6 + (~(n5 - 1) + -1 & ~n6) - (-n4 + -1);
                int n8 = -n5 + -1;
                int n9 = n8 + (~(n4 - 1) + -1 & ~n8) - (-n5 + -1);
                int n10 = n9 + ((-n9 + -1 | ~n7) - ~n7);
                int n11 = -n3 + -1;
                n2 = n10 + ((-n10 + -1 | ~n3) - ~n3) - (n11 + (n10 & ~n11) - (-n3 + -1));
            } else {
                n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ.const_EGexAjt2zrAihqM ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD.const_B1Ba482EII6b43M)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr.const_dwXlTst6fxjrIWw ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmD.const_oFedx8VxNtfHR2J)));
            }
            return n2 != 0;
        }));
        int n17 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlQ.const_4drITGQ4Yn9Wgid;
        int n18 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnx.const_CtrbLtpTWlOMNxD;
        int n19 = -n17 + -1;
        int n20 = n19 + (~n18 + 1 + -1 & ~n19) - (-n17 + -1);
        int n21 = -n18 + -1;
        int n22 = n21 + (~(n17 - 1) + -1 & ~n21) - (-n18 + -1);
        this.chamsTexture = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv.const_NSQATdjG44lY62V))))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf.const_BLgd8StDz2eiFl9 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnL.const_5tedo6t75t6ytvF)) ^ (long)(n22 + ((-n22 + -1 | ~n20) - ~n20))), () -> {
            int n2;
            if (this.crystal.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu() && this.custom.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu()) {
                int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwh.const_JFNWiCYrBhL8IiK;
                n2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM.const_Gna12YUBdh14mby;
                n2 = n2 + ((-n2 + -1 | ~n3) - ~n3);
                n2 = ~(n3 - 1) + -1;
                n2 = ~(n4 - 1) + -1;
                n2 = -n5 + -1;
                n2 = (int)((long)(n2 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n2) - (-n5 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr.const_QwEYaSpcI2LsOIp ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrk.const_ovL14ItQrtbLi9i)));
            } else {
                int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdne.const_7ae3FIrqRmJooTl ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxW.const_1EMjYnqYiVBg98X);
                n2 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI.const_n6mii121gJQIkCT ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdow.const_2nDzBrHxexWJdwG);
                n2 = -n9 + -1;
                n2 = n2 + (~n10 + 1 + -1 & ~n2) - (-n9 + -1);
                n2 = -n10 + -1;
                n2 = n2 + (~n9 + 1 + -1 & ~n2) - (-n10 + -1);
                n2 = n2 + ((-n2 + -1 | ~n12) - ~n12);
            }
            return n2 != 0;
        }));
        int n23 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtt.const_FJyWB4ElD1CONAr;
        int n24 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN.const_7jZo3WtmJ8vxAN9;
        int n25 = -n23 + -1;
        int n26 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqU.const_n1TtkmWGcYsmgTi;
        int n27 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdna.const_9YyJ2g7rg04ysLT;
        int n28 = -n26 + -1;
        int n29 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqU.const_NBUoo4SrjXDTyZF ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk.const_WJVtBa6JqrlWkbL);
        int n30 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlF.const_JaBdDovSbzRgMA9 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvm.const_Fql0DDjygblS7fK);
        int n31 = -n29 + -1;
        int n32 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsQ.const_L1q1vv4LbVhyIPo;
        int n33 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqg.const_FqI8FFdgr14qVVc;
        int n34 = n33 + ((-n33 + -1 | ~n32) - ~n32);
        int n35 = ~n32 + 1 + -1;
        int n36 = ~(n33 - 1) + -1;
        int n37 = -n34 + -1;
        int n38 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmI.const_37V20UMBGlonZnT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI.const_tOIeqV4SnABDsgO);
        int n39 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtN.const_IbM3llypB97rJjz;
        int n40 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdni.const_lOAAgvE6GMUwa7j;
        int n41 = n40 + ((-n40 + -1 | ~n39) - ~n39);
        int n42 = ~n39 + 1 + -1;
        int n43 = ~n40 + 1 + -1;
        int n44 = -n41 + -1;
        int n45 = n44 + (n42 + ((-n42 + -1 | ~n43) - ~n43) & ~n44) - (-n41 + -1);
        int n46 = n45 + ((-n45 + -1 | ~n38) - ~n38);
        int n47 = ~(n38 - 1) + -1;
        int n48 = ~(n45 - 1) + -1;
        int n49 = -n46 + -1;
        this.fill = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbof(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvu.const_1BjIKnXmeUJQ2eI))))), new Color((int)((long)(n24 + ((-n24 + -1 | ~n23) - ~n23) - (n25 + (n24 & ~n25) - (-n23 + -1))) ^ (long)(n27 + ((-n27 + -1 | ~n26) - ~n26) - (n28 + (n27 & ~n28) - (-n26 + -1)))), n30 + ((-n30 + -1 | ~n29) - ~n29) - (n31 + (n30 & ~n31) - (-n29 + -1)), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsP.const_tanqerxLr2Gvyeo ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV.const_qz41Iv1AslnFyFa)) ^ (long)(n37 + (n35 + ((-n35 + -1 | ~n36) - ~n36) & ~n37) - (-n34 + -1))), n49 + (n47 + ((-n47 + -1 | ~n48) - ~n48) & ~n49) - (-n46 + -1)), () -> {
            int n2;
            if (this.crystal.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu() && this.custom.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu()) {
                int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqJ.const_AXXuWcP47SN0wN9;
                n2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrm.const_6Z1yNdVdZB5l95M;
                n2 = -n3 + -1;
                n2 = n2 + (~(n4 - 1) + -1 & ~n2) - (-n3 + -1);
                n2 = -n4 + -1;
                n2 = n2 + (~n3 + 1 + -1 & ~n2) - (-n4 + -1);
                n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI.const_x8KyWGE7IT6uoHL ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtc.const_I1FopOmHYjyjb1e)) ^ (long)(n2 + ((-n2 + -1 | ~n6) - ~n6)));
            } else {
                int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG.const_0EBoq4jPJDSo3qq ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvg.const_yrWlxkofa7BwiBe);
                n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru.const_7Dt8AavjPyvrnrD;
                n2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq.const_j7dpLTfLLbOkwte;
                n2 = -n10 + -1;
                n2 = n11 + ((-n11 + -1 | ~n10) - ~n10) - (n2 + (n11 & ~n2) - (-n10 + -1));
                n2 = -n9 + -1;
                n2 = n13 + ((-n13 + -1 | ~n9) - ~n9) - (n2 + (n13 & ~n2) - (-n9 + -1));
            }
            return n2 != 0;
        }).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF((boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsU.const_M7T2vI2jj4YBaa7 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxm.const_De2KIqFGeErJDJL)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqU.const_Y6RdVFLLxxa620G ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxa.const_lt8jcn1OC7fblvj)))));
        int n50 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrE.const_NQhUTarY5TvO9M6 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_xE6iK4CNqUDTljj);
        int n51 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrP.const_zvitx92V6vWzRtD ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo.const_FlpFUIYogtqvZGY);
        int n52 = n51 + ((-n51 + -1 | ~n50) - ~n50);
        int n53 = ~(n50 - 1) + -1;
        int n54 = ~(n51 - 1) + -1;
        int n55 = -n52 + -1;
        int n56 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduD.const_yRT2woMCem7CB3N;
        int n57 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduR.const_DumFFdsInrvTcJv;
        int n58 = -n56 + -1;
        int n59 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC.const_lrNWNBIlP6TELPj;
        int n60 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsQ.const_o210ZEo92FMhwSP;
        int n61 = n60 + ((-n60 + -1 | ~n59) - ~n59);
        int n62 = ~(n59 - 1) + -1;
        int n63 = ~(n60 - 1) + -1;
        int n64 = -n61 + -1;
        int n65 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdup.const_JtIYD6T2Vd7qAWO;
        int n66 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR.const_H0oFrZLnKayFDuh;
        int n67 = n66 + ((-n66 + -1 | ~n65) - ~n65);
        int n68 = ~n65 + 1 + -1;
        int n69 = ~n66 + 1 + -1;
        int n70 = -n67 + -1;
        int n71 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlM.const_yZFTSteTdxTrKou ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsR.const_ALYBI7NUlJbqv6f);
        int n72 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoq.const_SyVohQ8OiSqGOIV ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdme.const_Fgj2lcjYmNjS91s);
        int n73 = -n71 + -1;
        int n74 = n73 + (~n72 + 1 + -1 & ~n73) - (-n71 + -1);
        int n75 = -n72 + -1;
        int n76 = n75 + (~(n71 - 1) + -1 & ~n75) - (-n72 + -1);
        int n77 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduc.const_UIm1UsUMmLZe14Y ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmj.const_gB2d6iahhg6NJcn);
        int n78 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdug.const_CaylwmQLj8T4gej;
        int n79 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnw.const_t8aoOlQevpOo9p4;
        int n80 = n79 + ((-n79 + -1 | ~n78) - ~n78);
        int n81 = ~(n78 - 1) + -1;
        int n82 = ~n79 + 1 + -1;
        int n83 = -n80 + -1;
        int n84 = n83 + (n81 + ((-n81 + -1 | ~n82) - ~n82) & ~n83) - (-n80 + -1);
        int n85 = n84 + ((-n84 + -1 | ~n77) - ~n77);
        int n86 = ~(n77 - 1) + -1;
        int n87 = ~n84 + 1 + -1;
        int n88 = -n85 + -1;
        this.line = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqQ.const_tDDDOoYRyM79Fhi))))), new Color(n55 + (n53 + ((-n53 + -1 | ~n54) - ~n54) & ~n55) - (-n52 + -1), (int)((long)(n57 + ((-n57 + -1 | ~n56) - ~n56) - (n58 + (n57 & ~n58) - (-n56 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ.const_vJg8ac7qyd5Rtww ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ.const_L6QD4TrE9XN60Xq))), (int)((long)(n64 + (n62 + ((-n62 + -1 | ~n63) - ~n63) & ~n64) - (-n61 + -1)) ^ (long)(n70 + (n68 + ((-n68 + -1 | ~n69) - ~n69) & ~n70) - (-n67 + -1))), n76 + ((-n76 + -1 | ~n74) - ~n74)), () -> {
            int n2;
            if (this.crystal.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu() && this.custom.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu()) {
                int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoW.const_guWxlFrVyqSrq4m ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmX.const_GTwqQhpNHWl0y9l);
                int n4 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW.const_Kb07pIjUnGG6Tuu;
                int n5 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmI.const_gYim7G24gDT8Vof;
                int n6 = n5 + ((-n5 + -1 | ~n4) - ~n4);
                int n7 = ~n4 + 1 + -1;
                int n8 = ~(n5 - 1) + -1;
                int n9 = -n6 + -1;
                int n10 = n9 + (n7 + ((-n7 + -1 | ~n8) - ~n8) & ~n9) - (-n6 + -1);
                int n11 = -n3 + -1;
                n2 = n10 + ((-n10 + -1 | ~n3) - ~n3) - (n11 + (n10 & ~n11) - (-n3 + -1));
            } else {
                n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduw.const_28GNnq9VWNt8rY4 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG.const_mEBnr37jOEyY2GB)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg.const_AFAWOEKjiaJy4L7 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom.const_bcrD4vP06hrLvla)));
            }
            return n2 != 0;
        }).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(n88 + (n86 + ((-n86 + -1 | ~n87) - ~n87) & ~n88) - (-n85 + -1)));
        int n89 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxw.const_GW2vlottwLxtddn ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqd.const_3Fji16p3roiHFLc);
        int n90 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp.const_BVYQvv7owaC6O0l;
        int n91 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmx.const_VRuF25FAc6wHyHy;
        int n92 = -n90 + -1;
        int n93 = n92 + (~(n91 - 1) + -1 & ~n92) - (-n90 + -1);
        int n94 = -n91 + -1;
        int n95 = n94 + (~(n90 - 1) + -1 & ~n94) - (-n91 + -1);
        int n96 = n95 + ((-n95 + -1 | ~n93) - ~n93);
        int n97 = n96 + ((-n96 + -1 | ~n89) - ~n89);
        int n98 = ~(n89 - 1) + -1;
        int n99 = ~n96 + 1 + -1;
        int n100 = -n97 + -1;
        int n101 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwU.const_wsn5cjNA729Mld3 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR.const_tm45SaTYaSjWRym);
        int n102 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg.const_ya7ZAnUgxKD4jkW ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj.const_eNTwLrsQnvoUrJz);
        int n103 = n102 + ((-n102 + -1 | ~n101) - ~n101);
        int n104 = ~(n101 - 1) + -1;
        int n105 = ~n102 + 1 + -1;
        int n106 = -n103 + -1;
        int n107 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp.const_aIbBvNENFJOsV4E ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxw.const_jRXN1g9zBAovAhL);
        int n108 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsz.const_6vcoI1TcQv2A4B6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnT.const_b21R71nrlh0srqa);
        int n109 = -n107 + -1;
        int n110 = n109 + (~n108 + 1 + -1 & ~n109) - (-n107 + -1);
        int n111 = -n108 + -1;
        int n112 = n111 + (~(n107 - 1) + -1 & ~n111) - (-n108 + -1);
        int n113 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg.const_I6qxu0qkWE2hQ9D ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnH.const_4ejnnOhSbNIGkto);
        int n114 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdum.const_bhcyYG2yV45N58F ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduR.const_9z7n2DF6j36IfWN);
        int n115 = n114 + ((-n114 + -1 | ~n113) - ~n113);
        int n116 = ~n113 + 1 + -1;
        int n117 = ~(n114 - 1) + -1;
        int n118 = -n115 + -1;
        int n119 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwB.const_0kn97QgWL8fayQy ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqx.const_GS1Y8imVncUZRGG);
        int n120 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduJ.const_dHbBGGayebozWFp ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrX.const_TjSSSWob9v7YJtY);
        int n121 = -n119 + -1;
        int n122 = n121 + (~n120 + 1 + -1 & ~n121) - (-n119 + -1);
        int n123 = -n120 + -1;
        int n124 = n123 + (~(n119 - 1) + -1 & ~n123) - (-n120 + -1);
        this.core = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbog(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdri.const_btEPPhAGjTcaVWb))))), new Color(n100 + (n98 + ((-n98 + -1 | ~n99) - ~n99) & ~n100) - (-n97 + -1), n106 + (n104 + ((-n104 + -1 | ~n105) - ~n105) & ~n106) - (-n103 + -1), n112 + ((-n112 + -1 | ~n110) - ~n110), n118 + (n116 + ((-n116 + -1 | ~n117) - ~n117) & ~n118) - (-n115 + -1)), this.crystal::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(n124 + ((-n124 + -1 | ~n122) - ~n122)));
        int n125 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwR.const_2G8lsMB9ASs7IF5 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsm.const_VzuedD84Qcb92c8);
        int n126 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwW.const_9L9ncqCl3Oa9jFN ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD.const_p2DHbn6yGA0lpeZ);
        int n127 = -n125 + -1;
        int n128 = n127 + (~(n126 - 1) + -1 & ~n127) - (-n125 + -1);
        int n129 = -n126 + -1;
        int n130 = n129 + (~(n125 - 1) + -1 & ~n129) - (-n126 + -1);
        int n131 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_64D8g72KdkGoYmG ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqb.const_OxaHIctw6IWitI1);
        int n132 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF.const_JEgLKFblPeeEIFJ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlS.const_3mmHAqLnnX9v1tK);
        int n133 = -n131 + -1;
        int n134 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnh.const_euGYBDeMBrgWDqr ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ.const_JVbvxStH4ROOcyM);
        int n135 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnU.const_FwBBHggrkLTwyFr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk.const_8ueWOjqL0uZYOg8);
        int n136 = -n134 + -1;
        int n137 = n136 + (~(n135 - 1) + -1 & ~n136) - (-n134 + -1);
        int n138 = -n135 + -1;
        int n139 = n138 + (~(n134 - 1) + -1 & ~n138) - (-n135 + -1);
        int n140 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwG.const_Oy1TjOVB9FFGP9n;
        int n141 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqh.const_FYvr18O2AAgbKIX;
        int n142 = -n140 + -1;
        int n143 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpF.const_QSiuogSF5uoI02j ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdme.const_jTvtj9VC7vWBPQO);
        int n144 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtP.const_tDWzlNoq1zZ42ir ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrm.const_QKkct96rGv8GwWc);
        int n145 = n144 + ((-n144 + -1 | ~n143) - ~n143);
        int n146 = ~n143 + 1 + -1;
        int n147 = ~(n144 - 1) + -1;
        int n148 = -n145 + -1;
        this.outerFrame = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm.const_fUh7akDeoHLBY1o))))), new Color(n130 + ((-n130 + -1 | ~n128) - ~n128), n132 + ((-n132 + -1 | ~n131) - ~n131) - (n133 + (n132 & ~n133) - (-n131 + -1)), n139 + ((-n139 + -1 | ~n137) - ~n137), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxg.const_2jYcJNdmq76654P ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnd.const_z1IZByb6Dqg8Pgc)) ^ (long)(n141 + ((-n141 + -1 | ~n140) - ~n140) - (n142 + (n141 & ~n142) - (-n140 + -1))))), this.crystal::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(n148 + (n146 + ((-n146 + -1 | ~n147) - ~n147) & ~n148) - (-n145 + -1)));
        int n149 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwL.const_nlwFeTXDFNXJPMD ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA.const_pnpj22TRsMLaeJB);
        int n150 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvs.const_GbWy2BGrmGqIDrr;
        int n151 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxz.const_oT7LhQIvJEUaDl4;
        int n152 = n151 + ((-n151 + -1 | ~n150) - ~n150);
        int n153 = ~(n150 - 1) + -1;
        int n154 = ~(n151 - 1) + -1;
        int n155 = -n152 + -1;
        int n156 = n155 + (n153 + ((-n153 + -1 | ~n154) - ~n154) & ~n155) - (-n152 + -1);
        int n157 = -n149 + -1;
        int n158 = n157 + (~n156 + 1 + -1 & ~n157) - (-n149 + -1);
        int n159 = -n156 + -1;
        int n160 = n159 + (~(n149 - 1) + -1 & ~n159) - (-n156 + -1);
        int n161 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT.const_snBnLCaVErXOLpt ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoh.const_kWkjVjFS1GIHban);
        int n162 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdus.const_P1LJaJ5NluSqeAF;
        int n163 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmk.const_qig0MA8dDJ2QlC3;
        int n164 = n163 + ((-n163 + -1 | ~n162) - ~n162);
        int n165 = ~n162 + 1 + -1;
        int n166 = ~(n163 - 1) + -1;
        int n167 = -n164 + -1;
        int n168 = n167 + (n165 + ((-n165 + -1 | ~n166) - ~n166) & ~n167) - (-n164 + -1);
        int n169 = n168 + ((-n168 + -1 | ~n161) - ~n161);
        int n170 = ~(n161 - 1) + -1;
        int n171 = ~n168 + 1 + -1;
        int n172 = -n169 + -1;
        int n173 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrB.const_b5FLxPvcZFaxeCr;
        int n174 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduf.const_l7D63BZSAzolIdG;
        int n175 = -n173 + -1;
        int n176 = n175 + (~n174 + 1 + -1 & ~n175) - (-n173 + -1);
        int n177 = -n174 + -1;
        int n178 = n177 + (~(n173 - 1) + -1 & ~n177) - (-n174 + -1);
        int n179 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi.const_OVIR0QgXibPammb ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvX.const_ZVILsD2IBLDPyX4);
        int n180 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdua.const_TfQdhzw7y2aG2o9;
        int n181 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnb.const_noBAVmtbAcwwEiy;
        int n182 = n181 + ((-n181 + -1 | ~n180) - ~n180);
        int n183 = ~(n180 - 1) + -1;
        int n184 = ~n181 + 1 + -1;
        int n185 = -n182 + -1;
        int n186 = n185 + (n183 + ((-n183 + -1 | ~n184) - ~n184) & ~n185) - (-n182 + -1);
        int n187 = -n179 + -1;
        int n188 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpV.const_SVpTlCiJuBdrL32;
        int n189 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxR.const_EUyjh9xSohWRUD2;
        int n190 = -n188 + -1;
        int n191 = n190 + (~(n189 - 1) + -1 & ~n190) - (-n188 + -1);
        int n192 = -n189 + -1;
        int n193 = n192 + (~(n188 - 1) + -1 & ~n192) - (-n189 + -1);
        this.innerFrame = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmU.const_frDmJwolyh6zG2e))))), new Color(n160 + ((-n160 + -1 | ~n158) - ~n158), n172 + (n170 + ((-n170 + -1 | ~n171) - ~n171) & ~n172) - (-n169 + -1), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH.const_tsEnA6j5UsDje9b ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo.const_K0qqmdn0NtD9YPh)) ^ (long)(n178 + ((-n178 + -1 | ~n176) - ~n176))), n186 + ((-n186 + -1 | ~n179) - ~n179) - (n187 + (n186 & ~n187) - (-n179 + -1))), this.crystal::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF((boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre.const_TWrJJ1id44PPmCr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxr.const_17WyQ4tLLdSilUU)) ^ (long)(n193 + ((-n193 + -1 | ~n191) - ~n191)))));
        this.glint = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoh.const_q5gYnLZfUA169D4))))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnT.const_n4YaTFIs1NWSBPJ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsX.const_13oXI28GLnEjRFd)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxN.const_wwQ4W37S6YSNPDz ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduT.const_ZcZo4gj5Ew19IQQ))), this.crystal::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        int n194 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxM.const_4RqHI4El9DYOSv1;
        int n195 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqQ.const_Yox1b0LJI8QFrsT;
        int n196 = -n194 + -1;
        int n197 = n196 + (~n195 + 1 + -1 & ~n196) - (-n194 + -1);
        int n198 = -n195 + -1;
        int n199 = n198 + (~(n194 - 1) + -1 & ~n198) - (-n195 + -1);
        this.texture = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnX.const_bFdaJ7X2YPYDwhB))))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvz.const_23KpoSYOadq0caI ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsa.const_M9XgyqoGIaNI5w0)) ^ (long)(n199 + ((-n199 + -1 | ~n197) - ~n197))), this.crystal::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        int n200 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmY.const_Oaf63aeCaxce6qU ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr.const_AOptEkVU4FAuwWe);
        int n201 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG.const_ddtYjbJgI2reSFj;
        int n202 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV.const_LjVlqFM4bQqNLw7;
        int n203 = -n201 + -1;
        int n204 = n203 + (~(n202 - 1) + -1 & ~n203) - (-n201 + -1);
        int n205 = -n202 + -1;
        int n206 = n205 + (~(n201 - 1) + -1 & ~n205) - (-n202 + -1);
        int n207 = n206 + ((-n206 + -1 | ~n204) - ~n204);
        int n208 = n207 + ((-n207 + -1 | ~n200) - ~n200);
        int n209 = ~(n200 - 1) + -1;
        int n210 = ~(n207 - 1) + -1;
        int n211 = -n208 + -1;
        this.spinSync = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrS.const_wWFeNY6SOe9CZJF))))), n211 + (n209 + ((-n209 + -1 | ~n210) - ~n210) & ~n211) - (-n208 + -1), this.crystal::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        this.scale = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK.const_mWsNq2x62AIejDn))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdot.const_HL175WTIAf6DFfT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx.const_HPuvvB9g7r5tbTM ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpb.const_by9kWJoE92enobf ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG.const_SXSf6qUjMP78fTF)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX.const_dGan1xJSNtr7xG0 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv.const_lpSj7C5qATAKiD1 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK.const_JylrXi6niKYUEQW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnZ.const_FIoVjQS7qJHnlra)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrm.const_rWLboPDgIV9a0gZ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqV.const_n61WoPbngTjKESP ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm.const_AybaI3UU26p6Qno ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnE.const_9eVr5NilBPjUOuo)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM.const_LOPIliOJlT6Ufrd ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwl.const_Qja849MmuTdMqG1 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmV.const_q7QojmOHjVaWBOy ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq.const_5zCBT4wBoowifVd)), this.crystal::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        this.spinValue = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnh.const_n6NrEhQ2L1ICmrz))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnE.const_wNFQEqO2G0MsWi1 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF.const_downbdYIOqw5jkI ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdns.const_0ehIQjeDINwXoCb ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdow.const_OyhcnQqS0i8vOg9)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ.const_ldAeiQvFxqi8GV9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ.const_qTVFeuvEvosFUL1 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnV.const_G8W63dMgelAvce4 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_BbqAbJTj1UtJ7ct)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpa.const_FBTGdFyDYOT4FEI ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdps.const_rwid4cl6VXCFONt ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffduS.const_gO6HBWBVk7QYU8Y ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY.const_enrgnFa4TAGv352)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS.const_dJiZEouy4NjBhv2 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpt.const_FlbN2DBV0tdOG6Q ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnz.const_Srd4YeggcjO97ji ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdut.const_RoZc4vF2jpdO7bB)), this.crystal::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        this.bounceHeight = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC.const_yiXyx8dSG1vnb6G))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnZ.const_ODzcpGisStBIrh1 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqh.const_JAjrQ3SKiO57KFD ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmS.const_DQOOlINng9WZCBS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsA.const_dTjIuRhfkbaYE1m)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf.const_3rQ6K7GiXdYyClU ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqA.const_IGepuyGO27tAsUv ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlP.const_ZdW1iC21OI66n1b ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduP.const_TwKYTr2TdaLaj7j)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwb.const_OFNgG42d9DO3lzR ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxc.const_IvHOf2WdLxTIPSM ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY.const_wLglEyAwtWEqvd7 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI.const_7h9JmQC0WY9vFnx)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt.const_oI1G9B1vLW6v0Oy ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp.const_6v5fb2nwL8ceSIc ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnh.const_t6eIQ6aoCNf57BU ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnT.const_bhpoqeqWbYeAF5G)), this.crystal::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        this.floatValue = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboi(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwT.const_yV746Olr7czDWg6))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnS.const_nytUntO2BVuF9ty ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwh.const_BBz4PnR6WANeLcT ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdou.const_WS1GH9kVwSCvVIy ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpF.const_BM9fQOLOnvCmsrq)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH.const_yjJVtfgNPY8LVY1 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt.const_6XTiIQzj4joVWlO ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffduq.const_Q92wyrUwNmT22Ef ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsx.const_eWIrFjLgIr9pjcA)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxP.const_wjFVXqji4JlIPLi ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtt.const_liD9giqZYwgWbdD ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC.const_T012KdW5SUaE1bJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV.const_lG7qGSe6kes76Ls)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxl.const_dNLlybhWVAAI3Zk ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmD.const_WSF01bCsavdv7P6 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrb.const_O7F4DiYJ0Sw1XQw ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlS.const_e7jOlkXtXTjLfay)), this.crystal::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        this.floatOffset = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI.const_SdNDTFU3vnVYBce))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtu.const_jNNAzuCpjSBTDGv ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpN.const_OCiWQa090EcLuAa ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK.const_XlEG9rgoEBac1fO ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsY.const_Tl7Y1UBDKO7YFLO)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdri.const_MgDBMOHy9FAt3WT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdue.const_QL74Dprac2Rliyd ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl.const_Bx7oHhMqTVBoIG9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduR.const_L2tdDw4N9unlDYv)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpN.const_ESbM166Do9iJST2 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrC.const_zqO2Rq5VN21jWvf ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffduh.const_XpmB1Ip2u31nzSW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI.const_bn9sCSEjEJYvGlN)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmX.const_BrhMBUWJVYhFDe9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf.const_SQso1LV9F1liILY ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdse.const_efVDiISg24rqAJa ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoI.const_Dkf74aVWVnkJ9R4)), this.crystal::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        this.throughWall = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmv.const_Q03BdNQ9yTJYJ2M))))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdql.const_cB96FkLFTCwtJGg ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT.const_oOGy26oAYIWJyyq)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk.const_leoFGawvvvrxgcA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq.const_flD9mjAFe07N39P)))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxx());
        int n212 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon.const_pgt4BT9HXLaVx4M;
        int n213 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvz.const_9kjQ5OhLyh6Plrr;
        int n214 = -n212 + -1;
        int n215 = n214 + (~n213 + 1 + -1 & ~n214) - (-n212 + -1);
        int n216 = -n213 + -1;
        int n217 = n216 + (~n212 + 1 + -1 & ~n216) - (-n213 + -1);
        this.Crystals = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqa.const_ywIjaEQnSGrnWLA))))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvT.const_TJDDlk6OTgyLUgR ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtQ.const_mJtW0JoDBZAivPA)) ^ (long)(n217 + ((-n217 + -1 | ~n215) - ~n215))), this.throughWall::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        int n218 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp.const_HD52NjWobx4fr8l;
        int n219 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM.const_0cUymVII22bqlyW;
        int n220 = -n218 + -1;
        this.Players = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl.const_KN2bBOlM9Lh7qJe))))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqh.const_WMlQqwZnZqG47xY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_b6GV6yXz6pJOQoM)) ^ (long)(n219 + ((-n219 + -1 | ~n218) - ~n218) - (n220 + (n219 & ~n220) - (-n218 + -1)))), this.throughWall::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        int n221 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY.const_2gv3a4vRbOdHQZ9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_44SswWN0w1d7dcZ);
        int n222 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnn.const_vWS0Ue8LFzlGrTK;
        int n223 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpP.const_ilG9OATxalqtdN4;
        int n224 = -n222 + -1;
        int n225 = n224 + (~(n223 - 1) + -1 & ~n224) - (-n222 + -1);
        int n226 = -n223 + -1;
        int n227 = n226 + (~(n222 - 1) + -1 & ~n226) - (-n223 + -1);
        int n228 = n227 + ((-n227 + -1 | ~n225) - ~n225);
        int n229 = -n221 + -1;
        this.Mobs = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre.const_JdeY5FDVWCVjTA6))))), n228 + ((-n228 + -1 | ~n221) - ~n221) - (n229 + (n228 & ~n229) - (-n221 + -1)), this.throughWall::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        int n230 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdva.const_S23rL9IiitBHwSq ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvT.const_UBldvcBqoIT1Bz8);
        int n231 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS.const_racrBvF1z4fNW6n;
        int n232 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqB.const_C5TjDoyLO6VVJ6e;
        int n233 = -n231 + -1;
        int n234 = n233 + (~(n232 - 1) + -1 & ~n233) - (-n231 + -1);
        int n235 = -n232 + -1;
        int n236 = n235 + (~n231 + 1 + -1 & ~n235) - (-n232 + -1);
        int n237 = n236 + ((-n236 + -1 | ~n234) - ~n234);
        int n238 = -n230 + -1;
        int n239 = n238 + (~(n237 - 1) + -1 & ~n238) - (-n230 + -1);
        int n240 = -n237 + -1;
        int n241 = n240 + (~n230 + 1 + -1 & ~n240) - (-n237 + -1);
        this.Animals = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg.const_4S1499Yb1sjJyLV))))), n241 + ((-n241 + -1 | ~n239) - ~n239), this.throughWall::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        int n242 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoa.const_T7w1uQuQF8ZBbxJ;
        int n243 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoq.const_TXNynv2q4KTIdFS;
        int n244 = n243 + ((-n243 + -1 | ~n242) - ~n242);
        int n245 = ~(n242 - 1) + -1;
        int n246 = ~n243 + 1 + -1;
        int n247 = -n244 + -1;
        int n248 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsw.const_uRbwGvHbGw4pBJO;
        int n249 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqM.const_EaJYf11J9cEnlFi;
        int n250 = -n248 + -1;
        int n251 = n250 + (~n249 + 1 + -1 & ~n250) - (-n248 + -1);
        int n252 = -n249 + -1;
        int n253 = n252 + (~(n248 - 1) + -1 & ~n252) - (-n249 + -1);
        this.Villagers = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW.const_zBYYBc3qbV2eOiz))))), (boolean)((long)(n247 + (n245 + ((-n245 + -1 | ~n246) - ~n246) & ~n247) - (-n244 + -1)) ^ (long)(n253 + ((-n253 + -1 | ~n251) - ~n251))), this.throughWall::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        int n254 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsv.const_gqdnRSiwr2ORW4n ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ.const_KBqONdoL2oOeRYD);
        int n255 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxd.const_ReyFVzTQXInjY8l;
        int n256 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT.const_gx4qWLUEIST0rfr;
        int n257 = -n255 + -1;
        int n258 = n256 + ((-n256 + -1 | ~n255) - ~n255) - (n257 + (n256 & ~n257) - (-n255 + -1));
        int n259 = n258 + ((-n258 + -1 | ~n254) - ~n254);
        int n260 = ~n254 + 1 + -1;
        int n261 = ~n258 + 1 + -1;
        int n262 = -n259 + -1;
        this.Slimes = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK.const_o7KznFPkzEI6lNI))))), n262 + (n260 + ((-n260 + -1 | ~n261) - ~n261) & ~n262) - (-n259 + -1), this.throughWall::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        int n263 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoO.const_au23jWCJQvFqs7Y ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxy.const_4gIlPFnSyMcSoeI);
        int n264 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtW.const_dJVl9sYGOY7Ovel;
        int n265 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa.const_c6QlTy6LqzL4Qlk;
        int n266 = -n264 + -1;
        int n267 = n265 + ((-n265 + -1 | ~n264) - ~n264) - (n266 + (n265 & ~n266) - (-n264 + -1));
        int n268 = n267 + ((-n267 + -1 | ~n263) - ~n263);
        int n269 = ~(n263 - 1) + -1;
        int n270 = ~(n267 - 1) + -1;
        int n271 = -n268 + -1;
        int n272 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_y1XfrfQrmhRgQrn ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoA.const_9GUNQuM01vJS4ln);
        int n273 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpS.const_j9oe4OhIAsSa9xG;
        int n274 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqV.const_bWQgNFoBZFYSdSo;
        int n275 = -n273 + -1;
        int n276 = n275 + (~(n274 - 1) + -1 & ~n275) - (-n273 + -1);
        int n277 = -n274 + -1;
        int n278 = n277 + (~n273 + 1 + -1 & ~n277) - (-n274 + -1);
        int n279 = n278 + ((-n278 + -1 | ~n276) - ~n276);
        int n280 = -n272 + -1;
        this.hand = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrD.const_JG00mDDB70UGyXg))))), n271 + (n269 + ((-n269 + -1 | ~n270) - ~n270) & ~n271) - (-n268 + -1)).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(n279 + ((-n279 + -1 | ~n272) - ~n272) - (n280 + (n279 & ~n280) - (-n272 + -1))));
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGv(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtQ.const_TBHD6uHrJxLIWsM))))));
        INSTANCE = this;
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbnS() {
        int n2;
        if (this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD() && this.crystal.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu.const_BjGcQVbQj1I1dUm;
            int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ.const_LDvZ9vfJmtkSPau;
            int n5 = -n3 + -1;
            int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa.const_zFE8vFLg2qcJsok;
            int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmP.const_YUTMPoBBBK9LeaL;
            int n8 = n7 + ((-n7 + -1 | ~n6) - ~n6);
            int n9 = ~(n6 - 1) + -1;
            int n10 = ~n7 + 1 + -1;
            int n11 = -n8 + -1;
            n2 = (int)((long)(n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1))) ^ (long)(n11 + (n9 + ((-n9 + -1 | ~n10) - ~n10) & ~n11) - (-n8 + -1)));
        } else {
            int n12 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf.const_vVWgJwnDJVBK6Wh;
            int n13 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW.const_IkQ6gDFAJe5GLVt;
            int n14 = -n12 + -1;
            n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW.const_DsBvnoFDOl9NdJ7 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrH.const_bgvlGoxxPi9DtL7)) ^ (long)(n13 + ((-n13 + -1 | ~n12) - ~n12) - (n14 + (n13 & ~n14) - (-n12 + -1))));
        }
        return n2 != 0;
    }

    @\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbnT(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaq event) {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdye.const_jlSqKgBqoF7HhOJ;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwV.const_ND2eVPl127Gt7dv;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        this.age += (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlX.const_4xtg40D5Wl3j12T ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduT.const_xTc29gS6Y9DlS6L)) ^ (long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)));
    }

    @\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf(priority=-2147483648)
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbnU(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdY event) {
        if (this.hand.booleanValue) {
            Color color = this.hand.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB();
            int n2 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj.const_PaYYsQNiQ6RTqvy ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdns.const_pNTEUwn9mMtjlCJ);
            int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduz.const_29GJix4KxMrgBeI;
            int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrv.const_STJMN5wLU47qWv9;
            int n5 = -n3 + -1;
            int n6 = n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1));
            int n7 = -n2 + -1;
            int n8 = n7 + (~(n6 - 1) + -1 & ~n7) - (-n2 + -1);
            int n9 = -n6 + -1;
            int n10 = n9 + (~n2 + 1 + -1 & ~n9) - (-n6 + -1);
            int n11 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdun.const_1zVJED47uzsN0Ve;
            int n12 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu.const_vuVbGayNR4odFRg;
            int n13 = n12 + ((-n12 + -1 | ~n11) - ~n11);
            int n14 = ~n11 + 1 + -1;
            int n15 = ~n12 + 1 + -1;
            int n16 = -n13 + -1;
            int n17 = n16 + (n14 + ((-n14 + -1 | ~n15) - ~n15) & ~n16) - (-n13 + -1);
            int n18 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwb.const_LPe8gwTtjKZfo47 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY.const_nprTUvbTjWyeyl5);
            int n19 = n18 + ((-n18 + -1 | ~n17) - ~n17);
            int n20 = ~n17 + 1 + -1;
            int n21 = ~(n18 - 1) + -1;
            int n22 = -n19 + -1;
            int n23 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmu.const_olR7xc1yLPwOhp2;
            int n24 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY.const_3DBbGIC4dlov6uF;
            int n25 = n24 + ((-n24 + -1 | ~n23) - ~n23);
            int n26 = ~(n23 - 1) + -1;
            int n27 = ~(n24 - 1) + -1;
            int n28 = -n25 + -1;
            int n29 = n28 + (n26 + ((-n26 + -1 | ~n27) - ~n27) & ~n28) - (-n25 + -1);
            int n30 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdse.const_LYwdcaXqzaQBX1D;
            int n31 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsS.const_GKAwjuIWcbBOybn;
            int n32 = -n30 + -1;
            int n33 = n32 + (~(n31 - 1) + -1 & ~n32) - (-n30 + -1);
            int n34 = -n31 + -1;
            int n35 = n34 + (~n30 + 1 + -1 & ~n34) - (-n31 + -1);
            int n36 = n35 + ((-n35 + -1 | ~n33) - ~n33);
            int n37 = n36 + ((-n36 + -1 | ~n29) - ~n29);
            int n38 = ~(n29 - 1) + -1;
            int n39 = ~(n36 - 1) + -1;
            int n40 = -n37 + -1;
            int n41 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw.const_kAZoX8iTeV0CEbL;
            int n42 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdre.const_gVKO4nlbkDm8jmG;
            int n43 = -n41 + -1;
            int n44 = n43 + (~n42 + 1 + -1 & ~n43) - (-n41 + -1);
            int n45 = -n42 + -1;
            int n46 = n45 + (~n41 + 1 + -1 & ~n45) - (-n42 + -1);
            int n47 = n46 + ((-n46 + -1 | ~n44) - ~n44);
            int n48 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrx.const_2PSfFUwJgjXg792 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqh.const_eJ961OyGflGaDSW);
            int n49 = n48 + ((-n48 + -1 | ~n47) - ~n47);
            int n50 = ~n47 + 1 + -1;
            int n51 = ~(n48 - 1) + -1;
            int n52 = -n49 + -1;
            RenderSystem.setShaderColor((float)((float)color.getRed() / Float.intBitsToFloat(n10 + ((-n10 + -1 | ~n8) - ~n8))), (float)((float)color.getGreen() / Float.intBitsToFloat(n22 + (n20 + ((-n20 + -1 | ~n21) - ~n21) & ~n22) - (-n19 + -1))), (float)((float)color.getBlue() / Float.intBitsToFloat(n40 + (n38 + ((-n38 + -1 | ~n39) - ~n39) & ~n40) - (-n37 + -1))), (float)((float)color.getAlpha() / Float.intBitsToFloat(n52 + (n50 + ((-n50 + -1 | ~n51) - ~n51) & ~n52) - (-n49 + -1))));
        }
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbnV(class_1297 entity) {
        if (entity instanceof class_1511) {
            return this.Crystals.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        }
        if (entity instanceof class_1621) {
            return this.Slimes.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        }
        if (entity instanceof class_1657) {
            return this.Players.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        }
        if (entity instanceof class_1646 || entity instanceof class_3989) {
            return this.Villagers.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        }
        if (entity instanceof class_1429) {
            return this.Animals.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        }
        if (entity instanceof class_1308) {
            return this.Mobs.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
        }
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoD.const_dJWQVct3atkvaGM ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm.const_pEZSsBqOemkWHpt);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvy.const_raN2NqgLou96TFq;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtN.const_xIFIWT3bgL7eOpn;
        int n5 = -n3 + -1;
        int n6 = n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1));
        int n7 = -n2 + -1;
        int n8 = n7 + (~n6 + 1 + -1 & ~n7) - (-n2 + -1);
        int n9 = -n6 + -1;
        int n10 = n9 + (~(n2 - 1) + -1 & ~n9) - (-n6 + -1);
        return n10 + ((-n10 + -1 | ~n8) - ~n8);
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboa(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxR.const_FqRSvl2EdO7Dg3X;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp.const_g2pI3LiN4j6rWtV;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        int n8 = (int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvs.const_3f2ZKUTyWMIWa5S ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwW.const_Mi4PoS0d97BbCBK)));
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxs.const_OzGSjMuGeXbCLCj ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF.const_8RA7bOVr1PByuiw);
            int n10 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG.const_m25I4CxNQVfI5S7 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi.const_gJxYuaLRNZGeXFf);
            int n11 = -n9 + -1;
            int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
            int n13 = -c2 + -1;
            stringBuilder.append((char)(n12 + ((-n12 + -1 | ~c2) - ~c2) - (n13 + (n12 & ~n13) - (-c2 + -1))));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk.const_7XvT8f142TtnkO2 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtP.const_egrP2OkKNSGFYbA)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ.const_ubjIyWxZtSy8ajx ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT.const_qXpNzx2ekqHnpvS)));
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoO.const_3p56DhAIivK78jt;
            int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqn.const_BJvWL9vPAtTweql;
            int n5 = -n3 + -1;
            int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
            int n7 = -n4 + -1;
            int n8 = n7 + (~(n3 - 1) + -1 & ~n7) - (-n4 + -1);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxd.const_LWZkRyiQl7otSoj;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq.const_NZhehjuQlc0ldoA;
            int n11 = n10 + ((-n10 + -1 | ~n9) - ~n9);
            int n12 = ~(n9 - 1) + -1;
            int n13 = ~(n10 - 1) + -1;
            int n14 = -n11 + -1;
            int n15 = (int)((long)(n8 + ((-n8 + -1 | ~n6) - ~n6)) ^ (long)(n14 + (n12 + ((-n12 + -1 | ~n13) - ~n13) & ~n14) - (-n11 + -1)));
            int n16 = n15 + ((-n15 + -1 | ~c2) - ~c2);
            int n17 = ~(c2 - '\u0001') + -1;
            int n18 = ~(n15 - 1) + -1;
            int n19 = -n16 + -1;
            stringBuilder.append((char)(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1)));
            ++n2;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpV.const_O0n42DMOeMHM6RM ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpi.const_37S6d63vnVuaLxb);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnP.const_IwCxSgBMVMVAqa6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxt.const_XMyQthrJJLYe9f3);
        int n4 = -n2 + -1;
        int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        int n8 = n7 + ((-n7 + -1 | ~n5) - ~n5);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvH.const_yw7B1F3vRAnl9Iy;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv.const_nbzAtuAUONrIwCQ;
            int n11 = -n9 + -1;
            int n12 = n11 + (~n10 + 1 + -1 & ~n11) - (-n9 + -1);
            int n13 = -n10 + -1;
            int n14 = n13 + (~n9 + 1 + -1 & ~n13) - (-n10 + -1);
            int n15 = (int)((long)(n14 + ((-n14 + -1 | ~n12) - ~n12)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpW.const_3ZJIaoS7XTnrHDN ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduE.const_dQd6rGhoGr2PPPs)));
            int n16 = -c2 + -1;
            int n17 = n16 + (~(n15 - 1) + -1 & ~n16) - (-c2 + -1);
            int n18 = -n15 + -1;
            int n19 = n18 + (~c2 + 1 + -1 & ~n18) - (-n15 + -1);
            stringBuilder.append((char)(n19 + ((-n19 + -1 | ~n17) - ~n17)));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoh.const_8rwlb9leqem4tgW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxy.const_TRPTgHwy20lrTcT);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_CFV1jCFYi1DDG0h;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvJ.const_UX2VBSVvhN6lpZD;
        int n5 = -n3 + -1;
        int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~n3 + 1 + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = -n2 + -1;
        int n11 = n10 + (~n9 + 1 + -1 & ~n10) - (-n2 + -1);
        int n12 = -n9 + -1;
        int n13 = n12 + (~(n2 - 1) + -1 & ~n12) - (-n9 + -1);
        int n14 = n13 + ((-n13 + -1 | ~n11) - ~n11);
        while (n14 < string.length()) {
            char c2 = string.charAt(n14);
            int n15 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqU.const_MJ94uUTlPKKjYG8 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqA.const_ncBd4YNA6gf48SF)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC.const_6VnFTt1Fv6IKOnK ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrF.const_GdwrvTwP3BijAnY)));
            int n16 = n15 + ((-n15 + -1 | ~c2) - ~c2);
            int n17 = ~(c2 - '\u0001') + -1;
            int n18 = ~n15 + 1 + -1;
            int n19 = -n16 + -1;
            stringBuilder.append((char)(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1)));
            ++n14;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdup.const_tDQb41AJOArSF1F;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsu.const_eyPrNTINgOrB79V;
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
        int n8 = (int)((long)(n7 + ((-n7 + -1 | ~n5) - ~n5)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdso.const_DKWZgl8VSLl9KBx ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm.const_T4ZFO6PvYNnPlO3)));
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb.const_9LvS2dbBLq1cWjn ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmd.const_rFHf94Rbm6qTv6l)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo.const_nJ99VddYI7QOWbw ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqV.const_j9lmAQ8gKpLnOge)));
            int n10 = n9 + ((-n9 + -1 | ~c2) - ~c2);
            int n11 = ~(c2 - '\u0001') + -1;
            int n12 = ~n9 + 1 + -1;
            int n13 = -n10 + -1;
            stringBuilder.append((char)(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1)));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbof(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbod(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbog(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboc(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboh(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboi(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboe(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdboj(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbob(string);
    }
}

