/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1109
 *  net.minecraft.class_1113
 *  net.minecraft.class_332
 *  net.minecraft.class_3417
 *  net.minecraft.class_6880
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffddw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtW;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_332;
import net.minecraft.class_3417;
import net.minecraft.class_6880;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcm {
    public static class_332 context;
    protected float x;
    protected float y;
    protected int width;
    protected int height;
    private boolean hidden;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU(String name) {
        super(name);
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBr(float x2, float y2) {
        this.x = x2;
        this.y = y2;
    }

    public static void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBs() {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBN(\u022b\ufffd\ufffd\u00fb\ufffd\ufffddw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJX().sound)) {
            mc.method_1483().method_4873((class_1113)class_1109.method_47978((class_6880)class_3417.field_15015, (float)\u022b\ufffd\ufffd\u00fb\ufffd\ufffddw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJX().soundPitch.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyb()));
        }
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBt(class_332 context, int mouseX, int mouseY, float partialTicks) {
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBu(int mouseX, int mouseY, int mouseButton) {
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBv(int mouseX, int mouseY, int releaseButton) {
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBw() {
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBx(char typedChar, int keyCode) {
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBy(int key) {
    }

    public float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBz() {
        return this.x;
    }

    public float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBA() {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBL(this);
    }

    public int \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBB() {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBM(this);
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBC(int width) {
        this.width = width;
    }

    public int \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBD() {
        return this.height;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBE(int height) {
        this.height = height;
    }

    public boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBF() {
        return this.hidden;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBG(boolean hidden) {
        this.hidden = hidden;
    }

    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBH(String text, double x2, double y2, Color color) {
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBI(text, x2, y2, color.hashCode());
    }

    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBI(String text, double x2, double y2, int color) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJX().font.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbU.ui.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdzv(context.method_51448(), text, (double)((int)x2), (double)((int)y2), color, \u022b\ufffd\ufffd\u00fb\ufffd\ufffddw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJX().shadow.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr());
        } else {
            context.method_51433(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU.mc.field_1772, text, (int)x2, (int)y2, color, \u022b\ufffd\ufffd\u00fb\ufffd\ufffddw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJX().shadow.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr());
        }
    }

    protected int \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBJ() {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJX().font.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            return (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbU.ui.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdzH();
        }
        Objects.requireNonNull(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU.mc.field_1772);
        return (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl.const_5rwXdpnToe56v1j ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpU.const_v2G12XjMYCrQaez)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnC.const_JGVaVSqhLkYSGzV ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtW.const_sQZeNwg0OjMVHPo)));
    }

    protected int \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBK(String s2) {
        if (\u022b\ufffd\ufffd\u00fb\ufffd\ufffddw.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdJX().font.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr()) {
            return (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbU.ui.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdzE(s2);
        }
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU.mc.field_1772.method_1727(s2);
    }

    public static float \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBL(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU2.y;
    }

    public static int \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBM(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcU2.width;
    }

    private static boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdBN(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdif \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdif2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbxr();
    }
}

