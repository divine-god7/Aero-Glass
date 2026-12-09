package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class cl implements rg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ si1 q;
    public final /* synthetic */ w83 r;

    public /* synthetic */ cl(bg1 bg1Var, si1 si1Var, w83 w83Var, byte b) {
        this.o = b;
        this.p = bg1Var;
        this.q = si1Var;
        this.r = w83Var;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b = this.o;
        t45 t45Var = t45.a;
        g70 g70Var = yb0.a;
        w83 w83Var = this.r;
        bg1 bg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                yf yfVar = (yf) obj;
                dm3 dm3Var = (dm3) obj2;
                ih1 ih1Var = (ih1) obj3;
                int intValue = ((Integer) obj4).intValue();
                yfVar.getClass();
                dm3Var.getClass();
                if ((intValue & 6) == 0) {
                    i = intValue | ((intValue & 8) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 4 : 2);
                } else {
                    i = intValue;
                }
                if ((intValue & 48) == 0) {
                    i |= ih1Var.f(dm3Var) ? 32 : 16;
                }
                if (!ih1Var.U(i & 1, (i & 147) != 146)) {
                    ih1Var.X();
                    break;
                } else {
                    kf2 kf2Var = (kf2) dm3Var.o;
                    vy3 vy3Var = (vy3) dm3Var.p;
                    String d = ho4.d(2131755478, ih1Var);
                    d52 l = uf2.l();
                    boolean f = ih1Var.f(bg1Var) | ih1Var.d(kf2Var.ordinal());
                    Object P = ih1Var.P();
                    if (f || P == g70Var) {
                        P = new c(bg1Var, kf2Var, w83Var, (byte) 3);
                        ih1Var.m0(P);
                    }
                    u0 U = o35.U(new c43(d, null, l, null, (zf1) P, 26));
                    g53 V = kp0.V(d53.a, "appLibraryAddFeature");
                    Object P2 = ih1Var.P();
                    if (P2 == g70Var) {
                        P2 = new tc(w83Var, (byte) 2);
                        ih1Var.m0(P2);
                    }
                    fm1.c(vy3Var, U, this.q, (zf1) P2, null, V, 0.0f, yfVar, false, false, ih1Var, ((i << 21) & 29360128) | 199680, 848);
                    break;
                }
            default:
                yf yfVar2 = (yf) obj;
                dm3 dm3Var2 = (dm3) obj2;
                ih1 ih1Var2 = (ih1) obj3;
                int intValue2 = ((Integer) obj4).intValue();
                yfVar2.getClass();
                dm3Var2.getClass();
                if ((intValue2 & 6) == 0) {
                    i2 = intValue2 | ((intValue2 & 8) == 0 ? ih1Var2.f(yfVar2) : ih1Var2.h(yfVar2) ? 4 : 2);
                } else {
                    i2 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i2 |= ih1Var2.f(dm3Var2) ? 32 : 16;
                }
                if (!ih1Var2.U(i2 & 1, (i2 & 147) != 146)) {
                    ih1Var2.X();
                    break;
                } else {
                    bk bkVar = (bk) dm3Var2.o;
                    vy3 vy3Var2 = (vy3) dm3Var2.p;
                    String d2 = ho4.d(2131755246, ih1Var2);
                    d52 d52Var = (d52) uf2.F.getValue();
                    boolean f2 = ih1Var2.f(bg1Var) | ih1Var2.f(bkVar);
                    Object P3 = ih1Var2.P();
                    if (f2 || P3 == g70Var) {
                        P3 = new c(bg1Var, bkVar, w83Var, (byte) 4);
                        ih1Var2.m0(P3);
                    }
                    u0 U2 = o35.U(new c43(d2, null, d52Var, null, (zf1) P3, 26));
                    Object P4 = ih1Var2.P();
                    if (P4 == g70Var) {
                        P4 = new tc(w83Var, (byte) 3);
                        ih1Var2.m0(P4);
                    }
                    fm1.c(vy3Var2, U2, this.q, (zf1) P4, null, null, 0.0f, yfVar2, false, false, ih1Var2, ((i2 << 21) & 29360128) | 3072, 880);
                    break;
                }
        }
        return t45Var;
    }
}
