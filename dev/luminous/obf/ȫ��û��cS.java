/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap
 *  net.minecraft.class_1011
 *  net.minecraft.class_1011$class_1012
 *  net.minecraft.class_1043
 *  net.minecraft.class_1044
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  org.lwjgl.system.MemoryUtil
 */
package dev.luminous.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.luminous.asm.o;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoV;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdon;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdop;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdov;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqt;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdra;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdry;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdss;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdto;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduP;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdub;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdul;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdun;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvK;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxR;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxq;
import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.WritableRaster;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Objects;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.lwjgl.system.MemoryUtil;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcS {
    final char fromIncl;
    final char toExcl;
    final Font font;
    Font secondFont;
    final class_2960 bindToTexture;
    final int pixelPadding;
    private final Char2ObjectArrayMap<\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcR> glyphs = new Char2ObjectArrayMap();
    int width;
    int height;
    boolean generated;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcS(char from, char to, Font font, class_2960 identifier, int padding) {
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr.const_JR9dW546Sjtxjrd ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoq.const_YILkrZ4ErdLtzvG);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy.const_2y4iXeGqnQ17PTG;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwW.const_yd5zF09I5tpWalJ;
        int n5 = -n3 + -1;
        int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
        int n7 = -n4 + -1;
        int n8 = n7 + (~n3 + 1 + -1 & ~n7) - (-n4 + -1);
        int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
        int n10 = -n2 + -1;
        this.generated = n9 + ((-n9 + -1 | ~n2) - ~n2) - (n10 + (n9 & ~n10) - (-n2 + -1));
        this.fromIncl = from;
        this.toExcl = to;
        this.font = font;
        this.bindToTexture = identifier;
        this.pixelPadding = padding;
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcS(char from, char to, Font font, Font secondFont, class_2960 identifier, int padding) {
        this(from, to, font, identifier, padding);
        this.secondFont = secondFont;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAq(class_2960 i2, BufferedImage bi) {
        try {
            int ow = bi.getWidth();
            int oh = bi.getHeight();
            int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT.const_wOdNfd1aNebSIQr ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdon.const_TW6WzJWR1qgeeOg);
            int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC.const_xty4YLVWL1YYgwG;
            int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxR.const_nYy6KnVWpGITD3A;
            int n5 = -n3 + -1;
            int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
            int n7 = -n4 + -1;
            int n8 = n7 + (~n3 + 1 + -1 & ~n7) - (-n4 + -1);
            int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
            int n10 = n9 + ((-n9 + -1 | ~n2) - ~n2);
            int n11 = ~n2 + 1 + -1;
            int n12 = ~n9 + 1 + -1;
            int n13 = -n10 + -1;
            class_1011 image = new class_1011(class_1011.class_1012.field_4997, ow, oh, n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1));
            long ptr = ((o)image).getPointer();
            IntBuffer backingBuffer = MemoryUtil.memIntBuffer((long)ptr, (int)(image.method_4307() * image.method_4323()));
            int n14 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrd.const_FtIuJ4tgF9ZHSDQ;
            int n15 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwQ.const_ULZKbBMTYvv5Ito;
            int n16 = n15 + ((-n15 + -1 | ~n14) - ~n14);
            int n17 = ~n14 + 1 + -1;
            int n18 = ~n15 + 1 + -1;
            int n19 = -n16 + -1;
            int n20 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduH.const_j7jz2cjOTAA9Ib2;
            int n21 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf.const_Q9Y4QZAnd1CVf1v;
            int n22 = -n20 + -1;
            int off = (int)((long)(n19 + (n17 + ((-n17 + -1 | ~n18) - ~n18) & ~n19) - (-n16 + -1)) ^ (long)(n21 + ((-n21 + -1 | ~n20) - ~n20) - (n22 + (n21 & ~n22) - (-n20 + -1))));
            WritableRaster _ra = bi.getRaster();
            ColorModel _cm = bi.getColorModel();
            int nbands = _ra.getNumBands();
            int dataType = _ra.getDataBuffer().getDataType();
            Object[] _d = switch (dataType) {
                case 0 -> new byte[nbands];
                case 1 -> (Object[])new short[nbands];
                case 3 -> (Object[])new int[nbands];
                case 4 -> (Object[])new float[nbands];
                case 5 -> (Object[])new double[nbands];
                default -> throw new IllegalArgumentException("Unknown data buffer type: " + dataType);
            };
            int n23 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpI.const_4VLb1GDYE1vzBVD;
            int n24 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnP.const_HcJoQvZVVartJ4z;
            int n25 = -n23 + -1;
            int n26 = n25 + (~(n24 - 1) + -1 & ~n25) - (-n23 + -1);
            int n27 = -n24 + -1;
            int n28 = n27 + (~n23 + 1 + -1 & ~n27) - (-n24 + -1);
            int n29 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc.const_12D4Y1jUsDoncAA;
            int n30 = -((int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqt.const_fd5bLwn4srTBu7d) + -1;
            for (int y2 = (int)((long)((v390266) + ((-(v390266) + -1 | (v390233) ^ 0xFFFFFFFF) - ((v390233) ^ 0xFFFFFFFF))) ^ (long)((v390290) + ((-(v390290) + -1 | (v390289) ^ 0xFFFFFFFF) - ((v390289) ^ 0xFFFFFFFF)) - ((v390326) + ((v390290) & ((v390326) ^ 0xFFFFFFFF)) - (-(v390289) + -1)))); y2 < oh; ++y2) {
                int n31 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnS.const_JSmQatIktMDwJ7W ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpB.const_BfOIGYCFPi9ii3Q);
                int n32 = -((int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnK.const_08BU1iejEr6t7XT ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqK.const_wYJeOwitiQW1h0s)) + -1;
                for (int x2 = (v390355) + ((-(v390355) + -1 | (v390349) ^ 0xFFFFFFFF) - ((v390349) ^ 0xFFFFFFFF)) - ((v390391) + ((v390355) & ((v390391) ^ 0xFFFFFFFF)) - (-(v390349) + -1)); x2 < ow; ++x2) {
                    _ra.getDataElements(x2, y2, _d);
                    int a2 = _cm.getAlpha(_d);
                    int r2 = _cm.getRed(_d);
                    int g2 = _cm.getGreen(_d);
                    int b2 = _cm.getBlue(_d);
                    int n33 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb.const_fYhAQlWJbuTq3bn ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoV.const_BNITblljyByG7vr);
                    int n34 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq.const_Q9ldtTBW5kadbwC ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu.const_3DYyV7rVZGNguBa);
                    int n35 = n34 + ((-n34 + -1 | ~n33) - ~n33);
                    int n36 = ~(n33 - 1) + -1;
                    int n37 = ~(n34 - 1) + -1;
                    int n38 = -n35 + -1;
                    int n39 = b2 << n38 + (n36 + ((-n36 + -1 | ~n37) - ~n37) & ~n38) - (-n35 + -1);
                    int n40 = a2 << (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvO.const_qVTEXSjtGa9QXXy ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsz.const_2oOArVVQeiKArWe)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsT.const_y97jqVrbzawe9er ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtI.const_hFtmsg1WSFBivOe)));
                    int n41 = -n40 + -1;
                    int n42 = g2 << (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwi.const_yRjVqwOwUGoAaNG ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnj.const_qYCNpS9cj4aqYlY)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrh.const_PWITGqQvlL2djt7 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduR.const_Bq4ODsJHOe94q0b)));
                    int n43 = n39 + (n41 + (~(n39 - 1) + -1 & ~n41) - (-n40 + -1));
                    int n44 = -n43 + -1;
                    int n45 = r2;
                    int n46 = n42 + (n44 + (~n42 + 1 + -1 & ~n44) - (-n43 + -1));
                    int n47 = -n46 + -1;
                    int abgr = n45 + (n47 + (~(n45 - 1) + -1 & ~n47) - (-n46 + -1));
                    backingBuffer.put(abgr);
                }
            }
            class_1043 tex = new class_1043(image);
            tex.method_4524();
            if (RenderSystem.isOnRenderThread()) {
                class_310.method_1551().method_1531().method_4616(i2, (class_1044)tex);
            } else {
                RenderSystem.recordRenderCall(() -> class_310.method_1551().method_1531().method_4616(i2, (class_1044)tex));
            }
        }
        catch (Throwable e2) {
            e2.printStackTrace();
        }
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcR \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAr(char c2) {
        if (!this.generated) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAv();
        }
        return (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcR)this.glyphs.get(c2);
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAs() {
        class_310.method_1551().method_1531().method_4615(this.bindToTexture);
        this.glyphs.clear();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtl.const_lVEuQded10rGlYE;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg.const_qDTiE2qWi6fcGyo;
        int n4 = -n2 + -1;
        this.width = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom.const_xv7YBMNKPrSQ239 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsM.const_AHLFr76ZnVM0bl7)) ^ (long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))));
        int n5 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxm.const_9oySv7LCJXjwmGq;
        int n6 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoU.const_669SGUI0mVYroWl;
        int n7 = n6 + ((-n6 + -1 | ~n5) - ~n5);
        int n8 = ~(n5 - 1) + -1;
        int n9 = ~n6 + 1 + -1;
        int n10 = -n7 + -1;
        this.height = (int)((long)(n10 + (n8 + ((-n8 + -1 | ~n9) - ~n9) & ~n10) - (-n7 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwv.const_wLYZoQgt5sLF6w1 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvT.const_XJgQoAMdi1XOfbl)));
        int n11 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqg.const_givFG3n2cG4XayI;
        int n12 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoX.const_DLvvUuieQnE2N7A;
        int n13 = -n11 + -1;
        int n14 = n13 + (~(n12 - 1) + -1 & ~n13) - (-n11 + -1);
        int n15 = -n12 + -1;
        int n16 = n15 + (~n11 + 1 + -1 & ~n15) - (-n12 + -1);
        int n17 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpu.const_FK4NtioKIOgiMWo;
        int n18 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduO.const_rnqXNlKGc5JRTQv;
        int n19 = -n17 + -1;
        int n20 = n19 + (~n18 + 1 + -1 & ~n19) - (-n17 + -1);
        int n21 = -n18 + -1;
        int n22 = n21 + (~(n17 - 1) + -1 & ~n21) - (-n18 + -1);
        this.generated = (int)((long)(n16 + ((-n16 + -1 | ~n14) - ~n14)) ^ (long)(n22 + ((-n22 + -1 | ~n20) - ~n20)));
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAt(char c2) {
        int n2;
        if (c2 >= this.fromIncl && c2 < this.toExcl) {
            int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrD.const_20HyS9AYDLx4NgZ;
            int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlU.const_qJAaNtwktOauRDD;
            int n5 = -n3 + -1;
            int n6 = n5 + (~n4 + 1 + -1 & ~n5) - (-n3 + -1);
            int n7 = -n4 + -1;
            int n8 = n7 + (~n3 + 1 + -1 & ~n7) - (-n4 + -1);
            n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlX.const_f2DZ9ndteD1wdaq ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduP.const_9D0jtRn5WzEre1j)) ^ (long)(n8 + ((-n8 + -1 | ~n6) - ~n6)));
        } else {
            int n9 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwJ.const_If7QimCOnjXWlln ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduJ.const_NB81TStJU4OwIQE);
            int n10 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdst.const_FXqAQs4OY6f2nFU;
            int n11 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrb.const_YcFLVQvDWOGrIkW;
            int n12 = -n10 + -1;
            int n13 = n11 + ((-n11 + -1 | ~n10) - ~n10) - (n12 + (n11 & ~n12) - (-n10 + -1));
            int n14 = n13 + ((-n13 + -1 | ~n9) - ~n9);
            int n15 = ~(n9 - 1) + -1;
            int n16 = ~n13 + 1 + -1;
            int n17 = -n14 + -1;
            n2 = n17 + (n15 + ((-n15 + -1 | ~n16) - ~n16) & ~n17) - (-n14 + -1);
        }
        return n2 != 0;
    }

    private Font \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAu(char c2) {
        if (this.font.canDisplay(c2)) {
            return this.font;
        }
        return Objects.requireNonNullElse(this.secondFont, this.font);
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAv() {
        if (this.generated) {
            return;
        }
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvC.const_Q4HrV6bW1bfYB5l;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdto.const_BQmyfdFkjPSktNi;
        int n4 = -n2 + -1;
        int n5 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwN.const_3AoOF1gdLrRrKNP;
        int n6 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqt.const_dNUgiOgOsJtvyj7;
        int n7 = n6 + ((-n6 + -1 | ~n5) - ~n5);
        int n8 = ~n5 + 1 + -1;
        int n9 = ~n6 + 1 + -1;
        int n10 = -n7 + -1;
        int range = this.toExcl - this.fromIncl - (int)((long)(n3 + ((-n3 + -1 | ~n2) - ~n2) - (n4 + (n3 & ~n4) - (-n2 + -1))) ^ (long)(n10 + (n8 + ((-n8 + -1 | ~n9) - ~n9) & ~n10) - (-n7 + -1)));
        int charsVert = (int)(Math.ceil(Math.sqrt(range)) * Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrw.const_JJbq1bwrcFgd7Ym ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduu.const_x4vNQEIByo4WQGw ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvp.const_dCiDq7TEaNs0bd7 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqH.const_jjGiDCU8W11BAS3)));
        this.glyphs.clear();
        int n11 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduk.const_KQlb80iPtzAiao9 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqC.const_BfgO5jLNh2L4gbF);
        int n12 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlT.const_g72WLrEajw93x2l;
        int n13 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwX.const_GXKYI2OiOlAonen;
        int n14 = n13 + ((-n13 + -1 | ~n12) - ~n12);
        int n15 = ~(n12 - 1) + -1;
        int n16 = ~(n13 - 1) + -1;
        int n17 = -n14 + -1;
        int n18 = n17 + (n15 + ((-n15 + -1 | ~n16) - ~n16) & ~n17) - (-n14 + -1);
        int n19 = -n11 + -1;
        int generatedChars = n18 + ((-n18 + -1 | ~n11) - ~n11) - (n19 + (n18 & ~n19) - (-n11 + -1));
        int n20 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtq.const_nY43aCLa6letOV9;
        int n21 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf.const_zIAnNO7XavItazK;
        int n22 = n21 + ((-n21 + -1 | ~n20) - ~n20);
        int n23 = ~(n20 - 1) + -1;
        int n24 = ~(n21 - 1) + -1;
        int n25 = -n22 + -1;
        int charNX = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC.const_0FrZFJaHo0rgbGl ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrU.const_FyVKhYL6bogWG7s)) ^ (long)(n25 + (n23 + ((-n23 + -1 | ~n24) - ~n24) & ~n25) - (-n22 + -1)));
        int maxX = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduG.const_g9gx5SLeuLBQnqZ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduv.const_tFUJWoNOy11tyba)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrr.const_2ArgjA2v6T7JWet ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpL.const_rj2jwwdEY2eGcOo)));
        int n26 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvw.const_vii7niI673D3VNc;
        int n27 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk.const_AMmh4yv1gI22zDt;
        int n28 = n27 + ((-n27 + -1 | ~n26) - ~n26);
        int n29 = ~(n26 - 1) + -1;
        int n30 = ~(n27 - 1) + -1;
        int n31 = -n28 + -1;
        int n32 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdub.const_baV8ovINJNrGmls;
        int n33 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc.const_rUaV7yVavzIf1Ya;
        int n34 = -n32 + -1;
        int maxY = (int)((long)(n31 + (n29 + ((-n29 + -1 | ~n30) - ~n30) & ~n31) - (-n28 + -1)) ^ (long)(n33 + ((-n33 + -1 | ~n32) - ~n32) - (n34 + (n33 & ~n34) - (-n32 + -1))));
        int n35 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdun.const_azJJasCni3FVv5d ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsU.const_iIFl6zpsX2TZ9nt);
        int n36 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpy.const_ta5Abj6AQeNFOw0;
        int n37 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb.const_SIkyWdRLdxE30CL;
        int n38 = -n36 + -1;
        int n39 = n37 + ((-n37 + -1 | ~n36) - ~n36) - (n38 + (n37 & ~n38) - (-n36 + -1));
        int n40 = -n35 + -1;
        int currentX = n39 + ((-n39 + -1 | ~n35) - ~n35) - (n40 + (n39 & ~n40) - (-n35 + -1));
        int n41 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxD.const_Jr6swxwTW9rVqNF ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqS.const_LuAa2Js56d9SJeu);
        int n42 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI.const_7aMze1ksVwR5FgX ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlL.const_bFrniYXnJTOZ6v4);
        int n43 = n42 + ((-n42 + -1 | ~n41) - ~n41);
        int n44 = ~n41 + 1 + -1;
        int n45 = ~(n42 - 1) + -1;
        int n46 = -n43 + -1;
        int currentY = n46 + (n44 + ((-n44 + -1 | ~n45) - ~n45) & ~n46) - (-n43 + -1);
        int n47 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtn.const_2r3Vvl0Zs4wSqAj ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduT.const_sOVfoTvM0ThBLHJ);
        int n48 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxG.const_vj9yreEZLyOKmWV ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqL.const_IjpGe2jBc7SD5YJ);
        int n49 = -n47 + -1;
        int currentRowMaxY = n48 + ((-n48 + -1 | ~n47) - ~n47) - (n49 + (n48 & ~n49) - (-n47 + -1));
        ArrayList<\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcR> glyphs1 = new ArrayList<\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcR>();
        AffineTransform af2 = new AffineTransform();
        int n50 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwM.const_dQYNlgy6dBgdr6L ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrH.const_zeLlA4rD76V2dbK);
        int n51 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdux.const_8NpI9seGWGBCVvR;
        int n52 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnH.const_YQoFV1BuTtHPwGc;
        int n53 = -n51 + -1;
        int n54 = n53 + (~(n52 - 1) + -1 & ~n53) - (-n51 + -1);
        int n55 = -n52 + -1;
        int n56 = n55 + (~(n51 - 1) + -1 & ~n55) - (-n52 + -1);
        int n57 = n56 + ((-n56 + -1 | ~n54) - ~n54);
        int n58 = -n50 + -1;
        int n59 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnV.const_L4dhOHQnsO8vPdS;
        int n60 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG.const_rI0VArtmJqs6gka;
        int n61 = n60 + ((-n60 + -1 | ~n59) - ~n59);
        int n62 = ~n59 + 1 + -1;
        int n63 = ~n60 + 1 + -1;
        int n64 = -n61 + -1;
        int n65 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvK.const_Ga7euSBdSi8w7LC;
        int n66 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpZ.const_Bw8wlGdooObl229;
        int n67 = n66 + ((-n66 + -1 | ~n65) - ~n65);
        int n68 = ~(n65 - 1) + -1;
        int n69 = ~(n66 - 1) + -1;
        int n70 = -n67 + -1;
        FontRenderContext frc = new FontRenderContext(af2, n57 + ((-n57 + -1 | ~n50) - ~n50) - (n58 + (n57 & ~n58) - (-n50 + -1)), (boolean)((long)(n64 + (n62 + ((-n62 + -1 | ~n63) - ~n63) & ~n64) - (-n61 + -1)) ^ (long)(n70 + (n68 + ((-n68 + -1 | ~n69) - ~n69) & ~n70) - (-n67 + -1))));
        while (generatedChars <= range) {
            char currentChar = (char)(this.fromIncl + generatedChars);
            Font font = this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAu(currentChar);
            Rectangle2D stringBounds = font.getStringBounds(String.valueOf(currentChar), frc);
            int width = (int)Math.ceil(stringBounds.getWidth());
            int height = (int)Math.ceil(stringBounds.getHeight());
            ++generatedChars;
            maxX = Math.max(maxX, currentX + width);
            maxY = Math.max(maxY, currentY + height);
            if (charNX >= charsVert) {
                int n71 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnq.const_WnYMnQ7FG1OgGLl;
                int n72 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvG.const_lXYAUvILymNLYqL;
                int n73 = -n71 + -1;
                int n74 = n73 + (~n72 + 1 + -1 & ~n73) - (-n71 + -1);
                int n75 = -n72 + -1;
                int n76 = n75 + (~(n71 - 1) + -1 & ~n75) - (-n72 + -1);
                currentX = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdov.const_1i0FkfwciooZTGt ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtm.const_bGahNVSccy1QW1s)) ^ (long)(n76 + ((-n76 + -1 | ~n74) - ~n74)));
                currentY += currentRowMaxY + this.pixelPadding;
                charNX = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwO.const_wrF9evs4hNIG4kv ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrA.const_XlOlzy4eHLI5YaG)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrk.const_ajCrUOIfYk6VkaW ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru.const_br5YTDeAI3WjTq7)));
                int n77 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlL.const_pBzuojynmRwlaJs;
                int n78 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdss.const_oRFCeZwVS1FfSDm;
                int n79 = n78 + ((-n78 + -1 | ~n77) - ~n77);
                int n80 = ~(n77 - 1) + -1;
                int n81 = ~n78 + 1 + -1;
                int n82 = -n79 + -1;
                currentRowMaxY = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwz.const_R9yose1n9jiFaMg ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduM.const_lfBivA6R6w2SDID)) ^ (long)(n82 + (n80 + ((-n80 + -1 | ~n81) - ~n81) & ~n82) - (-n79 + -1)));
            }
            currentRowMaxY = Math.max(currentRowMaxY, height);
            glyphs1.add(new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcR(currentX, currentY, width, height, currentChar, this));
            currentX += width + this.pixelPadding;
            ++charNX;
        }
        int n83 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpm.const_dBd1i5HtbTikQyh ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoS.const_7n39D7xdkf7gpOn);
        int n84 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnz.const_6YDBRk9W9FnvmbU;
        int n85 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtG.const_B7JLTgL9Nlldjw2;
        int n86 = -n84 + -1;
        int n87 = n85 + ((-n85 + -1 | ~n84) - ~n84) - (n86 + (n85 & ~n86) - (-n84 + -1));
        int n88 = n87 + ((-n87 + -1 | ~n83) - ~n83);
        int n89 = ~(n83 - 1) + -1;
        int n90 = ~n87 + 1 + -1;
        int n91 = -n88 + -1;
        int n92 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvS.const_2l2tUTLncSnBrIY ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdul.const_TWQpa4aJS68nSll);
        int n93 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtq.const_irWBHi3QSicqFXY;
        int n94 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtj.const_572Cuybj4w5rnAQ;
        int n95 = n94 + ((-n94 + -1 | ~n93) - ~n93);
        int n96 = ~n93 + 1 + -1;
        int n97 = ~n94 + 1 + -1;
        int n98 = -n95 + -1;
        int n99 = n98 + (n96 + ((-n96 + -1 | ~n97) - ~n97) & ~n98) - (-n95 + -1);
        int n100 = n99 + ((-n99 + -1 | ~n92) - ~n92);
        int n101 = ~(n92 - 1) + -1;
        int n102 = ~(n99 - 1) + -1;
        int n103 = -n100 + -1;
        int n104 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvb.const_s2ANQzHDfw0PtxD ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdpy.const_8ikp6QMSjC4YToy);
        int n105 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtb.const_MFu7jqwrNAW9oAD;
        int n106 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrQ.const_F1kOQy82adykBTa;
        int n107 = -n105 + -1;
        int n108 = n106 + ((-n106 + -1 | ~n105) - ~n105) - (n107 + (n106 & ~n107) - (-n105 + -1));
        int n109 = -n104 + -1;
        BufferedImage bi = new BufferedImage(Math.max(maxX + this.pixelPadding, n91 + (n89 + ((-n89 + -1 | ~n90) - ~n90) & ~n91) - (-n88 + -1)), Math.max(maxY + this.pixelPadding, n103 + (n101 + ((-n101 + -1 | ~n102) - ~n102) & ~n103) - (-n100 + -1)), n108 + ((-n108 + -1 | ~n104) - ~n104) - (n109 + (n108 & ~n109) - (-n104 + -1)));
        this.width = bi.getWidth();
        this.height = bi.getHeight();
        Graphics2D g2d = bi.createGraphics();
        int n110 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoP.const_SJqx9M2Wso2r6Qn ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxZ.const_ifrAIu6yTinwl9B);
        int n111 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqo.const_LbAP2WRhcVFK8EC;
        int n112 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtP.const_QDJdtbBbX0CIj6l;
        int n113 = -n111 + -1;
        int n114 = n112 + ((-n112 + -1 | ~n111) - ~n111) - (n113 + (n112 & ~n113) - (-n111 + -1));
        int n115 = n114 + ((-n114 + -1 | ~n110) - ~n110);
        int n116 = ~(n110 - 1) + -1;
        int n117 = ~(n114 - 1) + -1;
        int n118 = -n115 + -1;
        int n119 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD.const_lFBv3Vvdo9YZSHY ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoZ.const_46iqtiHs5VlQvNG);
        int n120 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvo.const_27FtJvsikRNlqL1;
        int n121 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtv.const_JCBVe8ufK6yQCXT;
        int n122 = n121 + ((-n121 + -1 | ~n120) - ~n120);
        int n123 = ~n120 + 1 + -1;
        int n124 = ~n121 + 1 + -1;
        int n125 = -n122 + -1;
        int n126 = n125 + (n123 + ((-n123 + -1 | ~n124) - ~n124) & ~n125) - (-n122 + -1);
        int n127 = -n119 + -1;
        int n128 = n127 + (~n126 + 1 + -1 & ~n127) - (-n119 + -1);
        int n129 = -n126 + -1;
        int n130 = n129 + (~(n119 - 1) + -1 & ~n129) - (-n126 + -1);
        int n131 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxe.const_DnXts84cOyqjlnu;
        int n132 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxq.const_zLkzOyy2l4YpdL6;
        int n133 = -n131 + -1;
        int n134 = n133 + (~n132 + 1 + -1 & ~n133) - (-n131 + -1);
        int n135 = -n132 + -1;
        int n136 = n135 + (~n131 + 1 + -1 & ~n135) - (-n132 + -1);
        g2d.setColor(new Color(n118 + (n116 + ((-n116 + -1 | ~n117) - ~n117) & ~n118) - (-n115 + -1), (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwd.const_aw1lig2wqHIJv4B ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmE.const_rtggwOr4QkVn2gA)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxd.const_3Dg5CDqu1rMKOM1 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrD.const_qzhFwaJUsYd1OJL))), n130 + ((-n130 + -1 | ~n128) - ~n128), (int)((long)(n136 + ((-n136 + -1 | ~n134) - ~n134)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwe.const_h6gr82a3NIaDNAa ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoz.const_7oxX2eHIOvJ5eDn)))));
        int n137 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY.const_loIxg4S14bre6WS ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsG.const_o6lGeVoEydiFZ4I);
        int n138 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmV.const_TPb8NqDenDaJG6k;
        int n139 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmo.const_TsdY5JtFnUC4BNY;
        int n140 = -n138 + -1;
        int n141 = n140 + (~(n139 - 1) + -1 & ~n140) - (-n138 + -1);
        int n142 = -n139 + -1;
        int n143 = n142 + (~n138 + 1 + -1 & ~n142) - (-n139 + -1);
        int n144 = n143 + ((-n143 + -1 | ~n141) - ~n141);
        int n145 = n144 + ((-n144 + -1 | ~n137) - ~n137);
        int n146 = ~n137 + 1 + -1;
        int n147 = ~(n144 - 1) + -1;
        int n148 = -n145 + -1;
        int n149 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxB.const_WAMQDjTlBoTWGZb ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsL.const_4hNpWqa9UW2qyph);
        int n150 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdry.const_js4tBpcG9BeNGrr;
        int n151 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnl.const_SVLQi4BUWiw4Jni;
        int n152 = -n150 + -1;
        int n153 = n152 + (~(n151 - 1) + -1 & ~n152) - (-n150 + -1);
        int n154 = -n151 + -1;
        int n155 = n154 + (~n150 + 1 + -1 & ~n154) - (-n151 + -1);
        int n156 = n155 + ((-n155 + -1 | ~n153) - ~n153);
        int n157 = -n149 + -1;
        g2d.fillRect(n148 + (n146 + ((-n146 + -1 | ~n147) - ~n147) & ~n148) - (-n145 + -1), n156 + ((-n156 + -1 | ~n149) - ~n149) - (n157 + (n156 & ~n157) - (-n149 + -1)), this.width, this.height);
        g2d.setColor(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcS.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAx());
        g2d.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        for (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcR glyph : glyphs1) {
            g2d.setFont(this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAu(glyph.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAo()));
            FontMetrics fontMetrics = g2d.getFontMetrics();
            g2d.drawString(String.valueOf(glyph.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAo()), glyph.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAk(), glyph.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAl() + fontMetrics.getAscent());
            this.glyphs.put(glyph.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAo(), (Object)glyph);
        }
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcS.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAq(this.bindToTexture, bi);
        int n158 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpA.const_uPMbBr8sVRvObJC ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvU.const_dFE4vAO1JUu5Bdr);
        int n159 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdop.const_CTQHaWJ2rAQCki2;
        int n160 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdra.const_2LhFb3ofTemB1PU;
        int n161 = n160 + ((-n160 + -1 | ~n159) - ~n159);
        int n162 = ~n159 + 1 + -1;
        int n163 = ~n160 + 1 + -1;
        int n164 = -n161 + -1;
        int n165 = n164 + (n162 + ((-n162 + -1 | ~n163) - ~n163) & ~n164) - (-n161 + -1);
        int n166 = -n158 + -1;
        int n167 = n166 + (~(n165 - 1) + -1 & ~n166) - (-n158 + -1);
        int n168 = -n165 + -1;
        int n169 = n168 + (~(n158 - 1) + -1 & ~n168) - (-n165 + -1);
        this.generated = n169 + ((-n169 + -1 | ~n167) - ~n167);
    }

    public static Color \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAx() {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcS.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAy();
    }

    public static Color \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdAy() {
        return Color.WHITE;
    }
}

