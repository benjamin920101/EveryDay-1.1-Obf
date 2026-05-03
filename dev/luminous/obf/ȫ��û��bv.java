/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.GlStateManager$class_4534
 *  com.mojang.blaze3d.platform.GlStateManager$class_4535
 *  com.mojang.blaze3d.systems.RenderSystem
 *  dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq
 *  net.minecraft.class_1297
 *  net.minecraft.class_286
 *  net.minecraft.class_287
 *  net.minecraft.class_289
 *  net.minecraft.class_290
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_2960
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_757
 *  net.minecraft.class_7833
 *  net.minecraft.class_9801
 *  org.joml.Matrix4f
 */
package dev.luminous.obf;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdme;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdml;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdne;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdng;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdno;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdou;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdry;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdse;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdso;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdss;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdte;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdud;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdus;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdut;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdva;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxs;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyf;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import net.minecraft.class_1297;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import net.minecraft.class_9801;
import org.joml.Matrix4f;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv {
    public static final class_2960 capture = class_2960.method_60654((String)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiN(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrH.const_gGLvFIugPd2aaDG))))));
    private static float espValue;
    private static float prevEspValue;
    private static float espSpeed;
    private static boolean flipSpeed;

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdix(class_1297 target) {
        if (target == null) {
            return;
        }
        class_4184 camera = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1773.method_19418();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoF.const_izPNNojyGbY17hT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp.const_MosgHg0HLp4j7uJ);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsC.const_qabAGrsnqri0rIj;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqg.const_CHrjBfUgzpbhf37;
        int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
        int n6 = ~(n3 - 1) + -1;
        int n7 = ~(n4 - 1) + -1;
        int n8 = -n5 + -1;
        int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
        int n10 = n9 + ((-n9 + -1 | ~n2) - ~n2);
        int n11 = ~n2 + 1 + -1;
        int n12 = ~n9 + 1 + -1;
        int n13 = -n10 + -1;
        double tPosX = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfD(target.field_6014, target.method_23317(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.method_60646().method_60637(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1))) - camera.method_19326().field_1352;
        int n14 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqz.const_H6wlAgvogJBWDlc ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdng.const_Nqg4OC6mNyQaAw7);
        int n15 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvy.const_FqdRw6OjyrhnaQe;
        int n16 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdss.const_YWG3mS5tVwF3rZi;
        int n17 = -n15 + -1;
        int n18 = n16 + ((-n16 + -1 | ~n15) - ~n15) - (n17 + (n16 & ~n17) - (-n15 + -1));
        int n19 = -n14 + -1;
        int n20 = n19 + (~n18 + 1 + -1 & ~n19) - (-n14 + -1);
        int n21 = -n18 + -1;
        int n22 = n21 + (~(n14 - 1) + -1 & ~n21) - (-n18 + -1);
        double tPosY = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfD(target.field_6036, target.method_23318(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.method_60646().method_60637(n22 + ((-n22 + -1 | ~n20) - ~n20))) - camera.method_19326().field_1351;
        int n23 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmb.const_iNBycAA63dFeKVN ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxs.const_QiCP409gFgaD1qg);
        int n24 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduj.const_SPWre2r47m1dVGA;
        int n25 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM.const_AALorTVlpk7jwvU;
        int n26 = -n24 + -1;
        int n27 = n26 + (~n25 + 1 + -1 & ~n26) - (-n24 + -1);
        int n28 = -n25 + -1;
        int n29 = n28 + (~(n24 - 1) + -1 & ~n28) - (-n25 + -1);
        int n30 = n29 + ((-n29 + -1 | ~n27) - ~n27);
        int n31 = -n23 + -1;
        double tPosZ = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiI(target.field_5969, target.method_23321(), \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.method_60646().method_60637(n30 + ((-n30 + -1 | ~n23) - ~n23) - (n31 + (n30 & ~n31) - (-n23 + -1)))) - camera.method_19326().field_1350;
        class_4587 matrices = new class_4587();
        RenderSystem.disableDepthTest();
        RenderSystem.disableCull();
        matrices.method_22907(class_7833.field_40714.rotationDegrees(camera.method_19329()));
        int n32 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwl.const_OdW27DrI9TfR2aS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR.const_1bPCIYpYhqtGXSd);
        int n33 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu.const_MvxLvQApH221VbJ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxE.const_S2IgOJSIA104wT7);
        int n34 = -n32 + -1;
        matrices.method_22907(class_7833.field_40716.rotationDegrees(camera.method_19330() + Float.intBitsToFloat(n33 + ((-n33 + -1 | ~n32) - ~n32) - (n34 + (n33 & ~n34) - (-n32 + -1)))));
        int n35 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrd.const_EowblSs1iBAiOx7;
        int n36 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe.const_W6QIjGGzLBhmaAd;
        int n37 = -n35 + -1;
        int n38 = n37 + (~(n36 - 1) + -1 & ~n37) - (-n35 + -1);
        int n39 = -n36 + -1;
        int n40 = n39 + (~(n35 - 1) + -1 & ~n39) - (-n36 + -1);
        int n41 = n40 + ((-n40 + -1 | ~n38) - ~n38);
        int n42 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmj.const_Jdj4LWe42U7D9Gl;
        int n43 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoc.const_sJJoKnDdi4c5WSs;
        int n44 = -n42 + -1;
        int n45 = n44 + (~(n43 - 1) + -1 & ~n44) - (-n42 + -1);
        int n46 = -n43 + -1;
        int n47 = n46 + (~(n42 - 1) + -1 & ~n46) - (-n43 + -1);
        int n48 = n47 + ((-n47 + -1 | ~n45) - ~n45);
        int n49 = -n41 + -1;
        matrices.method_22904(tPosX, tPosY + (double)(target.method_18381(target.method_18376()) / Float.intBitsToFloat(n48 + ((-n48 + -1 | ~n41) - ~n41) - (n49 + (n48 & ~n49) - (-n41 + -1)))), tPosZ);
        matrices.method_22907(class_7833.field_40716.rotationDegrees(-camera.method_19330()));
        matrices.method_22907(class_7833.field_40714.rotationDegrees(camera.method_19329()));
        matrices.method_22907(class_7833.field_40718.rotationDegrees(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiJ(), espValue, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.method_60646().method_60637((boolean)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtV.const_Z90qZG2466AD2r9 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY.const_kIwdL7WCYdlhIdl)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvN.const_rA7tJ4ZzwnexQqZ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduS.const_iQOKBJwhgSUo2zu)))))));
        RenderSystem.enableBlend();
        RenderSystem.blendFunc((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE);
        int n50 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpv.const_qSgACgjMNvZLXtZ;
        int n51 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsH.const_tGIrYmiNqTvhiAb;
        int n52 = n51 + ((-n51 + -1 | ~n50) - ~n50);
        int n53 = ~n50 + 1 + -1;
        int n54 = ~n51 + 1 + -1;
        int n55 = -n52 + -1;
        RenderSystem.setShaderTexture((int)((int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsr.const_2QqmLYJuEaJQvFG ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO.const_fgs5OkItHRreCnw)) ^ (long)(n55 + (n53 + ((-n53 + -1 | ~n54) - ~n54) & ~n55) - (-n52 + -1)))), (class_2960)capture);
        matrices.method_22904(Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduM.const_luiiSQLa5Ln5pWW ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvB.const_L2IhRLn8V8AawSW ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsv.const_jr9irEQuUgWyAae ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdud.const_Uo9p9ddoLjqg4wP)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlS.const_uHYKQFybTQdzwOY ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF.const_WJ994Fxp41dNang ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoq.const_xw2GjF3xap1gVyA ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlD.const_48B9dNOVNW4dOPi)), Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG.const_T7IcyHjGI08OArS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdry.const_wGH6ja1q4TkwrPj ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsU.const_bAeFflY7YmTjMqw ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT.const_MGL6piOyrbCy0rB)));
        Matrix4f matrix = matrices.method_23760().method_23761();
        RenderSystem.setShader(class_757::method_34543);
        class_287 buffer = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
        int n56 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpr.const_IUyYrI2WkeQn2ZG;
        int n57 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoR.const_WqnhrKClAv4PY8O;
        int n58 = n57 + ((-n57 + -1 | ~n56) - ~n56);
        int n59 = ~(n56 - 1) + -1;
        int n60 = ~(n57 - 1) + -1;
        int n61 = -n58 + -1;
        int n62 = n61 + (n59 + ((-n59 + -1 | ~n60) - ~n60) & ~n61) - (-n58 + -1);
        int n63 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmK.const_lQQGlU0A6XyUqNl;
        int n64 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ.const_yuDop5OSJwIDJPh;
        int n65 = n64 + ((-n64 + -1 | ~n63) - ~n63);
        int n66 = ~(n63 - 1) + -1;
        int n67 = ~n64 + 1 + -1;
        int n68 = -n65 + -1;
        int n69 = n68 + (n66 + ((-n66 + -1 | ~n67) - ~n67) & ~n68) - (-n65 + -1);
        int n70 = -n62 + -1;
        int n71 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvY.const_7nyqlZElSBlGW7r;
        int n72 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwt.const_aSq0YZrgSW6dtGX;
        int n73 = n72 + ((-n72 + -1 | ~n71) - ~n71);
        int n74 = ~(n71 - 1) + -1;
        int n75 = ~(n72 - 1) + -1;
        int n76 = -n73 + -1;
        int n77 = n76 + (n74 + ((-n74 + -1 | ~n75) - ~n75) & ~n76) - (-n73 + -1);
        int n78 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvB.const_swt2d1FLjiw7oww;
        int n79 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmU.const_FZYFSWnbapfQgqj;
        int n80 = -n78 + -1;
        int n81 = n79 + ((-n79 + -1 | ~n78) - ~n78) - (n80 + (n79 & ~n80) - (-n78 + -1));
        int n82 = n81 + ((-n81 + -1 | ~n77) - ~n77);
        int n83 = ~(n77 - 1) + -1;
        int n84 = ~n81 + 1 + -1;
        int n85 = -n82 + -1;
        int n86 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK.const_qGzjzLGnUnSvEr4 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdml.const_LMMaK5SA7Phr77Q);
        int n87 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsy.const_ySaygO77U8hZMW6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw.const_1LMAytkXhnoqryq);
        int n88 = n87 + ((-n87 + -1 | ~n86) - ~n86);
        int n89 = ~(n86 - 1) + -1;
        int n90 = ~(n87 - 1) + -1;
        int n91 = -n88 + -1;
        int n92 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduL.const_92IPvvuFlfvKeY1;
        int n93 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwh.const_Db3QiFAUu5LAnFL;
        int n94 = -n92 + -1;
        int n95 = n94 + (~n93 + 1 + -1 & ~n94) - (-n92 + -1);
        int n96 = -n93 + -1;
        int n97 = n96 + (~n92 + 1 + -1 & ~n96) - (-n93 + -1);
        int n98 = n97 + ((-n97 + -1 | ~n95) - ~n95);
        int n99 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF.const_DpwGte2yzitWyB2 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmC.const_vJx1Bv4fF2a9Dla);
        int n100 = -n98 + -1;
        int n101 = n100 + (~n99 + 1 + -1 & ~n100) - (-n98 + -1);
        int n102 = -n99 + -1;
        int n103 = n102 + (~(n98 - 1) + -1 & ~n102) - (-n99 + -1);
        int n104 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtX.const_NBlQ7L80NoXSBYd ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxH.const_lESq6ajjIo9XaQz);
        int n105 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdre.const_Spi7OHBOQ3Z9GAn ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmj.const_uBtBD6Cmv4VBFWS);
        int n106 = n105 + ((-n105 + -1 | ~n104) - ~n104);
        int n107 = ~(n104 - 1) + -1;
        int n108 = ~(n105 - 1) + -1;
        int n109 = -n106 + -1;
        int n110 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk.const_Xgd4lPGdnIb4qGJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvL.const_4LgPdfSdnFlPKhx);
        int n111 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst.const_uopTXDt1gWaXqY9;
        int n112 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx.const_gwPFGRUh2eXrFf1;
        int n113 = -n111 + -1;
        int n114 = n113 + (~(n112 - 1) + -1 & ~n113) - (-n111 + -1);
        int n115 = -n112 + -1;
        int n116 = n115 + (~(n111 - 1) + -1 & ~n115) - (-n112 + -1);
        int n117 = n116 + ((-n116 + -1 | ~n114) - ~n114);
        int n118 = n117 + ((-n117 + -1 | ~n110) - ~n110);
        int n119 = ~(n110 - 1) + -1;
        int n120 = ~n117 + 1 + -1;
        int n121 = -n118 + -1;
        buffer.method_22918(matrix, Float.intBitsToFloat(n69 + ((-n69 + -1 | ~n62) - ~n62) - (n70 + (n69 & ~n70) - (-n62 + -1))), Float.intBitsToFloat(n85 + (n83 + ((-n83 + -1 | ~n84) - ~n84) & ~n85) - (-n82 + -1)), Float.intBitsToFloat(n91 + (n89 + ((-n89 + -1 | ~n90) - ~n90) & ~n91) - (-n88 + -1))).method_22913(Float.intBitsToFloat(n103 + ((-n103 + -1 | ~n101) - ~n101)), Float.intBitsToFloat(n109 + (n107 + ((-n107 + -1 | ~n108) - ~n108) & ~n109) - (-n106 + -1))).method_39415(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiy(n121 + (n119 + ((-n119 + -1 | ~n120) - ~n120) & ~n121) - (-n118 + -1)).getRGB());
        int n122 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdus.const_b8f4n2JYqtwu0D9;
        int n123 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdse.const_G6UxoAM2mmwdRCI;
        int n124 = -n122 + -1;
        int n125 = n123 + ((-n123 + -1 | ~n122) - ~n122) - (n124 + (n123 & ~n124) - (-n122 + -1));
        int n126 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdry.const_Vw17VSwS49WQgaR ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW.const_FNN75ioziBe8Slu);
        int n127 = n126 + ((-n126 + -1 | ~n125) - ~n125);
        int n128 = ~n125 + 1 + -1;
        int n129 = ~n126 + 1 + -1;
        int n130 = -n127 + -1;
        int n131 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrb.const_PdgLDJ14gDhD2sJ;
        int n132 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmr.const_78AZooNiLAniJGG;
        int n133 = n132 + ((-n132 + -1 | ~n131) - ~n131);
        int n134 = ~(n131 - 1) + -1;
        int n135 = ~(n132 - 1) + -1;
        int n136 = -n133 + -1;
        int n137 = n136 + (n134 + ((-n134 + -1 | ~n135) - ~n135) & ~n136) - (-n133 + -1);
        int n138 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_LatM44jjZmWChQ6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoK.const_DGkrafu4EdVhETb);
        int n139 = -n137 + -1;
        int n140 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF.const_lJyB0bOpwzeOJVW;
        int n141 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqP.const_BT8t0T3pf4FAw0a;
        int n142 = -n140 + -1;
        int n143 = n141 + ((-n141 + -1 | ~n140) - ~n140) - (n142 + (n141 & ~n142) - (-n140 + -1));
        int n144 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqU.const_PVqIVZg9Inuk7k2;
        int n145 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtI.const_b1QeziGbQ7UdHA3;
        int n146 = -n144 + -1;
        int n147 = n145 + ((-n145 + -1 | ~n144) - ~n144) - (n146 + (n145 & ~n146) - (-n144 + -1));
        int n148 = n147 + ((-n147 + -1 | ~n143) - ~n143);
        int n149 = ~n143 + 1 + -1;
        int n150 = ~n147 + 1 + -1;
        int n151 = -n148 + -1;
        int n152 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduK.const_PDdVSqxf3yYJONe;
        int n153 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduD.const_KDP8ALglIicVlQb;
        int n154 = n153 + ((-n153 + -1 | ~n152) - ~n152);
        int n155 = ~(n152 - 1) + -1;
        int n156 = ~(n153 - 1) + -1;
        int n157 = -n154 + -1;
        int n158 = n157 + (n155 + ((-n155 + -1 | ~n156) - ~n156) & ~n157) - (-n154 + -1);
        int n159 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqB.const_PoxS2T3DcdtSkLX;
        int n160 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtp.const_neASJadl294Xn6a;
        int n161 = -n159 + -1;
        int n162 = n160 + ((-n160 + -1 | ~n159) - ~n159) - (n161 + (n160 & ~n161) - (-n159 + -1));
        int n163 = -n158 + -1;
        int n164 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF.const_JlTHtQ64LBCaXyf ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_BcqIoVhLZhoAKXe);
        int n165 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn.const_Yfn9QACZVzlcYNw;
        int n166 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqI.const_D7t4WFBNG7827JB;
        int n167 = -n165 + -1;
        int n168 = n166 + ((-n166 + -1 | ~n165) - ~n165) - (n167 + (n166 & ~n167) - (-n165 + -1));
        int n169 = -n164 + -1;
        int n170 = n169 + (~(n168 - 1) + -1 & ~n169) - (-n164 + -1);
        int n171 = -n168 + -1;
        int n172 = n171 + (~(n164 - 1) + -1 & ~n171) - (-n168 + -1);
        buffer.method_22918(matrix, Float.intBitsToFloat(n130 + (n128 + ((-n128 + -1 | ~n129) - ~n129) & ~n130) - (-n127 + -1)), Float.intBitsToFloat(n138 + ((-n138 + -1 | ~n137) - ~n137) - (n139 + (n138 & ~n139) - (-n137 + -1))), Float.intBitsToFloat(n151 + (n149 + ((-n149 + -1 | ~n150) - ~n150) & ~n151) - (-n148 + -1))).method_22913(Float.intBitsToFloat(n162 + ((-n162 + -1 | ~n158) - ~n158) - (n163 + (n162 & ~n163) - (-n158 + -1))), Float.intBitsToFloat(n172 + ((-n172 + -1 | ~n170) - ~n170))).method_39415(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiy((int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdou.const_xD6yaR7sX18gg72 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ.const_e7qDFen0ye8TXor)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ.const_okqPfbnPrZscaeD ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwe.const_Qwn705fgFVjE7vR)))).getRGB());
        int n173 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduR.const_FwilSGoEcqSO0QM;
        int n174 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduT.const_rqEqT9T3QzAZaas;
        int n175 = -n173 + -1;
        int n176 = n175 + (~(n174 - 1) + -1 & ~n175) - (-n173 + -1);
        int n177 = -n174 + -1;
        int n178 = n177 + (~(n173 - 1) + -1 & ~n177) - (-n174 + -1);
        int n179 = n178 + ((-n178 + -1 | ~n176) - ~n176);
        int n180 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlM.const_gpNOuoG0QBAAlA1 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmT.const_7PWO9okeTCbydhT);
        int n181 = -n179 + -1;
        int n182 = n181 + (~n180 + 1 + -1 & ~n181) - (-n179 + -1);
        int n183 = -n180 + -1;
        int n184 = n183 + (~n179 + 1 + -1 & ~n183) - (-n180 + -1);
        int n185 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnT.const_bt11CglnzBdZoQW ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwN.const_migdKMlAkEP4dBv);
        int n186 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnW.const_y6sGV6Nbdw61LQa;
        int n187 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduL.const_jlAGer4QqheLNb2;
        int n188 = n187 + ((-n187 + -1 | ~n186) - ~n186);
        int n189 = ~(n186 - 1) + -1;
        int n190 = ~(n187 - 1) + -1;
        int n191 = -n188 + -1;
        int n192 = n191 + (n189 + ((-n189 + -1 | ~n190) - ~n190) & ~n191) - (-n188 + -1);
        int n193 = -n185 + -1;
        int n194 = n193 + (~n192 + 1 + -1 & ~n193) - (-n185 + -1);
        int n195 = -n192 + -1;
        int n196 = n195 + (~n185 + 1 + -1 & ~n195) - (-n192 + -1);
        int n197 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmN.const_SanFFoLumnvA7jl ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC.const_TrrBLsbxHSRVhDQ);
        int n198 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdou.const_y5yvn9WqMDbPj66;
        int n199 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduR.const_gxH3w1H849mcIdb;
        int n200 = n199 + ((-n199 + -1 | ~n198) - ~n198);
        int n201 = ~n198 + 1 + -1;
        int n202 = ~n199 + 1 + -1;
        int n203 = -n200 + -1;
        int n204 = n203 + (n201 + ((-n201 + -1 | ~n202) - ~n202) & ~n203) - (-n200 + -1);
        int n205 = n204 + ((-n204 + -1 | ~n197) - ~n197);
        int n206 = ~(n197 - 1) + -1;
        int n207 = ~(n204 - 1) + -1;
        int n208 = -n205 + -1;
        int n209 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtD.const_NxTyvviDbwCvn2S;
        int n210 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduV.const_P1OuHOeNeTDoFDd;
        int n211 = n210 + ((-n210 + -1 | ~n209) - ~n209);
        int n212 = ~n209 + 1 + -1;
        int n213 = ~(n210 - 1) + -1;
        int n214 = -n211 + -1;
        int n215 = n214 + (n212 + ((-n212 + -1 | ~n213) - ~n213) & ~n214) - (-n211 + -1);
        int n216 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr.const_ToCZJSbGV9NrsNd ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxS.const_LAVQQF5Y8lCX57C);
        int n217 = -n215 + -1;
        int n218 = n217 + (~(n216 - 1) + -1 & ~n217) - (-n215 + -1);
        int n219 = -n216 + -1;
        int n220 = n219 + (~n215 + 1 + -1 & ~n219) - (-n216 + -1);
        int n221 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnM.const_OCNBpBTNtSqbJwq;
        int n222 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnf.const_iKFkFDXvpX42yJF;
        int n223 = -n221 + -1;
        int n224 = n222 + ((-n222 + -1 | ~n221) - ~n221) - (n223 + (n222 & ~n223) - (-n221 + -1));
        int n225 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrO.const_brjULr6Qq1oj91v;
        int n226 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtK.const_VWqnq5x0GWTxoad;
        int n227 = n226 + ((-n226 + -1 | ~n225) - ~n225);
        int n228 = ~n225 + 1 + -1;
        int n229 = ~n226 + 1 + -1;
        int n230 = -n227 + -1;
        int n231 = n230 + (n228 + ((-n228 + -1 | ~n229) - ~n229) & ~n230) - (-n227 + -1);
        int n232 = -n224 + -1;
        int n233 = n232 + (~(n231 - 1) + -1 & ~n232) - (-n224 + -1);
        int n234 = -n231 + -1;
        int n235 = n234 + (~n224 + 1 + -1 & ~n234) - (-n231 + -1);
        int n236 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW.const_DKsToKj9rdJEYUS;
        int n237 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpp.const_iVTivDrGJ3Hpeq7;
        int n238 = n237 + ((-n237 + -1 | ~n236) - ~n236);
        int n239 = ~(n236 - 1) + -1;
        int n240 = ~(n237 - 1) + -1;
        int n241 = -n238 + -1;
        buffer.method_22918(matrix, Float.intBitsToFloat(n184 + ((-n184 + -1 | ~n182) - ~n182)), Float.intBitsToFloat(n196 + ((-n196 + -1 | ~n194) - ~n194)), Float.intBitsToFloat(n208 + (n206 + ((-n206 + -1 | ~n207) - ~n207) & ~n208) - (-n205 + -1))).method_22913(Float.intBitsToFloat(n220 + ((-n220 + -1 | ~n218) - ~n218)), Float.intBitsToFloat(n235 + ((-n235 + -1 | ~n233) - ~n233))).method_39415(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiy((int)((long)(n241 + (n239 + ((-n239 + -1 | ~n240) - ~n240) & ~n241) - (-n238 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtY.const_EwDVawPjQg68i2f ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM.const_jvVeNdJI3BmBIvL)))).getRGB());
        int n242 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa.const_op1VYeqYAXby4uS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnj.const_8m2qjakTNnRArWj);
        int n243 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmh.const_M2p21iAaWTAnaCK ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqs.const_tNNR3lyLbXQxBBM);
        int n244 = -n242 + -1;
        int n245 = n244 + (~(n243 - 1) + -1 & ~n244) - (-n242 + -1);
        int n246 = -n243 + -1;
        int n247 = n246 + (~(n242 - 1) + -1 & ~n246) - (-n243 + -1);
        int n248 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdso.const_6VFkEIonwZy9nep;
        int n249 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqm.const_8XsdT4IdH2yBdY6;
        int n250 = n249 + ((-n249 + -1 | ~n248) - ~n248);
        int n251 = ~n248 + 1 + -1;
        int n252 = ~n249 + 1 + -1;
        int n253 = -n250 + -1;
        int n254 = n253 + (n251 + ((-n251 + -1 | ~n252) - ~n252) & ~n253) - (-n250 + -1);
        int n255 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwb.const_juyo6ARhhpDB3SW;
        int n256 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrc.const_wEMaGQrB0gY43Ve;
        int n257 = -n255 + -1;
        int n258 = n256 + ((-n256 + -1 | ~n255) - ~n255) - (n257 + (n256 & ~n257) - (-n255 + -1));
        int n259 = n258 + ((-n258 + -1 | ~n254) - ~n254);
        int n260 = ~(n254 - 1) + -1;
        int n261 = ~(n258 - 1) + -1;
        int n262 = -n259 + -1;
        int n263 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj.const_Jy7Qb2qAiFT6O11;
        int n264 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoP.const_EeB9IY7IlHqG3qt;
        int n265 = -n263 + -1;
        int n266 = n265 + (~(n264 - 1) + -1 & ~n265) - (-n263 + -1);
        int n267 = -n264 + -1;
        int n268 = n267 + (~n263 + 1 + -1 & ~n267) - (-n264 + -1);
        int n269 = n268 + ((-n268 + -1 | ~n266) - ~n266);
        int n270 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduL.const_CLywj1dt2RdzSqV;
        int n271 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR.const_YxAuQjfVAKbUYbu;
        int n272 = -n270 + -1;
        int n273 = n272 + (~n271 + 1 + -1 & ~n272) - (-n270 + -1);
        int n274 = -n271 + -1;
        int n275 = n274 + (~n270 + 1 + -1 & ~n274) - (-n271 + -1);
        int n276 = n275 + ((-n275 + -1 | ~n273) - ~n273);
        int n277 = -n269 + -1;
        int n278 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvh.const_wbBfLNa79Q1HjAh;
        int n279 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxH.const_PInMgQa36bki1ai;
        int n280 = -n278 + -1;
        int n281 = n280 + (~(n279 - 1) + -1 & ~n280) - (-n278 + -1);
        int n282 = -n279 + -1;
        int n283 = n282 + (~n278 + 1 + -1 & ~n282) - (-n279 + -1);
        int n284 = n283 + ((-n283 + -1 | ~n281) - ~n281);
        int n285 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA.const_2tXLtVLwqjlQ68S ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsw.const_p46KAwIcHtqmJeP);
        int n286 = -n284 + -1;
        int n287 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxq.const_93VwDQ6e9h4j6Nk;
        int n288 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwB.const_q6XHYTTFF97j6TI;
        int n289 = n288 + ((-n288 + -1 | ~n287) - ~n287);
        int n290 = ~(n287 - 1) + -1;
        int n291 = ~n288 + 1 + -1;
        int n292 = -n289 + -1;
        int n293 = n292 + (n290 + ((-n290 + -1 | ~n291) - ~n291) & ~n292) - (-n289 + -1);
        int n294 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI.const_gzaS761QPvz12hl ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlJ.const_ogZB4gqAoeGY2pB);
        int n295 = -n293 + -1;
        int n296 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvk.const_LAz5wpys9pbqoig ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdte.const_RR9JQQird4llRi8);
        int n297 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpF.const_BCkqyTKZ1W7AeSv ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpe.const_YqLTSDOj2DvLVtR);
        int n298 = n297 + ((-n297 + -1 | ~n296) - ~n296);
        int n299 = ~n296 + 1 + -1;
        int n300 = ~n297 + 1 + -1;
        int n301 = -n298 + -1;
        buffer.method_22918(matrix, Float.intBitsToFloat(n247 + ((-n247 + -1 | ~n245) - ~n245)), Float.intBitsToFloat(n262 + (n260 + ((-n260 + -1 | ~n261) - ~n261) & ~n262) - (-n259 + -1)), Float.intBitsToFloat(n276 + ((-n276 + -1 | ~n269) - ~n269) - (n277 + (n276 & ~n277) - (-n269 + -1)))).method_22913(Float.intBitsToFloat(n285 + ((-n285 + -1 | ~n284) - ~n284) - (n286 + (n285 & ~n286) - (-n284 + -1))), Float.intBitsToFloat(n294 + ((-n294 + -1 | ~n293) - ~n293) - (n295 + (n294 & ~n295) - (-n293 + -1)))).method_39415(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiy(n301 + (n299 + ((-n299 + -1 | ~n300) - ~n300) & ~n301) - (-n298 + -1)).getRGB());
        class_286.method_43433((class_9801)buffer.method_60800());
        RenderSystem.enableCull();
        RenderSystem.enableDepthTest();
        RenderSystem.blendFunc((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA);
        RenderSystem.disableBlend();
        int n302 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxn.const_CQIQJqtA7IgFPDb;
        int n303 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqb.const_LazjBeJxO0Oazd2;
        int n304 = n303 + ((-n303 + -1 | ~n302) - ~n302);
        int n305 = ~n302 + 1 + -1;
        int n306 = ~n303 + 1 + -1;
        int n307 = -n304 + -1;
        int n308 = n307 + (n305 + ((-n305 + -1 | ~n306) - ~n306) & ~n307) - (-n304 + -1);
        int n309 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvz.const_byO97sQfX9JQSWj;
        int n310 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmO.const_BeLqdP6Dpw1lK9a;
        int n311 = -n309 + -1;
        int n312 = n311 + (~n310 + 1 + -1 & ~n311) - (-n309 + -1);
        int n313 = -n310 + -1;
        int n314 = n313 + (~(n309 - 1) + -1 & ~n313) - (-n310 + -1);
        int n315 = n314 + ((-n314 + -1 | ~n312) - ~n312);
        int n316 = -n308 + -1;
        int n317 = n316 + (~n315 + 1 + -1 & ~n316) - (-n308 + -1);
        int n318 = -n315 + -1;
        int n319 = n318 + (~n308 + 1 + -1 & ~n318) - (-n315 + -1);
        int n320 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM.const_wnWwyS7lrhtEfwd;
        int n321 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp.const_ijVlKFm1DL5z416;
        int n322 = -n320 + -1;
        int n323 = n322 + (~(n321 - 1) + -1 & ~n322) - (-n320 + -1);
        int n324 = -n321 + -1;
        int n325 = n324 + (~(n320 - 1) + -1 & ~n324) - (-n321 + -1);
        int n326 = n325 + ((-n325 + -1 | ~n323) - ~n323);
        int n327 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtr.const_UUuAll1xrb4Payo;
        int n328 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqM.const_5j7eYlbjqqJDFyw;
        int n329 = n328 + ((-n328 + -1 | ~n327) - ~n327);
        int n330 = ~n327 + 1 + -1;
        int n331 = ~(n328 - 1) + -1;
        int n332 = -n329 + -1;
        int n333 = n332 + (n330 + ((-n330 + -1 | ~n331) - ~n331) & ~n332) - (-n329 + -1);
        int n334 = n333 + ((-n333 + -1 | ~n326) - ~n326);
        int n335 = ~n326 + 1 + -1;
        int n336 = ~(n333 - 1) + -1;
        int n337 = -n334 + -1;
        int n338 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf.const_DpYsvxMG2JJo2Qt ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtj.const_YdEFZ6jd5Ptbees);
        int n339 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrn.const_4nUoObvFV1yQa57 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI.const_pgLNBGi9HfH4QFl);
        int n340 = -n338 + -1;
        int n341 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnk.const_Ny410IhjoMRI5MB;
        int n342 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO.const_SzlSk1WiyaZZ4HB;
        int n343 = -n341 + -1;
        int n344 = n342 + ((-n342 + -1 | ~n341) - ~n341) - (n343 + (n342 & ~n343) - (-n341 + -1));
        int n345 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsa.const_gNlEY5Pg7DOqTAG;
        int n346 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvQ.const_Ld4h59wZIYReUgT;
        int n347 = -n345 + -1;
        int n348 = n346 + ((-n346 + -1 | ~n345) - ~n345) - (n347 + (n346 & ~n347) - (-n345 + -1));
        int n349 = -n344 + -1;
        RenderSystem.setShaderColor((float)Float.intBitsToFloat(n319 + ((-n319 + -1 | ~n317) - ~n317)), (float)Float.intBitsToFloat(n337 + (n335 + ((-n335 + -1 | ~n336) - ~n336) & ~n337) - (-n334 + -1)), (float)Float.intBitsToFloat(n339 + ((-n339 + -1 | ~n338) - ~n338) - (n340 + (n339 & ~n340) - (-n338 + -1))), (float)Float.intBitsToFloat(n348 + ((-n348 + -1 | ~n344) - ~n344) - (n349 + (n348 & ~n349) - (-n344 + -1))));
    }

    public static Color \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiy(int count) {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsU.const_W7AIU1FfFiysB2s ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK.const_UOJed5yqgBq57Ia);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdud.const_ihknZweA9HMBTXB;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv.const_YYVFaiecS75B6TD;
        int n5 = -n3 + -1;
        int n6 = n4 + ((-n4 + -1 | ~n3) - ~n3) - (n5 + (n4 & ~n5) - (-n3 + -1));
        int n7 = n6 + ((-n6 + -1 | ~n2) - ~n2);
        int n8 = ~(n2 - 1) + -1;
        int n9 = ~n6 + 1 + -1;
        int n10 = -n7 + -1;
        int n11 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ.const_TTiTasSimD9IoVQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoP.const_Va4RFtNLohwKQAm);
        int n12 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb.const_i2mGFxFYvMvNOP1 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmg.const_Drxwj7g5TvQJ4Ak);
        int n13 = -n11 + -1;
        int n14 = n13 + (~n12 + 1 + -1 & ~n13) - (-n11 + -1);
        int n15 = -n12 + -1;
        int n16 = n15 + (~n11 + 1 + -1 & ~n15) - (-n12 + -1);
        int n17 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst.const_wSeA7UmFKAVaRb1 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC.const_gACBod9qN7wz9Aq);
        int n18 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl.const_1y9jwrw93CD1Yn4 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoA.const_UjkX2b12rr8lwA0);
        int n19 = -n17 + -1;
        int n20 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduj.const_AO7krbsfyKJpEyY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpf.const_oXwNlJ10izXyIAW);
        int n21 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmE.const_2BWq6w7SRIrR4Am ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnY.const_3yyqQyjrFGGMFp7);
        int n22 = -n20 + -1;
        int n23 = n22 + (~n21 + 1 + -1 & ~n22) - (-n20 + -1);
        int n24 = -n21 + -1;
        int n25 = n24 + (~(n20 - 1) + -1 & ~n24) - (-n21 + -1);
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiz(n10 + (n8 + ((-n8 + -1 | ~n9) - ~n9) & ~n10) - (-n7 + -1), count, Float.intBitsToFloat(n16 + ((-n16 + -1 | ~n14) - ~n14)), Float.intBitsToFloat(n18 + ((-n18 + -1 | ~n17) - ~n17) - (n19 + (n18 & ~n19) - (-n17 + -1))), Float.intBitsToFloat(n25 + ((-n25 + -1 | ~n23) - ~n23)));
    }

    public static Color \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiz(int speed, int index, float saturation, float brightness, float opacity) {
        int angle = (int)((System.currentTimeMillis() / (long)speed + (long)index) % (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwe.const_bB6PQpVv6wEcVTQ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdva.const_LaTxZoSW1Yr77eQ ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq.const_2ijPb1Y7lXtvbUd ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrr.const_sASiHdbqQkqf9Ok)));
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr.const_52z8qvrLeQe3rrW;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz.const_F6L3on36gkgAB69;
        int n4 = -n2 + -1;
        int n5 = n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1));
        int n6 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsp.const_bsSidjH76aTuBA2 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqO.const_9BaGWwT33yaiA7f);
        int n7 = -n5 + -1;
        float hue = (float)angle / Float.intBitsToFloat(n6 + ((-n6 + -1 | ~n5) - ~n5) - (n7 + (n6 & ~n7) - (-n5 + -1)));
        Color color = new Color(Color.HSBtoRGB(hue, saturation, brightness));
        int n8 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduW.const_d2b7PQq9JWiN4Da ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnn.const_eebf7l7Sa6sLpRV);
        int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV.const_51YoKtnzdWjxli1;
        int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxc.const_bGnsNJT5IjEy6ep;
        int n11 = -n9 + -1;
        int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
        int n13 = n12 + ((-n12 + -1 | ~n8) - ~n8);
        int n14 = ~n8 + 1 + -1;
        int n15 = ~n12 + 1 + -1;
        int n16 = -n13 + -1;
        int n17 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwE.const_G1Pj4Sa6G25nbbS ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ.const_ydr2n6YkKI2vANS);
        int n18 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpn.const_v6gHI7RWed7O18W;
        int n19 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvW.const_HUvVyeeqGiThqeB;
        int n20 = n19 + ((-n19 + -1 | ~n18) - ~n18);
        int n21 = ~(n18 - 1) + -1;
        int n22 = ~(n19 - 1) + -1;
        int n23 = -n20 + -1;
        int n24 = n23 + (n21 + ((-n21 + -1 | ~n22) - ~n22) & ~n23) - (-n20 + -1);
        int n25 = n24 + ((-n24 + -1 | ~n17) - ~n17);
        int n26 = ~(n17 - 1) + -1;
        int n27 = ~n24 + 1 + -1;
        int n28 = -n25 + -1;
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max((int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmp.const_fjKGVmo6POlkYNt ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxh.const_NpVi11Y314nJVvV)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnu.const_Q4nJCtjBEeP3kna ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsy.const_wzqGSRtYg3OQjB6))), Math.min(n16 + (n14 + ((-n14 + -1 | ~n15) - ~n15) & ~n16) - (-n13 + -1), (int)(opacity * Float.intBitsToFloat(n28 + (n26 + ((-n26 + -1 | ~n27) - ~n27) & ~n28) - (-n25 + -1))))));
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiA() {
        float f2;
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1724 != null) {
            ArrayList<String> user = new ArrayList<String>();
            ArrayList<CallSite> cccUser = new ArrayList<CallSite>();
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiK(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqa.const_jMFZ1mrBLwVCCzF))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiL(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvA.const_de4ctiInjVtt4s7))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvI.const_mb4xlmkl6OAiCVa))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnT.const_4arNHjqWlZBDqoa))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom.const_lkTS8UrL6u4LtDL))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiM(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtI.const_yeA5g9blyzNTqJZ))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdno.const_bdMlW97tt0nn6Ua))))));
            user.add(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiB(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiC(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiD(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiE(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiF(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpO.const_zHQvv9IVuQ4PLqb))))));
            for (String tempName : user) {
                cccUser.add((CallSite)((Object)("||" + tempName)));
            }
            if (!user.contains(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1724.method_5477().getString()) && !cccUser.contains(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw.mc.field_1724.method_5477().getString())) {
                int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduv.const_xauduCntphPIawu ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM.const_ha4Xni6kBf9MJvS);
                int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnv.const_GeMJqyDOWoYeiL6 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV.const_iAe0aH3wuYAZlWA);
                int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
                int n5 = ~(n2 - 1) + -1;
                int n6 = ~n3 + 1 + -1;
                int n7 = -n4 + -1;
                int i2 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
                while (true) {
                    for (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddq module : \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.MODULE.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdoO()) {
                        module.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdGH();
                    }
                    double d2 = Math.tan(Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdne.const_Ji26ACgwlAOMf6F ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv.const_6coLjNjYXHHrSQu ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwl.const_xJwyb5UzwwbNFiD ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa.const_eQrbimWyqs2vqzi)));
                }
            }
        }
        prevEspValue = espValue;
        espValue += \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiG();
        int n8 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwj.const_NVvBMaSeirPjLt9 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwY.const_zYSgB9U4Pf7XtGS);
        int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrM.const_xoUSOAD6M8DMaVF;
        int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrW.const_G9Zn1Bit7QjeDVt;
        int n11 = -n9 + -1;
        int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
        int n13 = n12 + ((-n12 + -1 | ~n8) - ~n8);
        int n14 = -n8 + -1;
        if (espSpeed > Float.intBitsToFloat(n13 - (n14 + (n12 & ~n14) - (-n8 + -1)))) {
            flipSpeed = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpQ.const_1oTXNEQdsHYEdte ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtX.const_VJvsA7QB7qbAMLO)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqS.const_zIVrVsg5qPtzPaY ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduo.const_Z7XekIjMUr7iFW9)));
        }
        int n15 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsm.const_Tvow5yTOySlp4yr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvz.const_cIdDQ6hQu3cg12A);
        int n16 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmh.const_aoq7VDGllswiDj6;
        int n17 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpE.const_JFeBiGqlFYKqYRN;
        int n18 = -n16 + -1;
        int n19 = n17 + ((-n17 + -1 | ~n16) - ~n16) - (n18 + (n17 & ~n18) - (-n16 + -1));
        int n20 = -n15 + -1;
        int n21 = n20 + (~n19 + 1 + -1 & ~n20) - (-n15 + -1);
        int n22 = -n19 + -1;
        int n23 = n22 + (~n15 + 1 + -1 & ~n22) - (-n19 + -1);
        if (espSpeed < Float.intBitsToFloat(n23 + ((-n23 + -1 | ~n21) - ~n21))) {
            flipSpeed = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlN.const_0yBvioNFMo95h6i ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdme.const_8NdCU5ZVpsirQEB)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG.const_tn1R7diBj2Lh4BH ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyf.const_nSzttnZBU2uGxyG)));
        }
        if (flipSpeed) {
            int n24 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlN.const_IL5Qgfb9ijV5yeG;
            int n25 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduV.const_WuVOJJzfGFVzMSq;
            int n26 = n25 + ((-n25 + -1 | ~n24) - ~n24);
            int n27 = ~(n24 - 1) + -1;
            int n28 = ~n25 + 1 + -1;
            int n29 = -n26 + -1;
            int n30 = n29 + (n27 + ((-n27 + -1 | ~n28) - ~n28) & ~n29) - (-n26 + -1);
            int n31 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsw.const_3VrTijUG5WnfVL7;
            int n32 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduc.const_TDaZE5BI4h3q4aV;
            int n33 = n32 + ((-n32 + -1 | ~n31) - ~n31);
            int n34 = ~n31 + 1 + -1;
            int n35 = ~n32 + 1 + -1;
            int n36 = -n33 + -1;
            int n37 = n36 + (n34 + ((-n34 + -1 | ~n35) - ~n35) & ~n36) - (-n33 + -1);
            int n38 = -n30 + -1;
            f2 = espSpeed - Float.intBitsToFloat(n37 + ((-n37 + -1 | ~n30) - ~n30) - (n38 + (n37 & ~n38) - (-n30 + -1)));
        } else {
            int n39 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxF.const_bIr1NDQ6luJpwXK;
            int n40 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsS.const_n1NRNSyCWeAJqkz;
            int n41 = -n39 + -1;
            int n42 = n40 + ((-n40 + -1 | ~n39) - ~n39) - (n41 + (n40 & ~n41) - (-n39 + -1));
            int n43 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqn.const_BGVPuJjYTJLDVMa ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxr.const_byWgSiyCHru96Q8);
            int n44 = -n42 + -1;
            f2 = espSpeed + Float.intBitsToFloat(n43 + ((-n43 + -1 | ~n42) - ~n42) - (n44 + (n43 & ~n44) - (-n42 + -1)));
        }
        espSpeed = f2;
    }

    static {
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon.const_V263YQZ5XPoO4bJ;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoE.const_yvYeYu4TWIFBvJ6;
        int n4 = -n2 + -1;
        int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
        int n8 = n7 + ((-n7 + -1 | ~n5) - ~n5);
        int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpW.const_W6QrrYaenHXjE2N;
        int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpR.const_PvsPMTeT8AqLhjw;
        int n11 = -n9 + -1;
        int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
        int n13 = -n8 + -1;
        espValue = Float.intBitsToFloat(n12 + ((-n12 + -1 | ~n8) - ~n8) - (n13 + (n12 & ~n13) - (-n8 + -1)));
        int n14 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnR.const_uM78iNjQLtVavOC;
        int n15 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqY.const_VPFT6EfuoWdqY4S;
        int n16 = n15 + ((-n15 + -1 | ~n14) - ~n14);
        int n17 = ~n14 + 1 + -1;
        int n18 = ~n15 + 1 + -1;
        int n19 = -n16 + -1;
        int n20 = n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1);
        int n21 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxr.const_dbXy7isbEjywn9l ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI.const_lVfLy7eJfgorwmi);
        int n22 = n21 + ((-n21 + -1 | ~n20) - ~n20);
        int n23 = ~(n20 - 1) + -1;
        int n24 = ~n21 + 1 + -1;
        int n25 = -n22 + -1;
        espSpeed = Float.intBitsToFloat(n25 + (n23 + ((-n23 + -1 | ~n24) - ~n24) & ~n25) - (-n22 + -1));
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiB(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpw.const_ktF8L7YIHyKCmJj;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmj.const_daUMnWAxSoOYlVy;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrv.const_yFIJTZrN9avgwlS;
        int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq.const_4pz6IYPsUvY5Y2i;
        int n10 = n9 + ((-n9 + -1 | ~n8) - ~n8);
        int n11 = ~(n8 - 1) + -1;
        int n12 = ~n9 + 1 + -1;
        int n13 = -n10 + -1;
        int n14 = (int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)(n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1)));
        while (n14 < string.length()) {
            char c2 = string.charAt(n14);
            int n15 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrT.const_2sdqam9Y57duBau ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtq.const_D6VdbIGW3XDLFPT);
            int n16 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwQ.const_4A2LgKIUyJq1QOP ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpO.const_6Jna1b4BxmNyojD);
            int n17 = -n15 + -1;
            int n18 = n17 + (~n16 + 1 + -1 & ~n17) - (-n15 + -1);
            int n19 = -n16 + -1;
            int n20 = n19 + (~(n15 - 1) + -1 & ~n19) - (-n16 + -1);
            int n21 = n20 + ((-n20 + -1 | ~n18) - ~n18);
            int n22 = n21 + ((-n21 + -1 | ~c2) - ~c2);
            int n23 = ~c2 + 1 + -1;
            int n24 = ~n21 + 1 + -1;
            int n25 = -n22 + -1;
            stringBuilder.append((char)(n25 + (n23 + ((-n23 + -1 | ~n24) - ~n24) & ~n25) - (-n22 + -1)));
            ++n14;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiC(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxB.const_4Vk2OibeHup2Iol ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsK.const_8WQ0jq6jJVcASbn);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrF.const_rkN2Gh1YxnWggnk ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpl.const_yNJyRFEs1fq5ewq);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnU.const_UGCgwlcSYEFdQvZ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxM.const_iJQ6EaTTl699hNT)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm.const_GU2eqKBLJ2JvKJN ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnp.const_gfe1LS2mvJpTCYa)));
            int n10 = -c2 + -1;
            int n11 = n10 + (~n9 + 1 + -1 & ~n10) - (-c2 + -1);
            int n12 = -n9 + -1;
            int n13 = n12 + (~c2 + 1 + -1 & ~n12) - (-n9 + -1);
            stringBuilder.append((char)(n13 + ((-n13 + -1 | ~n11) - ~n11)));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiD(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_xkm3C1mY8oA84iM;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmk.const_QyfrnnnNZ9lL1Ma;
        int n4 = -n2 + -1;
        int n5 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoJ.const_qjwDYvWb0WJzqRW;
        int n6 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwS.const_vKI62fn7DDqYdjq;
        int n7 = -n5 + -1;
        int n8 = (int)((long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))) ^ (long)(n6 + ((-n6 + -1 | ~n5) - ~n5) - (n7 + (n6 & ~n7) - (-n5 + -1))));
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoT.const_QPThEQJDD94VJat ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsu.const_HJ8RIQvJjcoKIOl);
            int n10 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG.const_TjeTI8gXv03HFNH ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpn.const_VsjSwTLr55WyE9X);
            int n11 = -n9 + -1;
            int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
            int n13 = -c2 + -1;
            stringBuilder.append((char)(n12 + ((-n12 + -1 | ~c2) - ~c2) - (n13 + (n12 & ~n13) - (-c2 + -1))));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiE(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoy.const_40bdEjrbTq48PyG;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwB.const_WapgbEDoWB3g5v4;
        int n4 = -n2 + -1;
        int n5 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwG.const_xB4bFTkllw6Fa1o;
        int n6 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwA.const_TQm9iIGgyTklquy;
        int n7 = -n5 + -1;
        int n8 = (int)((long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))) ^ (long)(n6 + ((-n6 + -1 | ~n5) - ~n5) - (n7 + (n6 & ~n7) - (-n5 + -1))));
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlV.const_LJy76yMUxSbLcFj ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrV.const_oGIFLlBoIwrqa1d);
            int n10 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI.const_WJgnIBtU2edDGJt;
            int n11 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpU.const_dtoO1ILLYm4OUBN;
            int n12 = -n10 + -1;
            int n13 = n12 + (~(n11 - 1) + -1 & ~n12) - (-n10 + -1);
            int n14 = -n11 + -1;
            int n15 = n14 + (~(n10 - 1) + -1 & ~n14) - (-n11 + -1);
            int n16 = n15 + ((-n15 + -1 | ~n13) - ~n13);
            int n17 = n16 + ((-n16 + -1 | ~n9) - ~n9);
            int n18 = ~n9 + 1 + -1;
            int n19 = ~(n16 - 1) + -1;
            int n20 = -n17 + -1;
            int n21 = n20 + (n18 + ((-n18 + -1 | ~n19) - ~n19) & ~n20) - (-n17 + -1);
            int n22 = -c2 + -1;
            int n23 = n22 + (~n21 + 1 + -1 & ~n22) - (-c2 + -1);
            int n24 = -n21 + -1;
            int n25 = n24 + (~(c2 - '\u0001') + -1 & ~n24) - (-n21 + -1);
            stringBuilder.append((char)(n25 + ((-n25 + -1 | ~n23) - ~n23)));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiF(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS.const_QiVDi1wun4Dkuqt ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduc.const_r4SaLtOgVOWbFFe);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxQ.const_SS6Yy7AWUasH47N ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdut.const_0GDjwNIMCLttjFP);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtb.const_nh46Baawra2GfUF ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsP.const_9fg1Cdy1w6XDnJb);
            int n10 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpx.const_SFNKlrGUp645GIY;
            int n11 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA.const_iuJo1a79FF4qQbW;
            int n12 = -n10 + -1;
            int n13 = n12 + (~(n11 - 1) + -1 & ~n12) - (-n10 + -1);
            int n14 = -n11 + -1;
            int n15 = n14 + (~n10 + 1 + -1 & ~n14) - (-n11 + -1);
            int n16 = n15 + ((-n15 + -1 | ~n13) - ~n13);
            int n17 = n16 + ((-n16 + -1 | ~n9) - ~n9);
            int n18 = ~n9 + 1 + -1;
            int n19 = ~n16 + 1 + -1;
            int n20 = -n17 + -1;
            int n21 = n20 + (n18 + ((-n18 + -1 | ~n19) - ~n19) & ~n20) - (-n17 + -1);
            int n22 = n21 + ((-n21 + -1 | ~c2) - ~c2);
            int n23 = ~(c2 - '\u0001') + -1;
            int n24 = ~n21 + 1 + -1;
            int n25 = -n22 + -1;
            stringBuilder.append((char)(n25 + (n23 + ((-n23 + -1 | ~n24) - ~n24) & ~n25) - (-n22 + -1)));
            ++n8;
        }
        return stringBuilder.toString();
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiG() {
        return espSpeed;
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiH() {
        return prevEspValue;
    }

    private static double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiI(double d2, double d3, double d4) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbg.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdfD(d2, d3, d4);
    }

    private static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiJ() {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiH();
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiK(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiD(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiL(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiC(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiM(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiB(string);
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiN(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbv.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdiD(string);
    }
}

