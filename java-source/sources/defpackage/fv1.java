package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class fv1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ gv1 p;

    public /* synthetic */ fv1(gv1 gv1Var, byte b) {
        this.o = b;
        this.p = gv1Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        gv1 gv1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                a45 a45Var = gv1Var.J;
                if (a45Var == null) {
                    throw ru3.A("Font resolution state is not set.");
                }
                a45Var.getValue();
                return t45Var;
            default:
                a45 a45Var2 = gv1Var.J;
                if (a45Var2 == null) {
                    throw ru3.A("Font resolution state is not set.");
                }
                a45Var2.getValue();
                return t45Var;
        }
    }
}
