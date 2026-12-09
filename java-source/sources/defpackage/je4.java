package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class je4 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ dm3 p;

    public /* synthetic */ je4(dm3 dm3Var) {
        this.p = dm3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        dm3 dm3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(1 & intValue, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    String d = ho4.d(((Number) dm3Var.p).intValue(), ih1Var);
                    iw4 iw4Var = uo.f;
                    g53 d2 = th4.d(d53.a, 1.0f);
                    float f = ip1.a;
                    nv4.b(d, kp0.V(u42.D(d2, 16.0f, re4.x), "helpAnswer"), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var, 0, 0, 131068);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                re4.c(dm3Var, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ je4(dm3 dm3Var, int i) {
        this.p = dm3Var;
    }
}
