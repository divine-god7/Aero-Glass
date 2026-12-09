package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class jx2 implements rg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ jx2(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.q = obj;
        this.p = obj2;
        this.r = obj3;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b = this.o;
        zf1 zf1Var = null;
        d53 d53Var = d53.a;
        t45 t45Var = t45.a;
        g70 g70Var = yb0.a;
        Object obj5 = this.r;
        Object obj6 = this.p;
        Object obj7 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                si1 si1Var = (si1) obj7;
                w83 w83Var = (w83) obj6;
                w83 w83Var2 = (w83) obj5;
                yf yfVar = (yf) obj;
                vy3 vy3Var = (vy3) obj2;
                ih1 ih1Var = (ih1) obj3;
                int intValue = ((Integer) obj4).intValue();
                yfVar.getClass();
                vy3Var.getClass();
                if ((intValue & 6) == 0) {
                    i = intValue | ((intValue & 8) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 4 : 2);
                } else {
                    i = intValue;
                }
                if ((intValue & 48) == 0) {
                    i |= ih1Var.f(vy3Var) ? 32 : 16;
                }
                if (!ih1Var.U(i & 1, (i & 147) != 146)) {
                    ih1Var.X();
                    break;
                } else {
                    Object P = ih1Var.P();
                    if (P == g70Var) {
                        P = new h80(w83Var, w83Var2, (byte) 8);
                        ih1Var.m0(P);
                    }
                    bg1 bg1Var = (bg1) P;
                    String d = ho4.d(2131755189, ih1Var);
                    d52 e = ((Boolean) w83Var.getValue()).booleanValue() ? uf2.e() : null;
                    Object P2 = ih1Var.P();
                    if (P2 == g70Var) {
                        P2 = new hi(bg1Var, (byte) 8);
                        ih1Var.m0(P2);
                    }
                    c43 c43Var = new c43(d, null, e, null, (zf1) P2, 26);
                    String d2 = ho4.d(2131755188, ih1Var);
                    d52 e2 = !((Boolean) w83Var.getValue()).booleanValue() ? uf2.e() : null;
                    Object P3 = ih1Var.P();
                    if (P3 == g70Var) {
                        P3 = new hi(bg1Var, (byte) 9);
                        ih1Var.m0(P3);
                    }
                    u0 U = o35.U(c43Var, new c43(d2, null, e2, null, (zf1) P3, 26));
                    Object P4 = ih1Var.P();
                    if (P4 == g70Var) {
                        P4 = new by1(w83Var2, (byte) 8);
                        ih1Var.m0(P4);
                    }
                    fm1.c(vy3Var, U, si1Var, (zf1) P4, null, kp0.V(d53Var, "lockDepthMenu"), 0.0f, yfVar, false, true, ih1Var, ((i >> 3) & 14) | 805506048 | ((i << 21) & 29360128), 336);
                    break;
                }
            case 1:
                bg1 bg1Var2 = (bg1) obj7;
                w83 w83Var3 = (w83) obj6;
                y4 y4Var = (y4) obj5;
                i62 i62Var = (i62) obj;
                ey0 ey0Var = (ey0) obj2;
                ih1 ih1Var2 = (ih1) obj3;
                int intValue2 = ((Integer) obj4).intValue();
                i62Var.getClass();
                int i3 = i62Var.a;
                String str = ((b04) i62Var.b).a;
                Integer num = (Integer) w83Var3.getValue();
                boolean z = num != null && num.intValue() == i3;
                float f = ey0Var.o;
                if (bg1Var2 == null) {
                    ih1Var2.d0(21618298);
                    ih1Var2.q(false);
                } else {
                    ih1Var2.d0(21618299);
                    boolean d3 = ih1Var2.d(i3) | ih1Var2.h(y4Var);
                    Object P5 = ih1Var2.P();
                    if (d3 || P5 == g70Var) {
                        P5 = new oq1(i3, y4Var, w83Var3, (byte) 3);
                        ih1Var2.m0(P5);
                    }
                    zf1Var = (zf1) P5;
                    ih1Var2.q(false);
                }
                j04.e(str, z, f, zf1Var, ih1Var2, (intValue2 << 3) & 896);
                break;
            default:
                si1 si1Var2 = (si1) obj7;
                bg1 bg1Var3 = (bg1) obj6;
                hn4 hn4Var = (hn4) obj5;
                yf yfVar2 = (yf) obj;
                vy3 vy3Var2 = (vy3) obj2;
                ih1 ih1Var3 = (ih1) obj3;
                int intValue3 = ((Integer) obj4).intValue();
                yfVar2.getClass();
                vy3Var2.getClass();
                if ((intValue3 & 6) == 0) {
                    i2 = ((intValue3 & 8) == 0 ? ih1Var3.f(yfVar2) : ih1Var3.h(yfVar2) ? 4 : 2) | intValue3;
                } else {
                    i2 = intValue3;
                }
                if ((intValue3 & 48) == 0) {
                    i2 |= ih1Var3.f(vy3Var2) ? 32 : 16;
                }
                if (!ih1Var3.U(i2 & 1, (i2 & 147) != 146)) {
                    ih1Var3.X();
                    break;
                } else {
                    vy3 b2 = ((j12) hn4Var.getValue()).T ? vy3.b(vy3Var2, 0.0f, 0.0f, ((tu0) ih1Var3.j(qc0.h)).D(tj5.e) + vy3Var2.d, 7) : vy3Var2;
                    String d4 = ho4.d(2131755430, ih1Var3);
                    String d5 = ho4.d(2131755429, ih1Var3);
                    d52 n = uf2.n();
                    String d6 = ho4.d(2131755428, ih1Var3);
                    g53 V = kp0.V(d53Var, "featuresTip");
                    boolean f2 = ih1Var3.f(bg1Var3);
                    Object P6 = ih1Var3.P();
                    if (f2 || P6 == g70Var) {
                        P6 = new hi(bg1Var3, (byte) 17);
                        ih1Var3.m0(P6);
                    }
                    ym1.c(b2, d4, d5, n, d6, si1Var2, (zf1) P6, V, yfVar2, ih1Var3, ((i2 << 24) & 234881024) | 12582912);
                    break;
                }
        }
        return t45Var;
    }
}
