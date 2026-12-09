package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class tr1 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ zb3 p;
    public final /* synthetic */ x33 q;

    public /* synthetic */ tr1(x33 x33Var, zb3 zb3Var) {
        this.q = x33Var;
        this.p = zb3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        g70 g70Var = yb0.a;
        sf2 sf2Var = gl2.g0;
        d53 d53Var = d53.a;
        x33 x33Var = this.q;
        zb3 zb3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    u44 a = t44.a(x92.a, g70.z, ih1Var, 48);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, d53Var);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(c53.t, ih1Var, a);
                    lo4.d(c53.s, ih1Var, l);
                    lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                    lo4.c(ih1Var);
                    lo4.d(c53.r, ih1Var, U);
                    d52 d52Var = (d52) uf2.K.getValue();
                    String d = ho4.d(2131755227, ih1Var);
                    float f = ps1.a0;
                    boolean h = ih1Var.h(x33Var);
                    Object P = ih1Var.P();
                    if (h || P == g70Var) {
                        P = new zr1(x33Var, (byte) 1);
                        ih1Var.m0(P);
                    }
                    ps1.z(d52Var, d, f, 0L, null, (zf1) P, ih1Var, 384, 24);
                    ps1.J(zb3Var, x33Var, f, ih1Var, 384);
                    d52 h2 = uf2.h();
                    String d2 = ho4.d(2131755220, ih1Var);
                    boolean h3 = ih1Var.h(x33Var);
                    Object P2 = ih1Var.P();
                    if (h3 || P2 == g70Var) {
                        P2 = new zr1(x33Var, (byte) 2);
                        ih1Var.m0(P2);
                    }
                    ps1.z(h2, d2, f, 0L, null, (zf1) P2, ih1Var, 384, 24);
                    ih1Var.q(true);
                    break;
                }
            default:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    u44 a2 = t44.a(x92.a, g70.y, ih1Var2, 0);
                    int hashCode2 = Long.hashCode(ih1Var2.T);
                    to3 l2 = ih1Var2.l();
                    g53 U2 = w70.U(ih1Var2, d53Var);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(c53.t, ih1Var2, a2);
                    lo4.d(c53.s, ih1Var2, l2);
                    lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode2));
                    lo4.c(ih1Var2);
                    lo4.d(c53.r, ih1Var2, U2);
                    float f2 = ps1.a0;
                    ps1.J(zb3Var, x33Var, f2, ih1Var2, 384);
                    d52 h4 = uf2.h();
                    String d3 = ho4.d(2131755220, ih1Var2);
                    boolean h5 = ih1Var2.h(x33Var);
                    Object P3 = ih1Var2.P();
                    if (h5 || P3 == g70Var) {
                        P3 = new zr1(x33Var, (byte) 0);
                        ih1Var2.m0(P3);
                    }
                    ps1.z(h4, d3, f2, 0L, null, (zf1) P3, ih1Var2, 384, 24);
                    ih1Var2.q(true);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ tr1(zb3 zb3Var, x33 x33Var) {
        this.p = zb3Var;
        this.q = x33Var;
    }
}
