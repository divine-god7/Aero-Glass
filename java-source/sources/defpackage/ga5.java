package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ga5 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ la5 p;

    public /* synthetic */ ga5(la5 la5Var, byte b) {
        this.o = b;
        this.p = la5Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        vj3 vj3Var;
        byte b = this.o;
        la5 la5Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                vj3 l = la5Var.l(la5Var.h.A());
                if (l != null) {
                    return la5Var.b(l);
                }
                return null;
            default:
                fb5 k = la5Var.k(la5Var.a.A());
                cb5 cb5Var = k instanceof cb5 ? (cb5) k : null;
                if (cb5Var == null || (vj3Var = cb5Var.a) == null) {
                    return null;
                }
                return la5Var.b(vj3Var);
        }
    }
}
