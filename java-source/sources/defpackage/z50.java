package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class z50 implements rg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ long p;
    public final /* synthetic */ Object q;

    public /* synthetic */ z50(long j, Object obj, byte b) {
        this.o = b;
        this.p = j;
        this.q = obj;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj5 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                iw4 iw4Var = (iw4) obj5;
                String str = (String) obj2;
                ih1 ih1Var = (ih1) obj3;
                int intValue = ((Integer) obj4).intValue();
                ((ff) obj).getClass();
                str.getClass();
                if ((intValue & 48) == 0) {
                    intValue |= ih1Var.f(str) ? 32 : 16;
                }
                if (!ih1Var.U(intValue & 1, (intValue & 145) != 144)) {
                    ih1Var.X();
                    break;
                } else {
                    nv4.b(str, null, this.p, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var, (intValue >> 3) & 14, 0, 131066);
                    break;
                }
            default:
                vy4 vy4Var = (vy4) obj5;
                int intValue2 = ((Integer) obj2).intValue();
                ih1 ih1Var2 = (ih1) obj3;
                int intValue3 = ((Integer) obj4).intValue();
                ((cn2) obj).getClass();
                if ((intValue3 & 48) == 0) {
                    intValue3 |= ih1Var2.d(intValue2) ? 32 : 16;
                }
                if (!ih1Var2.U(intValue3 & 1, (intValue3 & 145) != 144)) {
                    ih1Var2.X();
                    break;
                } else {
                    d53 d53Var = d53.a;
                    g53 G = u42.G(d53Var, 0.0f, 14.0f, 0.0f, 0.0f, 13);
                    u44 a = t44.a(x92.a, g70.y, ih1Var2, 48);
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l = ih1Var2.l();
                    g53 U = w70.U(ih1Var2, G);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    boolean z = ih1Var2.S;
                    sf2 sf2Var = gl2.g0;
                    if (z) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    eb0 eb0Var = c53.t;
                    lo4.d(eb0Var, ih1Var2, a);
                    eb0 eb0Var2 = c53.s;
                    lo4.d(eb0Var2, ih1Var2, l);
                    Integer valueOf = Integer.valueOf(hashCode);
                    eb0 eb0Var3 = c53.u;
                    lo4.d(eb0Var3, ih1Var2, valueOf);
                    lo4.c(ih1Var2);
                    eb0 eb0Var4 = c53.r;
                    lo4.d(eb0Var4, ih1Var2, U);
                    g53 k = th4.k(d53Var, 26.0f);
                    long j = this.p;
                    g53 p = b33.p(k, b80.b(0.16f, j), q44.a);
                    i33 c = wz.c(g70.t, false);
                    int hashCode2 = Long.hashCode(ih1Var2.T);
                    to3 l2 = ih1Var2.l();
                    g53 U2 = w70.U(ih1Var2, p);
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(eb0Var, ih1Var2, c);
                    lo4.d(eb0Var2, ih1Var2, l2);
                    ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
                    lo4.d(eb0Var4, ih1Var2, U2);
                    nv4.b(String.valueOf(intValue2 + 1), null, j, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.j, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var2, 0, 0, 131066);
                    ih1Var2.q(true);
                    nv4.b(ho4.d(((Number) vy4Var.e.get(intValue2)).intValue(), ih1Var2), u42.G(d53Var, 12.0f, 0.0f, 0.0f, 0.0f, 14).f(new wl2(1.0f, true)), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.f, ih1Var2, 0, 0, 131068);
                    ih1Var2.q(true);
                    break;
                }
        }
        return t45Var;
    }
}
