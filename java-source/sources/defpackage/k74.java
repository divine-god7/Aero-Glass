package defpackage;

import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class k74 implements qg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ long p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ k74(long j, uz4 uz4Var, vy4 vy4Var, boolean z) {
        this.p = j;
        this.r = uz4Var;
        this.s = vy4Var;
        this.q = z;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        eb0 eb0Var;
        eb0 eb0Var2;
        eb0 eb0Var3;
        long j;
        ih1 ih1Var;
        boolean z;
        byte b = this.o;
        t45 t45Var = t45.a;
        d53 d53Var = d53.a;
        boolean z2 = this.q;
        Object obj4 = this.s;
        Object obj5 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                j74 j74Var = (j74) obj5;
                Locale locale = (Locale) obj4;
                e00 e00Var = (e00) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                e00Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var2.f(e00Var) ? 4 : 2;
                }
                if (ih1Var2.U(intValue & 1, (intValue & 19) != 18)) {
                    boolean z3 = ey0.a(e00Var.c(), e00Var.b() * 1.3f) >= 0;
                    c81 c81Var = th4.c;
                    u44 a = t44.a(x92.a, g70.y, ih1Var2, 0);
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l = ih1Var2.l();
                    g53 U = w70.U(ih1Var2, c81Var);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    boolean z4 = ih1Var2.S;
                    sf2 sf2Var = gl2.g0;
                    if (z4) {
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
                    g53 C = u42.C(th4.b(new wl2(1.0f, true), 1.0f), 16.0f);
                    lp lpVar = x92.b;
                    fy fyVar = g70.B;
                    boolean z5 = z3;
                    y80 a2 = w80.a(lpVar, fyVar, ih1Var2, 0);
                    int hashCode2 = Long.hashCode(ih1Var2.T);
                    to3 l2 = ih1Var2.l();
                    g53 U2 = w70.U(ih1Var2, C);
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(eb0Var4, ih1Var2, a2);
                    lo4.d(eb0Var5, ih1Var2, l2);
                    ru3.u(hashCode2, ih1Var2, eb0Var6, ih1Var2);
                    lo4.d(eb0Var7, ih1Var2, U2);
                    long j2 = this.p;
                    if (z2) {
                        eb0Var = eb0Var6;
                        eb0Var2 = eb0Var7;
                        eb0Var3 = eb0Var4;
                        if (j74Var.b.isEmpty()) {
                            ih1Var2.d0(-789872798);
                            nv4.b(ho4.d(2131755238, ih1Var2), null, j2, 0L, 0L, null, 0L, 2, false, 2, 0, uo.j, ih1Var2, 0, 24960, 110586);
                            j = j2;
                            ih1Var = ih1Var2;
                            ih1Var.q(false);
                        } else {
                            j = j2;
                            ih1Var2.d0(-789554800);
                            long j3 = j74Var.a;
                            locale.getClass();
                            nv4.b(m74.e(j3, locale), null, 0L, 0L, 0L, null, 0L, 0, false, 1, 0, iw4.a(uo.c, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var2, 0, 24576, 114686);
                            ih1Var = ih1Var2;
                            ih1Var.q(false);
                        }
                    } else {
                        ih1Var2.d0(-790211008);
                        eb0Var = eb0Var6;
                        eb0Var2 = eb0Var7;
                        eb0Var3 = eb0Var4;
                        nv4.b(ho4.d(2131755237, ih1Var2), null, j2, 0L, 0L, null, 0L, 2, false, 2, 0, uo.j, ih1Var2, 0, 24960, 110586);
                        ih1Var = ih1Var2;
                        ih1Var.q(false);
                        j = j2;
                    }
                    List list = s31.o;
                    m74.d(z2 ? j74Var.c : list, z5 ? m74.c : m74.b, u42.G(th4.d(new wl2(1.0f, true), 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13), ih1Var, 0);
                    ih1Var.q(true);
                    if (z5) {
                        ih1Var.d0(-963324026);
                        g53 D = u42.D(b33.p(th4.d(th4.b(d53Var, 1.0f), 0.29f), b80.b(0.06f, ((b80) ih1Var.j(vd0.a)).a), e44.c), 14.0f, 16.0f);
                        y80 a3 = w80.a(x92.e, fyVar, ih1Var, 6);
                        int hashCode3 = Long.hashCode(ih1Var.T);
                        to3 l3 = ih1Var.l();
                        g53 U3 = w70.U(ih1Var, D);
                        ih1Var.g0();
                        if (ih1Var.S) {
                            ih1Var.k(sf2Var);
                        } else {
                            ih1Var.p0();
                        }
                        lo4.d(eb0Var3, ih1Var, a3);
                        lo4.d(eb0Var5, ih1Var, l3);
                        ru3.u(hashCode3, ih1Var, eb0Var, ih1Var);
                        lo4.d(eb0Var2, ih1Var, U3);
                        if (z2) {
                            list = j74Var.b;
                        }
                        ih1Var.d0(-1572467227);
                        for (int i = 0; i < 4; i++) {
                            go goVar = (go) v70.x0(i, list);
                            locale.getClass();
                            m74.a(goVar, locale, j, ih1Var, 0);
                        }
                        z = true;
                        ge.n(ih1Var, false, true, false);
                    } else {
                        z = true;
                        ih1Var.d0(-962656131);
                        ih1Var.q(false);
                    }
                    ih1Var.q(z);
                    break;
                } else {
                    ih1Var2.X();
                    break;
                }
            default:
                uz4 uz4Var = (uz4) obj5;
                vy4 vy4Var = (vy4) obj4;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var3.U(1 & intValue2, (intValue2 & 17) != 16)) {
                    ih6.c(this.p, uz4Var, ih6.p(th4.e(th4.d(d53Var, 1.0f), 360.0f), uz4Var), d7.I(513196711, new rz4(vy4Var, z2, (byte) 0), ih1Var3), ih1Var3, 3072);
                    break;
                } else {
                    ih1Var3.X();
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ k74(boolean z, long j, j74 j74Var, Locale locale) {
        this.q = z;
        this.p = j;
        this.r = j74Var;
        this.s = locale;
    }
}
