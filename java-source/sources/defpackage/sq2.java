package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sq2 implements zq2, ai0 {
    public final er2 o;
    public final rh0 p;

    public sq2(er2 er2Var, rh0 rh0Var) {
        rh0Var.getClass();
        this.o = er2Var;
        this.p = rh0Var;
        if (er2Var.i == rq2.o) {
            or4.h(rh0Var, null);
        }
    }

    @Override // defpackage.ai0
    public final rh0 j() {
        return this.p;
    }

    @Override // defpackage.zq2
    public final void l(br2 br2Var, qq2 qq2Var) {
        er2 er2Var = this.o;
        if (er2Var.i.compareTo(rq2.o) <= 0) {
            er2Var.f(this);
            or4.h(this.p, null);
        }
    }
}
