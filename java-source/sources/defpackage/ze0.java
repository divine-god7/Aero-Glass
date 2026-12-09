package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ze0 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ float q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ ze0(boolean z, float f, Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = z;
        this.q = f;
        this.r = obj;
        this.s = obj2;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj4 = this.s;
        Object obj5 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                si1 si1Var = (si1) obj5;
                String str = (String) obj4;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    boolean z = this.p;
                    if (z) {
                        ih1Var.d0(1679952915);
                        wz.a(b33.p(th4.c, b80.d, e44.c), ih1Var, 6);
                    } else {
                        ih1Var.d0(538981826);
                    }
                    ih1Var.q(false);
                    c81 c81Var = th4.c;
                    float f = cg0.D;
                    float f2 = this.q;
                    float f3 = f * f2;
                    g53 G = u42.G(c81Var, f3, 0.0f, f3, 0.0f, 10);
                    u44 a = t44.a(new np(cg0.E * f2, true, new kp((byte) 0)), g70.z, ih1Var, 48);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, G);
                    sb0.d.getClass();
                    ih1Var.g0();
                    boolean z2 = ih1Var.S;
                    sf2 sf2Var = gl2.g0;
                    if (z2) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    eb0 eb0Var = c53.t;
                    lo4.d(eb0Var, ih1Var, a);
                    eb0 eb0Var2 = c53.s;
                    lo4.d(eb0Var2, ih1Var, l);
                    Integer valueOf = Integer.valueOf(hashCode);
                    eb0 eb0Var3 = c53.u;
                    lo4.d(eb0Var3, ih1Var, valueOf);
                    lo4.c(ih1Var);
                    eb0 eb0Var4 = c53.r;
                    lo4.d(eb0Var4, ih1Var, U);
                    float f4 = cg0.F * f2;
                    d53 d53Var = d53.a;
                    g53 s = cg0.s(th4.k(d53Var, f4), z, ro.q, cg0.t(ih1Var), si1Var, q44.a, null);
                    i33 c = wz.c(g70.t, false);
                    int hashCode2 = Long.hashCode(ih1Var.T);
                    to3 l2 = ih1Var.l();
                    g53 U2 = w70.U(ih1Var, s);
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(eb0Var, ih1Var, c);
                    lo4.d(eb0Var2, ih1Var, l2);
                    ru3.u(hashCode2, ih1Var, eb0Var3, ih1Var);
                    lo4.d(eb0Var4, ih1Var, U2);
                    d52 j = uf2.j();
                    long j2 = b80.d;
                    r32.a(j, null, cr4.b(th4.k(d53Var, f4 * 0.4f), Boolean.valueOf(z)), j2, ih1Var, 3120, 0);
                    ih1Var.q(true);
                    nv4.b(str, new wl2(1.0f, false), z ? b80.b : j2, 0L, 0L, null, 0L, 2, false, 2, 0, uo.i, ih1Var, 0, 24960, 110584);
                    if (((tu0) ih1Var.j(qc0.h)).n() < 1.5f) {
                        ih1Var.d0(-715802390);
                        d52 d52Var = (d52) uf2.m.getValue();
                        if (z) {
                            j2 = b80.b;
                        }
                        r32.a(d52Var, null, th4.k(d53Var, cg0.v * f2), j2, ih1Var, 48, 0);
                        ih1Var.q(false);
                    } else {
                        ih1Var.d0(-715546330);
                        ih1Var.q(false);
                    }
                    ih1Var.q(true);
                    break;
                }
            default:
                zf1 zf1Var = (zf1) obj5;
                bg1 bg1Var = (bg1) obj4;
                yf yfVar = (yf) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                yfVar.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= (intValue2 & 8) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 4 : 2;
                }
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    ih1Var2.X();
                    break;
                } else {
                    dq1.f(yfVar, this.p, this.q, zf1Var, bg1Var, ih1Var2, intValue2 & 14);
                    break;
                }
        }
        return t45Var;
    }
}
