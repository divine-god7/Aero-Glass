package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cz4 {
    public final d52 a;
    public final int b;
    public final int c;

    public cz4(d52 d52Var, int i, int i2) {
        d52Var.getClass();
        this.a = d52Var;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz4)) {
            return false;
        }
        cz4 cz4Var = (cz4) obj;
        return x92.j(this.a, cz4Var.a) && this.b == cz4Var.b && this.c == cz4Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ru3.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TipContent(symbol=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", message=");
        return nt4.b(this.c, ")", sb);
    }
}
