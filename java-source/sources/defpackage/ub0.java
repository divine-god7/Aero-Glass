package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class ub0 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ wb0 p;
    public final /* synthetic */ n6 q;
    public final /* synthetic */ ab0 r;

    public /* synthetic */ ub0(n6 n6Var, wb0 wb0Var, ab0 ab0Var) {
        this.q = n6Var;
        this.p = wb0Var;
        this.r = ab0Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        ab0 ab0Var = this.r;
        n6 n6Var = this.q;
        wb0 wb0Var = this.p;
        ih1 ih1Var = (ih1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case u42.s /* 0 */:
                int intValue = num.intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ih1Var.d0(866651995);
                    qc0.a(n6Var, wb0Var.l, ab0Var, ih1Var, 0);
                    ih1Var.q(false);
                    break;
                }
            default:
                num.getClass();
                wb0Var.a(n6Var, ab0Var, ih1Var, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ub0(wb0 wb0Var, n6 n6Var, ab0 ab0Var, int i) {
        this.p = wb0Var;
        this.q = n6Var;
        this.r = ab0Var;
    }
}
