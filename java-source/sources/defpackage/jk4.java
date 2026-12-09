package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class jk4 {
    public static final jk4 c = new jk4(1, 1);
    public final int a;
    public final int b;

    public jk4(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i <= 0 || i2 <= 0) {
            k64.a(ru3.i(i, i2, "A span covers at least one cell: ", " × "));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jk4)) {
            return false;
        }
        jk4 jk4Var = (jk4) obj;
        return this.a == jk4Var.a && this.b == jk4Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return ru3.n("Span(columns=", this.a, ", rows=", this.b, ")");
    }
}
