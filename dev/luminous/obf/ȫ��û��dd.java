/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.class_2960
 *  net.minecraft.class_332
 *  net.minecraft.class_4587
 */
package dev.luminous.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdde;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdig;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdma;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdme;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdne;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdno;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdns;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdny;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdog;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdok;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdop;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdos;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdot;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdov;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdox;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdps;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdql;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdri;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdry;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdso;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdth;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdti;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdto;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdui;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdum;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdun;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdup;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdus;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdva;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdws;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdww;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdya;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdye;
import java.awt.Color;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_4587;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd {
    private final String name;
    private final class_2960 icon;
    private float x;
    private float y;
    private float width;
    private float height;
    private float dragX;
    private float dragY;
    private float scrollOffset;
    private float prevScrollOffset;
    private float maxElementsHeight;
    private boolean dragging;
    private boolean hoveringWindow;
    private boolean scaling;
    private boolean scrolling;
    private boolean visible = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmE.const_P5t9SypMPl47iwV ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvx.const_CqLdjZtY7tnQAd1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnT.const_l9OtBVqeRoTY5VA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoB.const_wv8NYILOpbDYvwo)));

    protected \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd(float x2, float y2, float width, float height, String name, class_2960 icon) {
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEa(x2);
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEc(y2);
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEe(width);
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEg(height);
        this.name = name;
        this.icon = icon;
    }

    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdDT(class_332 context, int mouseX, int mouseY) {
        Color color;
        Color color2;
        int n2 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoB.const_awJOi1oGdy1HwSX ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduj.const_AGQdUd6nUvrJ4iL);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvz.const_JNjOr69czG6WDVN ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdws.const_tC6PJaYlHqAYpli);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        this.prevScrollOffset = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaB.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffddI(this.prevScrollOffset, this.scrollOffset, Float.intBitsToFloat(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)));
        int n8 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvZ.const_aGAyGQX6itaeSGQ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnm.const_ZylGazyS683Vj78);
        int n9 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdns.const_emeWGIubdjbNyq9 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxa.const_C2lWYCG41VjBTev);
        int n10 = -n8 + -1;
        Color color22 = new Color(n9 + ((-n9 + -1 | ~n8) - ~n8) - (n10 + (n9 & ~n10) - (-n8 + -1)), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoQ.const_yi4Ltt4WN1qIA7D ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqJ.const_Pcl6UEdma2OBJVu)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdov.const_MYS2jk6xeihKIi2 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrS.const_FGlvdelgMlzVGSl))));
        RenderSystem.enableBlend();
        int n11 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf.const_BBBYGJ5lFTCI2zc ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng.const_49ATF5QYafTAGO7);
        int n12 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoR.const_cS8jewlqFnvOdyZ;
        int n13 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduI.const_wcN7QqvoJ66OY3j;
        int n14 = -n12 + -1;
        int n15 = n13 + ((-n13 + -1 | ~n12) - ~n12) - (n14 + (n13 & ~n14) - (-n12 + -1));
        int n16 = -n11 + -1;
        int n17 = n16 + (~n15 + 1 + -1 & ~n16) - (-n11 + -1);
        int n18 = -n15 + -1;
        int n19 = n18 + (~n11 + 1 + -1 & ~n18) - (-n15 + -1);
        int n20 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu.const_Hsi6OsvrsLaFL6D;
        int n21 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlM.const_bYo6diJioTeQGw9;
        int n22 = -n20 + -1;
        int n23 = n22 + (~(n21 - 1) + -1 & ~n22) - (-n20 + -1);
        int n24 = -n21 + -1;
        int n25 = n24 + (~n20 + 1 + -1 & ~n24) - (-n21 + -1);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjr(context.method_51448(), this.x, this.y, this.width + Float.intBitsToFloat(n19 + ((-n19 + -1 | ~n17) - ~n17)), this.height, (int)((long)(n25 + ((-n25 + -1 | ~n23) - ~n23)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqT.const_v9WQVcFXNy4zZyO ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoK.const_BTi2P9vnDYqiGQN))));
        int n26 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtQ.const_SfireunAnVsnXn1;
        int n27 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduQ.const_4ajwNjyfLnvOd4C;
        int n28 = -n26 + -1;
        int n29 = n28 + (~n27 + 1 + -1 & ~n28) - (-n26 + -1);
        int n30 = -n27 + -1;
        int n31 = n30 + (~n26 + 1 + -1 & ~n30) - (-n27 + -1);
        int n32 = n31 + ((-n31 + -1 | ~n29) - ~n29);
        int n33 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdus.const_4IFUT4NY4OqGrx7;
        int n34 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdme.const_5L2v22pLUX2HUzj;
        int n35 = -n33 + -1;
        int n36 = n34 + ((-n34 + -1 | ~n33) - ~n33) - (n35 + (n34 & ~n35) - (-n33 + -1));
        int n37 = n36 + ((-n36 + -1 | ~n32) - ~n32);
        int n38 = ~(n32 - 1) + -1;
        int n39 = ~(n36 - 1) + -1;
        int n40 = -n37 + -1;
        int n41 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre.const_kauNLP4UvNGg859;
        int n42 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX.const_23YDtzLDd5EFJnc;
        int n43 = n42 + ((-n42 + -1 | ~n41) - ~n41);
        int n44 = ~(n41 - 1) + -1;
        int n45 = ~n42 + 1 + -1;
        int n46 = -n43 + -1;
        int n47 = n46 + (n44 + ((-n44 + -1 | ~n45) - ~n45) & ~n46) - (-n43 + -1);
        int n48 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoP.const_F7re6OFm6IDs64Y;
        int n49 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnX.const_bjuaov7crD5g3yT;
        int n50 = -n48 + -1;
        int n51 = n49 + ((-n49 + -1 | ~n48) - ~n48) - (n50 + (n49 & ~n50) - (-n48 + -1));
        int n52 = -n47 + -1;
        int n53 = n52 + (~n51 + 1 + -1 & ~n52) - (-n47 + -1);
        int n54 = -n51 + -1;
        int n55 = n54 + (~n47 + 1 + -1 & ~n54) - (-n51 + -1);
        int n56 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ.const_9VwnsgNtUvTGhTF;
        int n57 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpj.const_HobGFnYjBIDNTlt;
        int n58 = -n56 + -1;
        int n59 = n58 + (~n57 + 1 + -1 & ~n58) - (-n56 + -1);
        int n60 = -n57 + -1;
        int n61 = n60 + (~n56 + 1 + -1 & ~n60) - (-n57 + -1);
        int n62 = n61 + ((-n61 + -1 | ~n59) - ~n59);
        int n63 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmS.const_viSRTRxJ3rIeSUH;
        int n64 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsD.const_NsyFZyVFYxV8UwR;
        int n65 = n64 + ((-n64 + -1 | ~n63) - ~n63);
        int n66 = ~(n63 - 1) + -1;
        int n67 = ~n64 + 1 + -1;
        int n68 = -n65 + -1;
        int n69 = n68 + (n66 + ((-n66 + -1 | ~n67) - ~n67) & ~n68) - (-n65 + -1);
        int n70 = -n62 + -1;
        int n71 = n70 + (~(n69 - 1) + -1 & ~n70) - (-n62 + -1);
        int n72 = -n69 + -1;
        int n73 = n72 + (~n62 + 1 + -1 & ~n72) - (-n69 + -1);
        int n74 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrZ.const_dYrCO01vQ1Ddk0p ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO.const_PpZXWOZHVroXJdX);
        int n75 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtb.const_kw6YYJgo61aJnbS;
        int n76 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtW.const_9GYTPgt1jyeVIFv;
        int n77 = n76 + ((-n76 + -1 | ~n75) - ~n75);
        int n78 = ~n75 + 1 + -1;
        int n79 = ~(n76 - 1) + -1;
        int n80 = -n77 + -1;
        int n81 = n80 + (n78 + ((-n78 + -1 | ~n79) - ~n79) & ~n80) - (-n77 + -1);
        int n82 = -n74 + -1;
        int n83 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb.const_JSrwIparOarzLlZ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdth.const_TvPjSoIfStb7SGI);
        int n84 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxQ.const_cr78HlW7uFh0Z1e ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ.const_CYkSQX6ZBiNMldd);
        int n85 = -n83 + -1;
        int n86 = n85 + (~n84 + 1 + -1 & ~n85) - (-n83 + -1);
        int n87 = -n84 + -1;
        int n88 = n87 + (~(n83 - 1) + -1 & ~n87) - (-n84 + -1);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjs(context.method_51448(), this.x + Float.intBitsToFloat(n40 + (n38 + ((-n38 + -1 | ~n39) - ~n39) & ~n40) - (-n37 + -1)), this.y, this.width + Float.intBitsToFloat(n55 + ((-n55 + -1 | ~n53) - ~n53)), Float.intBitsToFloat(n73 + ((-n73 + -1 | ~n71) - ~n71)), new Color(n81 + ((-n81 + -1 | ~n74) - ~n74) - (n82 + (n81 & ~n82) - (-n74 + -1)), n88 + ((-n88 + -1 | ~n86) - ~n86)));
        int n89 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpy.const_cxKbhsv5aNQQYPT ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtm.const_JnNMsWjbTq4Z7m2);
        int n90 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ.const_4rHVTFEDFKCFniQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf.const_ELN714g98aVcg6X);
        int n91 = -n89 + -1;
        int n92 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdso.const_YBIsMJgFFidktBV;
        int n93 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvs.const_XLqYndDEsOdZEyO;
        int n94 = -n92 + -1;
        int n95 = n93 + ((-n93 + -1 | ~n92) - ~n92) - (n94 + (n93 & ~n94) - (-n92 + -1));
        int n96 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV.const_yZIzxWKxxDvidrQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtP.const_oqnmjF2rGQABH7g);
        int n97 = -n95 + -1;
        int n98 = n97 + (~(n96 - 1) + -1 & ~n97) - (-n95 + -1);
        int n99 = -n96 + -1;
        int n100 = n99 + (~n95 + 1 + -1 & ~n99) - (-n96 + -1);
        int n101 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq.const_Pg1chiAEtnGbO3w;
        int n102 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdti.const_LE4yAeW6LyQg4Ob;
        int n103 = -n101 + -1;
        int n104 = n102 + ((-n102 + -1 | ~n101) - ~n101) - (n103 + (n102 & ~n103) - (-n101 + -1));
        int n105 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsB.const_00y6GmIIJGF771A;
        int n106 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduv.const_yyYKgW6aJdKi93k;
        int n107 = -n105 + -1;
        int n108 = n106 + ((-n106 + -1 | ~n105) - ~n105) - (n107 + (n106 & ~n107) - (-n105 + -1));
        int n109 = -n104 + -1;
        int n110 = n109 + (~(n108 - 1) + -1 & ~n109) - (-n104 + -1);
        int n111 = -n108 + -1;
        int n112 = n111 + (~(n104 - 1) + -1 & ~n111) - (-n108 + -1);
        int n113 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_9n9ua7ACdArI9FB ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoh.const_ooJDwzwh1GyYs9a);
        int n114 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtB.const_Qd69s8or4nCRabw;
        int n115 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ.const_kqx6tYklQkcQqa6;
        int n116 = -n114 + -1;
        int n117 = n115 + ((-n115 + -1 | ~n114) - ~n114) - (n116 + (n115 & ~n116) - (-n114 + -1));
        int n118 = n117 + ((-n117 + -1 | ~n113) - ~n113);
        int n119 = ~(n113 - 1) + -1;
        int n120 = ~(n117 - 1) + -1;
        int n121 = -n118 + -1;
        int n122 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre.const_ogvoopD5nlYTbLy ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA.const_EfrBCteY4pLwjGQ);
        int n123 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru.const_PQaCgu6R6PZQoeN;
        int n124 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpD.const_6svGvy3O4PG1hfR;
        int n125 = -n123 + -1;
        int n126 = n125 + (~(n124 - 1) + -1 & ~n125) - (-n123 + -1);
        int n127 = -n124 + -1;
        int n128 = n127 + (~n123 + 1 + -1 & ~n127) - (-n124 + -1);
        int n129 = n128 + ((-n128 + -1 | ~n126) - ~n126);
        int n130 = -n122 + -1;
        int n131 = n130 + (~n129 + 1 + -1 & ~n130) - (-n122 + -1);
        int n132 = -n129 + -1;
        int n133 = n132 + (~(n122 - 1) + -1 & ~n132) - (-n129 + -1);
        int n134 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ.const_tW9vVnTbzbawe26;
        int n135 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO.const_eTiblnTzHSDOJLw;
        int n136 = -n134 + -1;
        int n137 = n135 + ((-n135 + -1 | ~n134) - ~n134) - (n136 + (n135 & ~n136) - (-n134 + -1));
        int n138 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR.const_aF76v0r7nOka9H8 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoB.const_MDAoKzqTVcDJrwy);
        int n139 = -n137 + -1;
        int n140 = n139 + (~n138 + 1 + -1 & ~n139) - (-n137 + -1);
        int n141 = -n138 + -1;
        int n142 = n141 + (~(n137 - 1) + -1 & ~n141) - (-n138 + -1);
        int n143 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpO.const_9vQegdOX0j9e4in ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnN.const_gcOLLGQ2IEYrNOw);
        int n144 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnw.const_kc1F2VObwdr0m4h;
        int n145 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduF.const_Bj9NoRsXK1Jrjpy;
        int n146 = -n144 + -1;
        int n147 = n145 + ((-n145 + -1 | ~n144) - ~n144) - (n146 + (n145 & ~n146) - (-n144 + -1));
        int n148 = n147 + ((-n147 + -1 | ~n143) - ~n143);
        int n149 = ~(n143 - 1) + -1;
        int n150 = ~(n147 - 1) + -1;
        int n151 = -n148 + -1;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjn(context.method_51448(), this.x + Float.intBitsToFloat(n90 + ((-n90 + -1 | ~n89) - ~n89) - (n91 + (n90 & ~n91) - (-n89 + -1))), this.y + Float.intBitsToFloat(n100 + ((-n100 + -1 | ~n98) - ~n98)), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEn(this) + Float.intBitsToFloat(n112 + ((-n112 + -1 | ~n110) - ~n110)) + this.width / Float.intBitsToFloat(n121 + (n119 + ((-n119 + -1 | ~n120) - ~n120) & ~n121) - (-n118 + -1)) - Float.intBitsToFloat(n133 + ((-n133 + -1 | ~n131) - ~n131)), this.y + Float.intBitsToFloat(n142 + ((-n142 + -1 | ~n140) - ~n140)), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddA.INSTANCE.clientColor.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB(), n151 + (n149 + ((-n149 + -1 | ~n150) - ~n150) & ~n151) - (-n148 + -1)), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddA.INSTANCE.clientColor.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB());
        int n152 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp.const_4Dmyo7jkAGtjADh;
        int n153 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX.const_erIPGRLWv44GCay;
        int n154 = -n152 + -1;
        int n155 = n154 + (~n153 + 1 + -1 & ~n154) - (-n152 + -1);
        int n156 = -n153 + -1;
        int n157 = n156 + (~(n152 - 1) + -1 & ~n156) - (-n153 + -1);
        int n158 = n157 + ((-n157 + -1 | ~n155) - ~n155);
        int n159 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq.const_xXRL5yAjD98W3sJ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxK.const_fHxYfRnCQFD499a);
        int n160 = -n158 + -1;
        int n161 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA.const_el3xHSyJ71ivGUW ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs.const_oSKhjtI4Wig4qsb);
        int n162 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT.const_hragKJyDhLiAnlG ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ.const_dVeQGgnwo4QAKZp);
        int n163 = -n161 + -1;
        int n164 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduI.const_Y1vCfw7jqY6tbDN ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe.const_VybhSvWP4BNjCLN);
        int n165 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpF.const_VCiqAtlHA1hnOnq;
        int n166 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdos.const_gP9G24NvzmGTicy;
        int n167 = -n165 + -1;
        int n168 = n166 + ((-n166 + -1 | ~n165) - ~n165) - (n167 + (n166 & ~n167) - (-n165 + -1));
        int n169 = -n164 + -1;
        int n170 = n169 + (~n168 + 1 + -1 & ~n169) - (-n164 + -1);
        int n171 = -n168 + -1;
        int n172 = n171 + (~n164 + 1 + -1 & ~n171) - (-n168 + -1);
        int n173 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK.const_QiegkniTODgP0LT;
        int n174 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduf.const_KmpxXnjQgzYC8vB;
        int n175 = -n173 + -1;
        int n176 = n174 + ((-n174 + -1 | ~n173) - ~n173) - (n175 + (n174 & ~n175) - (-n173 + -1));
        int n177 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxx.const_wqiz5bvnCdaArF9;
        int n178 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduu.const_clBIA1ttm87UTNK;
        int n179 = -n177 + -1;
        int n180 = n178 + ((-n178 + -1 | ~n177) - ~n177) - (n179 + (n178 & ~n179) - (-n177 + -1));
        int n181 = -n176 + -1;
        int n182 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsY.const_NWDw9Jlnt1e7WmF ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxL.const_i9y8kzQnVAjFv9b);
        int n183 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvn.const_0Unt4wgnqiWB6mL ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtb.const_qMMYPWgrLtqKHk9);
        int n184 = n183 + ((-n183 + -1 | ~n182) - ~n182);
        int n185 = ~n182 + 1 + -1;
        int n186 = ~n183 + 1 + -1;
        int n187 = -n184 + -1;
        int n188 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl.const_OW2OiHzoSSgOQFm ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT.const_plFOjsj9v7VBbaH);
        int n189 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdov.const_V74hv37dp40obJk;
        int n190 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdot.const_a0GGFl0gVAon79Q;
        int n191 = n190 + ((-n190 + -1 | ~n189) - ~n189);
        int n192 = ~(n189 - 1) + -1;
        int n193 = ~n190 + 1 + -1;
        int n194 = -n191 + -1;
        int n195 = n194 + (n192 + ((-n192 + -1 | ~n193) - ~n193) & ~n194) - (-n191 + -1);
        int n196 = -n188 + -1;
        int n197 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtE.const_ILXgtPWHbgQVcwq;
        int n198 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV.const_6iQfLOjsaV50Uex;
        int n199 = -n197 + -1;
        int n200 = n198 + ((-n198 + -1 | ~n197) - ~n197) - (n199 + (n198 & ~n199) - (-n197 + -1));
        int n201 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwN.const_7bqfNWXlBDOCGbs ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg.const_iIibgW2hSF4JiFr);
        int n202 = -n200 + -1;
        int n203 = n202 + (~(n201 - 1) + -1 & ~n202) - (-n200 + -1);
        int n204 = -n201 + -1;
        int n205 = n204 + (~(n200 - 1) + -1 & ~n204) - (-n201 + -1);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjn(context.method_51448(), this.x + Float.intBitsToFloat(n159 + ((-n159 + -1 | ~n158) - ~n158) - (n160 + (n159 & ~n160) - (-n158 + -1))) + this.width / Float.intBitsToFloat(n162 + ((-n162 + -1 | ~n161) - ~n161) - (n163 + (n162 & ~n163) - (-n161 + -1))) - Float.intBitsToFloat(n172 + ((-n172 + -1 | ~n170) - ~n170)), this.y + Float.intBitsToFloat(n180 + ((-n180 + -1 | ~n176) - ~n176) - (n181 + (n180 & ~n181) - (-n176 + -1))), this.x + Float.intBitsToFloat(n187 + (n185 + ((-n185 + -1 | ~n186) - ~n186) & ~n187) - (-n184 + -1)) + \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEt(this) - Float.intBitsToFloat(n195 + ((-n195 + -1 | ~n188) - ~n188) - (n196 + (n195 & ~n196) - (-n188 + -1))), this.y + Float.intBitsToFloat(n205 + ((-n205 + -1 | ~n203) - ~n203)), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEo(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEu()).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddA.INSTANCE.clientColor.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB(), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdma.const_6cFVoJC2lBS1U7G ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_HKNFpGUwPv8cceh)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpG.const_4NegEnR6JPcgGUo ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdps.const_ZbnBl4VB9iTP4UF)))));
        int n206 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ.const_6LEsOq9SaBYFyOA;
        int n207 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduq.const_rYlhM4LTd7UJwn4;
        int n208 = -n206 + -1;
        int n209 = n207 + ((-n207 + -1 | ~n206) - ~n206) - (n208 + (n207 & ~n208) - (-n206 + -1));
        int n210 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduM.const_0LvFdlWijUOAREm ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM.const_JTb6d6UqtvQZkbu);
        int n211 = n210 + ((-n210 + -1 | ~n209) - ~n209);
        int n212 = ~(n209 - 1) + -1;
        int n213 = ~(n210 - 1) + -1;
        int n214 = -n211 + -1;
        int n215 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdry.const_T1TnQ99vrvoYDz1;
        int n216 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwr.const_UyJ27yDWlEHVwb4;
        int n217 = -n215 + -1;
        int n218 = n216 + ((-n216 + -1 | ~n215) - ~n215) - (n217 + (n216 & ~n217) - (-n215 + -1));
        int n219 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtq.const_2PuFIgDeDTJY0B4;
        int n220 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb.const_siSlYWhTBouawFK;
        int n221 = -n219 + -1;
        int n222 = n220 + ((-n220 + -1 | ~n219) - ~n219) - (n221 + (n220 & ~n221) - (-n219 + -1));
        int n223 = -n218 + -1;
        int n224 = n223 + (~n222 + 1 + -1 & ~n223) - (-n218 + -1);
        int n225 = -n222 + -1;
        int n226 = n225 + (~n218 + 1 + -1 & ~n225) - (-n222 + -1);
        int n227 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpz.const_BNVL5oWdxxFSVSS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtq.const_TlOOfiD733emNZQ);
        int n228 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduU.const_4eia2Mx3utVn4Cj ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq.const_6VFyA4lfjSQaRSj);
        int n229 = -n227 + -1;
        int n230 = n229 + (~(n228 - 1) + -1 & ~n229) - (-n227 + -1);
        int n231 = -n228 + -1;
        int n232 = n231 + (~(n227 - 1) + -1 & ~n231) - (-n228 + -1);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbU.ui.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdzs(context.method_51448(), this.name, (double)(this.x + Float.intBitsToFloat(n214 + (n212 + ((-n212 + -1 | ~n213) - ~n213) & ~n214) - (-n211 + -1))), (double)(this.y + Float.intBitsToFloat(n226 + ((-n226 + -1 | ~n224) - ~n224))), n232 + ((-n232 + -1 | ~n230) - ~n230));
        int n233 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmH.const_9NaIDGhLOzkJ5VN ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrH.const_9S4utbAoQhNRbw9);
        int n234 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlH.const_M6eu1knGT3fra91;
        int n235 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdto.const_7HAtE927izz3hoA;
        int n236 = -n234 + -1;
        int n237 = n236 + (~n235 + 1 + -1 & ~n236) - (-n234 + -1);
        int n238 = -n235 + -1;
        int n239 = n238 + (~(n234 - 1) + -1 & ~n238) - (-n235 + -1);
        int n240 = n239 + ((-n239 + -1 | ~n237) - ~n237);
        int n241 = -n233 + -1;
        int n242 = n241 + (~n240 + 1 + -1 & ~n241) - (-n233 + -1);
        int n243 = -n240 + -1;
        int n244 = n243 + (~n233 + 1 + -1 & ~n243) - (-n240 + -1);
        int n245 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdww.const_DNjvaSTBlnJJaZa;
        int n246 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc.const_NrASYv6dnSLTl2j;
        int n247 = -n245 + -1;
        int n248 = n247 + (~(n246 - 1) + -1 & ~n247) - (-n245 + -1);
        int n249 = -n246 + -1;
        int n250 = n249 + (~(n245 - 1) + -1 & ~n249) - (-n246 + -1);
        int n251 = n250 + ((-n250 + -1 | ~n248) - ~n248);
        int n252 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG.const_g0OKBinCuAyjCqA;
        int n253 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmw.const_N1gDttDZ6LcjY2J;
        int n254 = n253 + ((-n253 + -1 | ~n252) - ~n252);
        int n255 = ~n252 + 1 + -1;
        int n256 = ~(n253 - 1) + -1;
        int n257 = -n254 + -1;
        int n258 = n257 + (n255 + ((-n255 + -1 | ~n256) - ~n256) & ~n257) - (-n254 + -1);
        int n259 = -n251 + -1;
        boolean hover1 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdju(mouseX, mouseY, this.x + this.width - Float.intBitsToFloat(n244 + ((-n244 + -1 | ~n242) - ~n242)), this.y + Float.intBitsToFloat(n258 + ((-n258 + -1 | ~n251) - ~n251) - (n259 + (n258 & ~n259) - (-n251 + -1))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz.const_JFncsjBlvQw7WDe ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvx.const_2BdSI4zaLH3nTIN ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsH.const_WPHVeaVhJL6POww ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduh.const_JoGyxbbtSLeM4Mc)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsS.const_gLlEw1ZI1o1QfVc ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi.const_nq72aBOVtRgYwlL ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg.const_StGmHKQNngS6Abb ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqG.const_VSjWPoD9nS8gwqL)));
        class_4587 class_45872 = context.method_51448();
        int n260 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnB.const_j6zrUc1U9wxJv8S ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvc.const_Kw5oqLavBbNlxRe);
        int n261 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtX.const_SYDulxQyaIBbyYF;
        int n262 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdui.const_Fy1SRDuJsdjcFfi;
        int n263 = -n261 + -1;
        int n264 = n263 + (~n262 + 1 + -1 & ~n263) - (-n261 + -1);
        int n265 = -n262 + -1;
        int n266 = n265 + (~n261 + 1 + -1 & ~n265) - (-n262 + -1);
        int n267 = n266 + ((-n266 + -1 | ~n264) - ~n264);
        int n268 = -n260 + -1;
        int n269 = n268 + (~(n267 - 1) + -1 & ~n268) - (-n260 + -1);
        int n270 = -n267 + -1;
        int n271 = n270 + (~(n260 - 1) + -1 & ~n270) - (-n267 + -1);
        float f2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEv(this) + this.width - Float.intBitsToFloat(n271 + ((-n271 + -1 | ~n269) - ~n269));
        int n272 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk.const_djJayXSo7g3S6fY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdme.const_E5bSvNyj5jIn4qb);
        int n273 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN.const_uX6u9m45b9y1fFT;
        int n274 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY.const_LeAazgVULPnnaJT;
        int n275 = -n273 + -1;
        int n276 = n274 + ((-n274 + -1 | ~n273) - ~n273) - (n275 + (n274 & ~n275) - (-n273 + -1));
        int n277 = -n272 + -1;
        int n278 = n277 + (~n276 + 1 + -1 & ~n277) - (-n272 + -1);
        int n279 = -n276 + -1;
        int n280 = n279 + (~n272 + 1 + -1 & ~n279) - (-n276 + -1);
        float f3 = this.y + Float.intBitsToFloat(n280 + ((-n280 + -1 | ~n278) - ~n278));
        int n281 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnb.const_guomg96q6CnOGYY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqP.const_3La21dthas0SWaP);
        int n282 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtS.const_u72bm4Bq9DMofSD ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqg.const_BP66vdsfGp1J7aC);
        int n283 = -n281 + -1;
        float f4 = Float.intBitsToFloat(n282 + ((-n282 + -1 | ~n281) - ~n281) - (n283 + (n282 & ~n283) - (-n281 + -1)));
        int n284 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwL.const_1L1bJ6ir0X2gOjE;
        int n285 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_a91vJCIDTooeJkq;
        int n286 = -n284 + -1;
        int n287 = n286 + (~n285 + 1 + -1 & ~n286) - (-n284 + -1);
        int n288 = -n285 + -1;
        int n289 = n288 + (~n284 + 1 + -1 & ~n288) - (-n285 + -1);
        int n290 = n289 + ((-n289 + -1 | ~n287) - ~n287);
        int n291 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn.const_cN428SUqsYStAjz ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqQ.const_qLiMoRFby12ovIB);
        int n292 = -n290 + -1;
        int n293 = n292 + (~(n291 - 1) + -1 & ~n292) - (-n290 + -1);
        int n294 = -n291 + -1;
        int n295 = n294 + (~(n290 - 1) + -1 & ~n294) - (-n291 + -1);
        float f5 = Float.intBitsToFloat(n295 + ((-n295 + -1 | ~n293) - ~n293));
        if (hover1) {
            int n296 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk.const_1yUTaPBYowgQLin;
            int n297 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxQ.const_jd3Vg6IDJr7x9jR;
            int n298 = n297 + ((-n297 + -1 | ~n296) - ~n296);
            int n299 = ~n296 + 1 + -1;
            int n300 = ~(n297 - 1) + -1;
            int n301 = -n298 + -1;
            int n302 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdme.const_S2ABH2Zdt29IudS;
            int n303 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrU.const_U7jXdZ4LSo0hDdJ;
            int n304 = -n302 + -1;
            int n305 = n304 + (~n303 + 1 + -1 & ~n304) - (-n302 + -1);
            int n306 = -n303 + -1;
            int n307 = n306 + (~(n302 - 1) + -1 & ~n306) - (-n303 + -1);
            color2 = new Color((int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC.const_BvTDda0eISSvJiK ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK.const_41YiiYIrVTYK1Q3)) ^ (long)(n301 + (n299 + ((-n299 + -1 | ~n300) - ~n300) & ~n301) - (-n298 + -1))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtL.const_jh2OLdbTeX7Foor ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_EZNYNYFwV8vQO07)) ^ (long)(n307 + ((-n307 + -1 | ~n305) - ~n305))));
        } else {
            int n308 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl.const_I4FEdoIRTIryBqD ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtm.const_MSQnZBXfzN0feHk);
            int n309 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ.const_vz6ub9LN2RQdwtq;
            int n310 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb.const_irXu5yTCXqjTGoR;
            int n311 = -n309 + -1;
            int n312 = n311 + (~n310 + 1 + -1 & ~n311) - (-n309 + -1);
            int n313 = -n310 + -1;
            int n314 = n313 + (~(n309 - 1) + -1 & ~n313) - (-n310 + -1);
            int n315 = n314 + ((-n314 + -1 | ~n312) - ~n312);
            int n316 = -n308 + -1;
            int n317 = n316 + (~n315 + 1 + -1 & ~n316) - (-n308 + -1);
            int n318 = -n315 + -1;
            int n319 = n318 + (~(n308 - 1) + -1 & ~n318) - (-n315 + -1);
            int n320 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmf.const_yq3DSPN7nM62wrV;
            int n321 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa.const_MZWrol0JO1G0sIs;
            int n322 = n321 + ((-n321 + -1 | ~n320) - ~n320);
            int n323 = ~(n320 - 1) + -1;
            int n324 = ~(n321 - 1) + -1;
            int n325 = -n322 + -1;
            color2 = new Color(n319 + ((-n319 + -1 | ~n317) - ~n317), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu.const_wV1E5C8cxG2kznr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtn.const_mMDF762iJ7JUPW6)) ^ (long)(n325 + (n323 + ((-n323 + -1 | ~n324) - ~n324) & ~n325) - (-n322 + -1))));
        }
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjq(class_45872, f2, f3, f4, f5, color2, color22);
        int n326 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmX.const_dcZiQy7vVtliLBr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdop.const_r4oaDvjSoBsjttr);
        int n327 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxT.const_FILzGyq1BbYZgOW;
        int n328 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrL.const_aNIIQ1B3q2J49IQ;
        int n329 = -n327 + -1;
        int n330 = n329 + (~n328 + 1 + -1 & ~n329) - (-n327 + -1);
        int n331 = -n328 + -1;
        int n332 = n331 + (~n327 + 1 + -1 & ~n331) - (-n328 + -1);
        int n333 = n332 + ((-n332 + -1 | ~n330) - ~n330);
        int n334 = -n326 + -1;
        int n335 = n334 + (~n333 + 1 + -1 & ~n334) - (-n326 + -1);
        int n336 = -n333 + -1;
        int n337 = n336 + (~(n326 - 1) + -1 & ~n336) - (-n333 + -1);
        float ratio = (this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf() - Float.intBitsToFloat(n337 + ((-n337 + -1 | ~n335) - ~n335))) / this.maxElementsHeight;
        int n338 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf.const_IXBS0YpOHquUaET ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW.const_ISs5eAca9GcbBgE);
        int n339 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoB.const_75rbOnGyuQW0SAw ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpa.const_hvW0pHzS24eou2N);
        int n340 = -n338 + -1;
        int n341 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF.const_rj4VCagc8JL84bI;
        int n342 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdny.const_0eolNJb1L9Ngw7J;
        int n343 = -n341 + -1;
        int n344 = n343 + (~(n342 - 1) + -1 & ~n343) - (-n341 + -1);
        int n345 = -n342 + -1;
        int n346 = n345 + (~(n341 - 1) + -1 & ~n345) - (-n342 + -1);
        int n347 = n346 + ((-n346 + -1 | ~n344) - ~n344);
        int n348 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduA.const_yu47UALSVV8DuAr;
        int n349 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo.const_K3VYH19MHbzLz9V;
        int n350 = -n348 + -1;
        int n351 = n350 + (~n349 + 1 + -1 & ~n350) - (-n348 + -1);
        int n352 = -n349 + -1;
        int n353 = n352 + (~(n348 - 1) + -1 & ~n352) - (-n349 + -1);
        int n354 = n353 + ((-n353 + -1 | ~n351) - ~n351);
        int n355 = -n347 + -1;
        int n356 = n355 + (~(n354 - 1) + -1 & ~n355) - (-n347 + -1);
        int n357 = -n354 + -1;
        int n358 = n357 + (~(n347 - 1) + -1 & ~n357) - (-n354 + -1);
        boolean hover2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdju(mouseX, mouseY, this.x + \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEB(this), this.y + Float.intBitsToFloat(n339 + ((-n339 + -1 | ~n338) - ~n338) - (n340 + (n339 & ~n340) - (-n338 + -1))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC.const_u0bgce8E9zllVVt ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF.const_FcsrSwQ4wLitUjL ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlL.const_RDSwrq4s5lXg4bD ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduq.const_WoVvx7IQqQWyqc2)), this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf() - Float.intBitsToFloat(n358 + ((-n358 + -1 | ~n356) - ~n356)));
        class_4587 class_45873 = context.method_51448();
        float f6 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEw(this) + this.width;
        int n359 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpd.const_GTN1bDp4U1YXKHm ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduy.const_dwD7k8SXBwbUcyR);
        int n360 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn.const_5y6NbSbtJKBR26l;
        int n361 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR.const_HlD95joAFbl4Gfv;
        int n362 = n361 + ((-n361 + -1 | ~n360) - ~n360);
        int n363 = ~n360 + 1 + -1;
        int n364 = ~(n361 - 1) + -1;
        int n365 = -n362 + -1;
        int n366 = n365 + (n363 + ((-n363 + -1 | ~n364) - ~n364) & ~n365) - (-n362 + -1);
        int n367 = n366 + ((-n366 + -1 | ~n359) - ~n359);
        int n368 = ~(n359 - 1) + -1;
        int n369 = ~(n366 - 1) + -1;
        int n370 = -n367 + -1;
        float f7 = this.y + Float.intBitsToFloat(n370 + (n368 + ((-n368 + -1 | ~n369) - ~n369) & ~n370) - (-n367 + -1));
        int n371 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxl.const_V2MqUA1tSaE9yMr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt.const_ViL6dz7VOsY62dD);
        int n372 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvE.const_YPL5AAJG4kVeOYi;
        int n373 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrh.const_7WF1GcNWa9Q46Ta;
        int n374 = -n372 + -1;
        int n375 = n373 + ((-n373 + -1 | ~n372) - ~n372) - (n374 + (n373 & ~n374) - (-n372 + -1));
        int n376 = n375 + ((-n375 + -1 | ~n371) - ~n371);
        int n377 = ~n371 + 1 + -1;
        int n378 = ~n375 + 1 + -1;
        int n379 = -n376 + -1;
        float f8 = Float.intBitsToFloat(n379 + (n377 + ((-n377 + -1 | ~n378) - ~n378) & ~n379) - (-n376 + -1));
        int n380 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduJ.const_XipfGQnHnOeJ25Q ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrn.const_wxlJ417T9BZtSAQ);
        int n381 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwI.const_MgCJ8J4CqMF4T77;
        int n382 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqb.const_hEYpnrEh2rJVW1d;
        int n383 = n382 + ((-n382 + -1 | ~n381) - ~n381);
        int n384 = ~(n381 - 1) + -1;
        int n385 = ~(n382 - 1) + -1;
        int n386 = -n383 + -1;
        int n387 = n386 + (n384 + ((-n384 + -1 | ~n385) - ~n385) & ~n386) - (-n383 + -1);
        int n388 = -n380 + -1;
        float f9 = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf() - Float.intBitsToFloat(n387 + ((-n387 + -1 | ~n380) - ~n380) - (n388 + (n387 & ~n388) - (-n380 + -1)));
        if (hover2) {
            int n389 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnV.const_wVEQuJGJ0iHewiy;
            int n390 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG.const_dqQ4GjBoKtIfTV0;
            int n391 = -n389 + -1;
            int n392 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsi.const_rPkEbAlm2YeiMty ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdno.const_VCqS23pAQJ13bxw);
            int n393 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI.const_cyVnnwuHTgWyBgB ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlQ.const_rzK7uWVJoieev6b);
            int n394 = n393 + ((-n393 + -1 | ~n392) - ~n392);
            int n395 = ~(n392 - 1) + -1;
            int n396 = ~n393 + 1 + -1;
            int n397 = -n394 + -1;
            color = new Color((int)((long)(n390 + ((-n390 + -1 | ~n389) - ~n389) - (n391 + (n390 & ~n391) - (-n389 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpK.const_rjt0LgLHOAnrPAr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwA.const_4db9MBctm4L4jIF))), n397 + (n395 + ((-n395 + -1 | ~n396) - ~n396) & ~n397) - (-n394 + -1));
        } else {
            int n398 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqQ.const_OpIfLwkSNFNt7HX ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdri.const_Q3DPoafNIUFlQCv);
            int n399 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoG.const_A3jVdW7Jgu9QiFf ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf.const_CVLLuNVzNRemP4L);
            int n400 = -n398 + -1;
            int n401 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ.const_jCsl1bOKjL4WlF9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdok.const_ObOozjthIag04Nn);
            int n402 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv.const_Ub6lbtij6KncPtL;
            int n403 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_l7CZ2kCYDJ439ee;
            int n404 = n403 + ((-n403 + -1 | ~n402) - ~n402);
            int n405 = ~n402 + 1 + -1;
            int n406 = ~n403 + 1 + -1;
            int n407 = -n404 + -1;
            int n408 = n407 + (n405 + ((-n405 + -1 | ~n406) - ~n406) & ~n407) - (-n404 + -1);
            int n409 = -n401 + -1;
            int n410 = n409 + (~n408 + 1 + -1 & ~n409) - (-n401 + -1);
            int n411 = -n408 + -1;
            int n412 = n411 + (~n401 + 1 + -1 & ~n411) - (-n408 + -1);
            color = new Color(n399 + ((-n399 + -1 | ~n398) - ~n398) - (n400 + (n399 & ~n400) - (-n398 + -1)), n412 + ((-n412 + -1 | ~n410) - ~n410));
        }
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjq(class_45873, f6, f7, f8, f9, color, color22);
        int n413 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu.const_T1LtQtMGdGNlk6J ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduz.const_ijkYioC9EADBdZ6);
        int n414 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxQ.const_ibyrP75dBgekEJB ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxa.const_TvlS2sKFXvSruDq);
        int n415 = -n413 + -1;
        int n416 = n415 + (~(n414 - 1) + -1 & ~n415) - (-n413 + -1);
        int n417 = -n414 + -1;
        int n418 = n417 + (~(n413 - 1) + -1 & ~n417) - (-n414 + -1);
        int n419 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqS.const_qqFwnfQRAJYA262 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq.const_P9egfio3APrcSmy);
        int n420 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ.const_vYq9lrmCnERDS3a;
        int n421 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtL.const_A2GBHfweyFDjOW2;
        int n422 = -n420 + -1;
        int n423 = n421 + ((-n421 + -1 | ~n420) - ~n420) - (n422 + (n421 & ~n422) - (-n420 + -1));
        int n424 = -n419 + -1;
        int n425 = n424 + (~n423 + 1 + -1 & ~n424) - (-n419 + -1);
        int n426 = -n423 + -1;
        int n427 = n426 + (~n419 + 1 + -1 & ~n426) - (-n423 + -1);
        int n428 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdye.const_iJOoxLsn9WOn1o0 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt.const_6an7OIiASlFrOIh);
        int n429 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux.const_9QVYKkgn3L42VU9;
        int n430 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY.const_6y3c4cW2LLGJIoF;
        int n431 = -n429 + -1;
        int n432 = n431 + (~n430 + 1 + -1 & ~n431) - (-n429 + -1);
        int n433 = -n430 + -1;
        int n434 = n433 + (~n429 + 1 + -1 & ~n433) - (-n430 + -1);
        int n435 = n434 + ((-n434 + -1 | ~n432) - ~n432);
        int n436 = -n428 + -1;
        int n437 = n436 + (~(n435 - 1) + -1 & ~n436) - (-n428 + -1);
        int n438 = -n435 + -1;
        int n439 = n438 + (~(n428 - 1) + -1 & ~n438) - (-n435 + -1);
        int n440 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsI.const_YVqGSOPNCD3j3e6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwI.const_Q7SL8jIFZxkVvJa);
        int n441 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmD.const_yRjdhlblQyFNLNN;
        int n442 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwg.const_Gg1BStTVOev27Mo;
        int n443 = n442 + ((-n442 + -1 | ~n441) - ~n441);
        int n444 = ~(n441 - 1) + -1;
        int n445 = ~n442 + 1 + -1;
        int n446 = -n443 + -1;
        int n447 = n446 + (n444 + ((-n444 + -1 | ~n445) - ~n445) & ~n446) - (-n443 + -1);
        int n448 = n447 + ((-n447 + -1 | ~n440) - ~n440);
        int n449 = ~(n440 - 1) + -1;
        int n450 = ~(n447 - 1) + -1;
        int n451 = -n448 + -1;
        int n452 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlR.const_aoIdrFxT5gv2TrE;
        int n453 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdya.const_WW5yAYgV77dbA1s;
        int n454 = -n452 + -1;
        int n455 = n453 + ((-n453 + -1 | ~n452) - ~n452) - (n454 + (n453 & ~n454) - (-n452 + -1));
        int n456 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt.const_MWQIl1IQ0byBTyO ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoM.const_dvNgs2Zo1sO2nkF);
        int n457 = -n455 + -1;
        int n458 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL.const_uEuDV5My9gH7qOu ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwo.const_rLcy77k4pJGqGbT);
        int n459 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqp.const_OLCzJOijChmgrvF;
        int n460 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrz.const_WLjdmdNqWga2pql;
        int n461 = -n459 + -1;
        int n462 = n460 + ((-n460 + -1 | ~n459) - ~n459) - (n461 + (n460 & ~n461) - (-n459 + -1));
        int n463 = n462 + ((-n462 + -1 | ~n458) - ~n458);
        int n464 = ~(n458 - 1) + -1;
        int n465 = ~n462 + 1 + -1;
        int n466 = -n463 + -1;
        int n467 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvz.const_rTMOVEkD2tfJdyt;
        int n468 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnM.const_1wYKlOdL61GerDq;
        int n469 = -n467 + -1;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjs(context.method_51448(), this.x + this.width, Math.max(this.y + Float.intBitsToFloat(n418 + ((-n418 + -1 | ~n416) - ~n416)) - \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEx(this) * ratio, this.y + Float.intBitsToFloat(n427 + ((-n427 + -1 | ~n425) - ~n425))), Float.intBitsToFloat(n439 + ((-n439 + -1 | ~n437) - ~n437)), Math.min((this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf() - Float.intBitsToFloat(n451 + (n449 + ((-n449 + -1 | ~n450) - ~n450) & ~n451) - (-n448 + -1))) * ratio, this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf() - Float.intBitsToFloat(n456 + ((-n456 + -1 | ~n455) - ~n455) - (n457 + (n456 & ~n457) - (-n455 + -1)))), new Color(n466 + (n464 + ((-n464 + -1 | ~n465) - ~n465) & ~n466) - (-n463 + -1), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdno.const_BOlCl1WZYJPIIDj ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduA.const_u1EtFYO19vopeTj)) ^ (long)(n468 + ((-n468 + -1 | ~n467) - ~n467) - (n469 + (n468 & ~n469) - (-n467 + -1))))));
        int n470 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrD.const_Jarti9JEF24BCei;
        int n471 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN.const_rI3Bcr6AVMV2Tbd;
        int n472 = -n470 + -1;
        int n473 = n471 + ((-n471 + -1 | ~n470) - ~n470) - (n472 + (n471 & ~n472) - (-n470 + -1));
        int n474 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlF.const_slFtL8Kyd2wunLw ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvh.const_TW6nNyEnWWpCoD7);
        int n475 = -n473 + -1;
        int n476 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvl.const_kFa9iCd27bIvqhk;
        int n477 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxK.const_8NwmMpE98leTPt4;
        int n478 = -n476 + -1;
        int n479 = n478 + (~n477 + 1 + -1 & ~n478) - (-n476 + -1);
        int n480 = -n477 + -1;
        int n481 = n480 + (~n476 + 1 + -1 & ~n480) - (-n477 + -1);
        int n482 = n481 + ((-n481 + -1 | ~n479) - ~n479);
        int n483 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrw.const_CpH52pKLEnG1ELP ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsh.const_rlQlD5cN0QHrjtr);
        int n484 = -n482 + -1;
        int n485 = n484 + (~n483 + 1 + -1 & ~n484) - (-n482 + -1);
        int n486 = -n483 + -1;
        int n487 = n486 + (~n482 + 1 + -1 & ~n486) - (-n483 + -1);
        int n488 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu.const_BDSUoFGsy50sthg ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduu.const_D3bUnSBANOboatV);
        int n489 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpr.const_JrSl6FWKYwISTWu ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsA.const_kmay6F0GOEPrMnk);
        int n490 = -n488 + -1;
        int n491 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC.const_jGKq5R72QeaUp6r ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmP.const_6me7VgjpWthq5Le);
        int n492 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj.const_gOlf122wWDpQZgU ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwD.const_T1IwBqrEOp0nsOo);
        int n493 = -n491 + -1;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjp(context.method_51448(), this.x + \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEq(this) - Float.intBitsToFloat(n474 + ((-n474 + -1 | ~n473) - ~n473) - (n475 + (n474 & ~n475) - (-n473 + -1))), this.y + Float.intBitsToFloat(n487 + ((-n487 + -1 | ~n485) - ~n485)), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEy(this) + this.width + Float.intBitsToFloat(n489 + ((-n489 + -1 | ~n488) - ~n488) - (n490 + (n489 & ~n490) - (-n488 + -1))), this.y + Float.intBitsToFloat(n492 + ((-n492 + -1 | ~n491) - ~n491) - (n493 + (n492 & ~n493) - (-n491 + -1))), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtS.const_W9JQSvmn1Fuo2dq ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpO.const_hT9e4lkd0tGInrL)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf.const_2AdplfgrJSIdaot ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA.const_Q9SvoDWGnyyjBsT))));
        int n494 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsm.const_6y1pzjqxwrmOiE0 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG.const_OOIOFn86GvIuKRS);
        int n495 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoD.const_AdC0SdOe125gACa;
        int n496 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrL.const_2Dro7Orsg1Sz5aW;
        int n497 = -n495 + -1;
        int n498 = n497 + (~n496 + 1 + -1 & ~n497) - (-n495 + -1);
        int n499 = -n496 + -1;
        int n500 = n499 + (~n495 + 1 + -1 & ~n499) - (-n496 + -1);
        int n501 = n500 + ((-n500 + -1 | ~n498) - ~n498);
        int n502 = n501 + ((-n501 + -1 | ~n494) - ~n494);
        int n503 = ~n494 + 1 + -1;
        int n504 = ~n501 + 1 + -1;
        int n505 = -n502 + -1;
        int n506 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpk.const_eIaWKwaJO0Rtj6Y;
        int n507 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf.const_DRaAEVUqwjDdBdG;
        int n508 = n507 + ((-n507 + -1 | ~n506) - ~n506);
        int n509 = ~n506 + 1 + -1;
        int n510 = ~(n507 - 1) + -1;
        int n511 = -n508 + -1;
        int n512 = n511 + (n509 + ((-n509 + -1 | ~n510) - ~n510) & ~n511) - (-n508 + -1);
        int n513 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwc.const_ednrtjMDxQ9dexf;
        int n514 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_td01I1BIc1abteb;
        int n515 = -n513 + -1;
        int n516 = n515 + (~(n514 - 1) + -1 & ~n515) - (-n513 + -1);
        int n517 = -n514 + -1;
        int n518 = n517 + (~n513 + 1 + -1 & ~n517) - (-n514 + -1);
        int n519 = n518 + ((-n518 + -1 | ~n516) - ~n516);
        int n520 = n519 + ((-n519 + -1 | ~n512) - ~n512);
        int n521 = ~n512 + 1 + -1;
        int n522 = ~n519 + 1 + -1;
        int n523 = -n520 + -1;
        int n524 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM.const_ShbzZ2MgFDL7tlO ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoU.const_V6BWJBIjNJAnqTw);
        int n525 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoh.const_Fwto1WoObJbtIyd ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf.const_BSki41rTSQdzUe1);
        int n526 = -n524 + -1;
        int n527 = n526 + (~n525 + 1 + -1 & ~n526) - (-n524 + -1);
        int n528 = -n525 + -1;
        int n529 = n528 + (~(n524 - 1) + -1 & ~n528) - (-n525 + -1);
        int n530 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnV.const_Thmpxlwb9kHUZKP;
        int n531 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH.const_oakVXBjYGIJoJT6;
        int n532 = -n530 + -1;
        int n533 = n532 + (~n531 + 1 + -1 & ~n532) - (-n530 + -1);
        int n534 = -n531 + -1;
        int n535 = n534 + (~(n530 - 1) + -1 & ~n534) - (-n531 + -1);
        int n536 = n535 + ((-n535 + -1 | ~n533) - ~n533);
        int n537 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf.const_mUbGluXw8AQmMh5;
        int n538 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_2U7vw6bbtr4Oevz;
        int n539 = -n537 + -1;
        int n540 = n538 + ((-n538 + -1 | ~n537) - ~n537) - (n539 + (n538 & ~n539) - (-n537 + -1));
        int n541 = n540 + ((-n540 + -1 | ~n536) - ~n536);
        int n542 = ~n536 + 1 + -1;
        int n543 = ~(n540 - 1) + -1;
        int n544 = -n541 + -1;
        int n545 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj.const_jtDsWrOxIPIcrgg ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsO.const_hElwyQpWryuiL2v);
        int n546 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvZ.const_cd9NNL9Y1DAOCNu ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxy.const_619wo7LrjnjqkKk);
        int n547 = n546 + ((-n546 + -1 | ~n545) - ~n545);
        int n548 = ~n545 + 1 + -1;
        int n549 = ~n546 + 1 + -1;
        int n550 = -n547 + -1;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjp(context.method_51448(), this.x + this.width - Float.intBitsToFloat(n505 + (n503 + ((-n503 + -1 | ~n504) - ~n504) & ~n505) - (-n502 + -1)), this.y + Float.intBitsToFloat(n523 + (n521 + ((-n521 + -1 | ~n522) - ~n522) & ~n523) - (-n520 + -1)), this.x + this.width + Float.intBitsToFloat(n529 + ((-n529 + -1 | ~n527) - ~n527)), this.y + Float.intBitsToFloat(n544 + (n542 + ((-n542 + -1 | ~n543) - ~n543) & ~n544) - (-n541 + -1)), n550 + (n548 + ((-n548 + -1 | ~n549) - ~n549) & ~n550) - (-n547 + -1));
        RenderSystem.disableBlend();
        if (this.scrolling) {
            int n551 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsv.const_e6R4pj4Lj9nvgfj;
            int n552 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF.const_egQzgnk162WGSYU;
            int n553 = -n551 + -1;
            int n554 = n552 + ((-n552 + -1 | ~n551) - ~n551) - (n553 + (n552 & ~n553) - (-n551 + -1));
            int n555 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtt.const_i5jY4GOqWo3rdrX;
            int n556 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdva.const_hfx6rIcwa52qFIW;
            int n557 = n556 + ((-n556 + -1 | ~n555) - ~n555);
            int n558 = ~(n555 - 1) + -1;
            int n559 = ~n556 + 1 + -1;
            int n560 = -n557 + -1;
            int n561 = n560 + (n558 + ((-n558 + -1 | ~n559) - ~n559) & ~n560) - (-n557 + -1);
            int n562 = -n554 + -1;
            int n563 = n562 + (~n561 + 1 + -1 & ~n562) - (-n554 + -1);
            int n564 = -n561 + -1;
            int n565 = n564 + (~n554 + 1 + -1 & ~n564) - (-n561 + -1);
            int n566 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl.const_l47YOMrtlukYhkT ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpb.const_VeW21iQwykGZefi);
            int n567 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_IB97TVIn2HhSB7r ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvQ.const_R822IH26vs5jVy0);
            int n568 = -n566 + -1;
            float diff = ((float)mouseY - this.y - Float.intBitsToFloat(n565 + ((-n565 + -1 | ~n563) - ~n563))) / (this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf() - Float.intBitsToFloat(n567 + ((-n567 + -1 | ~n566) - ~n566) - (n568 + (n567 & ~n568) - (-n566 + -1))));
            this.scrollOffset = -(diff * this.maxElementsHeight);
            int n569 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmv.const_1WgklpFtF7Yr0NG ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdov.const_IlLSDEAFU4PdJuo);
            int n570 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvg.const_q7JiTIQrIUMTjse ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpY.const_1tVYINq4I6u4aYy);
            int n571 = -n569 + -1;
            int n572 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo.const_xQGSBJOQOEBI4lc ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpJ.const_1eicogJOiTHtto5);
            int n573 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT.const_NoQlPgDpFg46NPS;
            int n574 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq.const_1l36u2DAvntiXQI;
            int n575 = -n573 + -1;
            int n576 = n574 + ((-n574 + -1 | ~n573) - ~n573) - (n575 + (n574 & ~n575) - (-n573 + -1));
            int n577 = n576 + ((-n576 + -1 | ~n572) - ~n572);
            int n578 = ~n572 + 1 + -1;
            int n579 = ~n576 + 1 + -1;
            int n580 = -n577 + -1;
            this.scrollOffset = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfw(this.scrollOffset, -this.maxElementsHeight + (this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf() - Float.intBitsToFloat(n570 + ((-n570 + -1 | ~n569) - ~n569) - (n571 + (n570 & ~n571) - (-n569 + -1)))), Float.intBitsToFloat(n580 + (n578 + ((-n578 + -1 | ~n579) - ~n579) & ~n580) - (-n577 + -1)));
        }
        this.hoveringWindow = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdju(mouseX, mouseY, this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdDZ(), this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEb(), this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEd(), this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf());
        int n581 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoJ.const_QqwwmtZUQyUnVtv;
        int n582 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ.const_67WnFFgg1LFC8wT;
        int n583 = -n581 + -1;
        int n584 = n583 + (~(n582 - 1) + -1 & ~n583) - (-n581 + -1);
        int n585 = -n582 + -1;
        int n586 = n585 + (~(n581 - 1) + -1 & ~n585) - (-n582 + -1);
        int n587 = n586 + ((-n586 + -1 | ~n584) - ~n584);
        int n588 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoK.const_tSIOjJtdy4oxr09;
        int n589 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtc.const_iDaRNQfAOkp4DGC;
        int n590 = -n588 + -1;
        int n591 = n590 + (~n589 + 1 + -1 & ~n590) - (-n588 + -1);
        int n592 = -n589 + -1;
        int n593 = n592 + (~n588 + 1 + -1 & ~n592) - (-n589 + -1);
        int n594 = n593 + ((-n593 + -1 | ~n591) - ~n591);
        int n595 = n594 + ((-n594 + -1 | ~n587) - ~n587);
        int n596 = ~(n587 - 1) + -1;
        int n597 = ~n594 + 1 + -1;
        int n598 = -n595 + -1;
        int n599 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw.const_OsgRQY50wnt7EyE;
        int n600 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC.const_l2ty2RLDUK7HtQq;
        int n601 = -n599 + -1;
        int n602 = n601 + (~(n600 - 1) + -1 & ~n601) - (-n599 + -1);
        int n603 = -n600 + -1;
        int n604 = n603 + (~n599 + 1 + -1 & ~n603) - (-n600 + -1);
        int n605 = n604 + ((-n604 + -1 | ~n602) - ~n602);
        int n606 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS.const_G1NAgtGeiyT1H2q;
        int n607 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmI.const_hbnl5DGOTJYUkjy;
        int n608 = -n606 + -1;
        int n609 = n607 + ((-n607 + -1 | ~n606) - ~n606) - (n608 + (n607 & ~n608) - (-n606 + -1));
        int n610 = -n605 + -1;
        int n611 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv.const_J97wADi8zQd1YPk;
        int n612 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt.const_7gRINoEWeMUvSql;
        int n613 = -n611 + -1;
        int n614 = n612 + ((-n612 + -1 | ~n611) - ~n611) - (n613 + (n612 & ~n613) - (-n611 + -1));
        int n615 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwY.const_lGndU4SJMAAlcbn;
        int n616 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduy.const_LxYwhaDdlKaIqPL;
        int n617 = n616 + ((-n616 + -1 | ~n615) - ~n615);
        int n618 = ~n615 + 1 + -1;
        int n619 = ~(n616 - 1) + -1;
        int n620 = -n617 + -1;
        int n621 = n620 + (n618 + ((-n618 + -1 | ~n619) - ~n619) & ~n620) - (-n617 + -1);
        int n622 = -n614 + -1;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjp(context.method_51448(), this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdDZ() + this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEd(), this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEb() + this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf() - Float.intBitsToFloat(n598 + (n596 + ((-n596 + -1 | ~n597) - ~n597) & ~n598) - (-n595 + -1)), this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdDZ() + this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEd() + Float.intBitsToFloat(n609 + ((-n609 + -1 | ~n605) - ~n605) - (n610 + (n609 & ~n610) - (-n605 + -1))), this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEb() + this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf() - Float.intBitsToFloat(n621 + ((-n621 + -1 | ~n614) - ~n614) - (n622 + (n621 & ~n622) - (-n614 + -1))), color22.getRGB());
        int n623 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_TaQ8ULuV1E8Wotv;
        int n624 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwf.const_dIjdbiSffDSqqWr;
        int n625 = -n623 + -1;
        int n626 = n624 + ((-n624 + -1 | ~n623) - ~n623) - (n625 + (n624 & ~n625) - (-n623 + -1));
        int n627 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN.const_LfjL8ow17fPl0Fo;
        int n628 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduS.const_uJ4CtvYqQpoTpWe;
        int n629 = -n627 + -1;
        int n630 = n628 + ((-n628 + -1 | ~n627) - ~n627) - (n629 + (n628 & ~n629) - (-n627 + -1));
        int n631 = -n626 + -1;
        int n632 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdog.const_J2iMK8Xa2SgnFQn ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlF.const_MABFJeIiUm2w4Cx);
        int n633 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdus.const_9OtO7jwEVWji85T ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwj.const_9v7ypAnI2b5jxDS);
        int n634 = -n632 + -1;
        int n635 = n634 + (~(n633 - 1) + -1 & ~n634) - (-n632 + -1);
        int n636 = -n633 + -1;
        int n637 = n636 + (~n632 + 1 + -1 & ~n636) - (-n633 + -1);
        int n638 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr.const_eb2SwrwBbgcmr1q;
        int n639 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnL.const_BPbUTsg3AB7ptm2;
        int n640 = -n638 + -1;
        int n641 = n640 + (~n639 + 1 + -1 & ~n640) - (-n638 + -1);
        int n642 = -n639 + -1;
        int n643 = n642 + (~(n638 - 1) + -1 & ~n642) - (-n639 + -1);
        int n644 = n643 + ((-n643 + -1 | ~n641) - ~n641);
        int n645 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduP.const_Avgy6fd7BVd0xO4;
        int n646 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxY.const_Ga06vSwyqgbu9kX;
        int n647 = n646 + ((-n646 + -1 | ~n645) - ~n645);
        int n648 = ~n645 + 1 + -1;
        int n649 = ~(n646 - 1) + -1;
        int n650 = -n647 + -1;
        int n651 = n650 + (n648 + ((-n648 + -1 | ~n649) - ~n649) & ~n650) - (-n647 + -1);
        int n652 = n651 + ((-n651 + -1 | ~n644) - ~n644);
        int n653 = ~n644 + 1 + -1;
        int n654 = ~(n651 - 1) + -1;
        int n655 = -n652 + -1;
        int n656 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmU.const_ajaltbN12DVudN1 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp.const_pBdhAtgiqnxN84s);
        int n657 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS.const_X0P1vWLPg15LlLD ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdql.const_tAbPYX3ddtNnnLd);
        int n658 = n657 + ((-n657 + -1 | ~n656) - ~n656);
        int n659 = ~n656 + 1 + -1;
        int n660 = ~(n657 - 1) + -1;
        int n661 = -n658 + -1;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjp(context.method_51448(), this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdDZ() + this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEd() + Float.intBitsToFloat(n630 + ((-n630 + -1 | ~n626) - ~n626) - (n631 + (n630 & ~n631) - (-n626 + -1))), this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEb() + this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf() - Float.intBitsToFloat(n637 + ((-n637 + -1 | ~n635) - ~n635)), this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdDZ() + this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEd() + Float.intBitsToFloat(n655 + (n653 + ((-n653 + -1 | ~n654) - ~n654) & ~n655) - (-n652 + -1)), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEC(this) + this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf() - Float.intBitsToFloat(n661 + (n659 + ((-n659 + -1 | ~n660) - ~n660) & ~n661) - (-n658 + -1)), color22.getRGB());
    }

    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdDU(double mouseX, double mouseY, int button) {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnN.const_zV2yE2nIDYyFT4e;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpC.const_gtBQ9T7HJroR6M0;
        int n4 = -n2 + -1;
        int n5 = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
        int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv.const_Dzo6pBmzGihWgJG;
        int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoI.const_i2lYGwBNdW2TDCd;
        int n8 = -n6 + -1;
        int n9 = n7 + ((-n7 + -1 | ~n6) - ~n6) - (n8 + (n7 & ~n8) - (-n6 + -1));
        int n10 = n9 + ((-n9 + -1 | ~n5) - ~n5);
        int n11 = ~n5 + 1 + -1;
        int n12 = ~n9 + 1 + -1;
        int n13 = -n10 + -1;
        int n14 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC.const_AYz6JdmkwsRfUcQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC.const_S145ymzJznE6tj6);
        int n15 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA.const_JhdIVnLJWoyFx1g ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsL.const_FMzWNBbnG86mi9a);
        int n16 = n15 + ((-n15 + -1 | ~n14) - ~n14);
        int n17 = ~n14 + 1 + -1;
        int n18 = ~(n15 - 1) + -1;
        int n19 = -n16 + -1;
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdju(mouseX, mouseY, this.x + this.width - Float.intBitsToFloat(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1)), this.y + Float.intBitsToFloat(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduL.const_nlKCLlYtBlSaY94 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlU.const_s9I5eOsSEwAv9sK ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdso.const_AewjGBDVpORFG8i ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV.const_krmnfi1VPqg2J2q)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdne.const_enou9JJIdzz2gB6 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpV.const_qBnCofB4zJjBgbB ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqg.const_SimbVo7nDk8wFsA ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb.const_tJvvBZSS7VwEgeO)))) {
            int n20 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmV.const_BGTKXdYFvIeSBSB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduJ.const_CA4ybvjbWdbNzlo);
            int n21 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduD.const_ell1IUBZoAW1NDL;
            int n22 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG.const_Z5KRDu6I6Wv2bbi;
            int n23 = -n21 + -1;
            int n24 = n22 + ((-n22 + -1 | ~n21) - ~n21) - (n23 + (n22 & ~n23) - (-n21 + -1));
            int n25 = -n20 + -1;
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEl(n24 + ((-n24 + -1 | ~n20) - ~n20) - (n25 + (n24 & ~n25) - (-n20 + -1)));
            return;
        }
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdju(mouseX, mouseY, this.x, this.y, this.width, Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsD.const_ThNgYbIwJWciqTN ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpi.const_PWDCUvJVk2esjaE ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmL.const_sDmFFHtw0Fn9wAm ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxl.const_Sbxi3eJA8FAAFYG)))) {
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdde.draggingWindow == null) {
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEz(this, (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh.const_Oqrjp1vfNNFk2oF ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_X2v24jrvDAAxXO5)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtx.const_1iDnADp6NL2LfAZ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmd.const_Rw3YBvaOT4reMV8))));
            }
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdde.draggingWindow == null) {
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdde.draggingWindow = this;
            }
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdde.lastClickedWindow = this;
            this.dragX = (int)(mouseX - (double)this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdDZ());
            this.dragY = (int)(mouseY - (double)this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEb());
            return;
        }
        int n26 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv.const_DVoIiyL7Shjvs6Q;
        int n27 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV.const_EFYMDln0JhW2LPd;
        int n28 = -n26 + -1;
        int n29 = n28 + (~(n27 - 1) + -1 & ~n28) - (-n26 + -1);
        int n30 = -n27 + -1;
        int n31 = n30 + (~n26 + 1 + -1 & ~n30) - (-n27 + -1);
        int n32 = n31 + ((-n31 + -1 | ~n29) - ~n29);
        int n33 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqk.const_azFNfMwwrBGRHQk;
        int n34 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW.const_DoobpHhnEmbRcU4;
        int n35 = -n33 + -1;
        int n36 = n35 + (~(n34 - 1) + -1 & ~n35) - (-n33 + -1);
        int n37 = -n34 + -1;
        int n38 = n37 + (~(n33 - 1) + -1 & ~n37) - (-n34 + -1);
        int n39 = n38 + ((-n38 + -1 | ~n36) - ~n36);
        int n40 = -n32 + -1;
        int n41 = n40 + (~(n39 - 1) + -1 & ~n40) - (-n32 + -1);
        int n42 = -n39 + -1;
        int n43 = n42 + (~n32 + 1 + -1 & ~n42) - (-n39 + -1);
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdju(mouseX, mouseY, this.x + this.width, \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEr(this) + this.height - Float.intBitsToFloat(n43 + ((-n43 + -1 | ~n41) - ~n41)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj.const_oYe6tNfEMYysqlS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmz.const_VBgTs0lOmA7RNuA ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsV.const_2pD62byBb8khsjW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqE.const_nsIrMcti8klGYaf)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqF.const_NfSGif8wAIBx0PH ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwi.const_zI0wOrXIqQbSvIn ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt.const_dLwHFt4kqnFjAMV ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpi.const_cbQAYZnZ2PUGSOG)))) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdde.lastClickedWindow = this;
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEs(this, (int)(mouseX - (double)this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEd()));
            this.dragY = (int)(mouseY - (double)this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf());
            int n44 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsm.const_eSpJWrBEoTh9FVT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxN.const_en0dn9GL4KQ7ucK);
            int n45 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdox.const_ZBAVD5DgbBKsmBX ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdny.const_BIqygpnqwkSYXUv);
            int n46 = -n44 + -1;
            this.scaling = n45 + ((-n45 + -1 | ~n44) - ~n44) - (n46 + (n45 & ~n46) - (-n44 + -1));
            return;
        }
        int n47 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvK.const_GafN4Gsv6xDCnYo;
        int n48 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp.const_wYMEMAXlAJIKtKV;
        int n49 = n48 + ((-n48 + -1 | ~n47) - ~n47);
        int n50 = ~(n47 - 1) + -1;
        int n51 = ~(n48 - 1) + -1;
        int n52 = -n49 + -1;
        int n53 = n52 + (n50 + ((-n50 + -1 | ~n51) - ~n51) & ~n52) - (-n49 + -1);
        int n54 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsY.const_7KqV4vGmIqBhelA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoJ.const_NSQ97TfJZaGbDjS);
        int n55 = -n53 + -1;
        int n56 = n55 + (~(n54 - 1) + -1 & ~n55) - (-n53 + -1);
        int n57 = -n54 + -1;
        int n58 = n57 + (~(n53 - 1) + -1 & ~n57) - (-n54 + -1);
        int n59 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxc.const_TMDh7lIWr8odY8d;
        int n60 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmO.const_LbjMtDpr9xs9B5M;
        int n61 = n60 + ((-n60 + -1 | ~n59) - ~n59);
        int n62 = ~n59 + 1 + -1;
        int n63 = ~n60 + 1 + -1;
        int n64 = -n61 + -1;
        int n65 = n64 + (n62 + ((-n62 + -1 | ~n63) - ~n63) & ~n64) - (-n61 + -1);
        int n66 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF.const_yQDwFJs8twitPyT;
        int n67 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdun.const_ORi7KGE8ryPwyD7;
        int n68 = -n66 + -1;
        int n69 = n68 + (~n67 + 1 + -1 & ~n68) - (-n66 + -1);
        int n70 = -n67 + -1;
        int n71 = n70 + (~(n66 - 1) + -1 & ~n70) - (-n67 + -1);
        int n72 = n71 + ((-n71 + -1 | ~n69) - ~n69);
        int n73 = -n65 + -1;
        int n74 = n73 + (~(n72 - 1) + -1 & ~n73) - (-n65 + -1);
        int n75 = -n72 + -1;
        int n76 = n75 + (~(n65 - 1) + -1 & ~n75) - (-n72 + -1);
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdju(mouseX, mouseY, this.x + this.width, this.y + Float.intBitsToFloat(n58 + ((-n58 + -1 | ~n56) - ~n56)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsI.const_3yixgfvHrrCJDtq ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdup.const_dgTE7AN4FpnEKAX ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsw.const_IGIiw92qrQhZB5J ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC.const_yRlYyFvv7ovQMl0)), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdED(this) - Float.intBitsToFloat(n76 + ((-n76 + -1 | ~n74) - ~n74)))) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdde.lastClickedWindow = this;
            this.dragX = (int)(mouseX - (double)this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEd());
            this.dragY = (int)(mouseY - (double)this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf());
            this.scrolling = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm.const_J6WgMo6UkIddZin ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru.const_d52NY4VD3KvUpyy)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV.const_j2FL5JL4qGqdtDY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT.const_q2G4ekgLGJm6gr7)));
        }
    }

    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdDV(int keyCode, int scanCode, int modifiers) {
    }

    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdDW(char key, int keyCode) {
    }

    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdDX(int i2) {
        if (this.hoveringWindow) {
            int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdum.const_j9fAhobeALk7Gbo;
            int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF.const_9gjbrB7JWf21JG1;
            int n4 = -n2 + -1;
            int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
            int n6 = -n3 + -1;
            int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
            this.scrollOffset += (float)(i2 * (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxz.const_t6o8jQevv4AJNBb ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduO.const_LuBdIDyjwhiqQRL)) ^ (long)(n7 + ((-n7 + -1 | ~n5) - ~n5))));
            int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmR.const_VdDvK00oAYUJw6P;
            int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu.const_jxxLvsrIt6NoFAh;
            int n10 = n9 + ((-n9 + -1 | ~n8) - ~n8);
            int n11 = ~n8 + 1 + -1;
            int n12 = ~n9 + 1 + -1;
            int n13 = -n10 + -1;
            int n14 = n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1);
            int n15 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM.const_r91ipaM7MbqJxjv ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxC.const_K6o7VmS6dSIEYep);
            int n16 = -n14 + -1;
            int n17 = n16 + (~n15 + 1 + -1 & ~n16) - (-n14 + -1);
            int n18 = -n15 + -1;
            int n19 = n18 + (~(n14 - 1) + -1 & ~n18) - (-n15 + -1);
            int n20 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqz.const_6wTB3PGpYaWWxex ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo.const_dMQETCODjObi3yB);
            int n21 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvA.const_xSI2ooqpTFwkffk ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnv.const_gDJMd2kVshhO7p9);
            int n22 = -n20 + -1;
            int n23 = n22 + (~n21 + 1 + -1 & ~n22) - (-n20 + -1);
            int n24 = -n21 + -1;
            int n25 = n24 + (~n20 + 1 + -1 & ~n24) - (-n21 + -1);
            this.scrollOffset = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfw(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEA(this), -this.maxElementsHeight + (this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf() - Float.intBitsToFloat(n19 + ((-n19 + -1 | ~n17) - ~n17))), Float.intBitsToFloat(n25 + ((-n25 + -1 | ~n23) - ~n23)));
        }
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdDY(double mouseX, double mouseY, int button) {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduk.const_O7VpcL0wzJH4uoA ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduj.const_1WeKa1toQDOE1Su);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvx.const_LRyrTlx3sx2ve8k ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwB.const_Tbh6gQM6lOlBqoH);
        int n4 = -n2 + -1;
        int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
        this.dragging = n7 + ((-n7 + -1 | ~n5) - ~n5);
        int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdos.const_UZBxS6tpByB6gdq;
        int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmg.const_qbix6d1XJ9RAddg;
        int n10 = -n8 + -1;
        this.scaling = (int)((long)(n9 + ((-n9 + -1 | ~n8) - ~n8) - (n10 + (n9 & ~n10) - (-n8 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpt.const_w0eb9tt7aDa7NwV ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrU.const_YfRYaQV7UqlH27d)));
        int n11 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmS.const_Jip1zcW9DjlW1jn ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoo.const_AsbxeNcg1GqVJqp);
        int n12 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnT.const_pOtsy8x8GlrnNGV ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtt.const_xtYBOIQCWNOwQO5);
        int n13 = -n11 + -1;
        this.scrolling = n12 + ((-n12 + -1 | ~n11) - ~n11) - (n13 + (n12 & ~n13) - (-n11 + -1));
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdde.draggingWindow = null;
    }

    protected float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdDZ() {
        return this.x;
    }

    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEa(float x2) {
        this.x = x2;
    }

    protected float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEb() {
        return this.y;
    }

    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEc(float y2) {
        this.y = y2;
    }

    protected float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEd() {
        return this.width;
    }

    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEe(float width) {
        this.width = width;
    }

    protected float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf() {
        return this.height;
    }

    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEg(float height) {
        this.height = height;
    }

    protected float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEh() {
        return this.prevScrollOffset;
    }

    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEi() {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc.const_lirsmnApyyrPLft;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxi.const_l6njde2kXgjaRF6;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqb.const_vscbDvASw9xDgNy;
        int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoc.const_BD1BjG6RecniW1B;
        int n11 = n10 + ((-n10 + -1 | ~n9) - ~n9);
        int n12 = ~n9 + 1 + -1;
        int n13 = ~n10 + 1 + -1;
        int n14 = -n11 + -1;
        int n15 = n14 + (n12 + ((-n12 + -1 | ~n13) - ~n13) & ~n14) - (-n11 + -1);
        int n16 = n15 + ((-n15 + -1 | ~n8) - ~n8);
        int n17 = ~(n8 - 1) + -1;
        int n18 = ~(n15 - 1) + -1;
        int n19 = -n16 + -1;
        this.prevScrollOffset = Float.intBitsToFloat(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1));
        int n20 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwC.const_atJKiLvI34kv2W7;
        int n21 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwF.const_8PUQm2bv6RGzy2V;
        int n22 = -n20 + -1;
        int n23 = n22 + (~n21 + 1 + -1 & ~n22) - (-n20 + -1);
        int n24 = -n21 + -1;
        int n25 = n24 + (~n20 + 1 + -1 & ~n24) - (-n21 + -1);
        int n26 = n25 + ((-n25 + -1 | ~n23) - ~n23);
        int n27 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB.const_tMNjYvd1eQyHg94 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrs.const_VXnw77Qqjp0LG3g);
        int n28 = -n26 + -1;
        this.scrollOffset = Float.intBitsToFloat(n27 + ((-n27 + -1 | ~n26) - ~n26) - (n28 + (n27 & ~n28) - (-n26 + -1)));
    }

    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEj(float maxElementsHeight) {
        this.maxElementsHeight = maxElementsHeight;
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEk() {
        return this.visible;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEl(boolean visible) {
        this.visible = visible;
    }

    public class_2960 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEm() {
        return this.icon;
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEn(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.x;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEo(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddA \u022b\ufffd\ufffd\u00fb\ufffd\ufffddA2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddA2.clientColor;
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEp(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.width;
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEq(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.width;
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEr(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.y;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEs(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2, float f2) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.dragX = f2;
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEt(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.width;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffddA \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEu() {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddA.INSTANCE;
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEv(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.x;
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEw(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.x;
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEx(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.scrollOffset;
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEy(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.x;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2, boolean bl) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.dragging = bl;
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.scrollOffset;
    }

    private static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEp(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2);
    }

    private static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEb();
    }

    private static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdED(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddd \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffddd2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdEf();
    }
}

