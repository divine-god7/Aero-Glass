package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pm1 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ab0 p;

    public /* synthetic */ pm1(ab0 ab0Var, byte b) {
        this.o = b;
        this.p = ab0Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        g53 a;
        byte b = this.o;
        d53 d53Var = d53.a;
        t45 t45Var = t45.a;
        ab0 ab0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.f(ih1Var, 6);
                    break;
                }
            case 1:
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    ih1Var2.X();
                    break;
                } else {
                    g53 G = u42.G(th4.d(d53Var, 1.0f), 0.0f, 0.0f, 0.0f, rf3.U, 7);
                    y80 a2 = w80.a(x92.b, g70.C, ih1Var2, 48);
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l = ih1Var2.l();
                    g53 U = w70.U(ih1Var2, G);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(gl2.g0);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(c53.t, ih1Var2, a2);
                    lo4.d(c53.s, ih1Var2, l);
                    lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                    lo4.c(ih1Var2);
                    lo4.d(c53.r, ih1Var2, U);
                    ab0Var.e(z80.a, ih1Var2, 6);
                    ih1Var2.q(true);
                    break;
                }
            default:
                z80 z80Var = (z80) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                z80Var.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= ih1Var3.f(z80Var) ? 4 : 2;
                }
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 19) != 18)) {
                    ih1Var3.X();
                    break;
                } else {
                    a = z80Var.a(d53Var, true);
                    ab0Var.e(a, ih1Var3, 48);
                    break;
                }
        }
        return t45Var;
    }
}
