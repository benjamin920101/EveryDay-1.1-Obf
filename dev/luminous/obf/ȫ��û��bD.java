/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 *  net.minecraft.class_243
 *  net.minecraft.class_3532
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtd;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbD
extends class_2338 {
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbD(double x2, double y2, double z2) {
        super(class_3532.method_15357((double)x2), class_3532.method_15357((double)y2), class_3532.method_15357((double)z2));
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbD(double x2, double y2, double z2, boolean fix) {
        this(x2, y2 + (fix ? Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdtd.const_YTJDieNqzDqO1r4 ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ.const_Q9rBY2NGL9Hi7ro ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy.const_2M9YD0Ub9ojy4ok ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtg.const_MyVjo6YLHthFdg1)) : Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwq.const_BZSyIaWwx12LAbx ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdxp.const_ywlfwncRYtMoLXn ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqu.const_MDioeIb1zTeNntD ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdtk.const_cYoSoi8tVrNxiz7))), z2);
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbD(class_243 vec3d) {
        this(vec3d.field_1352, vec3d.field_1351, vec3d.field_1350);
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbD(class_243 vec3d, boolean fix) {
        this(vec3d.field_1352, vec3d.field_1351, vec3d.field_1350, fix);
    }
}

