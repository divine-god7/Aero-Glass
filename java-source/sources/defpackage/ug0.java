package defpackage;

import java.math.BigDecimal;
import java.math.MathContext;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ug0 {
    public final double a;
    public final l33 b;
    public final double c;
    public final l33 d;
    public final String e;

    public ug0(double d, l33 l33Var, double d2, l33 l33Var2, String str) {
        this.a = d;
        this.b = l33Var;
        this.c = d2;
        this.d = l33Var2;
        this.e = str;
    }

    public static String a(double d) {
        BigDecimal bigDecimal = s20.c;
        return sp6.a(d != 0.0d ? new BigDecimal(String.valueOf(d)).round(new MathContext(6)).doubleValue() : 0.0d);
    }

    public final String b() {
        return ru3.o(a(this.c), " ", this.d.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ug0)) {
            return false;
        }
        ug0 ug0Var = (ug0) obj;
        return Double.compare(this.a, ug0Var.a) == 0 && this.b.equals(ug0Var.b) && Double.compare(this.c, ug0Var.c) == 0 && this.d.equals(ug0Var.d) && x92.j(this.e, ug0Var.e);
    }

    public final int hashCode() {
        int hashCode = (this.d.hashCode() + ((Double.hashCode(this.c) + ((this.b.hashCode() + (Double.hashCode(this.a) * 31)) * 31)) * 31)) * 31;
        String str = this.e;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Conversion(amount=" + this.a + ", from=" + this.b + ", value=" + this.c + ", to=" + this.d + ", asOf=" + this.e + ")";
    }
}
