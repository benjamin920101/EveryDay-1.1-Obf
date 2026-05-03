/*
 * Decompiled with CFR 0.152.
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffda;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbM;
import java.util.List;
import java.util.Objects;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public abstract class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcn
implements \u022b\ufffd\ufffd\u00fb\ufffd\ufffdaw {
    protected final String name;
    protected final String syntax;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdcn(String name, String syntax) {
        this.name = Objects.requireNonNull(name);
        this.syntax = Objects.requireNonNull(syntax);
    }

    public String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffduc() {
        return this.name;
    }

    public String \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdud() {
        return this.syntax;
    }

    public abstract void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdue(String[] var1);

    public abstract String[] \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffduf(int var1, List<String> var2);

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdug() {
        this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffduh("\u00a74Parameter error \u00a7r" + \u022b\ufffd\ufffd\u00fb\ufffd\ufffda.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffda() + this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffduc() + " \u00a77" + this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdud());
    }

    public void \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffduh(String message) {
        \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbM.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdmt(message);
    }
}

