/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_243
 */
package dev.luminous.obf;

import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmx;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdsU;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdty;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduE;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduH;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduQ;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffduj;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdvO;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwG;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI;
import dev.luminous.obf.\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxT;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_243;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq
extends Record {
    private final double x;
    private final double y;
    private final double z;

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq(double x2, double y2, double z2) {
        this.x = x2;
        this.y = y2;
        this.z = z2;
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdho(double x2, double y2, double z2) {
        return new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq(this.x + x2, this.y + y2, \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhw(this) + z2);
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhp() {
        return new \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq(Math.floor(this.x), Math.floor(this.y), Math.floor(this.z));
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhq(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq v2) {
        return Math.pow(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhy(v2) - this.x, Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffduC.const_LfVQjphlmO3l9FX ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduH.const_1v2mhzBY7YXqZ6g ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxT.const_SM2ANgqdoNIDrOV ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdrJ.const_ybeJ2hbg0ZIwlsD))) + Math.pow(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhx(v2) - this.y, Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmx.const_LQrQDZOwgNrT5Qg ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduE.const_7AVgTSNEVtetcTw ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdxI.const_s9Bt5cs8jOnqFND ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsU.const_evGUXVzNtayMaJb))) + Math.pow(v2.z - this.z, Double.longBitsToDouble(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdom.const_TiUd7wGSz4GrgxF ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdsH.const_AzDiCNiv5TLo4d3 ^ (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdqy.const_ftNLgH9nAyqdbJJ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffduj.const_okYnVtuQ4q9glS2)));
    }

    public \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhr(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq v2) {
        return this.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdho(v2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdht(), v2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhu(), v2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhv());
    }

    public class_243 \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhs() {
        return new class_243(this.x, this.y, this.z);
    }

    @Override
    public String toString() {
        return "[" + \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhz(this) + ";" + this.y + ";" + this.z + "]";
    }

    @Override
    public boolean equals(Object obj) {
        block5: {
            int n2;
            block6: {
                block4: {
                    double x1;
                    double d2;
                    if (!(obj instanceof \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq)) break block5;
                    \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2 = (\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq)obj;
                    try {
                        x1 = d2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdht();
                    }
                    catch (Throwable throwable) {
                        throw new MatchException(throwable.toString(), throwable);
                    }
                    double y1 = d2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2);
                    double z1 = d2 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhv();
                    if (this.x != x1 || this.y != y1 || this.z != z1) break block4;
                    int n3 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlI.const_ZsPRuzgvyMF8OnZ ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdty.const_OLYHbJFhtYL9BbD);
                    int n4 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdwG.const_eBe4rm6uuH7kYJ6;
                    int n5 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmG.const_gacVhXc22eT4naw;
                    int n6 = n5 + ((-n5 + -1 | ~n4) - ~n4);
                    int n7 = ~(n4 - 1) + -1;
                    int n8 = ~n5 + 1 + -1;
                    int n9 = -n6 + -1;
                    int n10 = n9 + (n7 + ((-n7 + -1 | ~n8) - ~n8) & ~n9) - (-n6 + -1);
                    int n11 = n10 + ((-n10 + -1 | ~n3) - ~n3);
                    int n12 = ~(n3 - 1) + -1;
                    int n13 = ~(n10 - 1) + -1;
                    int n14 = -n11 + -1;
                    n2 = n14 + (n12 + ((-n12 + -1 | ~n13) - ~n13) & ~n14) - (-n11 + -1);
                    break block6;
                }
                int n15 = (int)(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdoO.const_AyFgFlqWtOt2Vtq ^ \u022b\ufffd\ufffd\u00fb\ufffd\ufffdvO.const_FXPPad0H2F8r40t);
                int n16 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdpq.const_AN4irH5YrjGIMpb;
                int n17 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdqq.const_foBO3laui17qA1e;
                int n18 = -n16 + -1;
                int n19 = n18 + (~(n17 - 1) + -1 & ~n18) - (-n16 + -1);
                int n20 = -n17 + -1;
                int n21 = n20 + (~n16 + 1 + -1 & ~n20) - (-n17 + -1);
                int n22 = n21 + ((-n21 + -1 | ~n19) - ~n19);
                int n23 = n22 + ((-n22 + -1 | ~n15) - ~n15);
                int n24 = ~(n15 - 1) + -1;
                int n25 = ~(n22 - 1) + -1;
                int n26 = -n23 + -1;
                n2 = n26 + (n24 + ((-n24 + -1 | ~n25) - ~n25) & ~n26) - (-n23 + -1);
            }
            return n2 != 0;
        }
        int n27 = (int)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdlZ.const_SfhlwApGA1IBD09;
        int n28 = \u022b\ufffd\ufffd\u00fb\ufffd\ufffdmA.const_QqWtdpZoIjd7qWf;
        int n29 = n28 + ((-n28 + -1 | ~n27) - ~n27);
        int n30 = ~n27 + 1 + -1;
        int n31 = ~(n28 - 1) + -1;
        int n32 = -n29 + -1;
        return (int)((long)(n32 + (n30 + ((-n30 + -1 | ~n31) - ~n31) & ~n32) - (-n29 + -1)) ^ (long)((int)((long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffdmi.const_KBD75SMUS0S1W1f ^ (long)\u022b\ufffd\ufffd\u00fb\ufffd\ufffduQ.const_snweqatinwebxeS))) != 0;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq.class, "x;y;z", "x", "y", "z"}, this);
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdht() {
        return this.x;
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhu() {
        return this.y;
    }

    public double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhv() {
        return this.z;
    }

    public static double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhw(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2.z;
    }

    public static double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhx(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2.y;
    }

    public static double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhy(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2.x;
    }

    public static double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhz(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2.x;
    }

    private static double \u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhA(\u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2) {
        return \u022b\ufffd\ufffd\u00fb\ufffd\ufffdbq2.\u022b\ufffd\ufffd\ufffd\ufffd\ufffd\ufffdhu();
    }
}

