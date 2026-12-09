package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p41 extends td2 implements bg1 {
    public final /* synthetic */ s41 p;
    public final /* synthetic */ hn4 q;
    public final /* synthetic */ long r;
    public final /* synthetic */ long s;
    public final /* synthetic */ ar3 t;
    public final /* synthetic */ long u;
    public final /* synthetic */ j41 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p41(s41 s41Var, u15 u15Var, long j, long j2, long j3, ar3 ar3Var, long j4, j41 j41Var) {
        super(1);
        this.p = s41Var;
        this.q = u15Var;
        this.r = j2;
        this.s = j3;
        this.t = ar3Var;
        this.u = j4;
        this.v = j41Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        zq3 zq3Var = (zq3) obj;
        s41 s41Var = this.p;
        dg4 dg4Var = s41Var.J;
        hn4 hn4Var = this.q;
        long j = hn4Var != null ? ((t82) hn4Var.getValue()).a : 0L;
        dg4Var.f();
        dg4Var.f();
        long c = t82.c(j, 0L);
        if (dg4Var.f()) {
            dg4Var.i = c;
        }
        h4 h4Var = s41Var.N;
        long c2 = t82.c(h4Var != null ? h4Var.a(this.r, this.s, pk2.o) : 0L, c);
        long j2 = this.u;
        zq3Var.o(this.t, ((int) (c2 >> 32)) + ((int) (j2 >> 32)), ((int) (c2 & 4294967295L)) + ((int) (j2 & 4294967295L)), 0.0f, this.v);
        return t45.a;
    }
}
