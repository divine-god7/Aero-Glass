package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class zt0 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ float p;
    public final /* synthetic */ Object q;

    public /* synthetic */ zt0(float f, Object obj, byte b) {
        this.o = b;
        this.p = f;
        this.q = obj;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        g70 g70Var = yb0.a;
        t45 t45Var = t45.a;
        int i = 0;
        float f = this.p;
        Object obj4 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                fu0 fu0Var = (fu0) obj4;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    c81 c81Var = th4.c;
                    boolean f2 = ih1Var.f(fu0Var) | ih1Var.c(f);
                    Object P = ih1Var.P();
                    if (f2 || P == g70Var) {
                        P = new wt0(fu0Var, f, (byte) 1);
                        ih1Var.m0(P);
                    }
                    ik4.a(ih1Var, d7.p(c81Var, (bg1) P));
                    for (Object obj5 : eu0.t) {
                        int i2 = i + 1;
                        if (i < 0) {
                            w70.g0();
                            throw null;
                        }
                        mt0.d(fu0Var, (d52) obj5, ru3.b(f, 22.0f, 2.0f, (i * f) + 4.0f), 14.0f, 22.0f, null, 0L, ih1Var, 27648, 48);
                        i = i2;
                    }
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                x33 x33Var = (x33) obj4;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var2.g(booleanValue) ? 4 : 2;
                }
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    d52 d52Var = booleanValue ? (d52) uf2.I.getValue() : (d52) uf2.H.getValue();
                    String d = ho4.d(booleanValue ? 2131755224 : 2131755226, ih1Var2);
                    boolean h = ih1Var2.h(x33Var);
                    Object P2 = ih1Var2.P();
                    if (h || P2 == g70Var) {
                        P2 = new zr1(x33Var, (byte) 7);
                        ih1Var2.m0(P2);
                    }
                    ps1.z(d52Var, d, this.p, 0L, null, (zf1) P2, ih1Var2, 0, 24);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                k33 k33Var = (k33) obj;
                d33 d33Var = (d33) obj2;
                k33Var.getClass();
                d33Var.getClass();
                ar3 e = d33Var.e(od0.a(((od0) obj3).a, 0, 0, 0, 0, 10));
                return k33Var.z0(e.o, e.p, t31.o, new r7(e, (zf1) obj4, f, (byte) 4));
            default:
                d52 d52Var2 = (d52) obj4;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 17) != 16)) {
                    r32.a(d52Var2, null, th4.k(d53.a, f), b80.d, ih1Var3, 3120, 0);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
        }
    }

    public /* synthetic */ zt0(Object obj, float f, byte b) {
        this.o = b;
        this.q = obj;
        this.p = f;
    }
}
