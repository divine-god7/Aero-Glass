package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ke4 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ zf1 p;
    public final /* synthetic */ zf1 q;

    public /* synthetic */ ke4(zf1 zf1Var, zf1 zf1Var2) {
        this.p = zf1Var;
        this.q = zf1Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    vl1.a(ho4.d(2131755603, ih1Var), this.p, null, false, false, ih1Var, 0, 28);
                    vl1.a(ho4.d(2131755641, ih1Var), this.q, null, false, false, ih1Var, 0, 28);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                re4.e(this.p, this.q, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ke4(zf1 zf1Var, zf1 zf1Var2, int i) {
        this.p = zf1Var;
        this.q = zf1Var2;
    }
}
