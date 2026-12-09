package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sd5 implements ud5 {
    public final ic5 a;
    public final int b;
    public final jk4 c;
    public final int d;
    public final Long e;

    public sd5(ic5 ic5Var, int i, jk4 jk4Var, int i2, Long l) {
        ic5Var.getClass();
        jk4Var.getClass();
        this.a = ic5Var;
        this.b = i;
        this.c = jk4Var;
        this.d = i2;
        this.e = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd5)) {
            return false;
        }
        sd5 sd5Var = (sd5) obj;
        return x92.j(this.a, sd5Var.a) && this.b == sd5Var.b && x92.j(this.c, sd5Var.c) && this.d == sd5Var.d && x92.j(this.e, sd5Var.e);
    }

    public final int hashCode() {
        int c = ru3.c(this.d, (this.c.hashCode() + ru3.c(this.b, this.a.hashCode() * 31, 31)) * 31, 31);
        Long l = this.e;
        return c + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Place(widget=" + this.a + ", appWidgetId=" + this.b + ", span=" + this.c + ", page=" + this.d + ", replacing=" + this.e + ")";
    }
}
