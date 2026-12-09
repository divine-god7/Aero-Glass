package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o24 extends bc2 {
    public final cc2 s;

    public o24(cc2 cc2Var) {
        this.s = cc2Var;
    }

    @Override // defpackage.bc2
    public final boolean m() {
        return false;
    }

    @Override // defpackage.bc2
    public final void n(Throwable th) {
        Object R = l().R();
        boolean z = R instanceof t90;
        cc2 cc2Var = this.s;
        if (z) {
            cc2Var.h(u42.n(((t90) R).a));
        } else {
            cc2Var.h(d7.N(R));
        }
    }
}
