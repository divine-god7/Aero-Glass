package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class fs0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ bg1 q;

    public /* synthetic */ fs0(bg1 bg1Var, bg1 bg1Var2, byte b) {
        this.o = b;
        this.p = bg1Var;
        this.q = bg1Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        bg1 bg1Var = this.q;
        t45 t45Var = t45.a;
        bg1 bg1Var2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                t24 t24Var = (t24) obj;
                Float f = (Float) obj2;
                float floatValue = f.floatValue();
                t24Var.getClass();
                float e = nz5.e(nz5.i(floatValue, 1850.0f, 2100.0f));
                float floatValue2 = (((Number) bg1Var2.k(f)).floatValue() * (-0.24000001f)) + (0.39f * e) + 0.85f;
                t24Var.p(floatValue2);
                t24Var.q(floatValue2);
                t24Var.c((1.0f - ((Number) bg1Var.k(f)).floatValue()) * e);
                break;
            case 1:
                kf2 kf2Var = (kf2) obj;
                vy3 vy3Var = (vy3) obj2;
                kf2Var.getClass();
                vy3Var.getClass();
                int ordinal = kf2Var.ordinal();
                if (ordinal == 1) {
                    if (bg1Var2 != null) {
                        bg1Var2.k(vy3Var);
                        break;
                    }
                } else if (ordinal != 3) {
                    bg1Var.k(lw6.c(kf2Var));
                    break;
                }
                break;
            default:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    if (bg1Var2 == null) {
                        ih1Var.d0(-685373383);
                        ih1Var.q(false);
                    } else {
                        ih1Var.d0(-685373382);
                        Object P = ih1Var.P();
                        g70 g70Var = yb0.a;
                        if (P == g70Var) {
                            P = ux5.x(vy3.e);
                            ih1Var.m0(P);
                        }
                        w83 w83Var = (w83) P;
                        String d = ho4.d(2131755763, ih1Var);
                        d52 n = uf2.n();
                        long j = re4.u;
                        Object P2 = ih1Var.P();
                        if (P2 == g70Var) {
                            P2 = new he4(w83Var, (byte) 3);
                            ih1Var.m0(P2);
                        }
                        g53 F = d7.F(d53.a, (bg1) P2);
                        boolean f2 = ih1Var.f(bg1Var2);
                        Object P3 = ih1Var.P();
                        if (f2 || P3 == g70Var) {
                            P3 = new uj(bg1Var2, w83Var, (byte) 7);
                            ih1Var.m0(P3);
                        }
                        vl1.c(d, F, null, (zf1) P3, true, n, j, null, null, ih1Var, 1597488, 388);
                        ih1Var = ih1Var;
                        ih1Var.q(false);
                    }
                    d52 d52Var = (d52) uf2.s.getValue();
                    long j2 = re4.v;
                    wd4 wd4Var = wd4.M;
                    bg1 bg1Var3 = this.q;
                    re4.o(wd4Var, d52Var, j2, bg1Var3, null, null, ih1Var, 390, 48);
                    re4.o(wd4.N, (d52) uf2.V.getValue(), re4.m, bg1Var3, null, null, ih1Var, 390, 48);
                    re4.o(wd4.O, (d52) uf2.U.getValue(), j2, bg1Var3, null, null, ih1Var, 390, 48);
                    break;
                }
        }
        return t45Var;
    }
}
