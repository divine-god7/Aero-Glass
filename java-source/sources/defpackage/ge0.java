package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ge0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public ge0(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ge0)) {
            return false;
        }
        ge0 ge0Var = (ge0) obj;
        long j = ge0Var.a;
        int i = b80.m;
        return g45.a(this.a, j) && g45.a(this.b, ge0Var.b) && g45.a(this.c, ge0Var.c) && g45.a(this.d, ge0Var.d) && g45.a(this.e, ge0Var.e);
    }

    public final int hashCode() {
        int i = b80.m;
        return Long.hashCode(this.e) + yk2.b(yk2.b(yk2.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        String h = b80.h(this.a);
        String h2 = b80.h(this.b);
        String h3 = b80.h(this.c);
        String h4 = b80.h(this.d);
        String h5 = b80.h(this.e);
        StringBuilder t = ru3.t("ContextMenuColors(backgroundColor=", h, ", textColor=", h2, ", iconColor=");
        ru3.y(t, h3, ", disabledTextColor=", h4, ", disabledIconColor=");
        return ru3.q(t, h5, ")");
    }
}
