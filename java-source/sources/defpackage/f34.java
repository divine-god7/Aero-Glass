package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class f34 extends td2 implements bg1 {
    public final /* synthetic */ byte p;
    public final /* synthetic */ g34 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f34(g34 g34Var, byte b) {
        super(1);
        this.p = b;
        this.q = g34Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.p;
        g34 g34Var = this.q;
        switch (b) {
            case u42.s /* 0 */:
                return Double.valueOf(g34Var.n.c(b33.w(((Number) obj).doubleValue(), g34Var.e, g34Var.f)));
            default:
                return Double.valueOf(b33.w(g34Var.k.c(((Number) obj).doubleValue()), g34Var.e, g34Var.f));
        }
    }
}
