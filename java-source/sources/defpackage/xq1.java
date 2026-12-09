package defpackage;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class xq1 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ xq1(l21 l21Var, boolean z, w83 w83Var, w83 w83Var2) {
        this.o = (byte) 4;
        this.s = l21Var;
        this.p = z;
        this.r = w83Var;
        this.q = w83Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v32 */
    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        boolean z;
        fy fyVar;
        boolean z2;
        ZonedDateTime zonedDateTime;
        byte b;
        boolean z3;
        ?? r13;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        ih1 ih1Var;
        boolean z8;
        boolean z9;
        byte b2 = this.o;
        sf2 sf2Var = gl2.g0;
        boolean z10 = this.p;
        d53 d53Var = d53.a;
        t45 t45Var = t45.a;
        Object obj4 = this.r;
        Object obj5 = this.s;
        Object obj6 = this.q;
        boolean z11 = false;
        switch (b2) {
            case u42.s /* 0 */:
                eb0 eb0Var = c53.r;
                eb0 eb0Var2 = c53.u;
                eb0 eb0Var3 = c53.s;
                eb0 eb0Var4 = c53.t;
                Locale locale = (Locale) obj5;
                ZonedDateTime zonedDateTime2 = (ZonedDateTime) obj4;
                List list = (List) obj6;
                e00 e00Var = (e00) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                fy fyVar2 = g70.B;
                e00Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var2.f(e00Var) ? 4 : 2;
                }
                if (!ih1Var2.U(intValue & 1, (intValue & 19) != 18)) {
                    ih1Var2.X();
                    break;
                } else {
                    boolean z12 = ey0.a(e00Var.c(), e00Var.b() * 1.3f) >= 0;
                    g53 C = u42.C(th4.c, 16.0f);
                    boolean z13 = z12;
                    y80 a = w80.a(new np(8.0f, true, new kp((byte) 0)), fyVar2, ih1Var2, 6);
                    fy fyVar3 = fyVar2;
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l = ih1Var2.l();
                    g53 U = w70.U(ih1Var2, C);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(eb0Var4, ih1Var2, a);
                    lo4.d(eb0Var3, ih1Var2, l);
                    ru3.u(hashCode, ih1Var2, eb0Var2, ih1Var2);
                    lo4.d(eb0Var, ih1Var2, U);
                    String format = DateTimeFormatter.ofPattern("EEEE d", locale).format(zonedDateTime2);
                    format.getClass();
                    locale.getClass();
                    String upperCase = format.toUpperCase(locale);
                    upperCase.getClass();
                    nv4.b(upperCase, null, ps1.g, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.k, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var2, 384, 0, 131066);
                    boolean z14 = this.p;
                    if (!z13) {
                        z = true;
                        fyVar = fyVar3;
                        z2 = z14;
                        zonedDateTime = zonedDateTime2;
                        b = 0;
                    } else if (list.size() > 1) {
                        ih1Var2.d0(-546386710);
                        List K0 = v70.K0(list, 4);
                        int size = (K0.size() + 1) / 2;
                        u44 a2 = t44.a(new np(16.0f, true, new kp((byte) 0)), g70.y, ih1Var2, 6);
                        int hashCode2 = Long.hashCode(ih1Var2.T);
                        to3 l2 = ih1Var2.l();
                        g53 U2 = w70.U(ih1Var2, d53Var);
                        ih1Var2.g0();
                        if (ih1Var2.S) {
                            ih1Var2.k(sf2Var);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(eb0Var4, ih1Var2, a2);
                        lo4.d(eb0Var3, ih1Var2, l2);
                        ru3.u(hashCode2, ih1Var2, eb0Var2, ih1Var2);
                        lo4.d(eb0Var, ih1Var2, U2);
                        ih1Var2.d0(-1665982234);
                        List list2 = K0;
                        z3 = true;
                        for (List list3 : w70.R(v70.K0(list2, size), v70.r0(list2, size))) {
                            wl2 wl2Var = new wl2(1.0f, z3);
                            iw4 iw4Var = g30.a;
                            np npVar = new np(4.0f, z3, new kp((byte) 0));
                            fy fyVar4 = fyVar3;
                            y80 a3 = w80.a(npVar, fyVar4, ih1Var2, 0);
                            int hashCode3 = Long.hashCode(ih1Var2.T);
                            to3 l3 = ih1Var2.l();
                            g53 U3 = w70.U(ih1Var2, wl2Var);
                            sb0.d.getClass();
                            ih1Var2.g0();
                            if (ih1Var2.S) {
                                ih1Var2.k(sf2Var);
                            } else {
                                ih1Var2.p0();
                            }
                            lo4.d(eb0Var4, ih1Var2, a3);
                            lo4.d(eb0Var3, ih1Var2, l3);
                            ru3.u(hashCode3, ih1Var2, eb0Var2, ih1Var2);
                            lo4.d(eb0Var, ih1Var2, U3);
                            ps1.p(list3, z14, zonedDateTime2, null, ih1Var2, 0, 8);
                            ih1Var2.q(true);
                            fyVar3 = fyVar4;
                            z3 = true;
                        }
                        ge.n(ih1Var2, false, z3, false);
                        ih1Var2.q(z3);
                        break;
                    } else {
                        z = true;
                        z2 = z14;
                        zonedDateTime = zonedDateTime2;
                        b = 0;
                        fyVar = fyVar3;
                    }
                    ih1Var2.d0(-545883952);
                    iw4 iw4Var2 = g30.a;
                    y80 a4 = w80.a(new np(4.0f, z, new kp(b)), fyVar, ih1Var2, b);
                    int hashCode4 = Long.hashCode(ih1Var2.T);
                    to3 l4 = ih1Var2.l();
                    g53 U4 = w70.U(ih1Var2, d53Var);
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(eb0Var4, ih1Var2, a4);
                    lo4.d(eb0Var3, ih1Var2, l4);
                    ru3.u(hashCode4, ih1Var2, eb0Var2, ih1Var2);
                    lo4.d(eb0Var, ih1Var2, U4);
                    ps1.p(v70.K0(list, 2), z2, zonedDateTime, null, ih1Var2, 0, 8);
                    z3 = true;
                    ih1Var2.q(true);
                    ih1Var2.q(false);
                    ih1Var2.q(z3);
                }
            case 1:
                List list4 = (List) obj6;
                String str = (String) obj5;
                ZonedDateTime zonedDateTime3 = (ZonedDateTime) obj4;
                e00 e00Var2 = (e00) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                e00Var2.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var3.f(e00Var2) ? 4 : 2;
                }
                if (ih1Var3.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    boolean z15 = ey0.a(e00Var2.c(), e00Var2.b() * 1.3f) >= 0;
                    boolean z16 = this.p;
                    boolean z17 = z16 && !list4.isEmpty();
                    g53 F = u42.F(th4.c, 16.0f, ps1.k, 16.0f, ps1.l);
                    u44 a5 = t44.a(new np(16.0f, true, new kp((byte) 0)), g70.y, ih1Var3, 6);
                    int hashCode5 = Long.hashCode(ih1Var3.T);
                    to3 l5 = ih1Var3.l();
                    g53 U5 = w70.U(ih1Var3, F);
                    sb0.d.getClass();
                    ih1Var3.g0();
                    if (ih1Var3.S) {
                        ih1Var3.k(sf2Var);
                    } else {
                        ih1Var3.p0();
                    }
                    eb0 eb0Var5 = c53.t;
                    lo4.d(eb0Var5, ih1Var3, a5);
                    eb0 eb0Var6 = c53.s;
                    lo4.d(eb0Var6, ih1Var3, l5);
                    Integer valueOf = Integer.valueOf(hashCode5);
                    eb0 eb0Var7 = c53.u;
                    lo4.d(eb0Var7, ih1Var3, valueOf);
                    lo4.c(ih1Var3);
                    eb0 eb0Var8 = c53.r;
                    lo4.d(eb0Var8, ih1Var3, U5);
                    g53 b3 = th4.b(new wl2(1.0f, true), 1.0f);
                    lp lpVar = x92.b;
                    fy fyVar5 = g70.B;
                    y80 a6 = w80.a(lpVar, fyVar5, ih1Var3, 0);
                    int hashCode6 = Long.hashCode(ih1Var3.T);
                    to3 l6 = ih1Var3.l();
                    g53 U6 = w70.U(ih1Var3, b3);
                    ih1Var3.g0();
                    if (ih1Var3.S) {
                        ih1Var3.k(sf2Var);
                    } else {
                        ih1Var3.p0();
                    }
                    lo4.d(eb0Var5, ih1Var3, a6);
                    lo4.d(eb0Var6, ih1Var3, l6);
                    ru3.u(hashCode6, ih1Var3, eb0Var7, ih1Var3);
                    lo4.d(eb0Var8, ih1Var3, U6);
                    nv4.b(str, null, ps1.g, 0L, 0L, null, 0L, 0, false, 1, 0, ps1.h, ih1Var3, 384, 12607488, 114682);
                    nv4.b(String.valueOf(zonedDateTime3.getDayOfMonth()), null, 0L, 0L, 0L, null, 0L, 0, false, 1, 0, ps1.i, ih1Var3, 0, 12607488, 114686);
                    s31 s31Var = s31.o;
                    d53 d53Var2 = d53.a;
                    if (z17) {
                        ih1Var3.d0(285263027);
                        g30.b(list4, zonedDateTime3, z15 ? 1 : 2, u42.G(d53Var2, 0.0f, ps1.j, 0.0f, 0.0f, 13).f(new wl2(1.0f, true)), false, z15, ih1Var3, 0, 16);
                        r13 = 0;
                        ih1Var3.q(false);
                        z4 = z16;
                        z5 = true;
                    } else {
                        r13 = 0;
                        if (z15) {
                            z4 = z16;
                            z5 = true;
                            ih1Var3.d0(285812719);
                            ih1Var3.q(false);
                        } else {
                            ih1Var3.d0(285620519);
                            g53 G = u42.G(d53Var2, 0.0f, ps1.j, 0.0f, 0.0f, 13);
                            y80 a7 = w80.a(lpVar, fyVar5, ih1Var3, 0);
                            int hashCode7 = Long.hashCode(ih1Var3.T);
                            to3 l7 = ih1Var3.l();
                            g53 U7 = w70.U(ih1Var3, G);
                            ih1Var3.g0();
                            if (ih1Var3.S) {
                                ih1Var3.k(sf2Var);
                            } else {
                                ih1Var3.p0();
                            }
                            lo4.d(eb0Var5, ih1Var3, a7);
                            lo4.d(eb0Var6, ih1Var3, l7);
                            ru3.u(hashCode7, ih1Var3, eb0Var7, ih1Var3);
                            lo4.d(eb0Var8, ih1Var3, U7);
                            z4 = z16;
                            ps1.p(s31Var, z4, zonedDateTime3, uo.f, ih1Var3, 6, 0);
                            z5 = true;
                            ih1Var3.q(true);
                            r13 = 0;
                            ih1Var3.q(false);
                        }
                    }
                    ih1Var3.q(z5);
                    if (z15) {
                        ih1Var3.d0(-1791282885);
                        g53 b4 = th4.b(new wl2(1.0f, z5), 1.0f);
                        y80 a8 = w80.a(lpVar, fyVar5, ih1Var3, r13);
                        int hashCode8 = Long.hashCode(ih1Var3.T);
                        to3 l8 = ih1Var3.l();
                        g53 U8 = w70.U(ih1Var3, b4);
                        ih1Var3.g0();
                        if (ih1Var3.S) {
                            ih1Var3.k(sf2Var);
                        } else {
                            ih1Var3.p0();
                        }
                        lo4.d(eb0Var5, ih1Var3, a8);
                        lo4.d(eb0Var6, ih1Var3, l8);
                        ru3.u(hashCode8, ih1Var3, eb0Var7, ih1Var3);
                        lo4.d(eb0Var8, ih1Var3, U8);
                        if (z17) {
                            ih1Var3.d0(1530626790);
                            g30.b(v70.r0(list4, 1), zonedDateTime3, 3, new wl2(1.0f, true), true, false, ih1Var3, 24960, 32);
                            z6 = false;
                            ih1Var3.q(false);
                        } else {
                            z6 = false;
                            ih1Var3.d0(1530946710);
                            ps1.p(s31Var, z4, zonedDateTime3, null, ih1Var3, 6, 8);
                            ih1Var3.q(false);
                        }
                        z5 = true;
                        ih1Var3.q(true);
                        ih1Var3.q(z6);
                    } else {
                        ih1Var3.d0(-1790762023);
                        ih1Var3.q(r13);
                    }
                    ih1Var3.q(z5);
                    break;
                } else {
                    ih1Var3.X();
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                eb0 eb0Var9 = c53.r;
                eb0 eb0Var10 = c53.u;
                eb0 eb0Var11 = c53.s;
                eb0 eb0Var12 = c53.t;
                List<tv0> list5 = (List) obj6;
                ay ayVar = (ay) obj5;
                String str2 = (String) obj4;
                e00 e00Var3 = (e00) obj;
                ih1 ih1Var4 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                hy hyVar = g70.v;
                float f = ps1.t;
                g70 g70Var = x92.f;
                e00Var3.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= ih1Var4.f(e00Var3) ? 4 : 2;
                }
                if (ih1Var4.U(intValue3 & 1, (intValue3 & 19) != 18)) {
                    if (ey0.a(e00Var3.c(), e00Var3.b() * 1.3f) >= 0) {
                        ih1Var4.d0(-306703805);
                        ey0 ey0Var = new ey0(e00Var3.b() * 0.41f);
                        float c = e00Var3.c();
                        float f2 = ps1.m;
                        float f3 = ps1.n;
                        float f4 = ((ey0) or4.J(ey0Var, new ey0(ru3.B(f3, 3.0f, c - (2.0f * f2), 4.0f)))).o;
                        g53 E = u42.E(th4.c, f2, 0.0f, 2);
                        mp mpVar = g70Var;
                        if (z10) {
                            mpVar = new np(f3, true, new kp((byte) 0));
                        }
                        u44 a9 = t44.a(mpVar, g70.z, ih1Var4, 48);
                        int hashCode9 = Long.hashCode(ih1Var4.T);
                        to3 l9 = ih1Var4.l();
                        g53 U9 = w70.U(ih1Var4, E);
                        sb0.d.getClass();
                        ih1Var4.g0();
                        if (ih1Var4.S) {
                            ih1Var4.k(sf2Var);
                        } else {
                            ih1Var4.p0();
                        }
                        lo4.d(eb0Var12, ih1Var4, a9);
                        lo4.d(eb0Var11, ih1Var4, l9);
                        ru3.u(hashCode9, ih1Var4, eb0Var10, ih1Var4);
                        lo4.d(eb0Var9, ih1Var4, U9);
                        ps1.f(ayVar, null, str2, f4, ih1Var4, 48);
                        ih1 ih1Var5 = ih1Var4;
                        if (z10) {
                            ih1Var5.d0(-287011997);
                            nv4.b(ho4.d(2131755157, ih1Var5), new wl2(1.0f, true), b80.b(0.6f, ((b80) ih1Var5.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var5, 0, 0, 131064);
                            z8 = false;
                            ih1Var5.q(false);
                            ih1Var = ih1Var5;
                        } else {
                            ih1Var5.d0(-286670625);
                            ih1Var5.d0(-1533267196);
                            for (tv0 tv0Var : list5) {
                                ps1.f(null, tv0Var, ps1.a0(tv0Var.b, ih1Var5), f4, ih1Var5, 6);
                            }
                            ih1Var5.q(false);
                            int size2 = 3 - list5.size();
                            int i = 0;
                            while (i < size2) {
                                ih1 ih1Var6 = ih1Var5;
                                ps1.f(null, null, null, f4, ih1Var6, 438);
                                i++;
                                ih1Var5 = ih1Var6;
                            }
                            ih1Var = ih1Var5;
                            z8 = false;
                            ih1Var.q(false);
                        }
                        ih1Var.q(true);
                        ih1Var.q(z8);
                        break;
                    } else if (list5.isEmpty()) {
                        ih1Var4.d0(-304189364);
                        float C2 = ru3.C(f, 2.0f, ((ey0) or4.J(new ey0(e00Var3.c()), new ey0(e00Var3.b()))).o, 0.48f);
                        g53 C3 = u42.C(th4.c, f);
                        hy hyVar2 = g70.p;
                        i33 c2 = wz.c(hyVar2, false);
                        int hashCode10 = Long.hashCode(ih1Var4.T);
                        to3 l10 = ih1Var4.l();
                        g53 U10 = w70.U(ih1Var4, C3);
                        sb0.d.getClass();
                        ih1Var4.g0();
                        if (ih1Var4.S) {
                            ih1Var4.k(sf2Var);
                        } else {
                            ih1Var4.p0();
                        }
                        lo4.d(eb0Var12, ih1Var4, c2);
                        lo4.d(eb0Var11, ih1Var4, l10);
                        ru3.u(hashCode10, ih1Var4, eb0Var10, ih1Var4);
                        lo4.d(eb0Var9, ih1Var4, U10);
                        b00 b00Var = b00.a;
                        ps1.e(ayVar, null, C2, b00Var.a(d53Var, hyVar2), ih1Var4, 48, 0);
                        if (z10) {
                            ih1Var4.d0(-915077140);
                            nv4.b(str2, b00Var.a(d53Var, g70.r), 0L, 0L, 0L, null, 0L, 0, false, 1, 0, iw4.a(uo.c, 0L, 0L, qe1.t, null, 0L, null, 0L, null, 0, 16777211), ih1Var4, 0, 24576, 114684);
                            nv4.b(ho4.d(2131755157, ih1Var4), b00Var.a(d53Var, hyVar), b80.b(0.6f, ((b80) ih1Var4.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.j, ih1Var4, 0, 0, 131064);
                            z7 = false;
                            ih1Var4.q(false);
                        } else {
                            ih1Var4.d0(-914189393);
                            iw4 iw4Var3 = uo.a;
                            qe1 qe1Var = qe1.t;
                            long j = ps1.v;
                            nv4.b(str2, b00Var.a(d53Var, hyVar), 0L, 0L, 0L, null, 0L, 0, false, 1, 0, iw4.a(iw4Var3, 0L, j, qe1Var, null, 0L, null, j, null, 0, 16646137), ih1Var4, 0, 24576, 114684);
                            z7 = false;
                            ih1Var4.q(false);
                        }
                        ih1Var4.q(true);
                        ih1Var4.q(z7);
                        break;
                    } else {
                        ih1Var4.d0(-305278425);
                        float f5 = ((((ey0) or4.J(new ey0(e00Var3.c()), new ey0(e00Var3.b()))).o - (f * 2.0f)) - ps1.q) / 2.0f;
                        g53 C4 = u42.C(th4.c, f);
                        y80 a10 = w80.a(g70Var, g70.B, ih1Var4, 6);
                        int hashCode11 = Long.hashCode(ih1Var4.T);
                        to3 l11 = ih1Var4.l();
                        g53 U11 = w70.U(ih1Var4, C4);
                        sb0.d.getClass();
                        ih1Var4.g0();
                        if (ih1Var4.S) {
                            ih1Var4.k(sf2Var);
                        } else {
                            ih1Var4.p0();
                        }
                        lo4.d(eb0Var12, ih1Var4, a10);
                        lo4.d(eb0Var11, ih1Var4, l11);
                        ru3.u(hashCode11, ih1Var4, eb0Var10, ih1Var4);
                        lo4.d(eb0Var9, ih1Var4, U11);
                        ih1Var4.d0(217850701);
                        Iterator it = w70.R(0, 2).iterator();
                        while (it.hasNext()) {
                            int intValue4 = ((Number) it.next()).intValue();
                            g53 d = th4.d(d53Var, 1.0f);
                            u44 a11 = t44.a(g70Var, g70.y, ih1Var4, 6);
                            int hashCode12 = Long.hashCode(ih1Var4.T);
                            to3 l12 = ih1Var4.l();
                            g53 U12 = w70.U(ih1Var4, d);
                            sb0.d.getClass();
                            ih1Var4.g0();
                            if (ih1Var4.S) {
                                ih1Var4.k(sf2Var);
                            } else {
                                ih1Var4.p0();
                            }
                            lo4.d(eb0Var12, ih1Var4, a11);
                            lo4.d(eb0Var11, ih1Var4, l12);
                            ru3.u(hashCode12, ih1Var4, eb0Var10, ih1Var4);
                            lo4.d(eb0Var9, ih1Var4, U12);
                            ih1Var4.d0(5528816);
                            Iterator it2 = w70.R(Integer.valueOf(intValue4), Integer.valueOf(intValue4 + 1)).iterator();
                            while (it2.hasNext()) {
                                int intValue5 = ((Number) it2.next()).intValue();
                                if (intValue5 == 0) {
                                    ih1Var4.d0(-1287569871);
                                    ps1.e(ayVar, null, f5, null, ih1Var4, 48, 8);
                                    ih1Var4.q(false);
                                } else if (1 > intValue5 || intValue5 > list5.size()) {
                                    ih1Var4.d0(-1287563570);
                                    ps1.e(null, null, f5, null, ih1Var4, 54, 8);
                                    ih1Var4.q(false);
                                } else {
                                    ih1Var4.d0(-1287566961);
                                    int i2 = intValue5 - 1;
                                    ps1.e(new ay(((tv0) list5.get(i2)).b(), false), ((tv0) list5.get(i2)).a, f5, null, ih1Var4, 0, 8);
                                    ih1Var4.q(false);
                                }
                            }
                            ih1Var4.q(false);
                            ih1Var4.q(true);
                        }
                        ge.n(ih1Var4, false, true, false);
                        break;
                    }
                } else {
                    ih1Var4.X();
                    break;
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                pg1 pg1Var = (pg1) obj5;
                String str3 = (String) obj4;
                ll1 ll1Var = (ll1) obj6;
                w44 w44Var = (w44) obj;
                ih1 ih1Var7 = (ih1) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                w44Var.getClass();
                if ((intValue6 & 6) == 0) {
                    intValue6 |= ih1Var7.f(w44Var) ? 4 : 2;
                }
                if (ih1Var7.U(intValue6 & 1, (intValue6 & 19) != 18)) {
                    if (pg1Var == null) {
                        ih1Var7.d0(-634520420);
                        z9 = false;
                    } else {
                        z9 = false;
                        ih1Var7.d0(1780646917);
                        pg1Var.f(ih1Var7, 0);
                    }
                    ih1Var7.q(z9);
                    nv4.b(str3, w44Var.a(d53Var), 0L, 0L, 0L, null, 0L, 2, false, 2, 0, uo.f, ih1Var7, 0, 24960, 110588);
                    if (z10) {
                        ih1Var7.d0(-634280324);
                        r32.a(uf2.e(), null, th4.k(d53Var, vl1.g), ll1Var.e, ih1Var7, 432, 0);
                        ih1Var7.q(false);
                        break;
                    } else {
                        ih1Var7.d0(-634169499);
                        ih1Var7.q(false);
                        break;
                    }
                } else {
                    ih1Var7.X();
                    break;
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                l21 l21Var = (l21) obj5;
                w83 w83Var = (w83) obj4;
                w83 w83Var2 = (w83) obj6;
                ih1 ih1Var8 = (ih1) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                ((z80) obj).getClass();
                if (ih1Var8.U(1 & intValue7, (intValue7 & 17) != 16)) {
                    ju2 ju2Var = l21Var.a ? ((cz2) w83Var.getValue()).h : ((cz2) w83Var.getValue()).i;
                    boolean h = ih1Var8.h(l21Var);
                    Object P = ih1Var8.P();
                    if (h || P == yb0.a) {
                        P = new rd((Object) l21Var, (Object) w83Var, (Object) w83Var2, (byte) 26);
                        ih1Var8.m0(P);
                    }
                    sx2.a(ju2Var, z10, (bg1) P, ih1Var8, 0);
                    break;
                } else {
                    ih1Var8.X();
                    break;
                }
                break;
            case 5:
                si1 si1Var = (si1) obj5;
                zf1 zf1Var = (zf1) obj4;
                zf1 zf1Var2 = (zf1) obj6;
                yf yfVar = (yf) obj;
                ih1 ih1Var9 = (ih1) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                yfVar.getClass();
                if ((intValue8 & 6) == 0) {
                    intValue8 |= (intValue8 & 8) == 0 ? ih1Var9.f(yfVar) : ih1Var9.h(yfVar) ? 4 : 2;
                }
                if (ih1Var9.U(intValue8 & 1, (intValue8 & 19) != 18)) {
                    rf3.j(si1Var, zf1Var, zf1Var2, rf3.x(d53Var, yfVar, z10), ih1Var9, 0);
                    break;
                } else {
                    ih1Var9.X();
                    break;
                }
            default:
                eb0 eb0Var13 = c53.r;
                eb0 eb0Var14 = c53.u;
                eb0 eb0Var15 = c53.s;
                eb0 eb0Var16 = c53.t;
                List list6 = (List) obj6;
                s32 s32Var = (s32) obj5;
                nu nuVar = (nu) obj4;
                e00 e00Var4 = (e00) obj;
                ih1 ih1Var10 = (ih1) obj2;
                int intValue9 = ((Integer) obj3).intValue();
                e00Var4.getClass();
                if ((intValue9 & 6) == 0) {
                    intValue9 |= ih1Var10.f(e00Var4) ? 4 : 2;
                }
                if (ih1Var10.U(intValue9 & 1, (intValue9 & 19) != 18)) {
                    float min = Math.min(64.0f, (e00Var4.c() - 48.0f) / 4.0f);
                    float f6 = ip1.a;
                    y80 a12 = w80.a(new np(16.0f, true, new kp((byte) 0)), g70.B, ih1Var10, 0);
                    int hashCode13 = Long.hashCode(ih1Var10.T);
                    to3 l13 = ih1Var10.l();
                    g53 U13 = w70.U(ih1Var10, d53Var);
                    sb0.d.getClass();
                    ih1Var10.g0();
                    if (ih1Var10.S) {
                        ih1Var10.k(sf2Var);
                    } else {
                        ih1Var10.p0();
                    }
                    lo4.d(eb0Var16, ih1Var10, a12);
                    lo4.d(eb0Var15, ih1Var10, l13);
                    lo4.d(eb0Var14, ih1Var10, Integer.valueOf(hashCode13));
                    lo4.c(ih1Var10);
                    lo4.d(eb0Var13, ih1Var10, U13);
                    ih1Var10.d0(1289486455);
                    ArrayList o0 = v70.o0(list6, 4);
                    int size3 = o0.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj7 = o0.get(i3);
                        int i4 = i3 + 1;
                        List<bk> list7 = (List) obj7;
                        g53 d2 = th4.d(d53Var, 1.0f);
                        List list8 = list6;
                        ArrayList arrayList = o0;
                        u44 a13 = t44.a(x92.f, g70.y, ih1Var10, 6);
                        t45 t45Var2 = t45Var;
                        int hashCode14 = Long.hashCode(ih1Var10.T);
                        to3 l14 = ih1Var10.l();
                        g53 U14 = w70.U(ih1Var10, d2);
                        sb0.d.getClass();
                        ih1Var10.g0();
                        if (ih1Var10.S) {
                            ih1Var10.k(sf2Var);
                        } else {
                            ih1Var10.p0();
                        }
                        lo4.d(eb0Var16, ih1Var10, a13);
                        lo4.d(eb0Var15, ih1Var10, l14);
                        lo4.d(eb0Var14, ih1Var10, Integer.valueOf(hashCode14));
                        lo4.c(ih1Var10);
                        lo4.d(eb0Var13, ih1Var10, U14);
                        ih1Var10.d0(-1096720328);
                        for (bk bkVar : list7) {
                            xf6.c(bkVar, min, s32Var, nuVar, z10 && x92.j(bkVar, v70.v0(list8)), ih1Var10, 0);
                        }
                        ih1 ih1Var11 = ih1Var10;
                        float f7 = min;
                        ih1Var11.q(false);
                        ih1Var11.d0(-1096705152);
                        int size4 = 4 - list7.size();
                        for (int i5 = 0; i5 < size4; i5++) {
                            ik4.a(ih1Var11, th4.m(d53Var, f7));
                        }
                        ih1Var11.q(false);
                        ih1Var11.q(true);
                        i3 = i4;
                        ih1Var10 = ih1Var11;
                        min = f7;
                        t45Var = t45Var2;
                        o0 = arrayList;
                        z11 = false;
                        list6 = list8;
                    }
                    t45 t45Var3 = t45Var;
                    ih1 ih1Var12 = ih1Var10;
                    ih1Var12.q(z11);
                    ih1Var12.q(true);
                    break;
                } else {
                    ih1Var10.X();
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ xq1(byte b, Object obj, Object obj2, Object obj3, boolean z) {
        this.o = b;
        this.s = obj;
        this.r = obj2;
        this.q = obj3;
        this.p = z;
    }

    public /* synthetic */ xq1(pg1 pg1Var, String str, boolean z, ll1 ll1Var) {
        this.o = (byte) 3;
        this.s = pg1Var;
        this.r = str;
        this.p = z;
        this.q = ll1Var;
    }

    public /* synthetic */ xq1(List list, s32 s32Var, nu nuVar, boolean z) {
        this.o = (byte) 6;
        this.q = list;
        this.s = s32Var;
        this.r = nuVar;
        this.p = z;
    }

    public /* synthetic */ xq1(boolean z, List list, Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = z;
        this.q = list;
        this.s = obj;
        this.r = obj2;
    }
}
