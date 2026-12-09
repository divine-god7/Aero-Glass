package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class c34 implements ay0 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ g34 p;

    public /* synthetic */ c34(g34 g34Var, byte b) {
        this.o = b;
        this.p = g34Var;
    }

    @Override // defpackage.ay0
    public final double c(double d) {
        byte b = this.o;
        g34 g34Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return b33.w(g34Var.k.c(d), g34Var.e, g34Var.f);
            default:
                return g34Var.n.c(b33.w(d, g34Var.e, g34Var.f));
        }
    }
}
