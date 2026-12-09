package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class u50 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ u50(Object obj, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.p = i;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.p;
        Object obj4 = this.q;
        byte b2 = 1;
        switch (b) {
            case u42.s /* 0 */:
                re reVar = (re) obj4;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    c81 c81Var = th4.c;
                    boolean h = ih1Var.h(reVar);
                    Object P = ih1Var.P();
                    if (h || P == yb0.a) {
                        P = new jo(reVar, b2);
                        ih1Var.m0(P);
                    }
                    n63.b(c81Var, (bg1) P, ih1Var, 6);
                    y50.a(i, 0, ih1Var);
                    break;
                }
                break;
            default:
                rg1 rg1Var = (rg1) obj4;
                a00 a00Var = (a00) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                a00Var.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var2.f(a00Var) ? 4 : 2;
                }
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    ih1Var2.X();
                    break;
                } else {
                    rg1Var.n(a00Var, Integer.valueOf(i), ih1Var2, Integer.valueOf(intValue2 & 14));
                    break;
                }
        }
        return t45Var;
    }
}
