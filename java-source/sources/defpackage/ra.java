package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ra implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ xt3 p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ ra(xt3 xt3Var, w83 w83Var, byte b) {
        this.o = b;
        this.p = xt3Var;
        this.q = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.q;
        xt3 xt3Var = this.p;
        byte b2 = 1;
        ih1 ih1Var = (ih1) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (b) {
            case u42.s /* 0 */:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    b33.a(bb.b.a(Boolean.TRUE), d7.I(1022273628, new ra(xt3Var, w83Var, b2), ih1Var), ih1Var, 56);
                    break;
                }
            default:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    Object P = ih1Var.P();
                    g70 g70Var = yb0.a;
                    if (P == g70Var) {
                        P = new w5((byte) 3);
                        ih1Var.m0(P);
                    }
                    g53 b3 = va4.b(d53.a, false, (bg1) P);
                    boolean h = ih1Var.h(xt3Var);
                    Object P2 = ih1Var.P();
                    if (h || P2 == g70Var) {
                        P2 = new qa(xt3Var, (byte) 0);
                        ih1Var.m0(P2);
                    }
                    g53 i = x92.i(kp0.Q(b3, (bg1) P2), xt3Var.getCanCalculatePosition() ? 1.0f : 0.0f);
                    pg1 pg1Var = (pg1) w83Var.getValue();
                    Object P3 = ih1Var.P();
                    if (P3 == g70Var) {
                        P3 = ab.b;
                        ih1Var.m0(P3);
                    }
                    i33 i33Var = (i33) P3;
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, i);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(gl2.g0);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(c53.t, ih1Var, i33Var);
                    lo4.d(c53.s, ih1Var, l);
                    lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                    lo4.c(ih1Var);
                    lo4.d(c53.r, ih1Var, U);
                    pg1Var.f(ih1Var, 0);
                    ih1Var.q(true);
                    break;
                }
        }
        return t45Var;
    }
}
