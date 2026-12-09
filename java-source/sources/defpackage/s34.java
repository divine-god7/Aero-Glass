package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class s34 implements n62 {
    public final boolean a;
    public final long b;

    public s34(boolean z, long j) {
        this.a = z;
        this.b = j;
    }

    @Override // defpackage.n62
    public final fr0 a(u73 u73Var) {
        return new sr0(u73Var, this.a, new qs1(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s34)) {
            return false;
        }
        s34 s34Var = (s34) obj;
        if (this.a != s34Var.a || !ey0.b(Float.NaN, Float.NaN)) {
            return false;
        }
        long j = s34Var.b;
        int i = b80.m;
        return g45.a(this.b, j);
    }

    public final int hashCode() {
        int c = ge.c(Float.NaN, Boolean.hashCode(this.a) * 31, 961);
        int i = b80.m;
        return Long.hashCode(this.b) + c;
    }
}
