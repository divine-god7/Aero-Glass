package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bn4 implements q65 {
    public final q65 o;
    public final long p;

    public bn4(q65 q65Var, long j) {
        this.o = q65Var;
        this.p = j;
    }

    @Override // defpackage.q65
    public final boolean a() {
        return this.o.a();
    }

    @Override // defpackage.q65
    public final long d(lg lgVar, lg lgVar2, lg lgVar3) {
        return this.o.d(lgVar, lgVar2, lgVar3) + this.p;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bn4)) {
            return false;
        }
        bn4 bn4Var = (bn4) obj;
        return bn4Var.p == this.p && x92.j(bn4Var.o, this.o);
    }

    public final int hashCode() {
        return Long.hashCode(this.p) + (this.o.hashCode() * 31);
    }

    @Override // defpackage.q65
    public final lg n(long j, lg lgVar, lg lgVar2, lg lgVar3) {
        long j2 = this.p;
        return j < j2 ? lgVar3 : this.o.n(j - j2, lgVar, lgVar2, lgVar3);
    }

    @Override // defpackage.q65
    public final lg p(long j, lg lgVar, lg lgVar2, lg lgVar3) {
        long j2 = this.p;
        return j < j2 ? lgVar : this.o.p(j - j2, lgVar, lgVar2, lgVar3);
    }
}
