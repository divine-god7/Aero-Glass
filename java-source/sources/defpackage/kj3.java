package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kj3 {
    public final long a;
    public final gk3 b;

    public kj3() {
        long c = x92.c(4284900966L);
        gk3 b = u42.b(3);
        this.a = c;
        this.b = b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kj3.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        kj3 kj3Var = (kj3) obj;
        long j = kj3Var.a;
        int i = b80.m;
        return g45.a(this.a, j) && this.b.equals(kj3Var.b);
    }

    public final int hashCode() {
        int i = b80.m;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "OverscrollConfiguration(glowColor=" + b80.h(this.a) + ", drawPadding=" + this.b + ")";
    }
}
