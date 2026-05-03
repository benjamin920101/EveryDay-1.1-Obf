/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq
 *  net.minecraft.class_1087
 *  net.minecraft.class_124
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1887
 *  net.minecraft.class_1890
 *  net.minecraft.class_1937
 *  net.minecraft.class_243
 *  net.minecraft.class_308
 *  net.minecraft.class_327$class_6415
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_4597
 *  net.minecraft.class_4597$class_4598
 *  net.minecraft.class_4608
 *  net.minecraft.class_640
 *  net.minecraft.class_6880
 *  net.minecraft.class_7833
 *  net.minecraft.class_811
 *  net.minecraft.class_9304
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 *  org.lwjgl.opengl.GL11
 */
package dev.luminous.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdig;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdii;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdma;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdme;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdna;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdni;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdns;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdny;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdod;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdos;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdot;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdow;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdox;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdql;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdra;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdri;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdro;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdry;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdse;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdss;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdte;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdth;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdti;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdto;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdts;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdty;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdub;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdue;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdui;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdul;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdun;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdup;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdur;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdva;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdve;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdww;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdya;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdye;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyf;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_1087;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_308;
import net.minecraft.class_327;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import net.minecraft.class_9304;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffddq {
    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF INSTANCE;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig colorConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig friendConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig invisibleConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig died;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig sneakingConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig rectConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif armorConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif drawItemConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii offsetConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif enchantmentsConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif durabilityConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif forceBarConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif itemNameConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif entityIdConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif gamemodeConfig;
    public final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif resistanceConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif pingConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif healthConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif totemsConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii scaleConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif factorConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii scalingConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii distanceConfig;
    final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii heightConfig;
    final DecimalFormat df;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF() {
        super(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrb(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV.const_VAEgF96dtDRj7bn))))), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrc(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrR.const_aK6xBnqQJwObWnc))))), \u022b\ufffd\ufffd\u00fb\ufffd\ufffddp.Render);
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpo.const_7gAejFwTyKA2ADv ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsx.const_DIrlkLTgN60PMoq);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsE.const_VqK9rUqmtdcHc36;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqB.const_bHaihYD6eZ6pr9o;
        int n5 = -n3 + -1;
        int n6 = n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1));
        int n7 = -n2 + -1;
        int n8 = n7 + (~n6 + 1 + -1 & ~n7) - (-n2 + -1);
        int n9 = -n6 + -1;
        int n10 = n9 + (~(n2 - 1) + -1 & ~n9) - (-n6 + -1);
        int n11 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp.const_9OdStGWP2QQ9Nlw;
        int n12 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsw.const_PdxByyVj48neVqj;
        int n13 = -n11 + -1;
        int n14 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduI.const_woSS2YJ4eOr6zi9;
        int n15 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtO.const_XP16dBJ914Y4JqV;
        int n16 = n15 + ((-n15 + -1 | ~n14) - ~n14);
        int n17 = ~n14 + 1 + -1;
        int n18 = ~(n15 - 1) + -1;
        int n19 = -n16 + -1;
        this.colorConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbre(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxj.const_V84HGww965NaGQ7))))), new Color(n10 + ((-n10 + -1 | ~n8) - ~n8), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxe.const_6TrGqyo8rSVRdoj ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpY.const_LepkLWnXIAeSNS2)) ^ (long)(n12 + ((-n12 + -1 | ~n11) - ~n11) - (n13 + (n12 & ~n13) - (-n11 + -1)))), (int)((long)(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwe.const_4QlB93dzBm4inXl ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsn.const_D6x5DYqJn5g9Lol))))));
        int n20 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrd.const_6UpjDObWL9OqAdI;
        int n21 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmf.const_P6EYMt0OgJ4VaIg;
        int n22 = -n20 + -1;
        int n23 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY.const_L7yaka75WrlnjBf;
        int n24 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqZ.const_wdHwBro5DTGgBJP;
        int n25 = n24 + ((-n24 + -1 | ~n23) - ~n23);
        int n26 = ~n23 + 1 + -1;
        int n27 = ~n24 + 1 + -1;
        int n28 = -n25 + -1;
        int n29 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_virY77sFYvoriuY;
        int n30 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdna.const_q0V6l7YqbcQlQfJ;
        int n31 = n30 + ((-n30 + -1 | ~n29) - ~n29);
        int n32 = ~n29 + 1 + -1;
        int n33 = ~n30 + 1 + -1;
        int n34 = -n31 + -1;
        int n35 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmH.const_nTmAhSv87dSsGGT;
        int n36 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdth.const_OH6DKtqb8LLkrgh;
        int n37 = -n35 + -1;
        int n38 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduH.const_QwDQYwwW8BlYmSp;
        int n39 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS.const_SS062q8Hxej8o4Y;
        int n40 = -n38 + -1;
        int n41 = n40 + (~(n39 - 1) + -1 & ~n40) - (-n38 + -1);
        int n42 = -n39 + -1;
        int n43 = n42 + (~(n38 - 1) + -1 & ~n42) - (-n39 + -1);
        this.friendConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqd.const_qeBPawnncbvbjLo))))), new Color((int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA.const_KVElca2nTFwUwjS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdow.const_jLtqqIq4IKy0hS6)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduP.const_vOngnp35DUUdLP3 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF.const_X0DpVN9gSO9JzQI))), (int)((long)(n21 + ((-n21 + -1 | ~n20) - ~n20) - (n22 + (n21 & ~n22) - (-n20 + -1))) ^ (long)(n28 + (n26 + ((-n26 + -1 | ~n27) - ~n27) & ~n28) - (-n25 + -1))), (int)((long)(n34 + (n32 + ((-n32 + -1 | ~n33) - ~n33) & ~n34) - (-n31 + -1)) ^ (long)(n36 + ((-n36 + -1 | ~n35) - ~n35) - (n37 + (n36 & ~n37) - (-n35 + -1)))))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF((boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpy.const_yqwaF2o3VhXGlFe ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrS.const_DRKH6C4Gnwt7yqP)) ^ (long)(n43 + ((-n43 + -1 | ~n41) - ~n41)))));
        int n44 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmg.const_qjWaAClBMl3w6ry ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxg.const_M66X0IQGyU4646T);
        int n45 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtn.const_T24knefanDARn8q;
        int n46 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA.const_By07AwAMUpAwsrR;
        int n47 = -n45 + -1;
        int n48 = n47 + (~n46 + 1 + -1 & ~n47) - (-n45 + -1);
        int n49 = -n46 + -1;
        int n50 = n49 + (~(n45 - 1) + -1 & ~n49) - (-n46 + -1);
        int n51 = n50 + ((-n50 + -1 | ~n48) - ~n48);
        int n52 = -n44 + -1;
        int n53 = n52 + (~(n51 - 1) + -1 & ~n52) - (-n44 + -1);
        int n54 = -n51 + -1;
        int n55 = n54 + (~(n44 - 1) + -1 & ~n54) - (-n51 + -1);
        int n56 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpX.const_ORkSL9FtDcj1dtH ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk.const_zG9ZM2cd686lKjf);
        int n57 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtO.const_zFtWIa9bnvDy4No;
        int n58 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmy.const_pFQLvtOna6AAVAT;
        int n59 = n58 + ((-n58 + -1 | ~n57) - ~n57);
        int n60 = ~(n57 - 1) + -1;
        int n61 = ~(n58 - 1) + -1;
        int n62 = -n59 + -1;
        int n63 = n62 + (n60 + ((-n60 + -1 | ~n61) - ~n61) & ~n62) - (-n59 + -1);
        int n64 = -n56 + -1;
        int n65 = n64 + (~n63 + 1 + -1 & ~n64) - (-n56 + -1);
        int n66 = -n63 + -1;
        int n67 = n66 + (~(n56 - 1) + -1 & ~n66) - (-n63 + -1);
        int n68 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrL.const_Yk9FO8hwtj9SgcN;
        int n69 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmC.const_EoE7qROqWzz9roQ;
        int n70 = -n68 + -1;
        this.invisibleConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY.const_jvSNdPvzQiFO1pL))))), new Color(n55 + ((-n55 + -1 | ~n53) - ~n53), n67 + ((-n67 + -1 | ~n65) - ~n65), (int)((long)(n69 + ((-n69 + -1 | ~n68) - ~n68) - (n70 + (n69 & ~n70) - (-n68 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtt.const_tTsiq0oWePN7vQH ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdty.const_ZTEHTpNBGFcrqeY))))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF((boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrB.const_m1HkvD1cw681QBr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvB.const_GlyDiSYGoDGJJ5e)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY.const_xDbnldUNdBsu2qq ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlL.const_n4gluZ5DGVvarNq)))));
        int n71 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrn.const_6n1yD1rmGbyCdqS;
        int n72 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpO.const_SzdwaGlY5b9SnMQ;
        int n73 = -n71 + -1;
        int n74 = n73 + (~(n72 - 1) + -1 & ~n73) - (-n71 + -1);
        int n75 = -n72 + -1;
        int n76 = n75 + (~(n71 - 1) + -1 & ~n75) - (-n72 + -1);
        int n77 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvx.const_G7pTt74rrNIxdeO;
        int n78 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoQ.const_7kyS5jH19eT5g65;
        int n79 = n78 + ((-n78 + -1 | ~n77) - ~n77);
        int n80 = ~n77 + 1 + -1;
        int n81 = ~(n78 - 1) + -1;
        int n82 = -n79 + -1;
        int n83 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG.const_D4gTR6jyyQoXFIG;
        int n84 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpO.const_dfPgoSlWPOeoBtl;
        int n85 = n84 + ((-n84 + -1 | ~n83) - ~n83);
        int n86 = ~n83 + 1 + -1;
        int n87 = ~(n84 - 1) + -1;
        int n88 = -n85 + -1;
        int n89 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf.const_glLYAjBgfwCgYje;
        int n90 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrE.const_qNd6YFGylaxSb9l;
        int n91 = n90 + ((-n90 + -1 | ~n89) - ~n89);
        int n92 = ~n89 + 1 + -1;
        int n93 = ~(n90 - 1) + -1;
        int n94 = -n91 + -1;
        int n95 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsm.const_0yOam91nbyCfPTa;
        int n96 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb.const_7igTXLTdpeO92cL;
        int n97 = n96 + ((-n96 + -1 | ~n95) - ~n95);
        int n98 = ~n95 + 1 + -1;
        int n99 = ~n96 + 1 + -1;
        int n100 = -n97 + -1;
        int n101 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO.const_wBEjzpelMkIGrBu ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq.const_nBGgYzAElfON474);
        int n102 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmu.const_V2wyqJoFDN88fuV ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO.const_FeD4DbSWdNE6e9w);
        int n103 = -n101 + -1;
        int n104 = n103 + (~(n102 - 1) + -1 & ~n103) - (-n101 + -1);
        int n105 = -n102 + -1;
        int n106 = n105 + (~(n101 - 1) + -1 & ~n105) - (-n102 + -1);
        this.died = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv.const_8Ts4kLxqanCldnu))))), new Color((int)((long)(n76 + ((-n76 + -1 | ~n74) - ~n74)) ^ (long)(n82 + (n80 + ((-n80 + -1 | ~n81) - ~n81) & ~n82) - (-n79 + -1))), (int)((long)(n88 + (n86 + ((-n86 + -1 | ~n87) - ~n87) & ~n88) - (-n85 + -1)) ^ (long)(n94 + (n92 + ((-n92 + -1 | ~n93) - ~n93) & ~n94) - (-n91 + -1))), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxN.const_aWlArYywAbEnAMr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG.const_OS7j48dqFsyLabq)) ^ (long)(n100 + (n98 + ((-n98 + -1 | ~n99) - ~n99) & ~n100) - (-n97 + -1))))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(n106 + ((-n106 + -1 | ~n104) - ~n104)));
        int n107 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoV.const_6WUBGdekwOeYYBy ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnH.const_MLY2Sbdqfjw8Sjg);
        int n108 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvH.const_8o0zIiReeapQwAt ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrk.const_NaQP9qFxdrnQit2);
        int n109 = n108 + ((-n108 + -1 | ~n107) - ~n107);
        int n110 = ~n107 + 1 + -1;
        int n111 = ~n108 + 1 + -1;
        int n112 = -n109 + -1;
        int n113 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxi.const_A1IgJKGRNHNZ9Zm;
        int n114 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdty.const_uOVXjzXC9egJLAD;
        int n115 = n114 + ((-n114 + -1 | ~n113) - ~n113);
        int n116 = ~n113 + 1 + -1;
        int n117 = ~n114 + 1 + -1;
        int n118 = -n115 + -1;
        int n119 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduO.const_UWn9YLLT2C85HWt ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnx.const_r9nKamwmbAIMJ18);
        int n120 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon.const_TkDAR4BzloqhNlx ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf.const_q1Sb5JjrEvstQaa);
        int n121 = n120 + ((-n120 + -1 | ~n119) - ~n119);
        int n122 = ~n119 + 1 + -1;
        int n123 = ~n120 + 1 + -1;
        int n124 = -n121 + -1;
        this.sneakingConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxe.const_WNNb0MCWSIGHntN))))), new Color(n112 + (n110 + ((-n110 + -1 | ~n111) - ~n111) & ~n112) - (-n109 + -1), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF.const_WYZDZKVTYR4IwYg ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_TiDi0o9GDRTDAFo)) ^ (long)(n118 + (n116 + ((-n116 + -1 | ~n117) - ~n117) & ~n118) - (-n115 + -1))), n124 + (n122 + ((-n122 + -1 | ~n123) - ~n123) & ~n124) - (-n121 + -1))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF((boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD.const_tttYKGYKI69O3Di ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM.const_7f2VLdJCABaB7w9)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpw.const_h7JeEer7lkJuofQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwA.const_G0FSQHTaaIS6iY3)))));
        int n125 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ.const_Y1JGDDMD7BE8wtk;
        int n126 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqX.const_9EtOISngVNmNndh;
        int n127 = -n125 + -1;
        int n128 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwd.const_yfxrIgvAxmidiJF ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduY.const_toV60eDDGwVyAcI);
        int n129 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV.const_IDOv6d74wfvhUKF ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK.const_QfTD161e9l4FvEQ);
        int n130 = n129 + ((-n129 + -1 | ~n128) - ~n128);
        int n131 = ~n128 + 1 + -1;
        int n132 = ~n129 + 1 + -1;
        int n133 = -n130 + -1;
        int n134 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqJ.const_QloFaigOyHHbq8r ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnP.const_JWIsHH2zbb1gVAw);
        int n135 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpk.const_8aLyWMevDYDC72n;
        int n136 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG.const_vhJogJ3zBb6xjZ9;
        int n137 = n136 + ((-n136 + -1 | ~n135) - ~n135);
        int n138 = ~n135 + 1 + -1;
        int n139 = ~n136 + 1 + -1;
        int n140 = -n137 + -1;
        int n141 = n140 + (n138 + ((-n138 + -1 | ~n139) - ~n139) & ~n140) - (-n137 + -1);
        int n142 = n141 + ((-n141 + -1 | ~n134) - ~n134);
        int n143 = ~(n134 - 1) + -1;
        int n144 = ~n141 + 1 + -1;
        int n145 = -n142 + -1;
        int n146 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI.const_BML5jGYwUDIOyaS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdte.const_ODYylbgjGIn4qDQ);
        int n147 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtT.const_7VVYr1snQbjNNoY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqM.const_jWlDyiOdaLK2iIB);
        int n148 = -n146 + -1;
        int n149 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnP.const_5bMSewwlo0k6YcR ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqJ.const_JJBSQLqr7nQrKqG);
        int n150 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT.const_QtK2A6C98dQGqBD;
        int n151 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoA.const_YMlw0S0Qlkxrk2I;
        int n152 = -n150 + -1;
        int n153 = n152 + (~n151 + 1 + -1 & ~n152) - (-n150 + -1);
        int n154 = -n151 + -1;
        int n155 = n154 + (~(n150 - 1) + -1 & ~n154) - (-n151 + -1);
        int n156 = n155 + ((-n155 + -1 | ~n153) - ~n153);
        int n157 = -n149 + -1;
        this.rectConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGU(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxO.const_rEILLv9YiSDq6Fd))))), new Color((int)((long)(n126 + ((-n126 + -1 | ~n125) - ~n125) - (n127 + (n126 & ~n127) - (-n125 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxr.const_wZb2XdIqQGinysc ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqP.const_tPCVWW5robFsiKt))), n133 + (n131 + ((-n131 + -1 | ~n132) - ~n132) & ~n133) - (-n130 + -1), n145 + (n143 + ((-n143 + -1 | ~n144) - ~n144) & ~n145) - (-n142 + -1), n147 + ((-n147 + -1 | ~n146) - ~n146) - (n148 + (n147 & ~n148) - (-n146 + -1)))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxF(n156 + ((-n156 + -1 | ~n149) - ~n149) - (n157 + (n156 & ~n157) - (-n149 + -1))));
        int n158 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp.const_iRHKI9wrWj4gJlO;
        int n159 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpF.const_x7oLkALqKcWYdLL;
        int n160 = -n158 + -1;
        int n161 = n160 + (~(n159 - 1) + -1 & ~n160) - (-n158 + -1);
        int n162 = -n159 + -1;
        int n163 = n162 + (~n158 + 1 + -1 & ~n162) - (-n159 + -1);
        this.armorConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxW.const_7nfn5T3MqKSHQPP))))), (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoA.const_ttHw9xWvzgiYOnv ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq.const_7att9lcyuxMVnrv)) ^ (long)(n163 + ((-n163 + -1 | ~n161) - ~n161)))).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxx());
        int n164 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrL.const_nijWBY6BFwubHF2 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtE.const_TaDvWo7Aw4vTkvt);
        int n165 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv.const_l6fUIaNE2Ain9lH ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvq.const_OBiywbGwrw4Z6Na);
        int n166 = -n164 + -1;
        this.drawItemConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduZ.const_QYYhG442Oy819Ot))))), n165 + ((-n165 + -1 | ~n164) - ~n164) - (n166 + (n165 & ~n166) - (-n164 + -1)), this.armorConfig::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        this.offsetConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW.const_G4wAXSQ4JMvLYk1))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ.const_0vsPix9NJYcEDT6 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmf.const_TzwQXPHbHZ19XBQ ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyf.const_QHOsKOEiYbwzviv ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO.const_VeOWDVwajNbtwtd)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb.const_IaG2TIjzZCbDo9x ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR.const_X9jAfi6yAG6bX4c ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffduh.const_edTvwsS9KJTmi6x ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwy.const_SnXnvO6ObQtbl7M)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp.const_t68yDBqoEtGggAe ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK.const_ME0ud5eC59iyYnD ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl.const_ZWfZzIAgvFc3OV1 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwS.const_AQF5LjXJNKfBf3T)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl.const_XwA6btBdT9DWmkv ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI.const_LEno6Uuxt3hEfG6 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoB.const_qTMFiASqyeuAe0J ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmP.const_q4AsI2JC1Tf1Bjz)), this.armorConfig::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        int n167 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqF.const_9RwUnvrdvQiYwW6 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX.const_L2xJg4YaT36LjzI);
        int n168 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK.const_l1lrgWJdTA2HWb1 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpE.const_fOQLadJFvoe3tyY);
        int n169 = -n167 + -1;
        int n170 = n169 + (~(n168 - 1) + -1 & ~n169) - (-n167 + -1);
        int n171 = -n168 + -1;
        int n172 = n171 + (~(n167 - 1) + -1 & ~n171) - (-n168 + -1);
        this.enchantmentsConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtc.const_914jYtJnwHwONSL))))), n172 + ((-n172 + -1 | ~n170) - ~n170)));
        int n173 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf.const_ij2pNQSGTXOxrdP ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdup.const_ZtDcxNuiq30GlnS);
        int n174 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpa.const_rOrgrIStqkleJT5 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ.const_lNVnuCxtDEgGe2O);
        int n175 = -n173 + -1;
        this.durabilityConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrh(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY.const_46sQOlVqiWQH1iK))))), n174 + ((-n174 + -1 | ~n173) - ~n173) - (n175 + (n174 & ~n175) - (-n173 + -1)))));
        int n176 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng.const_dxDzWi7voNq1uWv ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtb.const_9a8zDQiqDIo39tw);
        int n177 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnB.const_BigFpwNBFrRFUgh;
        int n178 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH.const_1Cbb9GNGna7iyJF;
        int n179 = -n177 + -1;
        int n180 = n179 + (~n178 + 1 + -1 & ~n179) - (-n177 + -1);
        int n181 = -n178 + -1;
        int n182 = n181 + (~(n177 - 1) + -1 & ~n181) - (-n178 + -1);
        int n183 = n182 + ((-n182 + -1 | ~n180) - ~n180);
        int n184 = -n176 + -1;
        int n185 = n184 + (~(n183 - 1) + -1 & ~n184) - (-n176 + -1);
        int n186 = -n183 + -1;
        int n187 = n186 + (~(n176 - 1) + -1 & ~n186) - (-n183 + -1);
        this.forceBarConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC.const_w2CDAdWj2OBgaS3))))), n187 + ((-n187 + -1 | ~n185) - ~n185), this.durabilityConfig::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        int n188 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduB.const_vxbbGmHn4MLATGg ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduI.const_zlGZJWMONWDsK55);
        int n189 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduD.const_FVH4Kqwp1Y8OGgz;
        int n190 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoW.const_6hCnDc8N4vjsSTd;
        int n191 = n190 + ((-n190 + -1 | ~n189) - ~n189);
        int n192 = ~n189 + 1 + -1;
        int n193 = ~n190 + 1 + -1;
        int n194 = -n191 + -1;
        int n195 = n194 + (n192 + ((-n192 + -1 | ~n193) - ~n193) & ~n194) - (-n191 + -1);
        int n196 = n195 + ((-n195 + -1 | ~n188) - ~n188);
        int n197 = ~n188 + 1 + -1;
        int n198 = ~(n195 - 1) + -1;
        int n199 = -n196 + -1;
        this.itemNameConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsB.const_H7yQexlZwSVqF2G))))), n199 + (n197 + ((-n197 + -1 | ~n198) - ~n198) & ~n199) - (-n196 + -1)));
        int n200 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV.const_nGnLaozBFjEelFB;
        int n201 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxE.const_q2NtDMohrNkJTXk;
        int n202 = -n200 + -1;
        this.entityIdConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO.const_FAyZOIzYZSN9c45))))), (boolean)((long)(n201 + ((-n201 + -1 | ~n200) - ~n200) - (n202 + (n201 & ~n202) - (-n200 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG.const_Xb6VuNZ7G9uXZWL ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp.const_K2rkQKqZ07cETf9)))));
        int n203 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvX.const_KtlggGFJopk6cBw;
        int n204 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb.const_IrOf4rDXbJI7RoL;
        int n205 = -n203 + -1;
        int n206 = n205 + (~n204 + 1 + -1 & ~n205) - (-n203 + -1);
        int n207 = -n204 + -1;
        int n208 = n207 + (~n203 + 1 + -1 & ~n207) - (-n204 + -1);
        this.gamemodeConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU.const_4nRGlf1YWewQkfq))))), (boolean)((long)(n208 + ((-n208 + -1 | ~n206) - ~n206)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmf.const_QnuVQeSOxUO5v96 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxV.const_LvftZAtPojBAYcS)))));
        int n209 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdul.const_1HnLSJKPN63GAkt;
        int n210 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpn.const_UO4LA7FLklLqQH8;
        int n211 = -n209 + -1;
        int n212 = n211 + (~(n210 - 1) + -1 & ~n211) - (-n209 + -1);
        int n213 = -n210 + -1;
        int n214 = n213 + (~(n209 - 1) + -1 & ~n213) - (-n210 + -1);
        int n215 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB.const_WUiyABrdHdFXg9T;
        int n216 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvs.const_glnJdweDsIHPeGD;
        int n217 = n216 + ((-n216 + -1 | ~n215) - ~n215);
        int n218 = ~n215 + 1 + -1;
        int n219 = ~(n216 - 1) + -1;
        int n220 = -n217 + -1;
        this.resistanceConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvH.const_Cl2WdiaNvdyN1wo))))), (boolean)((long)(n214 + ((-n214 + -1 | ~n212) - ~n212)) ^ (long)(n220 + (n218 + ((-n218 + -1 | ~n219) - ~n219) & ~n220) - (-n217 + -1)))));
        int n221 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdya.const_jBtWjjTEBBAqLnT;
        int n222 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_gYVfGiV1SyavWwG;
        int n223 = -n221 + -1;
        int n224 = n223 + (~n222 + 1 + -1 & ~n223) - (-n221 + -1);
        int n225 = -n222 + -1;
        int n226 = n225 + (~n221 + 1 + -1 & ~n225) - (-n222 + -1);
        this.pingConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduv.const_IQghDy2uSRV8TlU))))), (boolean)((long)(n226 + ((-n226 + -1 | ~n224) - ~n224)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduj.const_iTBrTxZh1n9rjwN ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwT.const_i9OJvdLujukIqD4)))));
        int n227 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT.const_QrI9QR7GxLWDpYB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtZ.const_ymmDTXIzr9Iq6YQ);
        int n228 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq.const_4d3tYiw3wv6jIVq;
        int n229 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdyc.const_qJAt4f32QD0LMAJ;
        int n230 = n229 + ((-n229 + -1 | ~n228) - ~n228);
        int n231 = ~n228 + 1 + -1;
        int n232 = ~n229 + 1 + -1;
        int n233 = -n230 + -1;
        int n234 = n233 + (n231 + ((-n231 + -1 | ~n232) - ~n232) & ~n233) - (-n230 + -1);
        int n235 = n234 + ((-n234 + -1 | ~n227) - ~n227);
        int n236 = ~n227 + 1 + -1;
        int n237 = ~n234 + 1 + -1;
        int n238 = -n235 + -1;
        this.healthConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbri(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrn.const_J2GIL10InrLnoFQ))))), n238 + (n236 + ((-n236 + -1 | ~n237) - ~n237) & ~n238) - (-n235 + -1)));
        int n239 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqN.const_bwM8h67ae9oti4R;
        int n240 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtm.const_fOSV6cBf2l6G7VW;
        int n241 = -n239 + -1;
        int n242 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdql.const_jVcTIOn4vSIywtD;
        int n243 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduz.const_zNqSsTGrzQImuwY;
        int n244 = n243 + ((-n243 + -1 | ~n242) - ~n242);
        int n245 = ~(n242 - 1) + -1;
        int n246 = ~(n243 - 1) + -1;
        int n247 = -n244 + -1;
        this.totemsConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrk(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpS.const_0rvyVbiUwaPcpQC))))), (boolean)((long)(n240 + ((-n240 + -1 | ~n239) - ~n239) - (n241 + (n240 & ~n241) - (-n239 + -1))) ^ (long)(n247 + (n245 + ((-n245 + -1 | ~n246) - ~n246) & ~n247) - (-n244 + -1)))));
        this.scaleConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnv.const_W58adGY0aXGZfyL))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA.const_zpfb2si9r0dAbLM ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxU.const_InWdG4s01uBrrUK ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq.const_sa9U9tcFAU9DAsS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlH.const_Gh94ba3MvCiQ1GW)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxH.const_AqEt39RU43ujxa9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlN.const_PSbbO83ynTJCfTt ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrB.const_g6SeOSZhIOJVjjg ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqw.const_nVHs2B4ATJNAFJz)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom.const_OToTYtOvd3oVoAo ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqH.const_W0KIvLbanWDrKed ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsO.const_92dPpj3pgrcdlJf ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvn.const_jD2NoxoFiZVCync)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA.const_bv9v0wYsCmef1qJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv.const_yiTBOgEELy2dV4W ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG.const_GJTqNhnLLR0vvcy ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdyb.const_aej04VwfM3IzjCz))));
        int n248 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt.const_kRqDGELxNNBbrSo ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdyb.const_mYJdT9GaBEqGVOM);
        int n249 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux.const_z2YLuYwaPY0CDbZ;
        int n250 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ.const_FoN2o676WIIw5aL;
        int n251 = -n249 + -1;
        int n252 = n250 + ((-n250 + -1 | ~n249) - ~n249) - (n251 + (n250 & ~n251) - (-n249 + -1));
        int n253 = -n248 + -1;
        int n254 = n253 + (~n252 + 1 + -1 & ~n253) - (-n248 + -1);
        int n255 = -n252 + -1;
        int n256 = n255 + (~(n248 - 1) + -1 & ~n255) - (-n252 + -1);
        this.factorConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGW(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdte.const_niJWVON9dfGoeQ2))))), n256 + ((-n256 + -1 | ~n254) - ~n254)).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxx());
        this.scalingConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrl(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnG.const_wQYFrnJpCWlNGi4))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY.const_se9lJkuvqNNnMbK ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlF.const_B224wI3JKiPfd9N ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdra.const_1l2IIVqNVtnDhXv ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoi.const_emB8GWnQF3eq6TT)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS.const_R9VidTNMuOINnp9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdng.const_Iebu7BFxVKdDmR2 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq.const_bnikV37RtGYDlBX ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS.const_j7R2DcP9DOdbAtJ)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyf.const_FmVN4qwiyy722YH ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnm.const_MAi8tH7VfAoVSrt ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlP.const_dezDrVIBcZ3txpi ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsQ.const_4n8VSSqPOyW26wA)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdox.const_tjpHFv62uttr5xO ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnm.const_CbjneLZAQfXtBlV ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwU.const_nliSJg1wxpfYGQW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy.const_g4AuHIaWRcSPdqj)), this.factorConfig::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        this.distanceConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtJ.const_l6I1Xvi2ZOQNVZO))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon.const_peDlrTE9RWtTvNR ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxW.const_AbxxvbJF5mS7t8y ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdub.const_FKt9r8AbLBQCb7d ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdry.const_qY7MRAEYsoVbNsN)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp.const_IyAi8lXrcY8PyO1 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA.const_nDrh7Ypy2Lu4ABm ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmf.const_aSoU4G4pAySQU5t ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdme.const_b6Ue8cjm287GlOg)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdto.const_etGW4eQMFjkN7Bs ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpM.const_FqPWMIlsJm1YEA5 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW.const_yiS4iKLOGdeUQyc ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt.const_qviIfvvFChl17UX)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpM.const_s41uSPalySTWXop ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA.const_DMRToIHnOLeVQnT ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn.const_zpAP6r1RgatxzjZ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT.const_3oAKLoSAnDlaAwV)), this.factorConfig::\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxu));
        this.heightConfig = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGV(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq.const_46vzgVcoW4MBWPP))))), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsn.const_aLBBjFKleqVNbbJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN.const_EhbMLdNLeJnyx9Q ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdve.const_aXe19XQKAsDBKku ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduy.const_90jZ7AaG1qTeePq)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpd.const_dBenrq4r3I8b9yB ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdst.const_xrBmQdNTE6IAcr2 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoq.const_uW9AVNZNCDXoWLA ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsI.const_S6hiaVleOWyrYQW)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxx.const_y97iGHQqM9gtz4w ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoV.const_AWHdFtsDtoWWVXP ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmz.const_Zq2SHlRJpymk2gE ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsh.const_QD1QVN9Tr6gOBPs)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqQ.const_wn6jmfsxquHFvUf ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC.const_3SAjiebWvHewtOg ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlK.const_5i7aBuZc3JkFN3j ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs.const_9SftWVbAJQXetpS))));
        this.df = new DecimalFormat(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_unuycjbIVbHIQtJ))))));
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGv(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsI.const_0P7Xg7w4M1QuoiT))))));
        INSTANCE = this;
    }

    @\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdY event) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.mc.field_1773 == null || mc.method_1560() == null) {
            return;
        }
        class_4184 camera = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.mc.field_1773.method_19418();
        RenderSystem.enableBlend();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdna.const_uATi4DYF7o6KWdO;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT.const_WJOGVW4iAl0BGby;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi.const_MbF4XrToHES1GLd;
        int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdss.const_ifvn7vMtwYy2dSE;
        int n10 = -n8 + -1;
        GL11.glDepthFunc((int)((int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)(n9 + ((-n9 + -1 | ~n8) - ~n8) - (n10 + (n9 & ~n10) - (-n8 + -1))))));
        class_4587 matrixStack = new class_4587();
        for (class_1657 class_16572 : \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.THREAD.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdta()) {
            if (!this.died.booleanValue && !class_16572.method_5805() || class_16572 == \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.mc.field_1724 && \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.mc.field_1690.method_31044().method_31034() || !this.invisibleConfig.booleanValue && class_16572.method_5767()) continue;
            String info = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqK(class_16572);
            class_243 renderPosition = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfI((class_1297)class_16572, event.tickDelta);
            double x2 = renderPosition.method_10216();
            double y2 = renderPosition.method_10214();
            double z2 = renderPosition.method_10215();
            int width = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.mc.field_1772.method_1727(info);
            int n11 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpU.const_SOyiC6g2lwzJ5SJ;
            int n12 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrb.const_ORJlLk8wi7VXByx;
            int n13 = n12 + ((-n12 + -1 | ~n11) - ~n11);
            int n14 = ~(n11 - 1) + -1;
            int n15 = ~n12 + 1 + -1;
            int n16 = -n13 + -1;
            int n17 = n16 + (n14 + ((-n14 + -1 | ~n15) - ~n15) & ~n16) - (-n13 + -1);
            int n18 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxO.const_OaLal4vy622Tb9i;
            int n19 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsu.const_tlvyoRvMnJjJPab;
            int n20 = -n18 + -1;
            int n21 = n20 + (~n19 + 1 + -1 & ~n20) - (-n18 + -1);
            int n22 = -n19 + -1;
            int n23 = n22 + (~n18 + 1 + -1 & ~n22) - (-n19 + -1);
            int n24 = n23 + ((-n23 + -1 | ~n21) - ~n21);
            int n25 = -n17 + -1;
            int n26 = n25 + (~(n24 - 1) + -1 & ~n25) - (-n17 + -1);
            int n27 = -n24 + -1;
            int n28 = n27 + (~n17 + 1 + -1 & ~n27) - (-n24 + -1);
            float hwidth = (float)width / Float.intBitsToFloat(n28 + ((-n28 + -1 | ~n26) - ~n26));
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqB(info, hwidth, class_16572, x2, y2, z2, camera, matrixStack);
        }
        int n29 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY.const_6bqemYqF4Y3cwbL ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnd.const_Fo7TmzdL2H62tJM);
        int n30 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwT.const_Xji1Q4hDbbHOOTc;
        int n31 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv.const_AwQG1cAIDvhyIyn;
        int n32 = -n30 + -1;
        int n33 = n31 + ((-n31 + -1 | ~n30) - ~n30) - (n32 + (n31 & ~n32) - (-n30 + -1));
        int n34 = -n29 + -1;
        GL11.glDepthFunc((int)(n33 + ((-n33 + -1 | ~n29) - ~n29) - (n34 + (n33 & ~n34) - (-n29 + -1))));
        RenderSystem.disableBlend();
    }

    private void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqB(String info, float width, class_1657 entity, double x2, double y2, double z2, class_4184 camera, class_4587 matrices) {
        float f2;
        class_243 pos = camera.method_19326();
        double d2 = y2 + (double)entity.method_17682();
        if (entity.method_5715()) {
            int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnm.const_RhSlq4JU1I2ZnLJ;
            int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvQ.const_lKoeyx1hSir1eR4;
            int n4 = -n2 + -1;
            int n5 = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
            int n6 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrK.const_pud1Xw3WYUGULW1 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdur.const_4VANuiq7AbFXopF);
            int n7 = -n5 + -1;
            int n8 = n7 + (~(n6 - 1) + -1 & ~n7) - (-n5 + -1);
            int n9 = -n6 + -1;
            int n10 = n9 + (~n5 + 1 + -1 & ~n9) - (-n6 + -1);
            f2 = Float.intBitsToFloat(n10 + ((-n10 + -1 | ~n8) - ~n8));
        } else {
            int n11 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxU.const_wwZLDC40ss9ur23 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxl.const_n4mJX1onaqS4nu4);
            int n12 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwU.const_gJXP66Mq4WQFY2Z ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsi.const_T5rljtQLwryqR0Q);
            int n13 = -n11 + -1;
            f2 = Float.intBitsToFloat(n12 + ((-n12 + -1 | ~n11) - ~n11) - (n13 + (n12 & ~n13) - (-n11 + -1)));
        }
        double eyeY = d2 + (double)f2 + (double)this.heightConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb();
        int n14 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqb.const_rUsX1q1rhWFv81e ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoG.const_I1as8anqsqoM4LG);
        int n15 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD.const_WbdBrPYaoCdRiYo ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF.const_BvL1xPLlfgbAYmr);
        int n16 = -n14 + -1;
        float scale = (float)((double)(Float.intBitsToFloat(n15 + ((-n15 + -1 | ~n14) - ~n14) - (n16 + (n15 & ~n16) - (-n14 + -1))) * this.scaleConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb()) + (this.factorConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && pos.method_1028(x2, eyeY, z2) > (double)(this.distanceConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb() * \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqW(this).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb()) ? (Math.sqrt(pos.method_1028(x2, eyeY, z2)) - (double)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqX(this).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb()) * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp.const_gtngFDIAbw2GRBi ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdup.const_qiKmYUz9qnlMPvF ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsk.const_Z61nMHoB09sqXI4 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG.const_sIbavMbLdnqu6pl)) * (double)this.scalingConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb() : Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqp.const_D9wIXPQOqlEDmiQ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu.const_CyYaqyr7IYGwcZ7 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn.const_6ePWgjDQYicyvxy ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu.const_rQ4ww4Sgwmq2YvW))));
        matrices.method_22903();
        matrices.method_22907(class_7833.field_40714.rotationDegrees(camera.method_19329()));
        int n17 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxm.const_49WnqLOTled677V ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsj.const_tetXwTB5tUD2V1V);
        int n18 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrv.const_Vovt0TQOT5PbiWQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp.const_34lOcyQW23ee9Qh);
        int n19 = n18 + ((-n18 + -1 | ~n17) - ~n17);
        int n20 = ~(n17 - 1) + -1;
        int n21 = ~n18 + 1 + -1;
        int n22 = -n19 + -1;
        matrices.method_22907(class_7833.field_40716.rotationDegrees(camera.method_19330() + Float.intBitsToFloat(n22 + (n20 + ((-n20 + -1 | ~n21) - ~n21) & ~n22) - (-n19 + -1))));
        int n23 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwj.const_ohNKb7bo9eOWqUj;
        int n24 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvi.const_0dbBEhIfSTdNhkF;
        int n25 = n24 + ((-n24 + -1 | ~n23) - ~n23);
        int n26 = ~n23 + 1 + -1;
        int n27 = ~(n24 - 1) + -1;
        int n28 = -n25 + -1;
        int n29 = n28 + (n26 + ((-n26 + -1 | ~n27) - ~n27) & ~n28) - (-n25 + -1);
        int n30 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoa.const_l0IxtFQquTSvFjc ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqN.const_sOv2MRVa9t0sKog);
        int n31 = -n29 + -1;
        int n32 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsw.const_gYNAVgYAd7tu4aW;
        int n33 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsU.const_FwqGGsjZ6B2w262;
        int n34 = -n32 + -1;
        int n35 = n33 + ((-n33 + -1 | ~n32) - ~n32) - (n34 + (n33 & ~n34) - (-n32 + -1));
        int n36 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu.const_tFN4DmeB7tQ7YX6;
        int n37 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduh.const_dQonpmy2vGm17LL;
        int n38 = -n36 + -1;
        int n39 = n37 + ((-n37 + -1 | ~n36) - ~n36) - (n38 + (n37 & ~n38) - (-n36 + -1));
        int n40 = -n35 + -1;
        int n41 = n40 + (~(n39 - 1) + -1 & ~n40) - (-n35 + -1);
        int n42 = -n39 + -1;
        int n43 = n42 + (~(n35 - 1) + -1 & ~n42) - (-n39 + -1);
        int n44 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs.const_eTYujQVItgyijta;
        int n45 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdos.const_8oboxteD8m24N41;
        int n46 = n45 + ((-n45 + -1 | ~n44) - ~n44);
        int n47 = ~n44 + 1 + -1;
        int n48 = ~(n45 - 1) + -1;
        int n49 = -n46 + -1;
        int n50 = n49 + (n47 + ((-n47 + -1 | ~n48) - ~n48) & ~n49) - (-n46 + -1);
        int n51 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwi.const_PQIaeNb4bLTSjTl;
        int n52 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxf.const_1g1eOZHlL22XjZj;
        int n53 = -n51 + -1;
        int n54 = n53 + (~n52 + 1 + -1 & ~n53) - (-n51 + -1);
        int n55 = -n52 + -1;
        int n56 = n55 + (~n51 + 1 + -1 & ~n55) - (-n52 + -1);
        int n57 = n56 + ((-n56 + -1 | ~n54) - ~n54);
        int n58 = -n50 + -1;
        matrices.method_22904(x2 - pos.method_10216(), eyeY - pos.method_10214() + (double)((scale / Float.intBitsToFloat(n30 + ((-n30 + -1 | ~n29) - ~n29) - (n31 + (n30 & ~n31) - (-n29 + -1))) - Float.intBitsToFloat(n43 + ((-n43 + -1 | ~n41) - ~n41))) / Float.intBitsToFloat(n57 + ((-n57 + -1 | ~n50) - ~n50) - (n58 + (n57 & ~n58) - (-n50 + -1)))), z2 - pos.method_10215());
        matrices.method_22907(class_7833.field_40716.rotationDegrees(-camera.method_19330()));
        matrices.method_22907(class_7833.field_40714.rotationDegrees(camera.method_19329()));
        int n59 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxt.const_OwFTnQ3J7jgFQxS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmF.const_d1rYgEQLTCFbbSr);
        int n60 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdup.const_0riVtWmzBUGAuIp ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwr.const_efs1GofjGC1omFm);
        int n61 = -n59 + -1;
        matrices.method_22905(scale, scale, Float.intBitsToFloat(n60 + ((-n60 + -1 | ~n59) - ~n59) - (n61 + (n60 & ~n61) - (-n59 + -1))));
        if (this.rectConfig.booleanValue) {
            int n62 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrR.const_DwOUTyQAqUvlANg ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrm.const_CCDbinVnqQIdFvU);
            int n63 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnw.const_z3My2P7BlRyLCNx ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt.const_MaNzb4BIvrK7mW1);
            int n64 = -n62 + -1;
            float f3 = -width - Float.intBitsToFloat(n63 + ((-n63 + -1 | ~n62) - ~n62) - (n64 + (n63 & ~n64) - (-n62 + -1)));
            int n65 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvP.const_iXRygT4UBYvqT1Z;
            int n66 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrZ.const_04e9ZC6Log7aa48;
            int n67 = -n65 + -1;
            int n68 = n66 + ((-n66 + -1 | ~n65) - ~n65) - (n67 + (n66 & ~n67) - (-n65 + -1));
            int n69 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxr.const_OSplI3OBd4AhW2a ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF.const_MtzO2U4iioQtK7A);
            int n70 = n69 + ((-n69 + -1 | ~n68) - ~n68);
            int n71 = ~(n68 - 1) + -1;
            int n72 = ~n69 + 1 + -1;
            int n73 = -n70 + -1;
            float f4 = Float.intBitsToFloat(n73 + (n71 + ((-n71 + -1 | ~n72) - ~n72) & ~n73) - (-n70 + -1));
            int n74 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx.const_llsIYwYc2tJP4qi;
            int n75 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg.const_2F2yQAxDL41IKF4;
            int n76 = -n74 + -1;
            int n77 = n76 + (~n75 + 1 + -1 & ~n76) - (-n74 + -1);
            int n78 = -n75 + -1;
            int n79 = n78 + (~n74 + 1 + -1 & ~n78) - (-n75 + -1);
            int n80 = n79 + ((-n79 + -1 | ~n77) - ~n77);
            int n81 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW.const_4LEXsIWwfJhlq2g ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmX.const_VddrLjDjL0d6MIj);
            int n82 = n81 + ((-n81 + -1 | ~n80) - ~n80);
            int n83 = ~(n80 - 1) + -1;
            int n84 = ~n81 + 1 + -1;
            int n85 = -n82 + -1;
            int n86 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM.const_BAhrboNfOyDAv2m;
            int n87 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp.const_Kyv3A2orQpKfUpW;
            int n88 = n87 + ((-n87 + -1 | ~n86) - ~n86);
            int n89 = ~(n86 - 1) + -1;
            int n90 = ~n87 + 1 + -1;
            int n91 = -n88 + -1;
            int n92 = n91 + (n89 + ((-n89 + -1 | ~n90) - ~n90) & ~n91) - (-n88 + -1);
            int n93 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsP.const_9LqKrwWaiYroUqe;
            int n94 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlR.const_wEFeyjgydauvCgJ;
            int n95 = -n93 + -1;
            int n96 = n95 + (~n94 + 1 + -1 & ~n95) - (-n93 + -1);
            int n97 = -n94 + -1;
            int n98 = n97 + (~(n93 - 1) + -1 & ~n97) - (-n94 + -1);
            int n99 = n98 + ((-n98 + -1 | ~n96) - ~n96);
            int n100 = -n92 + -1;
            float f5 = width * Float.intBitsToFloat(n85 + (n83 + ((-n83 + -1 | ~n84) - ~n84) & ~n85) - (-n82 + -1)) + Float.intBitsToFloat(n99 + ((-n99 + -1 | ~n92) - ~n92) - (n100 + (n99 & ~n100) - (-n92 + -1)));
            Objects.requireNonNull(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.mc.field_1772);
            int n101 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmj.const_Qvy7e6lHVKqIp9j ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtD.const_yiT54ryG6qyGqz1);
            int n102 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF.const_TbaJACxVexTgtKq;
            int n103 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwZ.const_a4rBwb5JfvnFIy7;
            int n104 = -n102 + -1;
            int n105 = n103 + ((-n103 + -1 | ~n102) - ~n102) - (n104 + (n103 & ~n104) - (-n102 + -1));
            int n106 = n105 + ((-n105 + -1 | ~n101) - ~n101);
            int n107 = ~n101 + 1 + -1;
            int n108 = ~n105 + 1 + -1;
            int n109 = -n106 + -1;
            int n110 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdun.const_lFrSpdNlR6GMyKz;
            int n111 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdul.const_IuLtEVbFKz4hinz;
            int n112 = -n110 + -1;
            int n113 = n111 + ((-n111 + -1 | ~n110) - ~n110) - (n112 + (n111 & ~n112) - (-n110 + -1));
            int n114 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf.const_1IbGLiOAgqjYNKj;
            int n115 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnO.const_N7PO1rT2GoHeY2A;
            int n116 = -n114 + -1;
            int n117 = n116 + (~n115 + 1 + -1 & ~n116) - (-n114 + -1);
            int n118 = -n115 + -1;
            int n119 = n118 + (~(n114 - 1) + -1 & ~n118) - (-n115 + -1);
            int n120 = n119 + ((-n119 + -1 | ~n117) - ~n117);
            int n121 = -n113 + -1;
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjs(matrices, f3, f4, f5, Float.intBitsToFloat(n109 + (n107 + ((-n107 + -1 | ~n108) - ~n108) & ~n109) - (-n106 + -1)) + Float.intBitsToFloat(n120 + ((-n120 + -1 | ~n113) - ~n113) - (n121 + (n120 & ~n121) - (-n113 + -1))), this.rectConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB());
        }
        int n122 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC.const_f12ydAgttyjWiPR ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwH.const_MHtLJywEIuiVDTr);
        int n123 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxg.const_Byw8dAewBF7Dctj;
        int n124 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtm.const_fIueQP90xXrAprg;
        int n125 = n124 + ((-n124 + -1 | ~n123) - ~n123);
        int n126 = ~(n123 - 1) + -1;
        int n127 = ~(n124 - 1) + -1;
        int n128 = -n125 + -1;
        int n129 = n128 + (n126 + ((-n126 + -1 | ~n127) - ~n127) & ~n128) - (-n125 + -1);
        int n130 = -n122 + -1;
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqC(matrices, info, -width, Float.intBitsToFloat(n129 + ((-n129 + -1 | ~n122) - ~n122) - (n130 + (n129 & ~n130) - (-n122 + -1))), this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqM(entity));
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqT(this).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqD(matrices, entity);
        }
        matrices.method_22909();
    }

    private void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqC(class_4587 matrices, String info, float x2, float y2, int color) {
        class_4597.class_4598 immediate = mc.method_22940().method_23000();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvQ.const_BxgMJ4axlxtmjyb;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoo.const_vCINxFyDFbTffvw;
        int n4 = -n2 + -1;
        int n5 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdry.const_eT9VfxIEGOJDIW6;
        int n6 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrP.const_qKDsjoCNjI2NaOO;
        int n7 = -n5 + -1;
        int n8 = n7 + (~(n6 - 1) + -1 & ~n7) - (-n5 + -1);
        int n9 = -n6 + -1;
        int n10 = n9 + (~n5 + 1 + -1 & ~n9) - (-n6 + -1);
        int n11 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtL.const_aFjzVNL7RvJUco1 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmn.const_wn45fIa6DeBStBM);
        int n12 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM.const_woTen4LAlK6XzIY;
        int n13 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmt.const_6ipaejaaAjeaqIt;
        int n14 = -n12 + -1;
        int n15 = n14 + (~(n13 - 1) + -1 & ~n14) - (-n12 + -1);
        int n16 = -n13 + -1;
        int n17 = n16 + (~(n12 - 1) + -1 & ~n16) - (-n13 + -1);
        int n18 = n17 + ((-n17 + -1 | ~n15) - ~n15);
        int n19 = -n11 + -1;
        int n20 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwD.const_fdTo9rjA6WIALYQ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtC.const_M4yq7wvNQa2NnSn);
        int n21 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa.const_JvafVC12ZMvrish;
        int n22 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmf.const_UJICEswwOP4Yeu0;
        int n23 = -n21 + -1;
        int n24 = n23 + (~(n22 - 1) + -1 & ~n23) - (-n21 + -1);
        int n25 = -n22 + -1;
        int n26 = n25 + (~n21 + 1 + -1 & ~n25) - (-n22 + -1);
        int n27 = n26 + ((-n26 + -1 | ~n24) - ~n24);
        int n28 = n27 + ((-n27 + -1 | ~n20) - ~n20);
        int n29 = ~(n20 - 1) + -1;
        int n30 = ~(n27 - 1) + -1;
        int n31 = -n28 + -1;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.mc.field_1772.method_1724(info, x2, y2, color, (boolean)((long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))) ^ (long)(n10 + ((-n10 + -1 | ~n8) - ~n8))), matrices.method_23760().method_23761(), (class_4597)immediate, class_327.class_6415.field_33994, n18 + ((-n18 + -1 | ~n11) - ~n11) - (n19 + (n18 & ~n19) - (-n11 + -1)), n31 + (n29 + ((-n29 + -1 | ~n30) - ~n30) & ~n31) - (-n28 + -1));
        immediate.method_22993();
        int n32 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_QYAVryLVUSrjBY1;
        int n33 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS.const_2lgGBiq77nGkGo4;
        int n34 = -n32 + -1;
        int n35 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwV.const_rLof8gl07h3HYvY ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk.const_yQLDAO9UrzNqblb);
        int n36 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqx.const_KO8zkGmteP7RJd4 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdod.const_gXcyLuFNmyoVqTW);
        int n37 = n36 + ((-n36 + -1 | ~n35) - ~n35);
        int n38 = ~(n35 - 1) + -1;
        int n39 = ~n36 + 1 + -1;
        int n40 = -n37 + -1;
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.mc.field_1772.method_27521(info, x2, y2, color, (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqv.const_IGCqAbFIoZyBDqx ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrl.const_wddzGZ6J2pOPrDW)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnx.const_Ml7bgLNkljIiOSp ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrU.const_GQ9DjsmlNQWT144))), matrices.method_23760().method_23761(), (class_4597)immediate, class_327.class_6415.field_33994, (int)((long)(n33 + ((-n33 + -1 | ~n32) - ~n32) - (n34 + (n33 & ~n34) - (-n32 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpt.const_QORhABPvqZa0Q8T ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduq.const_Ti0IITtHvZin9b4))), n40 + (n38 + ((-n38 + -1 | ~n39) - ~n39) & ~n40) - (-n37 + -1));
        immediate.method_22993();
    }

    private void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqD(class_4587 matrixStack, class_1657 player) {
        CopyOnWriteArrayList<class_1799> displayItems = new CopyOnWriteArrayList<class_1799>();
        if (!player.method_6079().method_7960()) {
            displayItems.add(player.method_6079());
        }
        player.method_31548().field_7548.forEach(armorStack -> {
            if (!armorStack.method_7960()) {
                displayItems.add((class_1799)armorStack);
            }
        });
        if (!player.method_6047().method_7960()) {
            displayItems.add(player.method_6047());
        }
        Collections.reverse(displayItems);
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp.const_nSjePlSyTwLR1pd;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdse.const_htuKU4qH14Dnof3;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq.const_FUw0eRXqOIjvB7I;
        int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM.const_97i4H6Y2zijAYFu;
        int n11 = -n9 + -1;
        int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
        int n13 = -n8 + -1;
        float x2 = Float.intBitsToFloat(n12 + ((-n12 + -1 | ~n8) - ~n8) - (n13 + (n12 & ~n13) - (-n8 + -1)));
        int n14 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduw.const_wkaoTxwrTgDkwOa;
        int n15 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqN.const_Ytq22yN1OjJYceB;
        int n16 = -n14 + -1;
        int n112 = (int)((long)(n15 + ((-n15 + -1 | ~n14) - ~n14) - (n16 + (n15 & ~n16) - (-n14 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq.const_VzJzwfwrGXGmD6m ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqY.const_8SBEngfNOZPhvYK)));
        for (class_1799 class_17992 : displayItems) {
            int n17 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj.const_NAF6FAG6ytRe4Bv;
            int n18 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdve.const_deWlHCF84yBPho6;
            int n19 = -n17 + -1;
            int n20 = n19 + (~n18 + 1 + -1 & ~n19) - (-n17 + -1);
            int n21 = -n18 + -1;
            int n22 = n21 + (~n17 + 1 + -1 & ~n21) - (-n18 + -1);
            int n23 = n22 + ((-n22 + -1 | ~n20) - ~n20);
            int n24 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrK.const_LQuGi9QGu7AGtAe;
            int n25 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrS.const_SA4g7BJoUpA6ovw;
            int n26 = -n24 + -1;
            int n27 = n26 + (~(n25 - 1) + -1 & ~n26) - (-n24 + -1);
            int n28 = -n25 + -1;
            int n29 = n28 + (~(n24 - 1) + -1 & ~n28) - (-n25 + -1);
            int n30 = n29 + ((-n29 + -1 | ~n27) - ~n27);
            int n31 = -n23 + -1;
            x2 -= Float.intBitsToFloat(n30 + ((-n30 + -1 | ~n23) - ~n23) - (n31 + (n30 & ~n31) - (-n23 + -1)));
            if (class_17992.method_58657().method_57541() <= n112) continue;
            n112 = class_17992.method_58657().method_57541();
        }
        float y2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqY(this).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb();
        for (class_1799 stack : displayItems) {
            int n32 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN.const_4HbAtl9BBkN4RCe ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmV.const_Xgh6GO6QO99bVlo);
            int n33 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtn.const_Iz41o7tisp2zcLo;
            int n34 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrC.const_cSN2Ru8bTxnlYN7;
            int n35 = -n33 + -1;
            int n36 = n35 + (~n34 + 1 + -1 & ~n35) - (-n33 + -1);
            int n37 = -n34 + -1;
            int n38 = n37 + (~n33 + 1 + -1 & ~n37) - (-n34 + -1);
            int n39 = n38 + ((-n38 + -1 | ~n36) - ~n36);
            int n40 = n39 + ((-n39 + -1 | ~n32) - ~n32);
            int n41 = ~(n32 - 1) + -1;
            int n42 = ~(n39 - 1) + -1;
            int n43 = -n40 + -1;
            GL11.glDepthFunc((int)(n43 + (n41 + ((-n41 + -1 | ~n42) - ~n42) & ~n43) - (-n40 + -1)));
            if (this.drawItemConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                int n44 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz.const_gilN2r3vnyvmBvg ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdny.const_T5ly7c8OjIJTbBu);
                int n45 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpc.const_Tqlq09t2YDAM7mn ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf.const_BCsN6G4wwFnzbUQ);
                int n46 = -n44 + -1;
                this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqE(matrixStack, stack, x2, y2 + Float.intBitsToFloat(n45 + ((-n45 + -1 | ~n44) - ~n44) - (n46 + (n45 & ~n46) - (-n44 + -1))));
            }
            int n47 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU.const_qmUOiqjHJ2TVL4g;
            int n48 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrh.const_SxtEJKi1Rj4VIgD;
            int n49 = -n47 + -1;
            int n50 = n49 + (~n48 + 1 + -1 & ~n49) - (-n47 + -1);
            int n51 = -n48 + -1;
            int n52 = n51 + (~n47 + 1 + -1 & ~n51) - (-n48 + -1);
            int n53 = n52 + ((-n52 + -1 | ~n50) - ~n50);
            int n54 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoE.const_GheYvnA76nBdZW6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT.const_mF2DzNnWFed2vFk);
            int n55 = -n53 + -1;
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqF(matrixStack, stack, x2, y2 + Float.intBitsToFloat(n54 + ((-n54 + -1 | ~n53) - ~n53) - (n55 + (n54 & ~n55) - (-n53 + -1))));
            int n56 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtz.const_4S4EG5d5eJZFsmK;
            int n57 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlT.const_gerueitn3Jyp5eo;
            int n58 = n57 + ((-n57 + -1 | ~n56) - ~n56);
            int n59 = ~n56 + 1 + -1;
            int n60 = ~(n57 - 1) + -1;
            int n61 = -n58 + -1;
            int n62 = n61 + (n59 + ((-n59 + -1 | ~n60) - ~n60) & ~n61) - (-n58 + -1);
            int n63 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC.const_vbbWmidlOHDprvY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvm.const_541c4bDxEkO24n9);
            int n64 = n63 + ((-n63 + -1 | ~n62) - ~n62);
            int n65 = ~n62 + 1 + -1;
            int n66 = ~(n63 - 1) + -1;
            int n67 = -n64 + -1;
            int n68 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmd.const_bpL2Tmj9Vg6QQYb;
            int n69 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdye.const_23uxW5LSrab0eXi;
            int n70 = -n68 + -1;
            int n71 = n69 + ((-n69 + -1 | ~n68) - ~n68) - (n70 + (n69 & ~n70) - (-n68 + -1));
            int n72 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqv.const_DwpYft6o7advurT ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq.const_UAA1QlWbFPuKfKh);
            int n73 = -n71 + -1;
            int n74 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdub.const_JN9BLTzQ8vKSHHg;
            int n75 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsr.const_KgjYoFgbvW7nim8;
            int n76 = -n74 + -1;
            int n77 = n76 + (~n75 + 1 + -1 & ~n76) - (-n74 + -1);
            int n78 = -n75 + -1;
            int n79 = n78 + (~n74 + 1 + -1 & ~n78) - (-n75 + -1);
            int n80 = n79 + ((-n79 + -1 | ~n77) - ~n77);
            int n81 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA.const_ydSzmDjCWyI1lwg ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu.const_Dr5O8n6eeeSNI2e);
            int n82 = n81 + ((-n81 + -1 | ~n80) - ~n80);
            int n83 = ~(n80 - 1) + -1;
            int n84 = ~n81 + 1 + -1;
            int n85 = -n82 + -1;
            matrixStack.method_22905(Float.intBitsToFloat(n67 + (n65 + ((-n65 + -1 | ~n66) - ~n66) & ~n67) - (-n64 + -1)), Float.intBitsToFloat(n72 + ((-n72 + -1 | ~n71) - ~n71) - (n73 + (n72 & ~n73) - (-n71 + -1))), Float.intBitsToFloat(n85 + (n83 + ((-n83 + -1 | ~n84) - ~n84) & ~n85) - (-n82 + -1)));
            if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqU(this).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                int n86 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduf.const_vS6zlbjVNesNTjU;
                int n87 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu.const_oY7toVxK8Voraoe;
                int n88 = n87 + ((-n87 + -1 | ~n86) - ~n86);
                int n89 = ~n86 + 1 + -1;
                int n90 = ~n87 + 1 + -1;
                int n91 = -n88 + -1;
                int n92 = n91 + (n89 + ((-n89 + -1 | ~n90) - ~n90) & ~n91) - (-n88 + -1);
                int n93 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT.const_TFgVjV4ayNFblyc;
                int n94 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwV.const_ddqnawcVpOyQaGO;
                int n95 = n94 + ((-n94 + -1 | ~n93) - ~n93);
                int n96 = ~(n93 - 1) + -1;
                int n97 = ~n94 + 1 + -1;
                int n98 = -n95 + -1;
                int n99 = n98 + (n96 + ((-n96 + -1 | ~n97) - ~n97) & ~n98) - (-n95 + -1);
                int n100 = -n92 + -1;
                int n101 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvl.const_rpVaQ2eFFwfqlCA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL.const_9TdJg1Amy4tMyKQ);
                int n102 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdni.const_ZrNeMlqBT9e9Nmj;
                int n103 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmQ.const_ugX1oJts1HEV2BR;
                int n104 = n103 + ((-n103 + -1 | ~n102) - ~n102);
                int n105 = ~(n102 - 1) + -1;
                int n106 = ~(n103 - 1) + -1;
                int n107 = -n104 + -1;
                int n108 = n107 + (n105 + ((-n105 + -1 | ~n106) - ~n106) & ~n107) - (-n104 + -1);
                int n109 = -n101 + -1;
                int n110 = n109 + (~(n108 - 1) + -1 & ~n109) - (-n101 + -1);
                int n111 = -n108 + -1;
                int n113 = n111 + (~(n101 - 1) + -1 & ~n111) - (-n108 + -1);
                this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqG(matrixStack, stack, x2 + Float.intBitsToFloat(n99 + ((-n99 + -1 | ~n92) - ~n92) - (n100 + (n99 & ~n100) - (-n92 + -1))), y2 + Float.intBitsToFloat(n113 + ((-n113 + -1 | ~n110) - ~n110)));
            }
            if (this.enchantmentsConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
                int n114 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxz.const_B4nsPmDBiifgN4n;
                int n115 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwS.const_VNYGboWtE7Om53x;
                int n116 = -n114 + -1;
                int n117 = n116 + (~n115 + 1 + -1 & ~n116) - (-n114 + -1);
                int n118 = -n115 + -1;
                int n119 = n118 + (~(n114 - 1) + -1 & ~n118) - (-n115 + -1);
                int n120 = n119 + ((-n119 + -1 | ~n117) - ~n117);
                int n121 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_GVyB1NckVQRDBeU ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ.const_FHiyCti9jjGZy1I);
                int n122 = -n120 + -1;
                int n123 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_vepQNbYdlWBost7;
                int n124 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoO.const_gvgJLcsZrIie1vo;
                int n125 = -n123 + -1;
                int n126 = n124 + ((-n124 + -1 | ~n123) - ~n123) - (n125 + (n124 & ~n125) - (-n123 + -1));
                int n127 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnE.const_mgysqvHi3DhQPrP;
                int n128 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsj.const_2LXrS6HeqFXlVTH;
                int n129 = n128 + ((-n128 + -1 | ~n127) - ~n127);
                int n130 = ~n127 + 1 + -1;
                int n131 = ~(n128 - 1) + -1;
                int n132 = -n129 + -1;
                int n133 = n132 + (n130 + ((-n130 + -1 | ~n131) - ~n131) & ~n132) - (-n129 + -1);
                int n134 = n133 + ((-n133 + -1 | ~n126) - ~n126);
                int n135 = ~n126 + 1 + -1;
                int n136 = ~(n133 - 1) + -1;
                int n137 = -n134 + -1;
                this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqH(matrixStack, stack, x2 + Float.intBitsToFloat(n121 + ((-n121 + -1 | ~n120) - ~n120) - (n122 + (n121 & ~n122) - (-n120 + -1))), y2 + Float.intBitsToFloat(n137 + (n135 + ((-n135 + -1 | ~n136) - ~n136) & ~n137) - (-n134 + -1)));
            }
            int n138 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo.const_WWntG9ry2V9vE1f;
            int n139 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR.const_pqgWnejoDfgYH6p;
            int n140 = n139 + ((-n139 + -1 | ~n138) - ~n138);
            int n141 = ~(n138 - 1) + -1;
            int n142 = ~n139 + 1 + -1;
            int n143 = -n140 + -1;
            int n144 = n143 + (n141 + ((-n141 + -1 | ~n142) - ~n142) & ~n143) - (-n140 + -1);
            int n145 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvG.const_UD7OGHri6r42NNd ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpd.const_Czf6ADThlJmJ8lW);
            int n146 = n145 + ((-n145 + -1 | ~n144) - ~n144);
            int n147 = ~n144 + 1 + -1;
            int n148 = ~n145 + 1 + -1;
            int n149 = -n146 + -1;
            int n150 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsU.const_84YHUa4n4cNgll7 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxC.const_3JIZzBv86eVa3rc);
            int n151 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF.const_xn6XWanWNA9vyoL ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnt.const_q935Af9sdLekvrk);
            int n152 = -n150 + -1;
            int n153 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrr.const_4PToxgAw1uII9ny ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrb.const_vLaqnvgqAO1H7A6);
            int n154 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoO.const_GyOQQg80lwg7exW;
            int n155 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsb.const_uTvr8wIwA4gjen7;
            int n156 = -n154 + -1;
            int n157 = n156 + (~n155 + 1 + -1 & ~n156) - (-n154 + -1);
            int n158 = -n155 + -1;
            int n159 = n158 + (~n154 + 1 + -1 & ~n158) - (-n155 + -1);
            int n160 = n159 + ((-n159 + -1 | ~n157) - ~n157);
            int n161 = -n153 + -1;
            int n162 = n161 + (~n160 + 1 + -1 & ~n161) - (-n153 + -1);
            int n163 = -n160 + -1;
            int n164 = n163 + (~(n153 - 1) + -1 & ~n163) - (-n160 + -1);
            matrixStack.method_22905(Float.intBitsToFloat(n149 + (n147 + ((-n147 + -1 | ~n148) - ~n148) & ~n149) - (-n146 + -1)), Float.intBitsToFloat(n151 + ((-n151 + -1 | ~n150) - ~n150) - (n152 + (n151 & ~n152) - (-n150 + -1))), Float.intBitsToFloat(n164 + ((-n164 + -1 | ~n162) - ~n162)));
            int n165 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr.const_PEeFyn1dSDO8cNC ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK.const_1fLoJlQFZLJ37Nf);
            int n166 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwo.const_V4KQv7Y5lCVWLD9;
            int n167 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdss.const_AgOHkMPy6lnC9t4;
            int n168 = n167 + ((-n167 + -1 | ~n166) - ~n166);
            int n169 = ~(n166 - 1) + -1;
            int n170 = ~n167 + 1 + -1;
            int n171 = -n168 + -1;
            int n172 = n171 + (n169 + ((-n169 + -1 | ~n170) - ~n170) & ~n171) - (-n168 + -1);
            int n173 = n172 + ((-n172 + -1 | ~n165) - ~n165);
            int n174 = ~(n165 - 1) + -1;
            int n175 = ~n172 + 1 + -1;
            int n176 = -n173 + -1;
            x2 += Float.intBitsToFloat(n176 + (n174 + ((-n174 + -1 | ~n175) - ~n175) & ~n176) - (-n173 + -1));
            int n177 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnk.const_WrqdgG2ag4Y8Nim;
            int n178 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrD.const_SDdGXw1Bt98ZjMe;
            int n179 = n178 + ((-n178 + -1 | ~n177) - ~n177);
            int n180 = ~(n177 - 1) + -1;
            int n181 = ~(n178 - 1) + -1;
            int n182 = -n179 + -1;
            int n183 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqt.const_H7DlNsqOQAvcadU;
            int n184 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtJ.const_4jxWGUdvBGkoyYa;
            int n185 = -n183 + -1;
            GL11.glDepthFunc((int)((int)((long)(n182 + (n180 + ((-n180 + -1 | ~n181) - ~n181) & ~n182) - (-n179 + -1)) ^ (long)(n184 + ((-n184 + -1 | ~n183) - ~n183) - (n185 + (n184 & ~n185) - (-n183 + -1))))));
        }
        class_1799 class_17993 = player.method_6047();
        if (class_17993.method_7960()) {
            return;
        }
        int n186 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwA.const_7eQrVrcqijTqq4b;
        int n187 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO.const_LQYiy8FoSiKZHvX;
        int n188 = -n186 + -1;
        int n189 = n187 + ((-n187 + -1 | ~n186) - ~n186) - (n188 + (n187 & ~n188) - (-n186 + -1));
        int n190 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqQ.const_jJPQ7bBk6WIAKdq;
        int n191 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc.const_X4Z3WlLFlcGBd91;
        int n192 = -n190 + -1;
        int n193 = n192 + (~n191 + 1 + -1 & ~n192) - (-n190 + -1);
        int n194 = -n191 + -1;
        int n195 = n194 + (~(n190 - 1) + -1 & ~n194) - (-n191 + -1);
        int n196 = n195 + ((-n195 + -1 | ~n193) - ~n193);
        int n197 = n196 + ((-n196 + -1 | ~n189) - ~n189);
        int n198 = ~(n189 - 1) + -1;
        int n199 = ~n196 + 1 + -1;
        int n200 = -n197 + -1;
        int n201 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqX.const_1T9idRQxJYYAnKY;
        int n202 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqP.const_UOVXENYsOjdA4jb;
        int n203 = n202 + ((-n202 + -1 | ~n201) - ~n201);
        int n204 = ~(n201 - 1) + -1;
        int n205 = ~(n202 - 1) + -1;
        int n206 = -n203 + -1;
        int n207 = n206 + (n204 + ((-n204 + -1 | ~n205) - ~n205) & ~n206) - (-n203 + -1);
        int n208 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg.const_6waBCA3ZJIMVamr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsB.const_r0WO0kiWgfBijcQ);
        int n209 = -n207 + -1;
        int n210 = n209 + (~n208 + 1 + -1 & ~n209) - (-n207 + -1);
        int n211 = -n208 + -1;
        int n212 = n211 + (~(n207 - 1) + -1 & ~n211) - (-n208 + -1);
        int n213 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq.const_VhpZtFb5GayFt4P;
        int n214 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvV.const_6shVyx69Tb31IkZ;
        int n215 = -n213 + -1;
        int n216 = n215 + (~(n214 - 1) + -1 & ~n215) - (-n213 + -1);
        int n217 = -n214 + -1;
        int n218 = n217 + (~(n213 - 1) + -1 & ~n217) - (-n214 + -1);
        int n219 = n218 + ((-n218 + -1 | ~n216) - ~n216);
        int n220 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlR.const_AdNBqxSLoKTnull ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx.const_mrfojkYO37qgnvX);
        int n221 = -n219 + -1;
        matrixStack.method_22905(Float.intBitsToFloat(n200 + (n198 + ((-n198 + -1 | ~n199) - ~n199) & ~n200) - (-n197 + -1)), Float.intBitsToFloat(n212 + ((-n212 + -1 | ~n210) - ~n210)), Float.intBitsToFloat(n220 + ((-n220 + -1 | ~n219) - ~n219) - (n221 + (n220 & ~n221) - (-n219 + -1))));
        if (this.itemNameConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            int n222 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxk.const_cZuveBFzuTNu4KW ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxY.const_gDYWY2Ac8OQIpIY);
            int n223 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxD.const_Vvvj068q7La7wJQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnI.const_7FgTLrpBWvFNtKF);
            int n224 = -n222 + -1;
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqJ(matrixStack, class_17993, y2 - Float.intBitsToFloat(n223 + ((-n223 + -1 | ~n222) - ~n222) - (n224 + (n223 & ~n224) - (-n222 + -1))) + this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqI(n112));
        }
        int n225 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmg.const_gjqCRfyB6YorXpL;
        int n226 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdox.const_dFrBscdjW2YYlRU;
        int n227 = -n225 + -1;
        int n228 = n226 + ((-n226 + -1 | ~n225) - ~n225) - (n227 + (n226 & ~n227) - (-n225 + -1));
        int n229 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ.const_DN4LmLvAdcYSDHi ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY.const_JqtkzbeYyTe4Hhq);
        int n230 = n229 + ((-n229 + -1 | ~n228) - ~n228);
        int n231 = ~(n228 - 1) + -1;
        int n232 = ~n229 + 1 + -1;
        int n233 = -n230 + -1;
        int n234 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxe.const_fQa9ySX7gGnewjS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtL.const_IvSIYw0SneqXWOR);
        int n235 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM.const_OJmNATSKZnP4Qve ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo.const_4rTN6IrtYE9bAS2);
        int n236 = n235 + ((-n235 + -1 | ~n234) - ~n234);
        int n237 = ~n234 + 1 + -1;
        int n238 = ~(n235 - 1) + -1;
        int n239 = -n236 + -1;
        int n240 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvm.const_VF6gbvemE0JQoFV ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC.const_d6GJc916Z77XYDU);
        int n241 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD.const_QybNci6jrn29TYn ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdun.const_7tAZVKBh7KnDSpO);
        int n242 = n241 + ((-n241 + -1 | ~n240) - ~n240);
        int n243 = ~(n240 - 1) + -1;
        int n244 = ~n241 + 1 + -1;
        int n245 = -n242 + -1;
        matrixStack.method_22905(Float.intBitsToFloat(n233 + (n231 + ((-n231 + -1 | ~n232) - ~n232) & ~n233) - (-n230 + -1)), Float.intBitsToFloat(n239 + (n237 + ((-n237 + -1 | ~n238) - ~n238) & ~n239) - (-n236 + -1)), Float.intBitsToFloat(n245 + (n243 + ((-n243 + -1 | ~n244) - ~n244) & ~n245) - (-n242 + -1)));
    }

    private void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqE(class_4587 matrixStack, class_1799 stack, float x2, float y2) {
        matrixStack.method_22903();
        int n2 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnW.const_6u5e1vxNeNVYGFh ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoR.const_btyRlLhaekDBPet);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_gSWnS8DpGSCUcvl ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdns.const_kDSII6DemFXxcQQ);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        matrixStack.method_46416(x2, y2, Float.intBitsToFloat(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)));
        int n8 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduu.const_gVViDULLAAq9ihe ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduy.const_YNFr35sK6hvgHBT);
        int n9 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmV.const_2l3PfeiBDxGd5eV ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl.const_1K0IctQYxOeTOyU);
        int n10 = -n8 + -1;
        int n11 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduR.const_aZGqwnmyYMlAyaI ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY.const_JZbvbAQhOjDGbVN);
        int n12 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpa.const_gy1qe07cQPm5oIK ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ.const_YmjXotDBi2APN9d);
        int n13 = -n11 + -1;
        int n14 = n13 + (~n12 + 1 + -1 & ~n13) - (-n11 + -1);
        int n15 = -n12 + -1;
        int n16 = n15 + (~(n11 - 1) + -1 & ~n15) - (-n12 + -1);
        int n17 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvD.const_W76Mujtjo92p7Xc;
        int n18 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnk.const_reqirC7rGgV9o1N;
        int n19 = -n17 + -1;
        int n20 = n18 + ((-n18 + -1 | ~n17) - ~n17) - (n19 + (n18 & ~n19) - (-n17 + -1));
        int n21 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpw.const_SGJ9S1cj2Haq6wW ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvE.const_Y8LLqjOiTeQnHf9);
        int n22 = -n20 + -1;
        matrixStack.method_46416(Float.intBitsToFloat(n9 + ((-n9 + -1 | ~n8) - ~n8) - (n10 + (n9 & ~n10) - (-n8 + -1))), Float.intBitsToFloat(n16 + ((-n16 + -1 | ~n14) - ~n14)), Float.intBitsToFloat(n21 + ((-n21 + -1 | ~n20) - ~n20) - (n22 + (n21 & ~n22) - (-n20 + -1))));
        int n23 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxq.const_QmVTSAnTQHI9n1t;
        int n24 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg.const_2FW3DaCv0Tkb1nl;
        int n25 = n24 + ((-n24 + -1 | ~n23) - ~n23);
        int n26 = ~(n23 - 1) + -1;
        int n27 = ~(n24 - 1) + -1;
        int n28 = -n25 + -1;
        int n29 = n28 + (n26 + ((-n26 + -1 | ~n27) - ~n27) & ~n28) - (-n25 + -1);
        int n30 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxk.const_tABeKRG62Fxde4o ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmL.const_gtLqNTyWpW69OrR);
        int n31 = -n29 + -1;
        int n32 = n31 + (~(n30 - 1) + -1 & ~n31) - (-n29 + -1);
        int n33 = -n30 + -1;
        int n34 = n33 + (~(n29 - 1) + -1 & ~n33) - (-n30 + -1);
        int n35 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqE.const_QFkcqPKGQ1aUInw ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwh.const_SLqqGNQVKLD7vII);
        int n36 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoQ.const_VoBFg0FIIHJYrWT;
        int n37 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrs.const_JZCDSUZSLJbOGLi;
        int n38 = -n36 + -1;
        int n39 = n37 + ((-n37 + -1 | ~n36) - ~n36) - (n38 + (n37 & ~n38) - (-n36 + -1));
        int n40 = -n35 + -1;
        int n41 = n40 + (~n39 + 1 + -1 & ~n40) - (-n35 + -1);
        int n42 = -n39 + -1;
        int n43 = n42 + (~n35 + 1 + -1 & ~n42) - (-n39 + -1);
        int n44 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsR.const_NeYGPQfyxpQbr0T ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqa.const_dCSAdMFv1rekzGu);
        int n45 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR.const_yYB4hFPq7yoZroK ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqY.const_sbwTbbTXZiaElT6);
        int n46 = -n44 + -1;
        int n47 = n46 + (~(n45 - 1) + -1 & ~n46) - (-n44 + -1);
        int n48 = -n45 + -1;
        int n49 = n48 + (~n44 + 1 + -1 & ~n48) - (-n45 + -1);
        matrixStack.method_22905(Float.intBitsToFloat(n34 + ((-n34 + -1 | ~n32) - ~n32)), Float.intBitsToFloat(n43 + ((-n43 + -1 | ~n41) - ~n41)), Float.intBitsToFloat(n49 + ((-n49 + -1 | ~n47) - ~n47)));
        int n50 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsh.const_69bgmSSqli6iSWK ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc.const_TD64J53kXV7cpod);
        int n51 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrn.const_PCQ74yqlVLKbJ38 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnN.const_NvQgbtB71LLUuVw);
        int n52 = -n50 + -1;
        int n53 = n52 + (~(n51 - 1) + -1 & ~n52) - (-n50 + -1);
        int n54 = -n51 + -1;
        int n55 = n54 + (~n50 + 1 + -1 & ~n54) - (-n51 + -1);
        int n56 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvl.const_wdBOLSt7t8dY9rm;
        int n57 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsb.const_z32F0ZCsJVDFjAW;
        int n58 = -n56 + -1;
        int n59 = n57 + ((-n57 + -1 | ~n56) - ~n56) - (n58 + (n57 & ~n58) - (-n56 + -1));
        int n60 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrK.const_Hh7XjqtJQfwqRUF;
        int n61 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf.const_DLjeMg1fkDjxbKE;
        int n62 = n61 + ((-n61 + -1 | ~n60) - ~n60);
        int n63 = ~n60 + 1 + -1;
        int n64 = ~n61 + 1 + -1;
        int n65 = -n62 + -1;
        int n66 = n65 + (n63 + ((-n63 + -1 | ~n64) - ~n64) & ~n65) - (-n62 + -1);
        int n67 = -n59 + -1;
        int n68 = n67 + (~n66 + 1 + -1 & ~n67) - (-n59 + -1);
        int n69 = -n66 + -1;
        int n70 = n69 + (~(n59 - 1) + -1 & ~n69) - (-n66 + -1);
        int n71 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsg.const_g7trNeWF7C9jnGJ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvt.const_3XwWvzQNIxFUUW8);
        int n72 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwG.const_vUPbtIVw6Ljnssv ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxi.const_6NFt37uSadQVePd);
        int n73 = n72 + ((-n72 + -1 | ~n71) - ~n71);
        int n74 = ~n71 + 1 + -1;
        int n75 = ~(n72 - 1) + -1;
        int n76 = -n73 + -1;
        matrixStack.method_34425(new Matrix4f().scaling(Float.intBitsToFloat(n55 + ((-n55 + -1 | ~n53) - ~n53)), Float.intBitsToFloat(n70 + ((-n70 + -1 | ~n68) - ~n68)), Float.intBitsToFloat(n76 + (n74 + ((-n74 + -1 | ~n75) - ~n75) & ~n76) - (-n73 + -1))));
        int n77 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk.const_YISniWD9AiWB1Lq ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnM.const_QoSzqWaEmQP4I45);
        int n78 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF.const_SW24Ap12M6JmMwd ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX.const_927gWFVTnjhfVzn);
        int n79 = -n77 + -1;
        int n80 = n79 + (~n78 + 1 + -1 & ~n79) - (-n77 + -1);
        int n81 = -n78 + -1;
        int n82 = n81 + (~(n77 - 1) + -1 & ~n81) - (-n78 + -1);
        Vector3f a2 = RenderSystem.shaderLightDirections[n82 + ((-n82 + -1 | ~n80) - ~n80)];
        int n83 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoH.const_zTn2nkTNlFkW5wM;
        int n84 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvf.const_RbtwW1gaWTahq19;
        int n85 = -n83 + -1;
        Vector3f b2 = RenderSystem.shaderLightDirections[(int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ.const_YEwqrQGnoGzlYNK ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC.const_QXWBrMDBSNTZVhf)) ^ (long)(n84 + ((-n84 + -1 | ~n83) - ~n83) - (n85 + (n84 & ~n85) - (-n83 + -1))))];
        class_308.method_24210();
        int n86 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdro.const_OcJvDyiCFoaC1Vb ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmD.const_BtvhjTPypQk0e6X);
        int n87 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq.const_LvENTcbadMFTLq6;
        int n88 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxi.const_LEGWyIlbdkHSTzq;
        int n89 = -n87 + -1;
        int n90 = n88 + ((-n88 + -1 | ~n87) - ~n87) - (n89 + (n88 & ~n89) - (-n87 + -1));
        int n91 = -n86 + -1;
        int n92 = n91 + (~(n90 - 1) + -1 & ~n91) - (-n86 + -1);
        int n93 = -n90 + -1;
        int n94 = n93 + (~n86 + 1 + -1 & ~n93) - (-n90 + -1);
        class_1087 model = mc.method_1480().method_4019(stack, (class_1937)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.mc.field_1687, null, n94 + ((-n94 + -1 | ~n92) - ~n92));
        class_4597.class_4598 i2 = mc.method_22940().method_23000();
        int n95 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmY.const_qaJjlTuTQ2TBQJl;
        int n96 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY.const_BX7cWz1aB3oobJ4;
        int n97 = -n95 + -1;
        int n98 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsK.const_wBQIG94pAAdgp6y ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdma.const_3wsBwLA6oRZtwg4);
        int n99 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk.const_J2BVggNK1JEw9C9;
        int n100 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtK.const_FlMIwnj2Iv69SHA;
        int n101 = -n99 + -1;
        int n102 = n100 + ((-n100 + -1 | ~n99) - ~n99) - (n101 + (n100 & ~n101) - (-n99 + -1));
        int n103 = -n98 + -1;
        mc.method_1480().method_23179(stack, class_811.field_4317, (boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrD.const_BC2WGA6bReJyx7L ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO.const_SFQw1jeN5UrsLAI)) ^ (long)(n96 + ((-n96 + -1 | ~n95) - ~n95) - (n97 + (n96 & ~n97) - (-n95 + -1)))), matrixStack, (class_4597)i2, n102 + ((-n102 + -1 | ~n98) - ~n98) - (n103 + (n102 & ~n103) - (-n98 + -1)), class_4608.field_21444, model);
        i2.method_22993();
        RenderSystem.setShaderLights((Vector3f)a2, (Vector3f)b2);
        matrixStack.method_22909();
    }

    private void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqF(class_4587 matrixStack, class_1799 stack, float x2, float y2) {
        matrixStack.method_22903();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoh.const_G4yv6LYV0OtjrVQ;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoo.const_xYWJV5eG24G1Sq3;
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnp.const_bYGDvNIqa7cJ3rO;
        int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduJ.const_hVqHOC1BQcFj1HD;
        int n10 = -n8 + -1;
        if (stack.method_7947() != (int)((long)(n7 + ((-n7 + -1 | ~n5) - ~n5)) ^ (long)(n9 + ((-n9 + -1 | ~n8) - ~n8) - (n10 + (n9 & ~n10) - (-n8 + -1))))) {
            String string = String.valueOf(stack.method_7947());
            int n11 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA.const_vwYUAgB6QwbrVg4;
            int n12 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpU.const_TErGPtBqsCWYarG;
            int n13 = -n11 + -1;
            int n14 = n12 + ((-n12 + -1 | ~n11) - ~n11) - (n13 + (n12 & ~n13) - (-n11 + -1));
            int n15 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW.const_1OjbQtskALQaSlA;
            int n16 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsn.const_LXZrOccUSvg7x1y;
            int n17 = -n15 + -1;
            int n18 = n16 + ((-n16 + -1 | ~n15) - ~n15) - (n17 + (n16 & ~n17) - (-n15 + -1));
            int n19 = -n14 + -1;
            int n20 = n19 + (~n18 + 1 + -1 & ~n19) - (-n14 + -1);
            int n21 = -n18 + -1;
            int n22 = n21 + (~(n14 - 1) + -1 & ~n21) - (-n18 + -1);
            int n23 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt.const_Jlqup8bJTt9jvWU;
            int n24 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV.const_67nOmZ1SaUF4WVw;
            int n25 = n24 + ((-n24 + -1 | ~n23) - ~n23);
            int n26 = ~n23 + 1 + -1;
            int n27 = ~n24 + 1 + -1;
            int n28 = -n25 + -1;
            int n29 = n28 + (n26 + ((-n26 + -1 | ~n27) - ~n27) & ~n28) - (-n25 + -1);
            int n30 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtJ.const_g19UoZ1tje8iW02;
            int n31 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpD.const_jTEfA2jVYNYcqgJ;
            int n32 = n31 + ((-n31 + -1 | ~n30) - ~n30);
            int n33 = ~n30 + 1 + -1;
            int n34 = ~(n31 - 1) + -1;
            int n35 = -n32 + -1;
            int n36 = n35 + (n33 + ((-n33 + -1 | ~n34) - ~n34) & ~n35) - (-n32 + -1);
            int n37 = n36 + ((-n36 + -1 | ~n29) - ~n29);
            int n38 = ~(n29 - 1) + -1;
            int n39 = ~(n36 - 1) + -1;
            int n40 = -n37 + -1;
            int n41 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqF.const_we5v8D6LQ6T3CBw ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxT.const_OqAIVd4Cv3vuIVc);
            int n42 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq.const_h2St7QiU2yffruD;
            int n43 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdui.const_iC7aHHaD66ZWICW;
            int n44 = -n42 + -1;
            int n45 = n44 + (~(n43 - 1) + -1 & ~n44) - (-n42 + -1);
            int n46 = -n43 + -1;
            int n47 = n46 + (~n42 + 1 + -1 & ~n46) - (-n43 + -1);
            int n48 = n47 + ((-n47 + -1 | ~n45) - ~n45);
            int n49 = -n41 + -1;
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqC(matrixStack, string, x2 + Float.intBitsToFloat(n22 + ((-n22 + -1 | ~n20) - ~n20)) - (float)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.mc.field_1772.method_1727(string), y2 + Float.intBitsToFloat(n40 + (n38 + ((-n38 + -1 | ~n39) - ~n39) & ~n40) - (-n37 + -1)), n48 + ((-n48 + -1 | ~n41) - ~n41) - (n49 + (n48 & ~n49) - (-n41 + -1)));
        }
        if (stack.method_31578() || stack.method_7963() && this.forceBarConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            int i2 = stack.method_31579();
            int j2 = stack.method_31580();
            int n50 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmd.const_mDEVS1eSeaCl69C ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR.const_VwWg0TiEaWjwAgO);
            int n51 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmf.const_vJ9BOSLFSehgdq7 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX.const_G60gYjJijLISibO);
            int n52 = -n50 + -1;
            int n53 = n52 + (~n51 + 1 + -1 & ~n52) - (-n50 + -1);
            int n54 = -n51 + -1;
            int n55 = n54 + (~(n50 - 1) + -1 & ~n54) - (-n51 + -1);
            float k2 = x2 + Float.intBitsToFloat(n55 + ((-n55 + -1 | ~n53) - ~n53));
            int n56 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwx.const_jNFaeD46vOiqSgW ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduR.const_aB4RMhLoH1atLdP);
            int n57 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoj.const_CzULJlM4BdBotBC;
            int n58 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO.const_XxqOiIJalVSzVtb;
            int n59 = -n57 + -1;
            int n60 = n59 + (~(n58 - 1) + -1 & ~n59) - (-n57 + -1);
            int n61 = -n58 + -1;
            int n62 = n61 + (~(n57 - 1) + -1 & ~n61) - (-n58 + -1);
            int n63 = n62 + ((-n62 + -1 | ~n60) - ~n60);
            int n64 = -n56 + -1;
            int n65 = n64 + (~(n63 - 1) + -1 & ~n64) - (-n56 + -1);
            int n66 = -n63 + -1;
            int n67 = n66 + (~(n56 - 1) + -1 & ~n66) - (-n63 + -1);
            float l2 = y2 + Float.intBitsToFloat(n67 + ((-n67 + -1 | ~n65) - ~n65));
            int n68 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM.const_o2QdwDR0g6OxJ6D ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpw.const_NyCaAsK7pdS6oSV);
            int n69 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvB.const_1ODDj2B4WOT3tkj;
            int n70 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp.const_XiFebliqJ5j4jJQ;
            int n71 = -n69 + -1;
            int n72 = n70 + ((-n70 + -1 | ~n69) - ~n69) - (n71 + (n70 & ~n71) - (-n69 + -1));
            int n73 = -n68 + -1;
            int n74 = n73 + (~(n72 - 1) + -1 & ~n73) - (-n68 + -1);
            int n75 = -n72 + -1;
            int n76 = n75 + (~n68 + 1 + -1 & ~n75) - (-n72 + -1);
            int n77 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR.const_9s6w97eZ8eQMwDq ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpW.const_qLxzQQ8i8kYiOLD);
            int n78 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj.const_IS1Q7OiJW6lle4f ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM.const_FdWpZ60MSaS5ap6);
            int n79 = -n77 + -1;
            int n80 = n79 + (~(n78 - 1) + -1 & ~n79) - (-n77 + -1);
            int n81 = -n78 + -1;
            int n82 = n81 + (~n77 + 1 + -1 & ~n81) - (-n78 + -1);
            int n83 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoA.const_711o7TlpLLVulgd;
            int n84 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtm.const_pcGlxG7lTvIsTL9;
            int n85 = -n83 + -1;
            int n86 = n85 + (~(n84 - 1) + -1 & ~n85) - (-n83 + -1);
            int n87 = -n84 + -1;
            int n88 = n87 + (~n83 + 1 + -1 & ~n87) - (-n84 + -1);
            int n89 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsh.const_SInyaTlTgw8eTwy;
            int n90 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_xtFo41WivLhjNhm;
            int n91 = n90 + ((-n90 + -1 | ~n89) - ~n89);
            int n92 = ~(n89 - 1) + -1;
            int n93 = ~n90 + 1 + -1;
            int n94 = -n91 + -1;
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjr(matrixStack, k2, l2, Float.intBitsToFloat(n76 + ((-n76 + -1 | ~n74) - ~n74)), Float.intBitsToFloat(n82 + ((-n82 + -1 | ~n80) - ~n80)), (int)((long)(n88 + ((-n88 + -1 | ~n86) - ~n86)) ^ (long)(n94 + (n92 + ((-n92 + -1 | ~n93) - ~n93) & ~n94) - (-n91 + -1))));
            int n95 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwT.const_7GptlLJgwGF1hDi ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv.const_JFRTtswyn7c5Nya);
            int n96 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwm.const_uboS1BvH6uNLN98 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu.const_SFSD6gpFYA2ezGd);
            int n97 = -n95 + -1;
            int n98 = n97 + (~n96 + 1 + -1 & ~n97) - (-n95 + -1);
            int n99 = -n96 + -1;
            int n100 = n99 + (~n95 + 1 + -1 & ~n99) - (-n96 + -1);
            int n101 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvv.const_2fYU7mFZDxy5QJJ;
            int n102 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwp.const_eOOITQ4wbhrpQWy;
            int n103 = -n101 + -1;
            int n104 = n103 + (~n102 + 1 + -1 & ~n103) - (-n101 + -1);
            int n105 = -n102 + -1;
            int n106 = n105 + (~(n101 - 1) + -1 & ~n105) - (-n102 + -1);
            int n107 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr.const_AOSxiIYa1GiWwbA;
            int n108 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoo.const_Q2v446f6DjPryBb;
            int n109 = n108 + ((-n108 + -1 | ~n107) - ~n107);
            int n110 = ~n107 + 1 + -1;
            int n111 = ~(n108 - 1) + -1;
            int n112 = -n109 + -1;
            int n113 = (int)((long)(n106 + ((-n106 + -1 | ~n104) - ~n104)) ^ (long)(n112 + (n110 + ((-n110 + -1 | ~n111) - ~n111) & ~n112) - (-n109 + -1)));
            int n114 = j2;
            int n115 = -n114 + -1;
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbz.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdjr(matrixStack, k2, l2, i2, Float.intBitsToFloat(n100 + ((-n100 + -1 | ~n98) - ~n98)), n113 + (n115 + (~(n113 - 1) + -1 & ~n115) - (-n114 + -1)));
        }
        matrixStack.method_22909();
    }

    private void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqG(class_4587 matrixStack, class_1799 itemStack, float x2, float y2) {
        if (!itemStack.method_7963()) {
            return;
        }
        int n2 = itemStack.method_7936();
        int n22 = itemStack.method_7919();
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnZ.const_ltDP2KG5ySLAxi6;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD.const_PzrV6slFlJbtyor;
        int n5 = -n3 + -1;
        int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~(n3 - 1) + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdod.const_koDT9eUhIBdDIsq;
        int n11 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnZ.const_9W7N7TaZV8oXST7;
        int n12 = n11 + ((-n11 + -1 | ~n10) - ~n10);
        int n13 = ~n10 + 1 + -1;
        int n14 = ~n11 + 1 + -1;
        int n15 = -n12 + -1;
        int n16 = n15 + (n13 + ((-n13 + -1 | ~n14) - ~n14) & ~n15) - (-n12 + -1);
        int n17 = n16 + ((-n16 + -1 | ~n9) - ~n9);
        int n18 = ~(n9 - 1) + -1;
        int n19 = ~n16 + 1 + -1;
        int n20 = -n17 + -1;
        int durability = (int)((float)(n2 - n22) / (float)n2 * Float.intBitsToFloat(n20 + (n18 + ((-n18 + -1 | ~n19) - ~n19) & ~n20) - (-n17 + -1)));
        int n21 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqa.const_AAigDejdevE7vYY;
        int n23 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr.const_ILh4W0VOGow666E;
        int n24 = -n21 + -1;
        int n25 = n23 + ((-n23 + -1 | ~n21) - ~n21) - (n24 + (n23 & ~n24) - (-n21 + -1));
        int n26 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvs.const_JdjcyLr4KkeFEnD;
        int n27 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvz.const_0CltbBfevGVFrcG;
        int n28 = n27 + ((-n27 + -1 | ~n26) - ~n26);
        int n29 = ~(n26 - 1) + -1;
        int n30 = ~(n27 - 1) + -1;
        int n31 = -n28 + -1;
        int n32 = n31 + (n29 + ((-n29 + -1 | ~n30) - ~n30) & ~n31) - (-n28 + -1);
        int n33 = -n25 + -1;
        int n34 = n33 + (~n32 + 1 + -1 & ~n33) - (-n25 + -1);
        int n35 = -n32 + -1;
        int n36 = n35 + (~(n25 - 1) + -1 & ~n35) - (-n32 + -1);
        int n37 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvj.const_vldDP1AwEVla2M8;
        int n38 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwZ.const_v26u2Vz7oDJ54By;
        int n39 = -n37 + -1;
        int n40 = n38 + ((-n38 + -1 | ~n37) - ~n37) - (n39 + (n38 & ~n39) - (-n37 + -1));
        int n41 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq.const_M2WBFeq5ceos8l6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG.const_MeVBGVyFYNpt9Z2);
        int n42 = n41 + ((-n41 + -1 | ~n40) - ~n40);
        int n43 = ~(n40 - 1) + -1;
        int n44 = ~n41 + 1 + -1;
        int n45 = -n42 + -1;
        int n46 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmP.const_SANRACjALIerZjR;
        int n47 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq.const_rgyJ3VtEBiPrLYI;
        int n48 = -n46 + -1;
        int n49 = n48 + (~(n47 - 1) + -1 & ~n48) - (-n46 + -1);
        int n50 = -n47 + -1;
        int n51 = n50 + (~n46 + 1 + -1 & ~n50) - (-n47 + -1);
        int n52 = n51 + ((-n51 + -1 | ~n49) - ~n49);
        int n53 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduy.const_KbeS6Tb4RPw5ebm ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsf.const_Pw54d9VeeP7DQwJ);
        int n54 = -n52 + -1;
        int n55 = n54 + (~n53 + 1 + -1 & ~n54) - (-n52 + -1);
        int n56 = -n53 + -1;
        int n57 = n56 + (~n52 + 1 + -1 & ~n56) - (-n53 + -1);
        int n58 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv.const_vrrAdbWgN7w1r7r;
        int n59 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp.const_6SPhAdPiyyIzSST;
        int n60 = -n58 + -1;
        int n61 = n60 + (~(n59 - 1) + -1 & ~n60) - (-n58 + -1);
        int n62 = -n59 + -1;
        int n63 = n62 + (~(n58 - 1) + -1 & ~n62) - (-n59 + -1);
        int n64 = n63 + ((-n63 + -1 | ~n61) - ~n61);
        int n65 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsJ.const_ZDFvcjNjHBvIm1S ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX.const_dJgnTRNNL4VjBSr);
        int n66 = -n64 + -1;
        int n67 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnH.const_rVx7Dee4jSogn6A ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc.const_eHGcE6jASi6L7Fo);
        int n68 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr.const_cm4ShVBFTxvy8ey;
        int n69 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu.const_GgvVgeYpPywjyTY;
        int n70 = n69 + ((-n69 + -1 | ~n68) - ~n68);
        int n71 = ~(n68 - 1) + -1;
        int n72 = ~n69 + 1 + -1;
        int n73 = -n70 + -1;
        int n74 = n73 + (n71 + ((-n71 + -1 | ~n72) - ~n72) & ~n73) - (-n70 + -1);
        int n75 = -n67 + -1;
        int n76 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtZ.const_pV4cX86k6Pmrn8m;
        int n77 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvR.const_XNhad4wXrj6aO7s;
        int n78 = -n76 + -1;
        int n79 = n78 + (~n77 + 1 + -1 & ~n78) - (-n76 + -1);
        int n80 = -n77 + -1;
        int n81 = n80 + (~n76 + 1 + -1 & ~n80) - (-n77 + -1);
        int n82 = n81 + ((-n81 + -1 | ~n79) - ~n79);
        int n83 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR.const_ZqQQaEwKNSp1NLw;
        int n84 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnj.const_LjkJbAle0TzfnN4;
        int n85 = n84 + ((-n84 + -1 | ~n83) - ~n83);
        int n86 = ~n83 + 1 + -1;
        int n87 = ~(n84 - 1) + -1;
        int n88 = -n85 + -1;
        int n89 = n88 + (n86 + ((-n86 + -1 | ~n87) - ~n87) & ~n88) - (-n85 + -1);
        int n90 = -n82 + -1;
        int n91 = n90 + (~n89 + 1 + -1 & ~n90) - (-n82 + -1);
        int n92 = -n89 + -1;
        int n93 = n92 + (~(n82 - 1) + -1 & ~n92) - (-n89 + -1);
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqC(matrixStack, durability + "%", x2 * Float.intBitsToFloat(n36 + ((-n36 + -1 | ~n34) - ~n34)), y2 * Float.intBitsToFloat(n45 + (n43 + ((-n43 + -1 | ~n44) - ~n44) & ~n45) - (-n42 + -1)), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiP((float)(n2 - n22) / (float)n2 * Float.intBitsToFloat(n57 + ((-n57 + -1 | ~n55) - ~n55)), Float.intBitsToFloat(n65 + ((-n65 + -1 | ~n64) - ~n64) - (n66 + (n65 & ~n66) - (-n64 + -1))), Float.intBitsToFloat(n74 + ((-n74 + -1 | ~n67) - ~n67) - (n75 + (n74 & ~n75) - (-n67 + -1))), Float.intBitsToFloat(n93 + ((-n93 + -1 | ~n91) - ~n91))).getRGB());
    }

    private void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqH(class_4587 matrixStack, class_1799 itemStack, float x2, float y2) {
        if (itemStack.method_7909() == class_1802.field_8367) {
            int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlN.const_lR4n1GgacS0N93r;
            int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvT.const_qeEJarSGlygDV3Z;
            int n4 = -n2 + -1;
            int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
            int n6 = -n3 + -1;
            int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
            int n8 = n7 + ((-n7 + -1 | ~n5) - ~n5);
            int n9 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsb.const_Icl9k9jbaN70V3P ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduk.const_FXtLOwF6dyamj4Q);
            int n10 = n9 + ((-n9 + -1 | ~n8) - ~n8);
            int n11 = ~(n8 - 1) + -1;
            int n12 = ~(n9 - 1) + -1;
            int n13 = -n10 + -1;
            int n14 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrG.const_ncNGrj2s2HWiwGL ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmJ.const_i92kVIdHVT0bLkU);
            int n15 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm.const_OSwKnyeoqwLwwuy;
            int n16 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO.const_1s4qGeyO721fEEa;
            int n17 = -n15 + -1;
            int n18 = n16 + ((-n16 + -1 | ~n15) - ~n15) - (n17 + (n16 & ~n17) - (-n15 + -1));
            int n19 = -n14 + -1;
            int n20 = n19 + (~(n18 - 1) + -1 & ~n19) - (-n14 + -1);
            int n21 = -n18 + -1;
            int n22 = n21 + (~n14 + 1 + -1 & ~n21) - (-n18 + -1);
            int n23 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmy.const_POWbIrIfJk7dAOO;
            int n24 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxD.const_pLHO4znqr9gQAr0;
            int n25 = -n23 + -1;
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqC(matrixStack, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC.const_JAi9ouDA2LW9xWD))))), x2 * Float.intBitsToFloat(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1)), y2 * Float.intBitsToFloat(n22 + ((-n22 + -1 | ~n20) - ~n20)), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY.const_xaaqgdSgyvCj9jU ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduA.const_JPvBeofKtVXEd1g)) ^ (long)(n24 + ((-n24 + -1 | ~n23) - ~n23) - (n25 + (n24 & ~n25) - (-n23 + -1)))));
            return;
        }
        if (!itemStack.method_7942()) {
            return;
        }
        class_9304 enchants = class_1890.method_57532((class_1799)itemStack);
        int n26 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduo.const_XRYWANIGZqgGLKf ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU.const_ty6vyQs0OryaNrm);
        int n27 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduP.const_0QUnmBFFwWI1jyp;
        int n28 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnB.const_jPDt4AwjSeynAmK;
        int n29 = -n27 + -1;
        int n30 = n29 + (~(n28 - 1) + -1 & ~n29) - (-n27 + -1);
        int n31 = -n28 + -1;
        int n32 = n31 + (~(n27 - 1) + -1 & ~n31) - (-n28 + -1);
        int n33 = n32 + ((-n32 + -1 | ~n30) - ~n30);
        int n34 = n33 + ((-n33 + -1 | ~n26) - ~n26);
        int n35 = ~(n26 - 1) + -1;
        int n36 = ~(n33 - 1) + -1;
        int n37 = -n34 + -1;
        float n2 = Float.intBitsToFloat(n37 + (n35 + ((-n35 + -1 | ~n36) - ~n36) & ~n37) - (-n34 + -1));
        for (class_6880 enchantment : enchants.method_57534()) {
            int lvl = enchants.method_57536(enchantment);
            StringBuilder enchantString = new StringBuilder();
            String translatedName = ((class_1887)enchantment.comp_349()).toString().replace(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxa.const_4hR776oeQnxtenV))))), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmh.const_mz8KsSOJQCzrJMG))))));
            if (translatedName.contains(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxA.const_f6vSMSTSyb9nY9N))))))) {
                enchantString.append(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrm(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsn.const_qb81RGy2M1J1fo7))))));
            } else if (translatedName.contains(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpr.const_UgicE6UaiG3Foq2))))))) {
                enchantString.append(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ.const_JVw4HQu7NED7TA6))))));
            } else {
                int maxLen;
                int n38 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC.const_9Nw4rk7LgX6qrHm ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpp.const_bjXy00AhGWKwarf);
                int n39 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwp.const_26oYlCqATJQLPM1;
                int n40 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrK.const_jM91SCq2qkWuVg4;
                int n41 = n40 + ((-n40 + -1 | ~n39) - ~n39);
                int n42 = ~(n39 - 1) + -1;
                int n43 = ~(n40 - 1) + -1;
                int n44 = -n41 + -1;
                int n45 = n44 + (n42 + ((-n42 + -1 | ~n43) - ~n43) & ~n44) - (-n41 + -1);
                int n46 = -n38 + -1;
                if (lvl > n45 + ((-n45 + -1 | ~n38) - ~n38) - (n46 + (n45 & ~n46) - (-n38 + -1))) {
                    int n47 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtf.const_mU7cIa4wlBgveOQ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwp.const_qINynMJlNXSLHWd);
                    int n48 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmk.const_Nx1SlIZ8Q6n1hMO ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrF.const_3j5UACvrLfstRV9);
                    int n49 = -n47 + -1;
                    int n50 = n49 + (~(n48 - 1) + -1 & ~n49) - (-n47 + -1);
                    int n51 = -n48 + -1;
                    int n52 = n51 + (~(n47 - 1) + -1 & ~n51) - (-n48 + -1);
                    v51 = n52 + ((-n52 + -1 | ~n50) - ~n50);
                } else {
                    v51 = maxLen = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD.const_2dro9ePBwFvdSmq ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi.const_6MaHQjyUXB2wW1K)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxu.const_BhyGlSW1g2IelD8 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoR.const_HS1r4CYotrILGom)));
                }
                if (translatedName.length() > maxLen) {
                    int n53 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdth.const_NVnSy87erwv7b7r;
                    int n54 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvA.const_YbtvVddiClvRoLt;
                    int n55 = -n53 + -1;
                    int n56 = n55 + (~(n54 - 1) + -1 & ~n55) - (-n53 + -1);
                    int n57 = -n54 + -1;
                    int n58 = n57 + (~(n53 - 1) + -1 & ~n57) - (-n54 + -1);
                    int n59 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxH.const_GQl96iCQ7Hq6dv2;
                    int n60 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq.const_wdSBtTAWleVrRo1;
                    int n61 = -n59 + -1;
                    int n62 = n61 + (~(n60 - 1) + -1 & ~n61) - (-n59 + -1);
                    int n63 = -n60 + -1;
                    int n64 = n63 + (~(n59 - 1) + -1 & ~n63) - (-n60 + -1);
                    translatedName = translatedName.substring((int)((long)(n58 + ((-n58 + -1 | ~n56) - ~n56)) ^ (long)(n64 + ((-n64 + -1 | ~n62) - ~n62))), maxLen);
                }
                enchantString.append(translatedName);
                enchantString.append(lvl);
            }
            int n65 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxX.const_9tuWSVVXrNyglnd ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlH.const_6PF27evdbb2TeIv);
            int n66 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnU.const_xqv9yktsI6IT6mf;
            int n67 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmB.const_ewmVn7ifOajyeN4;
            int n68 = -n66 + -1;
            int n69 = n68 + (~(n67 - 1) + -1 & ~n68) - (-n66 + -1);
            int n70 = -n67 + -1;
            int n71 = n70 + (~(n66 - 1) + -1 & ~n70) - (-n67 + -1);
            int n72 = n71 + ((-n71 + -1 | ~n69) - ~n69);
            int n73 = n72 + ((-n72 + -1 | ~n65) - ~n65);
            int n74 = ~(n65 - 1) + -1;
            int n75 = ~n72 + 1 + -1;
            int n76 = -n73 + -1;
            int n77 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR.const_SaVcthyemF7Db2J ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduY.const_r4O1lV2LO60EDEL);
            int n78 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr.const_txp4wLSjqWKoeRY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtP.const_Aktn6J0aqb3dBO0);
            int n79 = n78 + ((-n78 + -1 | ~n77) - ~n77);
            int n80 = ~(n77 - 1) + -1;
            int n81 = ~(n78 - 1) + -1;
            int n82 = -n79 + -1;
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqC(matrixStack, enchantString.toString(), x2 * Float.intBitsToFloat(n76 + (n74 + ((-n74 + -1 | ~n75) - ~n75) & ~n76) - (-n73 + -1)), (y2 + n2) * Float.intBitsToFloat(n82 + (n80 + ((-n80 + -1 | ~n81) - ~n81) & ~n82) - (-n79 + -1)), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG.const_SJRyBIDtAIiSyV6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduM.const_VBGNQlqSiRE9k7b)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdot.const_Nkw74SoDlk74w3g ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdue.const_SD6verN4GT1UbVE))));
            int n83 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo.const_NB5iVfO2BVlSRnp;
            int n84 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB.const_jeMY7umgeN27LaV;
            int n85 = n84 + ((-n84 + -1 | ~n83) - ~n83);
            int n86 = ~n83 + 1 + -1;
            int n87 = ~(n84 - 1) + -1;
            int n88 = -n85 + -1;
            int n89 = n88 + (n86 + ((-n86 + -1 | ~n87) - ~n87) & ~n88) - (-n85 + -1);
            int n90 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY.const_ZlQbtPyIjPigF9w ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta.const_IZCmA84S3S4JxeU);
            int n91 = n90 + ((-n90 + -1 | ~n89) - ~n89);
            int n92 = ~n89 + 1 + -1;
            int n93 = ~n90 + 1 + -1;
            int n94 = -n91 + -1;
            n2 -= Float.intBitsToFloat(n94 + (n92 + ((-n92 + -1 | ~n93) - ~n93) & ~n94) - (-n91 + -1));
        }
    }

    private float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqI(int n2) {
        block3: {
            block2: {
                if (!\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrn(this.enchantmentsConfig)) break block2;
                int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf.const_2X7i5OGGRT1hBQW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrm.const_Lw6iQA9qteEay1Q);
                int n4 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduy.const_AdCpLGFeO4bvtal ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqN.const_m9tqHe282hhmgn9);
                int n5 = -n3 + -1;
                if (n2 > n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1))) break block3;
            }
            int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsE.const_TJr2kkbDj5XFPLI;
            int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsO.const_joLgLyvav6Bjdt8;
            int n8 = -n6 + -1;
            int n9 = n8 + (~n7 + 1 + -1 & ~n8) - (-n6 + -1);
            int n10 = -n7 + -1;
            int n11 = n10 + (~(n6 - 1) + -1 & ~n10) - (-n7 + -1);
            int n12 = n11 + ((-n11 + -1 | ~n9) - ~n9);
            int n13 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi.const_GC8Ff3kDSwJGNOw;
            int n14 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnv.const_aUSq7P6StTeDcmT;
            int n15 = -n13 + -1;
            int n16 = n15 + (~(n14 - 1) + -1 & ~n15) - (-n13 + -1);
            int n17 = -n14 + -1;
            int n18 = n17 + (~(n13 - 1) + -1 & ~n17) - (-n14 + -1);
            int n19 = n18 + ((-n18 + -1 | ~n16) - ~n16);
            int n20 = -n12 + -1;
            return Float.intBitsToFloat(n19 + ((-n19 + -1 | ~n12) - ~n12) - (n20 + (n19 & ~n20) - (-n12 + -1)));
        }
        int n21 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmS.const_8RwUQaSg91VinzP ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmM.const_wdvmeP2Vu3BeJXK);
        int n22 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwW.const_Fi6yU32QkTGYSvd ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru.const_BKpb5pGJEHYV1cx);
        int n23 = n22 + ((-n22 + -1 | ~n21) - ~n21);
        int n24 = ~n21 + 1 + -1;
        int n25 = ~n22 + 1 + -1;
        int n26 = -n23 + -1;
        float value = Float.intBitsToFloat(n26 + (n24 + ((-n24 + -1 | ~n25) - ~n25) & ~n26) - (-n23 + -1));
        int n27 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdri.const_aTvwQiqFkPodNGb;
        int n28 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduy.const_8NL5kvp7OuYtgnU;
        int n29 = -n27 + -1;
        int n30 = n29 + (~(n28 - 1) + -1 & ~n29) - (-n27 + -1);
        int n31 = -n28 + -1;
        int n32 = n31 + (~(n27 - 1) + -1 & ~n31) - (-n28 + -1);
        int n33 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpC.const_q4VIN2oM24IDCvT;
        int n34 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsU.const_v7QHj1MQUsLvtXd;
        int n35 = n34 + ((-n34 + -1 | ~n33) - ~n33);
        int n36 = ~(n33 - 1) + -1;
        int n37 = ~n34 + 1 + -1;
        int n38 = -n35 + -1;
        int n39 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ.const_txv0LY1pFQaqRln ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom.const_2yoFGOoEaX9en2a);
        int n40 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmF.const_6DXduGdAZQrA1Zk;
        int n41 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmk.const_AibpDaBFwa5yfr8;
        int n42 = -n40 + -1;
        int n43 = n42 + (~(n41 - 1) + -1 & ~n42) - (-n40 + -1);
        int n44 = -n41 + -1;
        int n45 = n44 + (~n40 + 1 + -1 & ~n44) - (-n41 + -1);
        int n46 = n45 + ((-n45 + -1 | ~n43) - ~n43);
        int n47 = n46 + ((-n46 + -1 | ~n39) - ~n39);
        int n48 = ~n39 + 1 + -1;
        int n49 = ~n46 + 1 + -1;
        int n50 = -n47 + -1;
        return value -= (float)(n2 - (int)((long)(n32 + ((-n32 + -1 | ~n30) - ~n30)) ^ (long)(n38 + (n36 + ((-n36 + -1 | ~n37) - ~n37) & ~n38) - (-n35 + -1)))) * Float.intBitsToFloat(n50 + (n48 + ((-n48 + -1 | ~n49) - ~n49) & ~n50) - (-n47 + -1));
    }

    private void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqJ(class_4587 matrixStack, class_1799 itemStack, float y2) {
        String itemName = itemStack.method_7964().getString();
        int n2 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwb.const_qqGbXwLArIe0qU5 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmH.const_okqF1sFZ169Jdse);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf.const_gZwjI2FBnjYCYOw;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtR.const_ovrnS1zFrLKsDJu;
        int n5 = -n3 + -1;
        int n6 = n5 + (~(n4 - 1) + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~n3 + 1 + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = -n2 + -1;
        int n11 = n10 + (~n9 + 1 + -1 & ~n10) - (-n2 + -1);
        int n12 = -n9 + -1;
        int n13 = n12 + (~(n2 - 1) + -1 & ~n12) - (-n9 + -1);
        float width = (float)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.mc.field_1772.method_1727(itemName) / Float.intBitsToFloat(n13 + ((-n13 + -1 | ~n11) - ~n11));
        int n14 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvl.const_TaxOcgNvHph3U4j;
        int n15 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrE.const_JKaA8A4IeybhOUI;
        int n16 = -n14 + -1;
        int n17 = n16 + (~n15 + 1 + -1 & ~n16) - (-n14 + -1);
        int n18 = -n15 + -1;
        int n19 = n18 + (~(n14 - 1) + -1 & ~n18) - (-n15 + -1);
        int n20 = n19 + ((-n19 + -1 | ~n17) - ~n17);
        int n21 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL.const_8u2mwyJDiaSNeKF ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxB.const_VywqljVxdAVcj9N);
        int n22 = -n20 + -1;
        int n23 = n22 + (~n21 + 1 + -1 & ~n22) - (-n20 + -1);
        int n24 = -n21 + -1;
        int n25 = n24 + (~n20 + 1 + -1 & ~n24) - (-n21 + -1);
        int n26 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr.const_zouoSyaju19fBQS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl.const_n4qYQCCgVYWcY6I);
        int n27 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmC.const_JQk6Sq3eL9ak2F6;
        int n28 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoU.const_DinGorZwKGd6B5H;
        int n29 = n28 + ((-n28 + -1 | ~n27) - ~n27);
        int n30 = ~n27 + 1 + -1;
        int n31 = ~(n28 - 1) + -1;
        int n32 = -n29 + -1;
        int n33 = n32 + (n30 + ((-n30 + -1 | ~n31) - ~n31) & ~n32) - (-n29 + -1);
        int n34 = n33 + ((-n33 + -1 | ~n26) - ~n26);
        int n35 = ~(n26 - 1) + -1;
        int n36 = ~n33 + 1 + -1;
        int n37 = -n34 + -1;
        int n38 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnK.const_Bqva0dNPiiv92FN;
        int n39 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsW.const_qi6Mn7lC9DficnO;
        int n40 = -n38 + -1;
        int n41 = n40 + (~n39 + 1 + -1 & ~n40) - (-n38 + -1);
        int n42 = -n39 + -1;
        int n43 = n42 + (~(n38 - 1) + -1 & ~n42) - (-n39 + -1);
        int n44 = n43 + ((-n43 + -1 | ~n41) - ~n41);
        int n45 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ.const_veeIDRaqX6aAOTf ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr.const_PGLwldY3YgfNz8D);
        int n46 = -n44 + -1;
        int n47 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwA.const_ZwarvywPoTtwoJT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtx.const_NvFS3cOv4DqA8Xj);
        int n48 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmX.const_YGOhrDunVnG7379;
        int n49 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnI.const_NFBaolsBVgltOka;
        int n50 = -n48 + -1;
        int n51 = n49 + ((-n49 + -1 | ~n48) - ~n48) - (n50 + (n49 & ~n50) - (-n48 + -1));
        int n52 = -n47 + -1;
        int n53 = n52 + (~(n51 - 1) + -1 & ~n52) - (-n47 + -1);
        int n54 = -n51 + -1;
        int n55 = n54 + (~n47 + 1 + -1 & ~n54) - (-n51 + -1);
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqC(matrixStack, itemName, (Float.intBitsToFloat(n25 + ((-n25 + -1 | ~n23) - ~n23)) - width) * Float.intBitsToFloat(n37 + (n35 + ((-n35 + -1 | ~n36) - ~n36) & ~n37) - (-n34 + -1)), y2 * Float.intBitsToFloat(n45 + ((-n45 + -1 | ~n44) - ~n44) - (n46 + (n45 & ~n46) - (-n44 + -1))), n55 + ((-n55 + -1 | ~n53) - ~n53));
    }

    private String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqK(class_1657 player) {
        int totems;
        int time;
        StringBuilder info = new StringBuilder();
        if (this.resistanceConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && (time = \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.ENTITY.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdnC(player.method_5477().getString())) > 0) {
            info.append(class_124.field_1078);
            info.append(time);
            info.append(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnb.const_9glolSI75zOWvjv))))));
            info.append(class_124.field_1070);
        }
        if (this.gamemodeConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            if (player.method_7337()) {
                info.append(class_124.field_1065);
                info.append(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbro(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD.const_VHvYqogA1g8g8EF))))));
            } else if (player.method_7325()) {
                info.append(class_124.field_1080);
                info.append(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmp.const_AokXkIi4dxREGIa))))));
            } else {
                info.append(class_124.field_1067);
                info.append(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrp(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtc.const_ktIQW9UJAE2xECu))))));
            }
        }
        if (this.pingConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            info.append(this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqL(player));
            info.append(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdva.const_fKuY86r0T9LLA5l))))));
            info.append(class_124.field_1070);
        }
        info.append(player.method_5477().getString());
        info.append(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdww.const_VBbKaRBwe9Az8xn))))));
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqV(this).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            info.append(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlW.const_WvWjxSufe26Iewq))))));
            info.append(player.method_5628());
            info.append(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrq(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpy.const_m9yNoK7DQWTGVh4))))));
        }
        if (this.healthConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            double health = player.method_6032() + player.method_6067();
            class_124 hcolor = health > Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrx.const_GVwsi2AqfIdvNQ7 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp.const_WdYV81bvV5TnwDc ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlJ.const_D5CaP1A6r4TLGZv ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwo.const_tJqS1YTyiHhTUCk)) ? class_124.field_1060 : (health > Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwI.const_DVWgi8QnlcvdleK ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdte.const_kL1yG1rOr716NoW ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsS.const_bQFnQ3ANcQQyYYp ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwQ.const_uMQDNvR6sWZT1VI)) ? class_124.field_1077 : (health > Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr.const_eXiTQpXdZpLgDIT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqM.const_BC9JbuZ27fMbBiu ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg.const_w2Nv6YptUV2NFjq ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmx.const_XMywQVs6kavb2AV)) ? class_124.field_1054 : (health > Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng.const_Df77rsvvEI64W2U ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI.const_ISJ6ETWqDvj7KrF ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsy.const_Og3TYDLoJq6IKGO ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdox.const_E3QGn1JVZZDDcIW)) ? class_124.field_1065 : (health > Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwV.const_OlNzSPdg5AqNJyN ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg.const_qLOogbNYypQDQuU ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL.const_QTNT5akOBCJOVCg ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxl.const_d2h1qpX2joNq0fo)) ? class_124.field_1061 : class_124.field_1079))));
            String phealth = this.df.format(health);
            info.append(hcolor);
            info.append(phealth);
            info.append(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpr.const_xTtPr8UqiYkk1wN))))));
        }
        if (this.totemsConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr() && (totems = \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.POP.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdpE(player)) > 0) {
            class_124 c2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffddM.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdQs(totems);
            info.append(c2);
            info.append(~(totems - 1) + -1 + 1);
            info.append(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqp.const_J9lbJP4v1GwpW9C))))));
        }
        return info.toString().trim();
    }

    private String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqL(class_1657 entity) {
        class_124 color;
        if (mc.method_1562() == null) {
            return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwW.const_qOfFLS7UM0gWaev)))));
        }
        class_640 playerListEntry = mc.method_1562().method_2871(entity.method_5667());
        if (playerListEntry == null) {
            return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrr(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ.const_iwy6oaBeSGqJ4jk)))));
        }
        int ping = playerListEntry.method_2959();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl.const_EkHIQBmn2V2Xvng;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwk.const_4LWgqZjRRE1ARSA;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        if (ping >= (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdme.const_kwww1q4ErqYnaGS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU.const_YrqPs9znYDP1G71)) ^ (long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)))) {
            color = class_124.field_1061;
        } else {
            int n8 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmP.const_jaQrMmyBHDpTL4v ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdql.const_JOua94WxF2lxQ1i);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlE.const_m6M26XiGqATlV2g;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoN.const_JjKAiP7BYha0u7n;
            int n11 = -n9 + -1;
            int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
            int n13 = -n8 + -1;
            color = ping >= n12 + ((-n12 + -1 | ~n8) - ~n8) - (n13 + (n12 & ~n13) - (-n8 + -1)) ? class_124.field_1054 : class_124.field_1060;
        }
        return color.toString() + ping;
    }

    private int \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqM(class_1657 player) {
        if (this.friendConfig.booleanValue && player.method_5476() != null && \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.FRIEND.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdot(player)) {
            return this.friendConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB();
        }
        if (this.invisibleConfig.booleanValue && player.method_5767()) {
            return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqZ(this).\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB();
        }
        if (this.sneakingConfig.booleanValue && player.method_5715()) {
            return this.sneakingConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB();
        }
        if (!player.method_5805()) {
            return this.died.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB();
        }
        return this.colorConfig.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxB().getRGB();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnK.const_1TCtG1AqL4C0STQ;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvd.const_T4rB6I792dBvmTW;
        int n4 = -n2 + -1;
        int n5 = (int)((long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpg.const_qDW7QzeI29T4OlP ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlQ.const_bkHJiam7WrZ7AYu)));
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdts.const_en6qQzQiYlEycmy;
            int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrN.const_6gUXgzorkJ7uggY;
            int n8 = -n6 + -1;
            int n9 = n8 + (~(n7 - 1) + -1 & ~n8) - (-n6 + -1);
            int n10 = -n7 + -1;
            int n11 = n10 + (~n6 + 1 + -1 & ~n10) - (-n7 + -1);
            int n12 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpt.const_W0YwEJRUqFJQ5qq;
            int n13 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvl.const_9G9QtLrj7HNR9gp;
            int n14 = -n12 + -1;
            int n15 = (int)((long)(n11 + ((-n11 + -1 | ~n9) - ~n9)) ^ (long)(n13 + ((-n13 + -1 | ~n12) - ~n12) - (n14 + (n13 & ~n14) - (-n12 + -1))));
            int n16 = n15 + ((-n15 + -1 | ~c2) - ~c2);
            int n17 = ~(c2 - '\u0001') + -1;
            int n18 = ~(n15 - 1) + -1;
            int n19 = -n16 + -1;
            stringBuilder.append((char)(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1)));
            ++n5;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqP(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ.const_nuwyHNf9gS7jEvE ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoJ.const_O7e2pDjP8edIf11);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqi.const_jIUnwBj61XN9Ynp ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI.const_TLyeneDEnznTFtw);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoD.const_nUwlnyNw2wRTdna ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoG.const_LX0Xkyv1S34MELy);
            int n10 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoo.const_AyllOOuy1h2l2SQ;
            int n11 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxe.const_AxewDJ7Lwf95rtr;
            int n12 = n11 + ((-n11 + -1 | ~n10) - ~n10);
            int n13 = ~(n10 - 1) + -1;
            int n14 = ~n11 + 1 + -1;
            int n15 = -n12 + -1;
            int n16 = n15 + (n13 + ((-n13 + -1 | ~n14) - ~n14) & ~n15) - (-n12 + -1);
            int n17 = -n9 + -1;
            int n18 = n16 + ((-n16 + -1 | ~n9) - ~n9) - (n17 + (n16 & ~n17) - (-n9 + -1));
            int n19 = -c2 + -1;
            stringBuilder.append((char)(n18 + ((-n18 + -1 | ~c2) - ~c2) - (n19 + (n18 & ~n19) - (-c2 + -1))));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ.const_q2bBadSSFfNbYAY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpg.const_NjGok2rGRYvYkhL)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ.const_Jtx4gSTFgANv4rQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoE.const_VPgFYwUIOnIL7ZK)));
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnA.const_Ljtl2TnYbR3L9FA ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdui.const_1V6lS9HeBvjFXCj);
            int n4 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS.const_6J1Qn7roVQemnVQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpP.const_DUfonarbAxQECv5);
            int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
            int n6 = ~(n3 - 1) + -1;
            int n7 = ~(n4 - 1) + -1;
            int n8 = -n5 + -1;
            int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
            int n10 = n9 + ((-n9 + -1 | ~c2) - ~c2);
            int n11 = ~(c2 - '\u0001') + -1;
            int n12 = ~n9 + 1 + -1;
            int n13 = -n10 + -1;
            stringBuilder.append((char)(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1)));
            ++n2;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdww.const_pjNsIOJ9OMt4G70 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsb.const_FIgABvBLQNO928j);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsx.const_KalmWlJxte6Qfcl;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr.const_sNNpTJhynNyFN7T;
        int n5 = -n3 + -1;
        int n6 = n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1));
        int n7 = n6 + ((-n6 + -1 | ~n2) - ~n2);
        int n8 = ~n2 + 1 + -1;
        int n9 = ~n6 + 1 + -1;
        int n10 = -n7 + -1;
        int n11 = n10 + (n8 + ((-n8 + -1 | ~n9) - ~n9) & ~n10) - (-n7 + -1);
        while (n11 < string.length()) {
            char c2 = string.charAt(n11);
            int n12 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI.const_BBqx1GClTA9oo2j;
            int n13 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_vgj06qsR7x21dlO;
            int n14 = n13 + ((-n13 + -1 | ~n12) - ~n12);
            int n15 = ~(n12 - 1) + -1;
            int n16 = ~(n13 - 1) + -1;
            int n17 = -n14 + -1;
            int n18 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ.const_eDSWFZbeI3gJgWD ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS.const_WjuxAS6dk4iJdHw)) ^ (long)(n17 + (n15 + ((-n15 + -1 | ~n16) - ~n16) & ~n17) - (-n14 + -1)));
            int n19 = -c2 + -1;
            stringBuilder.append((char)(n18 + ((-n18 + -1 | ~c2) - ~c2) - (n19 + (n18 & ~n19) - (-c2 + -1))));
            ++n11;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng.const_NJOyrriLblg9IdO ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr.const_tJmHQOvDVoQLopg);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdti.const_gYdqXKjGwFnPesJ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpc.const_edHuaVVWVu7wNqX);
        int n4 = -n2 + -1;
        int n5 = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            int n6 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwn.const_jC8SjTnaR67Wwca;
            int n7 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC.const_vlSIHIbqC57NpyI;
            int n8 = -n6 + -1;
            int n9 = (int)((long)(n7 + ((-n7 + -1 | ~n6) - ~n6) - (n8 + (n7 & ~n8) - (-n6 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlU.const_TVJvplin4OTt574 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtQ.const_aaIDoHKrXIlbxpm)));
            int n10 = n9 + ((-n9 + -1 | ~c2) - ~c2);
            int n11 = ~c2 + 1 + -1;
            int n12 = ~(n9 - 1) + -1;
            int n13 = -n10 + -1;
            stringBuilder.append((char)(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1)));
            ++n5;
        }
        return stringBuilder.toString();
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqT(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2.armorConfig;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqU(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2.durabilityConfig;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqV(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbra(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2);
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqW(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2.distanceConfig;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqX(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2.distanceConfig;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdii \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqY(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2.offsetConfig;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdig \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqZ(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2.invisibleConfig;
    }

    public static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbra(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF2.entityIdConfig;
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrb(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrc(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrd(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbre(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrf(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrg(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(string);
    }

    private static \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxx();
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbri(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrj(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqS(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrk(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqO(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrl(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrm(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(string);
    }

    private static boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrn(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbro(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrp(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrq(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqR(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbrr(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdhF.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbqQ(string);
    }
}

