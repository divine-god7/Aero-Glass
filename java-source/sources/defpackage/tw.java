package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class tw extends m53 {
    public final long a;
    public final w00 b;
    public final pf4 c;

    public tw(long j, kf4 kf4Var, pf4 pf4Var, int i) {
        j = (i & 1) != 0 ? b80.l : j;
        kf4Var = (i & 2) != 0 ? null : kf4Var;
        this.a = j;
        this.b = kf4Var;
        this.c = pf4Var;
    }

    public final boolean equals(Object obj) {
        tw twVar = obj instanceof tw ? (tw) obj : null;
        if (twVar == null) {
            return false;
        }
        long j = twVar.a;
        int i = b80.m;
        return g45.a(this.a, j) && x92.j(this.b, twVar.b) && x92.j(this.c, twVar.c);
    }

    @Override // defpackage.m53
    public final f53 h() {
        uw uwVar = new uw();
        uwVar.C = this.a;
        uwVar.D = this.b;
        uwVar.E = 1.0f;
        uwVar.F = this.c;
        uwVar.G = 9205357640488583168L;
        return uwVar;
    }

    public final int hashCode() {
        int i = b80.m;
        int hashCode = Long.hashCode(this.a) * 31;
        w00 w00Var = this.b;
        return this.c.hashCode() + ge.c(1.0f, (hashCode + (w00Var != null ? w00Var.hashCode() : 0)) * 31, 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        uw uwVar = (uw) f53Var;
        uwVar.C = this.a;
        uwVar.D = this.b;
        uwVar.E = 1.0f;
        pf4 pf4Var = uwVar.F;
        pf4 pf4Var2 = this.c;
        if (!x92.j(pf4Var, pf4Var2)) {
            uwVar.F = pf4Var2;
            b33.M(uwVar);
        }
        o35.P(uwVar);
    }
}
