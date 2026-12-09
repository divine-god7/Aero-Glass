package defpackage;

import java.math.BigDecimal;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s20 {
    public static final BigDecimal c = new BigDecimal("1e15");
    public static final BigDecimal d = new BigDecimal("1e-9");
    public final String a;
    public final double b;

    public s20(String str, double d2) {
        str.getClass();
        this.a = str;
        this.b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s20)) {
            return false;
        }
        s20 s20Var = (s20) obj;
        return x92.j(this.a, s20Var.a) && Double.compare(this.b, s20Var.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Calculation(expression=" + this.a + ", value=" + this.b + ")";
    }
}
