package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class mq1 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ ob5 p;
    public final /* synthetic */ bg1 q;

    public /* synthetic */ mq1(ob5 ob5Var, bg1 bg1Var) {
        this.p = ob5Var;
        this.q = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ob5 ob5Var = this.p;
                    for (pb5 pb5Var : ob5Var.a) {
                        vl1.c(pb5Var.a, null, pb5Var.b, null, false, null, 0L, d7.I(1796525489, new b(this.q, ob5Var, pb5Var, ho4.e(2131755988, new Object[]{pb5Var.a}, ih1Var), (byte) 13), ih1Var), null, ih1Var, 12582912, 378);
                        ob5Var = ob5Var;
                    }
                    break;
                } else {
                    ih1Var.X();
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                sq1.e(this.p, this.q, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ mq1(ob5 ob5Var, bg1 bg1Var, int i) {
        this.p = ob5Var;
        this.q = bg1Var;
    }
}
