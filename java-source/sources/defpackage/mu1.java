package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mu1 implements zt3 {
    public final h4 o;
    public final uc3 p;
    public long q = 0;

    public mu1(h4 h4Var, uc3 uc3Var) {
        this.o = h4Var;
        this.p = uc3Var;
    }

    @Override // defpackage.zt3
    public final long b(x82 x82Var, long j, pk2 pk2Var, long j2) {
        long a = this.p.a();
        if ((9223372034707292159L & a) == 9205357640488583168L) {
            a = this.q;
        }
        this.q = a;
        return t82.c(t82.c(x82Var.a(), u42.M(a)), this.o.a(j2, 0L, pk2Var));
    }
}
