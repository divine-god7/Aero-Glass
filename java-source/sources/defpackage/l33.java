package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l33 {
    public final String a;
    public final hw0 b;
    public final double c;
    public final double d;

    public l33(String str, hw0 hw0Var, double d, double d2) {
        this.a = str;
        this.b = hw0Var;
        this.c = d;
        this.d = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l33)) {
            return false;
        }
        l33 l33Var = (l33) obj;
        return this.a.equals(l33Var.a) && this.b == l33Var.b && Double.compare(this.c, l33Var.c) == 0 && Double.compare(this.d, l33Var.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + ((Double.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MeasureUnit(symbol=" + this.a + ", dimension=" + this.b + ", factor=" + this.c + ", offset=" + this.d + ")";
    }
}
