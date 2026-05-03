/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_279
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdil;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdip;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiy;
import net.minecraft.class_279;

public interface \u022b\ufffd\ufffd\u00fb\ufffd\ufffdim
extends \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiy {
    public class_279 getShaderEffect();

    public void release();

    public void render(float var1);

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdil getTarget(String var1);

    public void setUniformValue(String var1, int var2);

    public void setUniformValue(String var1, float var2);

    public void setUniformValue(String var1, float var2, float var3);

    public void setUniformValue(String var1, float var2, float var3, float var4);

    public void setUniformValue(String var1, float var2, float var3, float var4, float var5);

    @Override
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdip findSampler(String var1);
}

