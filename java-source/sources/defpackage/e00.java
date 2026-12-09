package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class e00 implements a00 {
    public final tu0 a;
    public final long b;

    public e00(hp4 hp4Var, long j) {
        this.a = hp4Var;
        this.b = j;
    }

    @Override // defpackage.a00
    public final g53 a(g53 g53Var, hy hyVar) {
        return g53Var.f(new sz(hyVar, false));
    }

    public final float b() {
        long j = this.b;
        if (!od0.c(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.L0(od0.g(j));
    }

    public final float c() {
        long j = this.b;
        if (!od0.d(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.L0(od0.h(j));
    }

    public final g53 d(g53 g53Var) {
        return new sz(g70.t, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e00)) {
            return false;
        }
        e00 e00Var = (e00) obj;
        return x92.j(this.a, e00Var.a) && od0.b(this.b, e00Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.a + ", constraints=" + od0.k(this.b) + ")";
    }
}
