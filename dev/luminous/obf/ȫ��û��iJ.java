/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.logging.LogUtils
 *  net.minecraft.class_279
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_5912
 */
package dev.luminous.obf;

import com.google.common.base.Preconditions;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import dev.luminous.asm.r;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdil;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdim;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdip;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdny;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdop;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdty;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduc;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdum;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvB;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvm;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxs;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.class_279;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5912;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiI<class_279>
implements \u022b\ufffd\ufffd\u00fb\ufffd\ufffdim {
    private final Consumer<\u022b\ufffd\ufffd\u00fb\ufffd\ufffdim> initCallback;
    private final Map<String, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiA> managedTargets;
    private final Map<String, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiD> managedSamplers = new HashMap<String, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiD>();

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ(class_2960 location, Consumer<\u022b\ufffd\ufffd\u00fb\ufffd\ufffdim> initCallback) {
        super(location);
        this.initCallback = initCallback;
        this.managedTargets = new HashMap<String, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiA>();
    }

    @Override
    public class_279 getShaderEffect() {
        return this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzP();
    }

    protected class_279 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzN(class_5912 resourceFactory, class_310 mc, class_2960 location) throws IOException {
        return new class_279(mc.method_1531(), (class_5912)mc.method_1478(), mc.method_1522(), location);
    }

    @Override
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzv(int windowWidth, int windowHeight) {
        Preconditions.checkNotNull((Object)((class_279)this.shader));
        ((class_279)this.shader).method_1259(windowWidth, windowHeight);
        for (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiF uniform : this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzp()) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzO(uniform, (class_279)this.shader);
        }
        for (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiA buf : this.managedTargets.values()) {
            buf.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyB((class_279)this.shader);
        }
        this.initCallback.accept(this);
    }

    @Override
    public void render(float tickDelta) {
        class_279 sg = this.getShaderEffect();
        if (sg != null) {
            RenderSystem.disableBlend();
            RenderSystem.disableDepthTest();
            RenderSystem.resetTextureMatrix();
            sg.method_1258(tickDelta);
            int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpT.const_7rGAjkfOst9ldiI ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnr.const_kylh2ITglJ4peyr);
            int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpM.const_A6oh3FzjQqBIPTe;
            int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmY.const_yhpytoqdlr8BYan;
            int n5 = -n3 + -1;
            int n6 = n5 + (~(n4 - 1) + -1 & ~n5) - (-n3 + -1);
            int n7 = -n4 + -1;
            int n8 = n7 + (~n3 + 1 + -1 & ~n7) - (-n4 + -1);
            int n9 = n8 + ((-n8 + -1 | ~n6) - ~n6);
            int n10 = -n2 + -1;
            class_310.method_1551().method_1522().method_1235(n9 + ((-n9 + -1 | ~n2) - ~n2) - (n10 + (n9 & ~n10) - (-n2 + -1)));
            RenderSystem.disableBlend();
            int n11 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvF.const_WZEQW1c4DVUjtDs ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdwN.const_5GWrQxuYJntT91L);
            int n12 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvB.const_kqPdJjJUDHrFL5I ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqD.const_U1VrtBudIFHnOy9);
            int n13 = -n11 + -1;
            int n14 = n13 + (~n12 + 1 + -1 & ~n13) - (-n11 + -1);
            int n15 = -n12 + -1;
            int n16 = n15 + (~(n11 - 1) + -1 & ~n15) - (-n12 + -1);
            int n17 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta.const_cOubV79igyaJt0r;
            int n18 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdop.const_Jwps9aRmSN3ik8P;
            int n19 = n18 + ((-n18 + -1 | ~n17) - ~n17);
            int n20 = ~(n17 - 1) + -1;
            int n21 = ~(n18 - 1) + -1;
            int n22 = -n19 + -1;
            int n23 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoe.const_JEpoeWtQBD77Kcy;
            int n24 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsc.const_brY07cNoIVEc4NF;
            int n25 = -n23 + -1;
            int n26 = n25 + (~n24 + 1 + -1 & ~n25) - (-n23 + -1);
            int n27 = -n24 + -1;
            int n28 = n27 + (~(n23 - 1) + -1 & ~n27) - (-n24 + -1);
            RenderSystem.blendFunc((int)(n16 + ((-n16 + -1 | ~n14) - ~n14)), (int)((int)((long)(n22 + (n20 + ((-n20 + -1 | ~n21) - ~n21) & ~n22) - (-n19 + -1)) ^ (long)(n28 + ((-n28 + -1 | ~n26) - ~n26)))));
            RenderSystem.enableDepthTest();
        }
    }

    @Override
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdil getTarget(String name) {
        return this.managedTargets.computeIfAbsent(name, n2 -> {
            \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiA ret = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiA((String)n2);
            if (this.shader != null) {
                ret.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyB((class_279)this.shader);
            }
            return ret;
        });
    }

    @Override
    public void setUniformValue(String uniformName, int value) {
        this.findUniform1i(uniformName).set(value);
    }

    @Override
    public void setUniformValue(String uniformName, float value) {
        this.findUniform1f(uniformName).set(value);
    }

    @Override
    public void setUniformValue(String uniformName, float value0, float value1) {
        this.findUniform2f(uniformName).set(value0, value1);
    }

    @Override
    public void setUniformValue(String uniformName, float value0, float value1, float value2) {
        this.findUniform3f(uniformName).set(value0, value1, value2);
    }

    @Override
    public void setUniformValue(String uniformName, float value0, float value1, float value2, float value3) {
        this.findUniform4f(uniformName).set(value0, value1, value2, value3);
    }

    @Override
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdip findSampler(String samplerName) {
        return this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzu(this.managedSamplers, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiD::new, samplerName, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzT(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzU(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzV(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtX.const_DztogwAuD1UbBQA))))));
    }

    protected boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzO(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiF uniform, class_279 shader) {
        return uniform.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyT(((r)shader).getPasses());
    }

    @Override
    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzl(IOException e2) {
        LogUtils.getLogger().error(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzR(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzS(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzT(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzU(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzW(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj.const_uILlgutamlLStm3))))), (Object)this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzt(), (Object)e2);
    }

    private class_279 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzP() {
        if (!this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzr() && !this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzs()) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzk((class_5912)class_310.method_1551().method_1478());
        }
        return (class_279)this.shader;
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzR(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdop.const_POByFziLHP7b9Je ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsn.const_0BvPPx4Xdxoo1Qj);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqr.const_pkWrMyjieWctwq5 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpa.const_kVBWdu3iQjYLVX8);
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~(n2 - 1) + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnS.const_SYyYtiLd9PYkNlb;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmc.const_rsbByq44iN5Ie4x;
            int n11 = -n9 + -1;
            int n12 = (int)((long)(n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1))) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN.const_oGSYG4swOodirSx ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtM.const_fnxqOll9IrbucSL)));
            int n13 = -c2 + -1;
            int n14 = n13 + (~(n12 - 1) + -1 & ~n13) - (-c2 + -1);
            int n15 = -n12 + -1;
            int n16 = n15 + (~(c2 - '\u0001') + -1 & ~n15) - (-n12 + -1);
            stringBuilder.append((char)(n16 + ((-n16 + -1 | ~n14) - ~n14)));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzS(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnF.const_E4JyQIQEzasVSPl ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdny.const_OOiDyGnppwx7i9n);
        int n3 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtO.const_VGWPFjN9qzogAGw;
        int n4 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxs.const_fF2wZQ36DRSzn4Z;
        int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
        int n6 = ~(n3 - 1) + -1;
        int n7 = ~n4 + 1 + -1;
        int n8 = -n5 + -1;
        int n9 = n8 + (n6 + ((-n6 + -1 | ~n7) - ~n7) & ~n8) - (-n5 + -1);
        int n10 = n9 + ((-n9 + -1 | ~n2) - ~n2);
        int n11 = ~n2 + 1 + -1;
        int n12 = ~(n9 - 1) + -1;
        int n13 = -n10 + -1;
        int n14 = n13 + (n11 + ((-n11 + -1 | ~n12) - ~n12) & ~n13) - (-n10 + -1);
        while (n14 < string.length()) {
            char c2 = string.charAt(n14);
            int n15 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdum.const_dhDybfOF44jazSq ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqN.const_eJz6YJ8unvnqiyJ);
            int n16 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnz.const_rQTT2ZNreLjenye;
            int n17 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduc.const_nQxwwJWk6TDborA;
            int n18 = -n16 + -1;
            int n19 = n17 + ((-n17 + -1 | ~n16) - ~n16) - (n18 + (n17 & ~n18) - (-n16 + -1));
            int n20 = -n15 + -1;
            int n21 = n19 + ((-n19 + -1 | ~n15) - ~n15) - (n20 + (n19 & ~n20) - (-n15 + -1));
            int n22 = n21 + ((-n21 + -1 | ~c2) - ~c2);
            int n23 = ~(c2 - '\u0001') + -1;
            int n24 = ~(n21 - 1) + -1;
            int n25 = -n22 + -1;
            stringBuilder.append((char)(n25 + (n23 + ((-n23 + -1 | ~n24) - ~n24) & ~n25) - (-n22 + -1)));
            ++n14;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzT(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxk.const_dJOlAWQTT6owsgG;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduF.const_Qg07IW4YIsCqjEo;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~n3 + 1 + -1;
        int n7 = -n4 + -1;
        int n8 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdty.const_t8JP9mk5td4Tr8Q;
        int n9 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdoM.const_dXAaYe77q92RkL6;
        int n10 = -n8 + -1;
        int n11 = (int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)(n9 + ((-n9 + -1 | ~n8) - ~n8) - (n10 + (n9 & ~n10) - (-n8 + -1))));
        while (n11 < string.length()) {
            char c2 = string.charAt(n11);
            int n12 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpc.const_iQqlnWnyGzn7rlb;
            int n13 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvB.const_4duea6qGvSxEQji;
            int n14 = n13 + ((-n13 + -1 | ~n12) - ~n12);
            int n15 = ~n12 + 1 + -1;
            int n16 = ~n13 + 1 + -1;
            int n17 = -n14 + -1;
            int n18 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmZ.const_MMnFYWv1RwLKG1L;
            int n19 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffduD.const_tdDzewwivDENh2q;
            int n20 = n19 + ((-n19 + -1 | ~n18) - ~n18);
            int n21 = ~n18 + 1 + -1;
            int n22 = ~(n19 - 1) + -1;
            int n23 = -n20 + -1;
            int n24 = (int)((long)(n17 + (n15 + ((-n15 + -1 | ~n16) - ~n16) & ~n17) - (-n14 + -1)) ^ (long)(n23 + (n21 + ((-n21 + -1 | ~n22) - ~n22) & ~n23) - (-n20 + -1)));
            int n25 = -c2 + -1;
            int n26 = n25 + (~n24 + 1 + -1 & ~n25) - (-c2 + -1);
            int n27 = -n24 + -1;
            int n28 = n27 + (~(c2 - '\u0001') + -1 & ~n27) - (-n24 + -1);
            stringBuilder.append((char)(n28 + ((-n28 + -1 | ~n26) - ~n26)));
            ++n11;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzU(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqa.const_qTp3wpc4eSJ7GoQ ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqk.const_fqwCjDLIGsrJwSI)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsN.const_OV22y99QwxGLo7Y ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqh.const_abWF6KLtS6VQD6y)));
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            int n3 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrq.const_u7iTSEhGUgGSkGj ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpi.const_JBk6J6VfwWjIAq4)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtj.const_GAr7poWlwCunAgB ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI.const_4cd4WDQgua0oWIw)));
            int n4 = -c2 + -1;
            stringBuilder.append((char)(n3 + ((-n3 + -1 | ~c2) - ~c2) - (n4 + (n3 & ~n4) - (-c2 + -1))));
            ++n2;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzV(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrY.const_5ajSus181ihlvBw;
        int n3 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdlT.const_4LopluTy3rS7NYu;
        int n4 = n3 + ((-n3 + -1 | ~n2) - ~n2);
        int n5 = ~n2 + 1 + -1;
        int n6 = ~(n3 - 1) + -1;
        int n7 = -n4 + -1;
        int n8 = (int)((long)(n7 + (n5 + ((-n5 + -1 | ~n6) - ~n6) & ~n7) - (-n4 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsI.const_AVlgMESIbPrQAjc ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnx.const_KO9wvELOeSFW1iD)));
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqf.const_UiQamcbBB90SIKo ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqB.const_cp8UeXIoGHjIabA);
            int n10 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvm.const_OebvwHnh7n2lBdn ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtL.const_d9QtmWibQDwucAq);
            int n11 = -n9 + -1;
            int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
            int n13 = -c2 + -1;
            stringBuilder.append((char)(n12 + ((-n12 + -1 | ~c2) - ~c2) - (n13 + (n12 & ~n13) - (-c2 + -1))));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzW(String string) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzV(string);
    }
}

