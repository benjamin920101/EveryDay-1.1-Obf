/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.mojang.logging.LogUtils
 *  net.fabricmc.fabric.impl.client.rendering.FabricShaderProgram
 *  net.minecraft.class_293
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_5912
 *  net.minecraft.class_5944
 */
package dev.luminous.obf;

import com.google.common.base.Preconditions;
import com.mojang.logging.LogUtils;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdik;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdio;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmX;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdna;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnh;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoN;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdol;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpW;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqz;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsL;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtS;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtn;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdun;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvD;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwo;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdyd;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import net.fabricmc.fabric.impl.client.rendering.FabricShaderProgram;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5912;
import net.minecraft.class_5944;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiI<class_5944>
implements \u022b\ufffd\ufffd\u00fb\ufffd\ufffdik {
    private final Consumer<\u022b\ufffd\ufffd\u00fb\ufffd\ufffdik> initCallback;
    private final class_293 vertexFormat;
    private final Map<String, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiC> managedSamplers = new HashMap<String, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiC>();

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH(class_2960 location, class_293 vertexFormat, Consumer<\u022b\ufffd\ufffd\u00fb\ufffd\ufffdik> initCallback) {
        super(location);
        this.vertexFormat = vertexFormat;
        this.initCallback = initCallback;
    }

    protected class_5944 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzc(class_5912 resourceManager, class_310 mc, class_2960 location) throws IOException {
        return new FabricShaderProgram(resourceManager, this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzt(), this.vertexFormat);
    }

    @Override
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzv(int newWidth, int newHeight) {
        Preconditions.checkNotNull((Object)((class_5944)this.shader));
        for (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiF uniform : this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzp()) {
            this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzd(uniform, (class_5944)this.shader);
        }
        this.initCallback.accept(this);
    }

    @Override
    public class_5944 getProgram() {
        return (class_5944)this.shader;
    }

    protected boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzd(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiF uniform, class_5944 shader) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzj(uniform, shader);
    }

    @Override
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdio findSampler(String samplerName) {
        return this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzu(this.managedSamplers, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiC::new, samplerName, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbze(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzi(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqg.const_Ww4nbufFbq2Go1W))))));
    }

    @Override
    protected void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzl(IOException e2) {
        LogUtils.getLogger().error(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbze(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzf(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzg(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzh(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzi(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoN.const_MaJwBojVbNaNI2Q))))), (Object)this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzt(), (Object)e2);
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbze(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsq.const_HIaTyo7wBFGDdHV ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnE.const_WcxJw7D1PNXY6OD);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmW.const_Otvi3r29bCBQOyD ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrf.const_QvG8LLO6VEfyoDQ);
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        int n8 = n7 + ((-n7 + -1 | ~n5) - ~n5);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrg.const_IDGmDHJ4W2KoB4p;
            int n10 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdta.const_JuybvTD36nS7JY0;
            int n11 = n10 + ((-n10 + -1 | ~n9) - ~n9);
            int n12 = ~n9 + 1 + -1;
            int n13 = ~(n10 - 1) + -1;
            int n14 = -n11 + -1;
            int n15 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxQ.const_ydeWmD7px9nitr7 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnJ.const_yJDOCTNNB2Os20d)) ^ (long)(n14 + (n12 + ((-n12 + -1 | ~n13) - ~n13) & ~n14) - (-n11 + -1)));
            int n16 = -c2 + -1;
            stringBuilder.append((char)(n15 + ((-n15 + -1 | ~c2) - ~c2) - (n16 + (n15 & ~n16) - (-c2 + -1))));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzf(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvD.const_aJAwyifi71ZGLgK ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqj.const_kNOS8Vboc77POV2)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrp.const_rF2nIaNQYZ8b09g ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxb.const_QcN5wGkwJQ4iaAF)));
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrI.const_EU6OGuyvrOsdlNC ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdnD.const_1ogHdSOQPR0Gd6Y);
            int n4 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduk.const_7lrFug9EWYs1JPA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsv.const_4LB1cwrGcI4rSns);
            int n5 = n4 + ((-n4 + -1 | ~n3) - ~n3);
            int n6 = ~n3 + 1 + -1;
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

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzg(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg.const_L41jLjWSjbRZdqQ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxv.const_4XIEAw28k7NAoCF);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmX.const_CEyzlxQNPVZtwwA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsL.const_DdISQB2lapg9rIx);
        int n4 = -n2 + -1;
        int n5 = n4 + (~(n3 - 1) + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~(n2 - 1) + -1 & ~n6) - (-n3 + -1);
        int n8 = n7 + ((-n7 + -1 | ~n5) - ~n5);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpW.const_EoT4KA9XyeoTyFO ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdun.const_2tqNZj7pVlmUbxQ);
            int n10 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpn.const_yALnuiMnTWABvVA ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg.const_ZLdOoA9F54c5CRC);
            int n11 = -n9 + -1;
            int n12 = n10 + ((-n10 + -1 | ~n9) - ~n9) - (n11 + (n10 & ~n11) - (-n9 + -1));
            int n13 = n12 + ((-n12 + -1 | ~c2) - ~c2);
            int n14 = ~c2 + 1 + -1;
            int n15 = ~n12 + 1 + -1;
            int n16 = -n13 + -1;
            stringBuilder.append((char)(n16 + (n14 + ((-n14 + -1 | ~n15) - ~n15) & ~n16) - (-n13 + -1)));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzh(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdnh.const_emvQk9jbDv5GMXa ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC.const_X2LM9lzjH2jHySI)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwo.const_YgFSnVDcaCmTIIg ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoG.const_5is3N1jTRIZwq1g)));
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            int n3 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvr.const_foWOcOLAdqWeg14 ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtS.const_nLQ1vdqPYFF971c)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdol.const_r5mKroKNltbuYsy ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdna.const_oU2apePIMeIGMqe)));
            int n4 = -c2 + -1;
            int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-c2 + -1);
            int n6 = -n3 + -1;
            int n7 = n6 + (~(c2 - '\u0001') + -1 & ~n6) - (-n3 + -1);
            stringBuilder.append((char)(n7 + ((-n7 + -1 | ~n5) - ~n5)));
            ++n2;
        }
        return stringBuilder.toString();
    }

    private static /* bridge */ /* synthetic */ String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzi(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdta.const_1kRzDTQxrolw9bA ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdyd.const_g3sFGJAc9G1T2to);
        int n3 = (int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsl.const_HIEWhlHk1aR8bJr ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduF.const_RjFl4KnI7Q2eNrY);
        int n4 = -n2 + -1;
        int n5 = n4 + (~n3 + 1 + -1 & ~n4) - (-n2 + -1);
        int n6 = -n3 + -1;
        int n7 = n6 + (~n2 + 1 + -1 & ~n6) - (-n3 + -1);
        int n8 = n7 + ((-n7 + -1 | ~n5) - ~n5);
        while (n8 < string.length()) {
            char c2 = string.charAt(n8);
            int n9 = (int)((long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtn.const_Pr8dPHemGf0jKLi ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdru.const_yjVBCt3DRaVoa7Q)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwa.const_ZduRw90qLfFTvPF ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqz.const_kKbdvfg1oMRW7ov)));
            int n10 = -c2 + -1;
            int n11 = n10 + (~n9 + 1 + -1 & ~n10) - (-c2 + -1);
            int n12 = -n9 + -1;
            int n13 = n12 + (~c2 + 1 + -1 & ~n12) - (-n9 + -1);
            stringBuilder.append((char)(n13 + ((-n13 + -1 | ~n11) - ~n11)));
            ++n8;
        }
        return stringBuilder.toString();
    }

    private static boolean \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzj(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiF \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiF2, class_5944 class_59442) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiF2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyU(class_59442);
    }
}

