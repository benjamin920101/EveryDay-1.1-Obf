/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddt
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_241
 *  net.minecraft.class_243
 *  net.minecraft.class_2708
 *  net.minecraft.class_286
 *  net.minecraft.class_287
 *  net.minecraft.class_289
 *  net.minecraft.class_290
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_4587
 *  net.minecraft.class_757
 *  net.minecraft.class_9801
 *  org.joml.Matrix4f
 *  org.lwjgl.opengl.GL11
 */
package dev.luminous.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdac;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdam;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdig;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdii;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdna;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdno;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdns;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdob;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdol;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdor;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdow;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdph;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdra;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdri;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdse;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdso;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdte;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdto;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdts;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdty;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdua;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdud;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdug;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdui;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdup;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdur;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdus;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdut;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdve;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdws;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdww;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdya;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdye;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyf;
import java.awt.Color;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2708;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_9801;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffddq {
    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl INSTANCE;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif any;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii timer;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif up;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif grim;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig color;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii circleSize;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif fade;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii segments;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii range;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii timeoutTicks;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii steps;
    private final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii priority;
    boolean resetMove;
    boolean applyTimer;
    class_243 targetPos;
    private class_2338 holePos;
    private int stuckTicks;
    private int enabledTicks;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl() {
        super(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdve.const_iQW3GAGIi6j2Xip))))), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTI(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC.const_KIB7GpGr3uSPBwi))))), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddp.Movement);
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb.const_SxVyIM5sJQISbSB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdor.const_ScqZbohOLmzFEQD);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsJ.const_KsJrpbywlA2rpja;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq.const_bbj9AYaEA4o7U9L;
        int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
        int n6 = ~n3 + 1 + -1;
        int n7 = ~(n4 - 1) + -1;
        int n8 = -n5 + -1;
        int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
        int n10 = -n2 + -1;
        this.any = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTJ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtn.const_uWg3ewxo6K9irSl))))), n9 + ((-n9 + -1 | ~n2) - ~n2) - (n10 + (n9 & ~n10) - (-n2 + -1))));
        this.timer = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTK(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI.const_cbLFhTd7y0zgzJG))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom.const_ONbv55SgoHSZNl1 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpH.const_lP9Wbf5UWyAeYGj ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxm.const_billv129rOgoeJp ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsh.const_evpvsoSAUa4KvOI)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnH.const_9QSG2Yr2j7uNQbI ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf.const_z61G4tiWkuxna61 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlY.const_zNOylSQsGwDiEDJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt.const_YvbwMgLBVMh3Sn7)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre.const_MwrjVGzEyZqDN13 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp.const_0LTwh2b6nDDIGST ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdts.const_gNH1KQJIaeFrYAb ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV.const_jVAcq71T1bdTmYX)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoR.const_Pg8I8IRVycAGdIZ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr.const_g1GDcDyV2hLywOv ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoR.const_STq4uAGIZv9bwli ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ.const_W9eq0fVLDwdrbNj))));
        int n11 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnU.const_2qBRfUZtw46j42J;
        int n12 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdts.const_Uk3OOGBQiAYRMoi;
        int n13 = -n11 + -1;
        int n14 = n13 + (~(n12 - 1) + -1 & ~n13) - (-n11 + -1);
        int n15 = -n12 + -1;
        int n16 = n15 + (~(n11 - 1) + -1 & ~n15) - (-n12 + -1);
        this.up = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvn.const_Bg6al7tNtmOahV5))))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmz.const_NcUmLsiEE66PwjG ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR.const_7BtlrSYEhLoFRMv)) ^ (long)(n16 + ((-n16 + -1 | ~n14) - ~n14)))));
        int n17 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs.const_o4DJW5Vw6kpjgef ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdol.const_nJbG2w6xzY2Xh2X);
        int n18 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrN.const_2Gr9lq6yiRGqgU2;
        int n19 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm.const_Aoyuw4H7wuwcw7d;
        int n20 = n19 + ((-n19 + -1 | ~n18) - ~n18);
        int n21 = ~n18 + 1 + -1;
        int n22 = ~(n19 - 1) + -1;
        int n23 = -n20 + -1;
        int n24 = n23 + (n21 + ((-n21 + -1 | ~n22) - ~n22) & ~n23) - (-n20 + -1);
        int n25 = -n17 + -1;
        this.grim = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTL(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdws.const_VlQBq4eYpVII9Sw))))), n24 + ((-n24 + -1 | ~n17) - ~n17) - (n25 + (n24 & ~n25) - (-n17 + -1))));
        int n26 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb.const_wT9JlgglSDBnyzT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmL.const_yO4cNVu8v7Pll6I);
        int n27 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdua.const_1n0LQD2CofDjqeK ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsX.const_q7NlnUCBLyBcmqi);
        int n28 = n27 + ((-n27 + -1 | ~n26) - ~n26);
        int n29 = ~n26 + 1 + -1;
        int n30 = ~(n27 - 1) + -1;
        int n31 = -n28 + -1;
        int n32 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduJ.const_dYqN49NpqWer0o9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ.const_asQjSbYPQ1TQ0Ea);
        int n33 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpr.const_PLwrbjglNdTBy8V ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI.const_qv14nu37Bg4v2yo);
        int n34 = n33 + ((-n33 + -1 | ~n32) - ~n32);
        int n35 = ~(n32 - 1) + -1;
        int n36 = ~(n33 - 1) + -1;
        int n37 = -n34 + -1;
        int n38 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtA.const_FWg6TznlOBSoLhk;
        int n39 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduH.const_GPfjqHaQTccvFZe;
        int n40 = -n38 + -1;
        int n41 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR.const_EWZE2MdF8ivJFYC;
        int n42 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpS.const_pf2Lc5GQkN6BPE7;
        int n43 = -n41 + -1;
        this.color = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdww.const_bh46DjFqVKsoat1))))), new Color(n31 + (n29 + ((-n29 + -1 | ~n30) - ~n30) & ~n31) - (-n28 + -1), n37 + (n35 + ((-n35 + -1 | ~n36) - ~n36) & ~n37) - (-n34 + -1), (int)((long)(n39 + ((-n39 + -1 | ~n38) - ~n38) - (n40 + (n39 & ~n40) - (-n38 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoo.const_46N0PdURJ7aF29j ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrt.const_SUHaWEa28j4wCdZ))), (int)((long)(n42 + ((-n42 + -1 | ~n41) - ~n41) - (n43 + (n42 & ~n43) - (-n41 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqF.const_y0avnBApXMWYe2r ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnK.const_lLhLFykGI7CY9mO))))));
        this.circleSize = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpc.const_cZlGLnOUYlY2rNc))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpC.const_ywG3IWvgdKFyr3N ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpP.const_J5ZBWLHJUMyFLPL ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdob.const_86iO1Q7JTwVp5bG ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO.const_VVTLuPxyj5TLjFV)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqH.const_ebOFLTCY9hCrbtf ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxP.const_5fQVATQgzr2Qlwp ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnI.const_aSDHrB9Nm7aMyb0 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV.const_fteYNDwULFV6Xh9)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ.const_LzAtvNgNCvYQoij ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxs.const_2taWO4Ah1dy7LtO ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpG.const_JAhLfxeoVstSBTb ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtB.const_VmjG8IS23aUT76U))));
        this.fade = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoq.const_SrJ316dbLrLoNpr))))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl.const_VddrOvF2erHkoqA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdui.const_SI1862AIZIsYZzT)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsJ.const_DGlu6qGbcIVycjL ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT.const_wik9SbNlBLWIzvF)))));
        int n44 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW.const_BMpRyhowgdpyDrJ;
        int n45 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnI.const_SwAUPgVBKA4SNqI;
        int n46 = n45 + ((-n45 + -1 | ~n44) - ~n44);
        int n47 = ~(n44 - 1) + -1;
        int n48 = ~(n45 - 1) + -1;
        int n49 = -n46 + -1;
        int n50 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW.const_vS9RaBvialLjiaZ;
        int n51 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrr.const_lr4dxwlbBF1AnCw;
        int n52 = -n50 + -1;
        int n53 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlS.const_aaUUSyY5FV9qbbi;
        int n54 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ.const_6imbqB5e8vODP0d;
        int n55 = n54 + ((-n54 + -1 | ~n53) - ~n53);
        int n56 = ~n53 + 1 + -1;
        int n57 = ~n54 + 1 + -1;
        int n58 = -n55 + -1;
        this.segments = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst.const_VeTOI4P8Hpdwr1T))))), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom.const_IDr2c9Sgs2ivoC2 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwg.const_yBMGrZVAdlT8DS8)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr.const_4LLNWzT6WRvqn9p ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtS.const_Qfmt8YJepbNJjHZ))), (int)((long)(n49 + (n47 + ((-n47 + -1 | ~n48) - ~n48) & ~n49) - (-n46 + -1)) ^ (long)(n51 + ((-n51 + -1 | ~n50) - ~n50) - (n52 + (n51 & ~n52) - (-n50 + -1)))), (int)((long)(n58 + (n56 + ((-n56 + -1 | ~n57) - ~n57) & ~n58) - (-n55 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqL.const_iyAyj1rqGSFx77A ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnS.const_jjCFxxD99Ag0jd9)))));
        this.range = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst.const_LbyNsna4BoeYGNb))))), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmz.const_AXK5lw1HgRGSrHP ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtD.const_Nya90a1wgsbiafO)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt.const_PsJwZoO0VmFw4k6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj.const_cHSW7OiYn12c4DY))), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdye.const_rnVTzeiN7yWKa4D ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpE.const_gdqpiwFDi1bXoyJ)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX.const_EkFWVraW4Vb1DN9 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxC.const_YOpRqjrf9N9R6fO))), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr.const_FoqLnd6OvapTALb ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtw.const_1ObWoZJeFCD7TMR)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwe.const_puIZeqBKRijkblj ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxG.const_rN0V9O9tWBiaLOS)))));
        int n59 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqx.const_3cQfN8biiKVyw77;
        int n60 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrt.const_7Q9mrcefDoFSKNT;
        int n61 = n60 + ((-n60 + -1 | ~n59) - ~n59);
        int n62 = ~n59 + 1 + -1;
        int n63 = ~(n60 - 1) + -1;
        int n64 = -n61 + -1;
        int n65 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxT.const_8d2YZIaeeTSiQgW;
        int n66 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwB.const_bbU1G3rgAWd1s7L;
        int n67 = -n65 + -1;
        int n68 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc.const_qqy4CInJ61gl1AX;
        int n69 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm.const_LpjjW2gBAlNRAcv;
        int n70 = -n68 + -1;
        int n71 = n70 + (~(n69 - 1) + -1 & ~n70) - (-n68 + -1);
        int n72 = -n69 + -1;
        int n73 = n72 + (~(n68 - 1) + -1 & ~n72) - (-n69 + -1);
        this.timeoutTicks = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsb.const_2krht1bdyCeI7gP))))), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqR.const_Xy35vZCoY2W6g9U ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX.const_ijDjaUQOJJnyuIi)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr.const_TZAWqPmAjq7liVG ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpP.const_GplYULaNp624vHb))), (int)((long)(n64 + (n62 + ((-n62 + -1 | ~n63) - ~n63) & ~n64) - (-n61 + -1)) ^ (long)(n66 + ((-n66 + -1 | ~n65) - ~n65) - (n67 + (n66 & ~n67) - (-n65 + -1)))), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqG.const_iFQJOBM6GWXgQWt ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxK.const_3LdfqtRB6kGGRjb)) ^ (long)(n73 + ((-n73 + -1 | ~n71) - ~n71)))));
        this.steps = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpM.const_QwaheanvBlnDqnj))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdph.const_d2hSbdcV5ekbj2d ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdto.const_dbiM3G96Dww6dVy ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta.const_9mX1GINw6fKGHjl ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqk.const_IXpftHzVPrE0I1G)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwj.const_6lyuGELyK5wPVHf ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA.const_dN3pwSXbbZYSmFV ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp.const_6wYmdBy6GSOA2jb ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwU.const_C7qNvsJIPnFwNqW)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrR.const_1SesvEIcGjUFvOj ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsO.const_WyDuJ2RqPeuA9tm ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl.const_nBnOT2bz9nFJ2dT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg.const_WNkbrVQPWBrDe9J)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvQ.const_LH9TJLlgHGYWCTn ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwf.const_laH9UgQIeSiSqvM ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsP.const_eJc6gnwuQAe9p6Z ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrE.const_gVAfhiNl7d7w6oA)), this.grim::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr));
        int n74 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoL.const_gvpJ7pLe1yLgQZB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdus.const_gj8EAqGTDoJ8aav);
        int n75 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxf.const_8edF3Bf2vQjB7nQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM.const_xH1yGlAtybnaA7o);
        int n76 = n75 + ((-n75 + -1 | ~n74) - ~n74);
        int n77 = ~(n74 - 1) + -1;
        int n78 = ~(n75 - 1) + -1;
        int n79 = -n76 + -1;
        int n80 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT.const_iqkV4NtSFlanGTd ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduN.const_ZujoLK2oC5FWQnN);
        int n81 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmx.const_svNIT9dBn9j9I5q ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlN.const_7a2tAMeueoQcNYS);
        int n82 = -n80 + -1;
        int n83 = n82 + (~n81 + 1 + -1 & ~n82) - (-n80 + -1);
        int n84 = -n81 + -1;
        int n85 = n84 + (~(n80 - 1) + -1 & ~n84) - (-n81 + -1);
        int n86 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ.const_PaAOUyDvg4tWrBW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW.const_dkY2azlue6qHOSb);
        int n87 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC.const_z0OOZrqGlWNg6yH ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj.const_7tjjHVNvkUIh9gI);
        int n88 = -n86 + -1;
        int n89 = n88 + (~n87 + 1 + -1 & ~n88) - (-n86 + -1);
        int n90 = -n87 + -1;
        int n91 = n90 + (~(n86 - 1) + -1 & ~n90) - (-n87 + -1);
        this.priority = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTN(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTM(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng.const_b3g9bH0ABe6spOG))))), n79 + (n77 + ((-n77 + -1 | ~n78) - ~n78) & ~n79) - (-n76 + -1), n85 + ((-n85 + -1 | ~n83) - ~n83), n91 + ((-n91 + -1 | ~n89) - ~n89), this.grim::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr));
        int n92 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf.const_A4XxjWdwFqhie6K ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoF.const_TPGhX9qA7JW2WDA);
        int n93 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvf.const_4i9mFosrZ8mzjg9;
        int n94 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduR.const_ovUFldFFBDieUBO;
        int n95 = -n93 + -1;
        int n96 = n94 + ((-n94 + -1 | ~n93) - ~n93) - (n95 + (n94 & ~n95) - (-n93 + -1));
        int n97 = -n92 + -1;
        this.resetMove = n96 + ((-n96 + -1 | ~n92) - ~n92) - (n97 + (n96 & ~n97) - (-n92 + -1));
        int n98 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdty.const_WSgf5C6oJR7Yq7U ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx.const_w4UJnGdlSyV9QR3);
        int n99 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdph.const_OUISquAMDuf6tt3 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm.const_Y51FGoXnjBaW4It);
        int n100 = n99 + ((-n99 + -1 | ~n98) - ~n98);
        int n101 = ~(n98 - 1) + -1;
        int n102 = ~n99 + 1 + -1;
        int n103 = -n100 + -1;
        this.applyTimer = n103 + (n101 + ((-n101 + -1 | ~n102) - ~n102) & ~n103) - (-n100 + -1);
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGv(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwl.const_yyUfvWyfJ0472dn))))));
        INSTANCE = this;
    }

    public static class_241 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTp(class_243 posFrom, class_243 posTo) {
        class_243 vec3d = posTo.method_1020(posFrom);
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTr(vec3d);
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTq(class_4587 matrixStack, Color color, double circleSize, class_243 pos, int segments) {
        class_243 camPos = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.method_31975().field_4344.method_19326();
        RenderSystem.disableDepthTest();
        Matrix4f matrix = matrixStack.method_23760().method_23761();
        RenderSystem.setShader(class_757::method_34540);
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm.const_JinB70itGeDCaat;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvL.const_dGgtEuptjeGPVW9;
        int n4 = -n2 + -1;
        int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
        int n8 = n7 + ((-n7 + -1 | ~n5) - ~n5);
        int n9 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx.const_vhhL2oifK9pXnJ7 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY.const_c6Y7z8o1y9Lv9Kj);
        int n10 = -n8 + -1;
        int n11 = n10 + (~(n9 - 1) + -1 & ~n10) - (-n8 + -1);
        int n12 = -n9 + -1;
        int n13 = n12 + (~n8 + 1 + -1 & ~n12) - (-n9 + -1);
        float a2 = (float)color.getAlpha() / Float.intBitsToFloat(n13 + ((-n13 + -1 | ~n11) - ~n11));
        int n14 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_BeNRllGreP2Rmrv ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqJ.const_I2EK9Qxd9A6N9QN);
        int n15 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ.const_EBtGTJfUvL2XBbU;
        int n16 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoQ.const_9NCyyO8IkDGu8es;
        int n17 = -n15 + -1;
        int n18 = n16 + ((-n16 + -1 | ~n15) - ~n15) - (n17 + (n16 & ~n17) - (-n15 + -1));
        int n19 = -n14 + -1;
        int n20 = n19 + (~n18 + 1 + -1 & ~n19) - (-n14 + -1);
        int n21 = -n18 + -1;
        int n22 = n21 + (~n14 + 1 + -1 & ~n21) - (-n18 + -1);
        float r2 = (float)color.getRed() / Float.intBitsToFloat(n22 + ((-n22 + -1 | ~n20) - ~n20));
        int n23 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwY.const_U6RKbrqjwJCyiwD;
        int n24 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrd.const_kNFvheCJB7cZTiN;
        int n25 = -n23 + -1;
        int n26 = n24 + ((-n24 + -1 | ~n23) - ~n23) - (n25 + (n24 & ~n25) - (-n23 + -1));
        int n27 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwo.const_6nHZQDmvtYwpbJU;
        int n28 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrd.const_LA4lbIcNWkdYliL;
        int n29 = n28 + ((-n28 + -1 | ~n27) - ~n27);
        int n30 = ~n27 + 1 + -1;
        int n31 = ~(n28 - 1) + -1;
        int n32 = -n29 + -1;
        int n33 = n32 + (n30 + ((-n30 + -1 | ~n31) - ~n31) & ~n32) - (-n29 + -1);
        int n34 = -n26 + -1;
        float g2 = (float)color.getGreen() / Float.intBitsToFloat(n33 + ((-n33 + -1 | ~n26) - ~n26) - (n34 + (n33 & ~n34) - (-n26 + -1)));
        int n35 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqe.const_MFbScq7F7JMS8tj ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdno.const_qD6gv8crBqAlz1s);
        int n36 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsy.const_WJyh9FtVFL2wAAQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvt.const_JOzQp7LHW6wptOA);
        int n37 = n36 + ((-n36 + -1 | ~n35) - ~n35);
        int n38 = ~(n35 - 1) + -1;
        int n39 = ~n36 + 1 + -1;
        int n40 = -n37 + -1;
        float b2 = (float)color.getBlue() / Float.intBitsToFloat(n40 + (n38 + ((-n38 + -1 | ~n39) - ~n39) & ~n40) - (-n37 + -1));
        class_287 bufferBuilder = class_289.method_1348().method_60827(class_293.class_5596.field_27381, class_290.field_1576);
        for (double i2 = Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt.const_1TokQT6wJoFBgNS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv.const_T1tUJEGf7O4BF1r ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoB.const_ervzATuUT7lNwQR ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrZ.const_uQg7Wd1J2iaadli)); i2 < Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy.const_AFebYCVyjFGG9LJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmB.const_BNSpo3bYovcyi7j ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrk.const_XajjyrwhxTnoO1j ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdra.const_PEdb2tQOLW3mnlv)); i2 += Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvV.const_IFsEnbYNP84vaVY ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdto.const_PQ9v2i0BvU7weis ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ.const_77gFdl3QQsEBI2p ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvA.const_ViePNioyWxWDJFG)) / (double)segments) {
            double x2 = Math.sin(Math.toRadians(i2)) * circleSize;
            double z2 = Math.cos(Math.toRadians(i2)) * circleSize;
            class_243 tempPos = new class_243(pos.field_1352 + x2, pos.field_1351, pos.field_1350 + z2).method_1031(-camPos.field_1352, -camPos.field_1351, -camPos.field_1350);
            bufferBuilder.method_22918(matrix, (float)tempPos.field_1352, (float)tempPos.field_1351, (float)tempPos.field_1350).method_22915(r2, g2, b2, a2);
        }
        class_286.method_43433((class_9801)bufferBuilder.method_60800());
        RenderSystem.enableDepthTest();
    }

    private static class_241 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTr(class_243 vec) {
        double d2 = vec.field_1352;
        double d22 = vec.field_1350;
        double xz = Math.hypot(d2, d22);
        d22 = vec.field_1350;
        double d3 = vec.field_1352;
        double yaw = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTs(Math.toDegrees(Math.atan2(d22, d3)) - Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq.const_4BgasTwa9aQSQxF ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrr.const_LtFEDArvEeijbN5 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdns.const_28iAo1LZiStVdiy ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoK.const_bjM5lVS98w6XvWS)));
        double pitch = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTs(Math.toDegrees(-Math.atan2(vec.field_1351, xz)));
        return new class_241((float)yaw, (float)pitch);
    }

    private static double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTs(double angleIn) {
        double d2;
        double angle = angleIn;
        angle %= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlE.const_P9FTgYBHJpQVYF7 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvu.const_71QyInlotdeWSCo ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsx.const_agfG86bvvjjh8YN ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvo.const_L70aErY6G2aqgqA));
        if (d2 >= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI.const_aQbVCN1WaiY4IJE ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ.const_4ySKaMSaoglzrCx ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrS.const_YNW3YoLWSqOBb2w ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxi.const_no7XBaQGgqNowdS))) {
            angle -= Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu.const_iHym6DaGvwWR69W ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvG.const_bw7qO60VunNyE3x ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB.const_Un6vgDLAFIGYoaK ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn.const_pYW5fgqMxs3LT0J));
        }
        if (angle < Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwC.const_yp64OYWBiaG1ytt ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwK.const_klWvll529QA6qn8 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlJ.const_xsllnmNiI7VO7mV ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_8WWaHrvgjn8CyWz))) {
            angle += Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp.const_1i2BEOHXlo91M1y ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrw.const_B5w8n81ow9GMigs ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm.const_7eyoQ77FA7TybPt ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk.const_oXvzZR10eoyle0y));
        }
        return angle;
    }

    @\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf(priority=-99)
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTt(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdam event) {
        if (this.applyTimer) {
            event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcQ(this.timer.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb());
        }
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGM() {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpM.const_sJjQD2jhpjFa3q5 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdre.const_btqGJNUdJFUyEtf);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC.const_lbAYAIqk48AY2Wp ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtF.const_VaG6RtfV0CKGV3A);
        int n4 = -n2 + -1;
        int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        this.applyTimer = n7 + ((-n7 + -1 | ~n5) - ~n5);
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdHa()) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
            return;
        }
        int n8 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU.const_eSyOBbABuV19NxM ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr.const_5A1vSiL0NMED8lr);
        int n9 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwc.const_7SreY281COgRw16 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdte.const_n762sKW2941gBib);
        int n10 = -n8 + -1;
        this.resetMove = n9 + ((-n9 + -1 | ~n8) - ~n8) - (n10 + (n9 & ~n10) - (-n8 + -1));
        this.holePos = \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.HOLE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoJ((float)this.range.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya(), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_RbETzkTCDxxFigJ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxf.const_fwJeQiV6dTaqYMf)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxw.const_J3wQBkwgsRVMLSw ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvD.const_aDAlH4sNm2uFaQw))), this.any.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr(), this.up.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr());
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGL() {
        this.holePos = null;
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwp.const_gdGmjD6wSDZ838d;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvy.const_NorCea1eROQt2g4;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpW.const_wtbznaFaQdf6n4K;
        int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf.const_bGjoB44Pccl24xY;
        int n10 = -n8 + -1;
        this.stuckTicks = (int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)(n9 + ((-n9 + -1 | ~n8) - ~n8) - (n10 + (n9 & ~n10) - (-n8 + -1))));
        int n11 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlJ.const_QVAap22p1rul8mC ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb.const_nYSm08St9jI4ajN);
        int n12 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpp.const_ldaCAyXFfp7WFTI;
        int n13 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtF.const_caiK8bDNpv7P8zH;
        int n14 = n13 + ((-n13 + -1 | ~n12) - ~n12);
        int n15 = ~n12 + 1 + -1;
        int n16 = ~n13 + 1 + -1;
        int n17 = -n14 + -1;
        int n18 = n17 + (n15 + ((-n15 + -1 | ~n16) - ~n16) & ~n17) - (-n14 + -1);
        int n19 = -n11 + -1;
        int n20 = n19 + (~n18 + 1 + -1 & ~n19) - (-n11 + -1);
        int n21 = -n18 + -1;
        int n22 = n21 + (~n11 + 1 + -1 & ~n21) - (-n18 + -1);
        this.enabledTicks = n22 + ((-n22 + -1 | ~n20) - ~n20);
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdHa()) {
            return;
        }
        if (this.resetMove && !this.grim.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiq(Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxO.const_AdweE436FcBz8CI ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoC.const_QCTAtGAquQlW0j9 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsw.const_2lyEA0RDlqtmv9w ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN.const_qS2mwXb2Web1YwR)));
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbu.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiu(Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo.const_4Bqd9bXqQFYr6Bm ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_RdJFDlyvYYelwvE ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmx.const_2qCPu1eR4YIWcDJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK.const_Be9ayv9SjkcHZ8T)));
        }
    }

    @\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTu(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdN event) {
        if (event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbR() instanceof class_2708) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
        }
    }

    @\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf(priority=-999)
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTv(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdH e2) {
        if (!this.grim.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            return;
        }
        if (!\u022b\ufffd\ufffd\u00fb\ufffd\ufffddt.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdHY()) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGI(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoy.const_6y1Xz3A8e1GDiQ3))))));
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
            return;
        }
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.method_3144() || \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhe.INSTANCE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGD()) {
            return;
        }
        int n2 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb.const_8N61Qdxmik6qPX7 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqW.const_c8FiAYV4ajmYZtd);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnd.const_2yjzkBV7GuyODJW;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrr.const_hKvbvkGWtGJDz2O;
        int n5 = -n3 + -1;
        int n6 = n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1));
        int n7 = -n2 + -1;
        int n8 = n7 + (~(n6 - 1) + -1 & ~n7) - (-n2 + -1);
        int n9 = -n6 + -1;
        int n10 = n9 + (~n2 + 1 + -1 & ~n9) - (-n6 + -1);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.field_3913.field_3907 = Float.intBitsToFloat(n10 + ((-n10 + -1 | ~n8) - ~n8));
        int n11 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmE.const_7dPNaAewmwbfAH6;
        int n12 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI.const_eg9ogdbIbBV4ilB;
        int n13 = n12 + ((-n12 + -1 | ~n11) - ~n11);
        int n14 = ~(n11 - 1) + -1;
        int n15 = ~n12 + 1 + -1;
        int n16 = -n13 + -1;
        int n17 = n16 + (n14 + ((-n14 + -1 | ~n15) - ~n15) & ~n16) - (-n13 + -1);
        int n18 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM.const_P3LVgHDsmL3aVqz;
        int n19 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwV.const_MCaEJXBh4Nye2qF;
        int n20 = -n18 + -1;
        int n21 = n20 + (~n19 + 1 + -1 & ~n20) - (-n18 + -1);
        int n22 = -n19 + -1;
        int n23 = n22 + (~(n18 - 1) + -1 & ~n22) - (-n19 + -1);
        int n24 = n23 + ((-n23 + -1 | ~n21) - ~n21);
        int n25 = -n17 + -1;
        int n26 = n25 + (~(n24 - 1) + -1 & ~n25) - (-n17 + -1);
        int n27 = -n24 + -1;
        int n28 = n27 + (~(n17 - 1) + -1 & ~n27) - (-n24 + -1);
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.field_3913.field_3905 = Float.intBitsToFloat(n28 + ((-n28 + -1 | ~n26) - ~n26));
    }

    @\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTw(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaq event) {
        class_2350 facing;
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwz.const_yTORXn6e3VB7dNl;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX.const_VMVVwoagKewL32U;
        int n4 = -n2 + -1;
        this.holePos = \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.HOLE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoJ((float)this.range.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya(), (boolean)((long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI.const_qwJjTHGrdMsjyag ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqG.const_fbsPivjwyJvk306))), this.any.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr(), this.up.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr());
        if (this.holePos == null) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
            return;
        }
        int n5 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ.const_8veLJinGD5ji68Q ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdse.const_jvkm4bxADFp7jAj);
        int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtu.const_GmITXqm4y48Y4QA;
        int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv.const_TowqW9OCsG9k44A;
        int n8 = n7 + ((-n7 + -1 | ~n6) - ~n6);
        int n9 = ~n6 + 1 + -1;
        int n10 = ~n7 + 1 + -1;
        int n11 = -n8 + -1;
        int n12 = n11 + (n9 + ((-n9 + -1 | ~n10) - ~n10) & ~n11) - (-n8 + -1);
        int n13 = n12 + ((-n12 + -1 | ~n5) - ~n5);
        int n14 = ~(n5 - 1) + -1;
        int n15 = ~(n12 - 1) + -1;
        int n16 = -n13 + -1;
        this.enabledTicks += n16 + (n14 + ((-n14 + -1 | ~n15) - ~n15) & ~n16) - (-n13 + -1);
        if ((double)this.enabledTicks > \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTP(this.timeoutTicks) - Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvG.const_l7BqL4wCt0umzha ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduS.const_GgitvD7YKgaTBHq ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsO.const_7LtIyjOl3l4naAl ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu.const_QWI6EEqmyiYkAJM))) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
            return;
        }
        int n17 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmH.const_Yvku905t7vVMCVa ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpH.const_biM8d2nWIGg1eYb);
        int n18 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD.const_aE67WoAJMwWcBe1 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz.const_Hq0lrmEgbYNQJaC);
        int n19 = -n17 + -1;
        int n20 = n19 + (~(n18 - 1) + -1 & ~n19) - (-n17 + -1);
        int n21 = -n18 + -1;
        int n22 = n21 + (~n17 + 1 + -1 & ~n21) - (-n18 + -1);
        this.applyTimer = n22 + ((-n22 + -1 | ~n20) - ~n20);
        if (!this.grim.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            return;
        }
        if (!\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.method_5805() || \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.method_6128()) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
            return;
        }
        int n23 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduN.const_FLTvlH70oSvxjfR;
        int n24 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmu.const_El9yhVD7h8QPsiw;
        int n25 = -n23 + -1;
        if (this.stuckTicks > (int)((long)(n24 + ((-n24 + -1 | ~n23) - ~n23) - (n25 + (n24 & ~n25) - (-n23 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu.const_rwz26v0XIgfr2Kd ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmP.const_Vjrx6W6NBpnaG7Q)))) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
            return;
        }
        if (this.holePos == null) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
            return;
        }
        class_243 playerPos = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.method_19538();
        this.targetPos = new class_243((double)this.holePos.method_10263() + Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK.const_4w6t6bIkok2DjsI ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdns.const_DphlGXAtATEOyue ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS.const_NG6S2Y4qcR2nyUN ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdyf.const_qjl2B36lgdbpavG)), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.method_23318(), (double)this.holePos.method_10260() + Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyb.const_6BqEol1gzOwvCa8 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu.const_MINuQ8L1Gs9RynJ ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK.const_2zySgLIN6KrNury ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ.const_kjwbFUOKp6VeeqK)));
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffda.HOLE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoK(this.holePos) && (facing = \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.HOLE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoL(this.holePos)) != null) {
            this.targetPos = this.targetPos.method_1019(new class_243((double)facing.method_10163().method_10263() * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqp.const_YviwvJVTYDnkwTW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN.const_ZSfCe4fsYZkgihr ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO.const_l6a7vZTdDyLa0CO ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdol.const_4GVioOLc61mWCLJ)), (double)facing.method_10163().method_10264() * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpi.const_jKw94vzdIo9sJrS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj.const_yiqw99UctHlbOCS ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxD.const_oIo3LyciIuiwWfD ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpH.const_qoT2t6KOwIOa74H)), (double)facing.method_10163().method_10260() * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqv.const_1HsAyOjnTgg8ryK ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsu.const_92CGsWC8j41MJ4I ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsD.const_qrZJvwz23V7Y4Ft ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt.const_aSGnaBbeaHyTdya))));
        }
        int n26 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpW.const_rqkVowQIKjO8mBH ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx.const_9j22SCajguwUAkX);
        int n27 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT.const_TeqVzRJIpzTYVGI;
        int n28 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR.const_oSEqdJ7x6EGUnNK;
        int n29 = -n27 + -1;
        int n30 = n28 + ((-n28 + -1 | ~n27) - ~n27) - (n29 + (n28 & ~n29) - (-n27 + -1));
        int n31 = -n26 + -1;
        this.applyTimer = n30 + ((-n30 + -1 | ~n26) - ~n26) - (n31 + (n30 & ~n31) - (-n26 + -1));
        int n32 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm.const_7h26ruF89rO1gEf;
        int n33 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqn.const_ivqyAq1GsFTAVwY;
        int n34 = -n32 + -1;
        this.resetMove = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqm.const_v8oNi0v5v2QRdr0 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_uqBv623m2F9jjdt)) ^ (long)(n33 + ((-n33 + -1 | ~n32) - ~n32) - (n34 + (n33 & ~n34) - (-n32 + -1))));
        float rotation = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTp((class_243)playerPos, (class_243)this.targetPos).field_1343;
        int n35 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM.const_1o7Co2BseCgcs3m;
        int n36 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtV.const_e4a80U6IASLnEOt;
        int n37 = -n35 + -1;
        int n38 = n37 + (~n36 + 1 + -1 & ~n37) - (-n35 + -1);
        int n39 = -n36 + -1;
        int n40 = n39 + (~n35 + 1 + -1 & ~n39) - (-n36 + -1);
        int n41 = n40 + ((-n40 + -1 | ~n38) - ~n38);
        int n42 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduD.const_GNnIgWR2NZe0C91 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqQ.const_qtmvY4ZyxAiQeWV);
        int n43 = n42 + ((-n42 + -1 | ~n41) - ~n41);
        int n44 = ~(n41 - 1) + -1;
        int n45 = ~(n42 - 1) + -1;
        int n46 = -n43 + -1;
        int n47 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi.const_KpGwnzTL6dyyMbc;
        int n48 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrr.const_IzsrSlAggirZzYf;
        int n49 = -n47 + -1;
        int n50 = n48 + ((-n48 + -1 | ~n47) - ~n47) - (n49 + (n48 & ~n49) - (-n47 + -1));
        int n51 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxa.const_Bai04BxtQTB4qAY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvv.const_4tiBRhiotc54irF);
        int n52 = -n50 + -1;
        int n53 = n52 + (~(n51 - 1) + -1 & ~n52) - (-n50 + -1);
        int n54 = -n51 + -1;
        int n55 = n54 + (~(n50 - 1) + -1 & ~n54) - (-n51 + -1);
        float yawRad = rotation / Float.intBitsToFloat(n46 + (n44 + ((-n44 + -1 | ~n45) - ~n45) & ~n46) - (-n43 + -1)) * Float.intBitsToFloat(n55 + ((-n55 + -1 | ~n53) - ~n53));
        double dist = playerPos.method_1022(this.targetPos);
        double cappedSpeed = Math.min(Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoQ.const_uIpIdUNGlDd1Vac ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduY.const_QhV2nXqPczDP2V3 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq.const_OG3egBYoAt7mTJo ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpF.const_qPWwEySuyaoI7Br)), dist);
        double x2 = (double)(-((float)Math.sin(yawRad))) * cappedSpeed;
        double z2 = (double)((float)Math.cos(yawRad)) * cappedSpeed;
        if (Math.abs(x2) < Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC.const_SRN2zboQ6INy9Uj ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS.const_QHWtHbUlTe7Ir1M ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdur.const_gIY4YW946tMGneq ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf.const_DDh79e2D4I6OkjN)) && Math.abs(z2) < Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdud.const_wnGWXdylGWxQKEq ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG.const_DiiPOn0Jv9USAQS ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffduM.const_NebFlFbOCL1Ba1q ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxo.const_iU1WvOY24cOSOWZ)) && playerPos.field_1351 <= (double)this.holePos.method_10264() + Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoN.const_IzkroPSR8pjwDtr ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoK.const_daqYADQl8D2PT95 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdri.const_T2NRJsDAP8b3DAl ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI.const_DtFMyQStJDFieHi))) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
            return;
        }
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.field_5976) {
            int n56 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvX.const_ScWIi7lEbLDZQSm;
            int n57 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdow.const_qmA1Ht7QN76jGvD;
            int n58 = n57 + ((-n57 + -1 | ~n56) - ~n56);
            int n59 = ~n56 + 1 + -1;
            int n60 = ~(n57 - 1) + -1;
            int n61 = -n58 + -1;
            this.stuckTicks += (int)((long)(n61 + (n59 + ((-n59 + -1 | ~n60) - ~n60) & ~n61) - (-n58 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD.const_yUGWVgzV0SG5eD4 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk.const_0v86jsaHrJqTqvA)));
        } else {
            int n62 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb.const_VBnYjJlaaI8xhKq ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT.const_Ja2aPlvscDUjgU9);
            int n63 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk.const_5IaFvWLp4Fm4BMS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsj.const_dVJ4FS3i4k3FtTN);
            int n64 = n63 + ((-n63 + -1 | ~n62) - ~n62);
            int n65 = ~(n62 - 1) + -1;
            int n66 = ~n63 + 1 + -1;
            int n67 = -n64 + -1;
            this.stuckTicks = n67 + (n65 + ((-n65 + -1 | ~n66) - ~n66) & ~n67) - (-n64 + -1);
        }
    }

    @\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTx(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdac event) {
        if (this.grim.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && this.holePos != null) {
            class_2350 facing;
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTF(this, new class_243((double)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTE(this).method_10263() + Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtw.const_6gyOcienLLntGpU ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl.const_olQShbxaSQHiDwW ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqv.const_tyvGIQgNJigHdvi ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduL.const_hiSSeY7dH7YONQs)), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.method_23318(), (double)this.holePos.method_10260() + Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX.const_gcVwZZVQGD9p9gm ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoL.const_66ZMAw8b4ZPZkjL ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa.const_xkOkD2N714yWQOB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxG.const_l3ieIfaUF24UaZ1))));
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffda.HOLE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoK(this.holePos) && (facing = \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.HOLE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoL(this.holePos)) != null) {
                this.targetPos = this.targetPos.method_1019(new class_243((double)facing.method_10163().method_10263() * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtF.const_Dyuzb81YiTuNe5r ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsL.const_TnFWsrebcYb3gQR ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffduD.const_S5V1EQeBNX3TAc2 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdut.const_O4LUTw5JyGIl0tT)), (double)facing.method_10163().method_10264() * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon.const_iZnRqYBQ6DUnIQv ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsE.const_WX3IX90LTllmGTd ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK.const_VHQay6gIeljY6MW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpK.const_vxtLqwFKeieeYv8)), (double)facing.method_10163().method_10260() * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqY.const_odoziLV7NevL7ol ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb.const_sLaPeBBNIOiTzrK ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI.const_GwdF36FKCA9G5HF ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoD.const_4I8dwGn1rElTpSD))));
            }
            event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcq(this.targetPos, this.steps.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb(), this.priority.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb());
        }
    }

    @\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTy(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdK event) {
        class_2350 facing;
        if (this.grim.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            return;
        }
        if (!\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.method_5805() || \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.method_6128()) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
            return;
        }
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdob.const_qWVy7EJ9AbXQBHy ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpk.const_B7pooDwwo2n4GKF);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqp.const_vI4En4GAkFMOgBc ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmO.const_gDDIGwb2ubtoYfR);
        int n4 = -n2 + -1;
        int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        if (this.stuckTicks > n7 + ((-n7 + -1 | ~n5) - ~n5)) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
            return;
        }
        if (this.holePos == null) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
            return;
        }
        class_243 playerPos = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.method_19538();
        this.targetPos = new class_243((double)this.holePos.method_10263() + Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh.const_8bln29NaGNgSPl4 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxV.const_inf3QDdtJZm7VOj ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxc.const_XLwYWJ4xgYWwu1M ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwA.const_EjwegcSdqRGJnV2)), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.method_23318(), (double)this.holePos.method_10260() + Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduh.const_bHVHdd6lxI0dnzd ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxk.const_39i7v9XrWWuSQTB ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdua.const_GEbTkCFProguElJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnU.const_apy4u9SLIaeWFO8)));
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffda.HOLE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoK(this.holePos) && (facing = \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.HOLE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoL(this.holePos)) != null) {
            this.targetPos = this.targetPos.method_1019(new class_243((double)facing.method_10163().method_10263() * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnK.const_uRsbDtoCJvelb14 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsX.const_1Nl4A2bBYJfiLD0 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm.const_P2r8b2PIKO1j7cB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqt.const_iSNFNB3B34eBwcC)), (double)facing.method_10163().method_10264() * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtO.const_USa5AHAjkwqTS1a ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduM.const_oIK4KNDijntOL1v ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc.const_ibWedrxIuFSehvO ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdno.const_2mtcguXGBQGl8OZ)), (double)facing.method_10163().method_10260() * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmR.const_GVxGbYcRRrbeGDM ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrE.const_wTfeTNBP6jeMYOQ ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxi.const_rJlqjvlwbEbW6Vm ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ.const_7Wf22Pr9lxDTbri))));
        }
        int n8 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtZ.const_iC0O8gS9JY4ePDC ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV.const_q0wFDWaDFPw0oiO);
        int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxD.const_qt8TLcmzKTb3nAG;
        int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv.const_9YWt3NlQ1Bv6X60;
        int n11 = -n9 + -1;
        int n12 = n11 + (~(n10 - 1) + -1 & ~n11) - (-n9 + -1);
        int n13 = -n10 + -1;
        int n14 = n13 + (~n9 + 1 + -1 & ~n13) - (-n10 + -1);
        int n15 = n14 + ((-n14 + -1 | ~n12) - ~n12);
        int n16 = n15 + ((-n15 + -1 | ~n8) - ~n8);
        int n17 = ~n8 + 1 + -1;
        int n18 = ~(n15 - 1) + -1;
        int n19 = -n16 + -1;
        this.applyTimer = n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1);
        this.resetMove = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ.const_pJIfUntPcbDcOI9 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ.const_2qdg77IGIIdurnK)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_W3V9po4oLb4B4rS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM.const_JW9ZS7Hj7rd4ivx)));
        float rotation = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTp((class_243)playerPos, (class_243)this.targetPos).field_1343;
        int n20 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnS.const_ivFhLc4UnrmC7xB ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwR.const_JcwVKWInlkdtzdT);
        int n21 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmR.const_w5wI1TAgf76wyDg ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK.const_daFToywo5l9AIyc);
        int n22 = n21 + ((-n21 + -1 | ~n20) - ~n20);
        int n23 = ~n20 + 1 + -1;
        int n24 = ~n21 + 1 + -1;
        int n25 = -n22 + -1;
        int n26 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqb.const_SKP2S4sI4jovzQS;
        int n27 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqz.const_G7dl5l11AQ0W1GO;
        int n28 = n27 + ((-n27 + -1 | ~n26) - ~n26);
        int n29 = ~(n26 - 1) + -1;
        int n30 = ~n27 + 1 + -1;
        int n31 = -n28 + -1;
        int n32 = n31 + (n29 + ((-n29 + -1 | ~n30) - ~n30) & ~n31) - (-n28 + -1);
        int n33 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT.const_KogaGbJFNZeeiNX ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxH.const_BtSqFvSGnLMwXvK);
        int n34 = -n32 + -1;
        float yawRad = rotation / Float.intBitsToFloat(n25 + (n23 + ((-n23 + -1 | ~n24) - ~n24) & ~n25) - (-n22 + -1)) * Float.intBitsToFloat(n33 + ((-n33 + -1 | ~n32) - ~n32) - (n34 + (n33 & ~n34) - (-n32 + -1)));
        double dist = playerPos.method_1022(this.targetPos);
        double cappedSpeed = Math.min(Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsy.const_IuLtxD3oRuaoD42 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdna.const_Wd21LuvhObiLxL4 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv.const_a6Z1OSKT0QyNWea ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI.const_vSntfEVA9AuVHyr)), dist);
        double x2 = (double)(-((float)Math.sin(yawRad))) * cappedSpeed;
        double z2 = (double)((float)Math.cos(yawRad)) * cappedSpeed;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTQ(event, x2);
        event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbP(z2);
        if (Math.abs(x2) < Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc.const_tOdbY6uGeZyWa4d ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD.const_A60n5YAwe4l8nYv ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta.const_ZwiA31diTyariqT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr.const_EeRmQTgSB5sbfbv)) && Math.abs(z2) < Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwT.const_NnF43T4AleLABwd ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg.const_FCznHgNfEnfbNIG ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsn.const_y1mgaiNajZjaS7Z ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG.const_8ApJ8QjZUwpkL3K)) && playerPos.field_1351 <= (double)this.holePos.method_10264() + Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq.const_QALALH7Itz8tobG ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxr.const_btO2RNj3g1wBbKL ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxN.const_tnYwne3eAeraWDK ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdud.const_Iqtve0eUbYOyynF))) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
        }
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.mc.field_1724.field_5976) {
            int n35 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrN.const_nk7dcudhTWq29X1 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpk.const_bIZ92AOUlU8gs1T);
            int n36 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduR.const_7UTKijHQfimzyxl;
            int n37 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxC.const_Fy2H1xynY1YYr19;
            int n38 = -n36 + -1;
            int n39 = n38 + (~n37 + 1 + -1 & ~n38) - (-n36 + -1);
            int n40 = -n37 + -1;
            int n41 = n40 + (~n36 + 1 + -1 & ~n40) - (-n37 + -1);
            int n42 = n41 + ((-n41 + -1 | ~n39) - ~n39);
            int n43 = n42 + ((-n42 + -1 | ~n35) - ~n35);
            int n44 = ~(n35 - 1) + -1;
            int n45 = ~(n42 - 1) + -1;
            int n46 = -n43 + -1;
            this.stuckTicks += n46 + (n44 + ((-n44 + -1 | ~n45) - ~n45) & ~n46) - (-n43 + -1);
        } else {
            int n47 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvv.const_ylMB3YSiUQFaAgz;
            int n48 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqW.const_0KD8EqQJNAVSWgR;
            int n49 = -n47 + -1;
            int n50 = n49 + (~(n48 - 1) + -1 & ~n49) - (-n47 + -1);
            int n51 = -n48 + -1;
            int n52 = n51 + (~n47 + 1 + -1 & ~n51) - (-n48 + -1);
            int n53 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwp.const_qUegn4NxIBOlYmb;
            int n54 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg.const_WoHwVGSqN8AfifL;
            int n55 = -n53 + -1;
            this.stuckTicks = (int)((long)(n52 + ((-n52 + -1 | ~n50) - ~n50)) ^ (long)(n54 + ((-n54 + -1 | ~n53) - ~n53) - (n55 + (n54 & ~n55) - (-n53 + -1))));
        }
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGR(class_4587 matrixStack) {
        if (this.targetPos == null || \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTG(this) == null) {
            return;
        }
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy.const_JFnQqsXrvqNEjYN ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtP.const_NA6mR7GJDW6EKV4);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxf.const_sl3NAYVL6hq66sl ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdup.const_rIdj9lO0ATqGllg);
        int n4 = -n2 + -1;
        GL11.glEnable((int)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))));
        Color color = this.color.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB();
        class_243 pos = new class_243(this.targetPos.field_1352, (double)this.holePos.method_10264(), this.targetPos.method_10215());
        if (this.fade.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            double temp = Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW.const_bDzyEtMVV0lfL45 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnc.const_nara4TvG9Q23W9F ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffduz.const_1JGDnIOjVvaHVAl ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnH.const_m8XewpVx97N0Vfd));
            for (double i2 = Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD.const_BI47itnDdx7VilQ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduc.const_gYddDrBybdYvbW6 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqE.const_loVwPoplw1QjLBv ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO.const_2HbGvyiYL1qM4vS)); i2 < this.circleSize.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya(); i2 += temp) {
                int n5 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtH.const_nM6iNAeV9UJs1Vj;
                int n6 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo.const_nq6nd9rwrUJnOBr;
                int n7 = n6 + ((-n6 + -1 | ~n5) - ~n5);
                int n8 = ~n5 + 1 + -1;
                int n9 = ~n6 + 1 + -1;
                int n10 = -n7 + -1;
                \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTq(matrixStack, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiR(color, (int)Math.min((double)(color.getAlpha() * (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvV.const_aNOQDCj76gtYsVo ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdve.const_VVJWVnKP7DOndcA)) ^ (long)(n10 + (n8 + ((-n8 + -1 | ~n9) - ~n9) & ~n10) - (-n7 + -1)))) / (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTH(this).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya() / temp), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ.const_qH52VJaJYaF9GBl ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmO.const_98t24w6iV11VtMI ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxQ.const_yQ8iMGxfYv1qwiw ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrv.const_bYOalGr4nnFvdaO)))), i2, pos, this.segments.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyc());
            }
        } else {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTq(matrixStack, color, this.circleSize.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya(), pos, this.segments.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyc());
        }
        int n11 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduX.const_eJV1rG6Ua9ir2SW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdns.const_qHLDNmvJVgdry3E);
        int n12 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwj.const_7sgVltXiSYFwq6n ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwp.const_3WjdSutS6y3gfGi);
        int n13 = -n11 + -1;
        int n14 = n13 + (~(n12 - 1) + -1 & ~n13) - (-n11 + -1);
        int n15 = -n12 + -1;
        int n16 = n15 + (~n11 + 1 + -1 & ~n15) - (-n12 + -1);
        GL11.glDisable((int)(n16 + ((-n16 + -1 | ~n14) - ~n14)));
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdug.const_sV18Fb9w5slj1rD ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT.const_rcxLMMENL79o4dN)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvO.const_Ho77vuls0rJeh4e ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt.const_EJiwVVRtD7tbvZW)));
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            int n3 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq.const_LedAfGn9VsHyLDX ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt.const_GDpmyVtNdjl7nI2)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA.const_JNbdEuU8ho7B5Ro ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoy.const_XO1IyNwWv67deL0)));
            int n4 = -c2 + -1;
            stringBuilder.append((char)(n3 + ((-n3 + -1 | ~c2) - ~c2) - (n4 + (n3 & ~n4) - (-c2 + -1))));
            ++n2;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlD.const_aPAyBhzqtGtaCOv;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlP.const_tQIQJB7GXYcMzgD;
        int n4 = -n2 + -1;
        int n5 = (int)((long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpX.const_T5O5ww2YqqyQ2BS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA.const_OyWnztjfy4MiAYW)));
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoL.const_gdFL1uGb4wVmotl;
            int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpH.const_g4bYvdhI2B9DBSr;
            int n8 = n7 + ((-n7 + -1 | ~n6) - ~n6);
            int n9 = ~(n6 - 1) + -1;
            int n10 = ~(n7 - 1) + -1;
            int n11 = -n8 + -1;
            int n12 = (int)((long)(n11 + (n9 + ((-n9 + -1 | ~n10) - ~n10) & ~n11) - (-n8 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ.const_p3YTvKJjAyIAvJX ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdso.const_419x2gx49CNeo4d)));
            int n13 = -c2 + -1;
            int n14 = n13 + (~n12 + 1 + -1 & ~n13) - (-c2 + -1);
            int n15 = -n12 + -1;
            int n16 = n15 + (~(c2 - '\u0001') + -1 & ~n15) - (-n12 + -1);
            stringBuilder.append((char)(n16 + ((-n16 + -1 | ~n14) - ~n14)));
            ++n5;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo.const_aTiOOIG8lMq8FGd ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduv.const_EDtWdVMQdvIz2Xz)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwp.const_iJkLVXvjGTTJ9qb ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoo.const_WgwxbyTdDWHVDEu)));
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyb.const_v81GunJGF1VtJ6n ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrN.const_Lo1WGy4gInBVaQC);
            int n4 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsu.const_5jSwCl4IXgNATPZ;
            int n5 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrj.const_DM1N6N6hxA17Ydx;
            int n6 = -n4 + -1;
            int n7 = n5 + ((-n5 + -1 | ~n4) - ~n4) - (n6 + (n5 & ~n6) - (-n4 + -1));
            int n8 = -n3 + -1;
            int n9 = n8 + (~(n7 - 1) + -1 & ~n8) - (-n3 + -1);
            int n10 = -n7 + -1;
            int n11 = n10 + (~n3 + 1 + -1 & ~n10) - (-n7 + -1);
            int n12 = n11 + ((-n11 + -1 | ~n9) - ~n9);
            int n13 = -c2 + -1;
            stringBuilder.append((char)(n12 + ((-n12 + -1 | ~c2) - ~c2) - (n13 + (n12 & ~n13) - (-c2 + -1))));
            ++n2;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTC(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux.const_v8jbgYzVZiHSWfA ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlN.const_Y4NEeHIvR14eyn5);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwD.const_ft1l91C6Snz7hPt;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_LqiaUqAeyriLaL1;
        int n5 = -n3 + -1;
        int n6 = n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1));
        int n7 = -n2 + -1;
        int n8 = n7 + (~n6 + 1 + -1 & ~n7) - (-n2 + -1);
        int n9 = -n6 + -1;
        int n10 = n9 + (~n2 + 1 + -1 & ~n9) - (-n6 + -1);
        int n11 = n10 + ((-n10 + -1 | ~n8) - ~n8);
        while (n11 < string.length()) {
            char c2 = string.charAt(n11);
            int n12 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_Te6oaDvRvvNbpet;
            int n13 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdyb.const_V4LGtglgVtvVrCO;
            int n14 = -n12 + -1;
            int n15 = n14 + (~(n13 - 1) + -1 & ~n14) - (-n12 + -1);
            int n16 = -n13 + -1;
            int n17 = n16 + (~(n12 - 1) + -1 & ~n16) - (-n13 + -1);
            int n18 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvR.const_NdBdiLG7EWtdgDA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst.const_bWrworS0BoI5Iqy)) ^ (long)(n17 + ((-n17 + -1 | ~n15) - ~n15)));
            int n19 = -c2 + -1;
            int n20 = n19 + (~n18 + 1 + -1 & ~n19) - (-c2 + -1);
            int n21 = -n18 + -1;
            int n22 = n21 + (~c2 + 1 + -1 & ~n21) - (-n18 + -1);
            stringBuilder.append((char)(n22 + ((-n22 + -1 | ~n20) - ~n20)));
            ++n11;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmu.const_r71JrT2UmrvDw2k;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxe.const_tigaznG9BNydVby;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = (int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpE.const_I8DqoHl4mFDsTP0 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdya.const_ne3S4ndQIFTGHl4)));
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt.const_D1nDHVlsltEy69r;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmm.const_1OxpG9JJoGQh6RI;
            int n11 = -n9 + -1;
            int n12 = n11 + (~n10 + 1 + -1 & ~n11) - (-n9 + -1);
            int n13 = -n10 + -1;
            int n14 = n13 + (~n9 + 1 + -1 & ~n13) - (-n10 + -1);
            int n15 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtw.const_qMv9lvdXbYyLrio;
            int n16 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduy.const_gtynfpnWFllqwDt;
            int n17 = -n15 + -1;
            int n18 = n17 + (~n16 + 1 + -1 & ~n17) - (-n15 + -1);
            int n19 = -n16 + -1;
            int n20 = n19 + (~(n15 - 1) + -1 & ~n19) - (-n16 + -1);
            int n21 = (int)((long)(n14 + ((-n14 + -1 | ~n12) - ~n12)) ^ (long)(n20 + ((-n20 + -1 | ~n18) - ~n18)));
            int n22 = n21 + ((-n21 + -1 | ~c2) - ~c2);
            int n23 = ~c2 + 1 + -1;
            int n24 = ~n21 + 1 + -1;
            int n25 = -n22 + -1;
            stringBuilder.append((char)(n25 + (n23 + ((-n23 + -1 | ~n24) - ~n24) & ~n25) - (-n22 + -1)));
            ++n8;
        }
        return stringBuilder.toString();
    }

    public static class_2338 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl2.holePos;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl2, class_243 class_2432) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl2.targetPos = class_2432;
    }

    public static class_2338 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTG(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl2.holePos;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTH(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl2.circleSize;
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTI(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTJ(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTK(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTL(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTB(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTM(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTA(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTN(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTz(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTO(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdgl.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTD(string);
    }

    private static double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdii \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbya();
    }

    private static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdaTQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdK \u022b\ufffd\ufffd\u00fb\ufffd\ufffdK2, double d2) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdK2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbL(d2);
    }
}

