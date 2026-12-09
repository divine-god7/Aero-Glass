package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ix2 implements qg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ long p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ ix2(si1 si1Var, w83 w83Var, long j, w83 w83Var2, boolean z) {
        this.r = si1Var;
        this.s = w83Var;
        this.p = j;
        this.t = w83Var2;
        this.q = z;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        eb0 eb0Var;
        eb0 eb0Var2;
        d53 d53Var;
        eb0 eb0Var3;
        long j;
        float f;
        byte b = this.o;
        t45 t45Var = t45.a;
        g70 g70Var = yb0.a;
        boolean z = this.q;
        Object obj4 = this.t;
        Object obj5 = this.s;
        Object obj6 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                boolean z2 = true;
                si1 si1Var = (si1) obj6;
                w83 w83Var = (w83) obj5;
                w83 w83Var2 = (w83) obj4;
                yf yfVar = (yf) obj;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                yfVar.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= (intValue & 8) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 4 : 2;
                }
                if ((intValue & 19) == 18) {
                    z2 = false;
                }
                if (ih1Var.U(intValue & 1, z2)) {
                    o21 o21Var = (o21) w83Var.getValue();
                    if (x92.j(o21Var, m21.a)) {
                        ih1Var.d0(796611466);
                        rm1.d(si1Var, null, ho4.d(2131755192, ih1Var), null, null, false, null, yfVar, null, d7.I(1611880006, new xr1(this.p, w83Var2), ih1Var), ih1Var, ((intValue << 21) & 29360128) | 805306368, 378);
                        ih1Var.q(false);
                    } else if (x92.j(o21Var, n21.a)) {
                        ih1Var.d0(796620151);
                        String d = ho4.d(2131755177, ih1Var);
                        Object P = ih1Var.P();
                        if (P == g70Var) {
                            P = new by1(w83Var, (byte) 6);
                            ih1Var.m0(P);
                        }
                        rm1.d(si1Var, null, d, (zf1) P, null, false, null, yfVar, null, d7.I(1922020911, new fr1(w83Var2, (byte) 12), ih1Var), ih1Var, ((intValue << 21) & 29360128) | 805309440, 370);
                        ih1Var.q(false);
                    } else if (o21Var instanceof l21) {
                        ih1Var.d0(796630589);
                        String d2 = ho4.d(2131755185, ih1Var);
                        Object P2 = ih1Var.P();
                        if (P2 == g70Var) {
                            P2 = new by1(w83Var, (byte) 7);
                            ih1Var.m0(P2);
                        }
                        rm1.d(si1Var, null, d2, (zf1) P2, null, false, null, yfVar, null, d7.I(-952156082, new xq1((l21) o21Var, z, w83Var2, w83Var), ih1Var), ih1Var, ((intValue << 21) & 29360128) | 805309440, 370);
                        ih1Var.q(false);
                    } else {
                        if (o21Var != null) {
                            throw ge.e(796610483, ih1Var, false);
                        }
                        ih1Var.d0(796648041);
                        ih1Var.q(false);
                    }
                } else {
                    ih1Var.X();
                }
                return t45Var;
            default:
                vy4 vy4Var = (vy4) obj6;
                bg1 bg1Var = (bg1) obj5;
                pg1 pg1Var = (pg1) obj4;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    d53 d53Var2 = d53.a;
                    g53 K = or4.K(u42.G(d53Var2, 0.0f, 24.0f, 0.0f, 0.0f, 13));
                    y80 a = w80.a(x92.b, g70.B, ih1Var2, 0);
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l = ih1Var2.l();
                    g53 U = w70.U(ih1Var2, K);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    boolean z3 = ih1Var2.S;
                    sf2 sf2Var = gl2.g0;
                    if (z3) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    eb0 eb0Var4 = c53.t;
                    lo4.d(eb0Var4, ih1Var2, a);
                    eb0 eb0Var5 = c53.s;
                    lo4.d(eb0Var5, ih1Var2, l);
                    Integer valueOf = Integer.valueOf(hashCode);
                    eb0 eb0Var6 = c53.u;
                    lo4.d(eb0Var6, ih1Var2, valueOf);
                    lo4.c(ih1Var2);
                    eb0 eb0Var7 = c53.r;
                    lo4.d(eb0Var7, ih1Var2, U);
                    boolean j2 = x92.j(vy4Var.g, yy4.a);
                    long j3 = this.p;
                    if (j2) {
                        eb0Var = eb0Var5;
                        eb0Var2 = eb0Var4;
                        d53Var = d53Var2;
                        eb0Var3 = eb0Var7;
                        ih1Var2.d0(-1202268484);
                        ih1Var2.q(false);
                    } else {
                        ih1Var2.d0(-1202382843);
                        String d3 = ho4.d(2131755941, ih1Var2);
                        boolean f2 = ih1Var2.f(bg1Var) | ih1Var2.h(vy4Var);
                        Object P3 = ih1Var2.P();
                        if (f2 || P3 == g70Var) {
                            P3 = new qq3((Object) bg1Var, (Object) vy4Var, (byte) 15);
                            ih1Var2.m0(P3);
                        }
                        zf1 zf1Var = (zf1) P3;
                        eb0Var = eb0Var5;
                        d53Var = d53Var2;
                        eb0Var2 = eb0Var4;
                        eb0Var3 = eb0Var7;
                        ih6.a(d3, j3, zf1Var, ih1Var2, 0);
                        ih1Var2.q(false);
                    }
                    g53 g = th4.g(th4.d(d53Var, 1.0f), 50.0f, 0.0f, 2);
                    t34 t34Var = new t34(0);
                    boolean f3 = ih1Var2.f(pg1Var) | ih1Var2.h(vy4Var) | ih1Var2.g(z);
                    Object P4 = ih1Var2.P();
                    if (f3 || P4 == g70Var) {
                        P4 = new re3(pg1Var, vy4Var, z);
                        ih1Var2.m0(P4);
                    }
                    g53 p = e44.p(g, false, null, t34Var, (zf1) P4, 11);
                    u44 a2 = t44.a(x92.d, g70.z, ih1Var2, 54);
                    int hashCode2 = Long.hashCode(ih1Var2.T);
                    to3 l2 = ih1Var2.l();
                    g53 U2 = w70.U(ih1Var2, p);
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(eb0Var2, ih1Var2, a2);
                    lo4.d(eb0Var, ih1Var2, l2);
                    ru3.u(hashCode2, ih1Var2, eb0Var6, ih1Var2);
                    lo4.d(eb0Var3, ih1Var2, U2);
                    if (z) {
                        ih1Var2.d0(-1673563501);
                        f = 0.0f;
                        r32.a(uf2.e(), null, th4.k(d53Var, 18.0f), j3, ih1Var2, 432, 0);
                        j = j3;
                        ih1Var2 = ih1Var2;
                        ih1Var2.q(false);
                    } else {
                        j = j3;
                        f = 0.0f;
                        ih1Var2.d0(-1673313920);
                        ih1Var2.q(false);
                    }
                    ih1 ih1Var3 = ih1Var2;
                    nv4.b(ho4.d(z ? 2131755859 : 2131755887, ih1Var2), u42.G(d53Var, z ? 4.0f : f, 0.0f, 0.0f, 0.0f, 14), j, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var3, 0, 0, 131064);
                    ih1Var3.q(true);
                    ih1Var3.q(true);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
        }
    }

    public /* synthetic */ ix2(vy4 vy4Var, long j, bg1 bg1Var, pg1 pg1Var, boolean z) {
        this.r = vy4Var;
        this.p = j;
        this.s = bg1Var;
        this.t = pg1Var;
        this.q = z;
    }
}
