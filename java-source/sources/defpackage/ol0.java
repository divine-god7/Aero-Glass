package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ol0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ ij3 q;

    public /* synthetic */ ol0(bg1 bg1Var, ij3 ij3Var, byte b) {
        this.o = b;
        this.p = bg1Var;
        this.q = ij3Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        ij3 ij3Var = this.q;
        bg1 bg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                yy1 yy1Var = (yy1) obj;
                yy1Var.getClass();
                bg1Var.k(yy1Var);
                if (yy1Var == yy1.u && !ij3Var.a) {
                    ((zf1) ij3Var.c).a();
                    break;
                }
                break;
            default:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                bg1Var.k(bool);
                if (booleanValue && !ij3Var.a) {
                    ((zf1) ij3Var.b).a();
                    break;
                }
                break;
        }
        return t45Var;
    }
}
