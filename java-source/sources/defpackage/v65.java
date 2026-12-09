package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v65 implements q65 {
    public final s65 o;
    public final v04 p;
    public final long q;
    public final long r;

    public v65(s65 s65Var, v04 v04Var, long j) {
        this.o = s65Var;
        this.p = v04Var;
        this.q = (s65Var.o() + s65Var.k()) * 1000000;
        this.r = j * 1000000;
    }

    @Override // defpackage.q65
    public final boolean a() {
        return true;
    }

    public final long b(long j) {
        long j2 = this.r;
        if (j + j2 <= 0) {
            return 0L;
        }
        long j3 = j + j2;
        long j4 = this.q;
        long j5 = j3 / j4;
        return (this.p == v04.o || j5 % 2 == 0) ? j3 - (j5 * j4) : ((j5 + 1) * j4) - j3;
    }

    public final lg c(long j, lg lgVar, lg lgVar2, lg lgVar3) {
        long j2 = this.r;
        long j3 = j + j2;
        long j4 = this.q;
        return j3 > j4 ? this.o.n(j4 - j2, lgVar, lgVar3, lgVar2) : lgVar2;
    }

    @Override // defpackage.q65
    public final long d(lg lgVar, lg lgVar2, lg lgVar3) {
        return Long.MAX_VALUE;
    }

    @Override // defpackage.q65
    public final lg n(long j, lg lgVar, lg lgVar2, lg lgVar3) {
        return this.o.n(b(j), lgVar, lgVar2, c(j, lgVar, lgVar3, lgVar2));
    }

    @Override // defpackage.q65
    public final lg p(long j, lg lgVar, lg lgVar2, lg lgVar3) {
        return this.o.p(b(j), lgVar, lgVar2, c(j, lgVar, lgVar3, lgVar2));
    }
}
