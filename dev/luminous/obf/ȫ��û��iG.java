/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet
 *  net.minecraft.class_290
 *  net.minecraft.class_293
 *  net.minecraft.class_2960
 *  net.minecraft.class_5912
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdab;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdik;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdim;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdin;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_5912;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiG
implements \u022b\ufffd\ufffd\u00fb\ufffd\ufffdin {
    public static final \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiG INSTANCE = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiG();
    private final Set<\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiI<?>> managedShaders = new ReferenceOpenHashSet();

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiG() {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.EVENT_BUS.subscribe((Object)this);
    }

    @\u022b\ufffd\ufffd\u00fb\ufffd\ufffdf
    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyW(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdab event) {
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyY(event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcj().method_4489(), event.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdcj().method_4506());
    }

    @Override
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdim manage(class_2960 location) {
        return this.manage(location, s2 -> {});
    }

    @Override
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdim manage(class_2960 location, Consumer<\u022b\ufffd\ufffd\u00fb\ufffd\ufffdim> initCallback) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ ret = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiJ(location, initCallback);
        this.managedShaders.add(ret);
        return ret;
    }

    @Override
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdik manageCoreShader(class_2960 location) {
        return this.manageCoreShader(location, class_290.field_1580);
    }

    @Override
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdik manageCoreShader(class_2960 location, class_293 vertexFormat) {
        return this.manageCoreShader(location, vertexFormat, s2 -> {});
    }

    @Override
    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdik manageCoreShader(class_2960 location, class_293 vertexFormat, Consumer<\u022b\ufffd\ufffd\u00fb\ufffd\ufffdik> initCallback) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH ret = new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdiH(location, vertexFormat, initCallback);
        this.managedShaders.add(ret);
        return ret;
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyX(class_5912 shaderResources) {
        for (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiI<?> ss : this.managedShaders) {
            ss.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzk(shaderResources);
        }
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyY(int newWidth, int newHeight) {
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyZ(newWidth, newHeight);
    }

    private void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbyZ(int newWidth, int newHeight) {
        if (!this.managedShaders.isEmpty()) {
            for (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdiI<?> ss : this.managedShaders) {
                if (!ss.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzr()) continue;
                ss.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdbzv(newWidth, newHeight);
            }
        }
    }
}

