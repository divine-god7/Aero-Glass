package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class cj1 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ qg1 p;

    public /* synthetic */ cj1(qg1 qg1Var, byte b) {
        this.o = b;
        this.p = qg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        qg1 qg1Var = this.p;
        ih1 ih1Var = (ih1) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (b) {
            case u42.s /* 0 */:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    qg1Var.e(x44.a, ih1Var, 0);
                    break;
                }
            default:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    qg1Var.e(b00.a, ih1Var, 0);
                    break;
                }
        }
        return t45Var;
    }
}
