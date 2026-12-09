package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class il implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ hn4 p;

    public /* synthetic */ il(hn4 hn4Var, byte b) {
        this.o = b;
        this.p = hn4Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        hn4 hn4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                k33 k33Var = (k33) obj;
                d33 d33Var = (d33) obj2;
                k33Var.getClass();
                d33Var.getClass();
                ar3 e = d33Var.e(od0.a(((od0) obj3).a, 0, 0, 0, 0, 14));
                return k33Var.z0(b33.W(((Number) hn4Var.getValue()).floatValue() * (e.o + r12)), e.p, t31.o, new hk(e, k33Var.d0(16.0f), (byte) 1));
            default:
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    dh6.c((rx4) hn4Var.getValue(), ih1Var, 0);
                } else {
                    ih1Var.X();
                }
                return t45.a;
        }
    }
}
