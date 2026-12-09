package defpackage;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class hk1 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ hk1(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        List P0;
        byte b = this.o;
        byte b2 = 3;
        byte b3 = 5;
        Object obj4 = yb0.a;
        sf2 sf2Var = gl2.g0;
        d53 d53Var = d53.a;
        byte b4 = 16;
        byte b5 = 6;
        t45 t45Var = t45.a;
        Object obj5 = this.r;
        Object obj6 = this.q;
        Object obj7 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                tu0 tu0Var = (tu0) obj7;
                si1 si1Var = (si1) obj6;
                re reVar = (re) obj5;
                e00 e00Var = (e00) obj;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                e00Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(e00Var) ? 4 : 2;
                }
                if (ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    float D = tu0Var.D(132.0f);
                    float D2 = tu0Var.D(56.0f);
                    float h = (od0.h(e00Var.b) - ((2.0f * D) + tu0Var.D(x47.b(48.0f, -56.0f, ((Number) reVar.d()).floatValue())))) / 2.0f;
                    List R = w70.R(new oj1(o35.i((Float.floatToRawIntBits(h) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(D) << 32) | (Float.floatToRawIntBits(D2) & 4294967295L))), new oj1(o35.i((Float.floatToRawIntBits((h + D) + r0) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(D2) & 4294967295L) | (Float.floatToRawIntBits(D) << 32))));
                    g53 V = kp0.V(th4.c, "glassLabMorph");
                    fo1 C = b33.C(ih1Var);
                    V.getClass();
                    wz.a(V.f(new os2(new fu1(R), si1Var, C, null, null)), ih1Var, 0);
                    break;
                } else {
                    ih1Var.X();
                    break;
                }
            case 1:
                eb0 eb0Var = c53.r;
                eb0 eb0Var2 = c53.u;
                eb0 eb0Var3 = c53.s;
                eb0 eb0Var4 = c53.t;
                List list = (List) obj7;
                s32 s32Var = (s32) obj6;
                pg1 pg1Var = (pg1) obj5;
                e00 e00Var2 = (e00) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                c53 c53Var = x92.e;
                e00Var2.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var2.f(e00Var2) ? 4 : 2;
                }
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    int i = ey0.a(e00Var2.b(), ps1.j0 * 2.0f) >= 0 ? 2 : 1;
                    float f = ((ey0) or4.J(new ey0(ps1.h0), new ey0((e00Var2.b() / i) - ps1.i0))).o;
                    c81 c81Var = th4.c;
                    y80 a = w80.a(c53Var, g70.B, ih1Var2, 6);
                    float f2 = f;
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l = ih1Var2.l();
                    g53 U = w70.U(ih1Var2, c81Var);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(eb0Var4, ih1Var2, a);
                    lo4.d(eb0Var3, ih1Var2, l);
                    lo4.d(eb0Var2, ih1Var2, Integer.valueOf(hashCode));
                    lo4.c(ih1Var2);
                    lo4.d(eb0Var, ih1Var2, U);
                    ih1Var2.d0(-2022228622);
                    ArrayList o0 = v70.o0(v70.K0(list, i * 4), 4);
                    int size = o0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj8 = o0.get(i2);
                        i2++;
                        List list2 = (List) obj8;
                        g53 d = th4.d(d53Var, 1.0f);
                        ArrayList arrayList = o0;
                        u44 a2 = t44.a(c53Var, g70.y, ih1Var2, 6);
                        eb0 eb0Var5 = eb0Var;
                        int hashCode2 = Long.hashCode(ih1Var2.T);
                        to3 l2 = ih1Var2.l();
                        g53 U2 = w70.U(ih1Var2, d);
                        sb0.d.getClass();
                        ih1Var2.g0();
                        if (ih1Var2.S) {
                            ih1Var2.k(sf2Var);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(eb0Var4, ih1Var2, a2);
                        lo4.d(eb0Var3, ih1Var2, l2);
                        lo4.d(eb0Var2, ih1Var2, Integer.valueOf(hashCode2));
                        lo4.c(ih1Var2);
                        lo4.d(eb0Var5, ih1Var2, U2);
                        ih1Var2.d0(-548974476);
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            ps1.L((bk) it.next(), s32Var == null ? av1.v : s32Var, f2, pg1Var, ih1Var2, 0);
                        }
                        float f3 = f2;
                        ih1Var2.q(false);
                        ih1Var2.d0(-548971687);
                        int size2 = 4 - list2.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            ik4.a(ih1Var2, th4.m(d53Var, f3));
                        }
                        ih1Var2.q(false);
                        ih1Var2.q(true);
                        eb0Var = eb0Var5;
                        f2 = f3;
                        o0 = arrayList;
                    }
                    ih1Var2.q(false);
                    ih1Var2.q(true);
                    break;
                } else {
                    ih1Var2.X();
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ob5 ob5Var = (ob5) obj7;
                Map map = (Map) obj6;
                pb5 pb5Var = (pb5) obj5;
                e00 e00Var3 = (e00) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                float f4 = yb5.g;
                e00Var3.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= ih1Var3.f(e00Var3) ? 4 : 2;
                }
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 19) != 18)) {
                    boolean z3 = ey0.a(e00Var3.c(), yb5.e) >= 0;
                    boolean z4 = ey0.a(e00Var3.b(), yb5.f) >= 0;
                    List list3 = ob5Var.a;
                    boolean z5 = list3.size() > 1;
                    c81 c81Var2 = th4.c;
                    y80 a3 = w80.a(x92.b, g70.B, ih1Var3, 0);
                    int hashCode3 = Long.hashCode(ih1Var3.T);
                    to3 l3 = ih1Var3.l();
                    g53 U3 = w70.U(ih1Var3, c81Var2);
                    sb0.d.getClass();
                    ih1Var3.g0();
                    if (ih1Var3.S) {
                        ih1Var3.k(sf2Var);
                    } else {
                        ih1Var3.p0();
                    }
                    lo4.d(c53.t, ih1Var3, a3);
                    lo4.d(c53.s, ih1Var3, l3);
                    lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode3));
                    lo4.c(ih1Var3);
                    lo4.d(c53.r, ih1Var3, U3);
                    ih1Var3.d0(1526143684);
                    if (z3 && z5 && !z4) {
                        ih1Var3.d0(1526143776);
                        z = false;
                        yb5.b(list3, map, ih1Var3, 0);
                        ih1Var3.q(false);
                    } else {
                        ih1Var3.d0(1526236032);
                        ih1Var3.q(false);
                        if (z3) {
                            ih1Var3.d0(1526261111);
                            yb5.f(pb5Var, (ve1) map.get(pb5Var), true, ih1Var3, 384);
                            ih1Var3.q(false);
                        } else {
                            ih1Var3.d0(1526345121);
                            zl5.a(new wl2(1.0f, true), null, d7.I(1088721917, new dm2(pb5Var, map, (byte) 20), ih1Var3), ih1Var3, 384, 2);
                            ih1Var3.q(false);
                        }
                        if (z3) {
                            ih1Var3.d0(1526621021);
                            ik4.a(ih1Var3, z4 ? th4.e(d53Var, f4) : new wl2(1.0f, true));
                            ve1 ve1Var = (ve1) map.get(pb5Var);
                            if (ve1Var == null) {
                                ih1Var3.d0(1526833928);
                                z2 = false;
                            } else {
                                z2 = false;
                                ih1Var3.d0(1526833929);
                                yb5.d(ve1Var.g, ih1Var3, 0);
                            }
                            ih1Var3.q(z2);
                            ih1Var3.q(z2);
                        } else {
                            ih1Var3.d0(1526869920);
                            ih1Var3.q(false);
                        }
                        if (z4) {
                            ih1Var3.d0(1526900951);
                            ik4.a(ih1Var3, th4.e(d53Var, f4));
                            if (z5) {
                                ih1Var3.d0(1526978606);
                                z = false;
                                yb5.b(v70.r0(list3, 1), map, ih1Var3, 0);
                                ih1Var3.q(false);
                            } else {
                                z = false;
                                ih1Var3.d0(1527103691);
                                ve1 ve1Var2 = (ve1) map.get(pb5Var);
                                if (ve1Var2 == null) {
                                    ih1Var3.d0(1527103690);
                                } else {
                                    ih1Var3.d0(1527103691);
                                    yb5.c(0, ih1Var3, ve1Var2.h);
                                }
                                ih1Var3.q(false);
                                ih1Var3.q(false);
                            }
                            ih1Var3.q(z);
                        } else {
                            z = false;
                            ih1Var3.d0(1527155616);
                            ih1Var3.q(false);
                        }
                    }
                    ih1Var3.q(z);
                    ih1Var3.q(true);
                    break;
                } else {
                    ih1Var3.X();
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                fu0 fu0Var = (fu0) obj7;
                String str = (String) obj6;
                hn4 hn4Var = (hn4) obj5;
                ih1 ih1Var4 = (ih1) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var4.U(intValue4 & 1, (intValue4 & 17) != 16)) {
                    mt0.d(fu0Var, uf2.m(), 16.0f, 14.0f, 20.0f, null, 0L, ih1Var4, 28032, 48);
                    float f5 = fu0Var.a;
                    g53 z6 = ux5.z(d53Var, 46.0f * f5, 12.599999f * f5);
                    u44 a4 = t44.a(x92.a, g70.z, ih1Var4, 48);
                    int hashCode4 = Long.hashCode(ih1Var4.T);
                    to3 l4 = ih1Var4.l();
                    g53 U4 = w70.U(ih1Var4, z6);
                    sb0.d.getClass();
                    ih1Var4.g0();
                    if (ih1Var4.S) {
                        ih1Var4.k(sf2Var);
                    } else {
                        ih1Var4.p0();
                    }
                    lo4.d(c53.t, ih1Var4, a4);
                    lo4.d(c53.s, ih1Var4, l4);
                    lo4.d(c53.u, ih1Var4, Integer.valueOf(hashCode4));
                    lo4.c(ih1Var4);
                    lo4.d(c53.r, ih1Var4, U4);
                    nv4.b(str.substring(0, ((Number) hn4Var.getValue()).intValue()), null, b80.d, 0L, 0L, null, 0L, 0, false, 1, 0, mt0.q(fu0Var, 19.0f, null, ih1Var4, 6), ih1Var4, 384, 24576, 114682);
                    g53 l5 = th4.l(d53Var, 2.5f * f5, 22.800001f * f5);
                    Object P = ih1Var4.P();
                    if (P == obj4) {
                        P = new se0(b4);
                        ih1Var4.m0(P);
                    }
                    g53 f6 = l5.f(fu0Var.b((pg1) P));
                    Object P2 = ih1Var4.P();
                    if (P2 == obj4) {
                        P2 = new at0((byte) 11);
                        ih1Var4.m0(P2);
                    }
                    ik4.a(ih1Var4, d7.p(f6, (bg1) P2));
                    ih1Var4.q(true);
                    break;
                } else {
                    ih1Var4.X();
                    break;
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                cz4 cz4Var = (cz4) obj7;
                zf1 zf1Var = (zf1) obj6;
                String str2 = (String) obj5;
                ih1 ih1Var5 = (ih1) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                ((z80) obj).getClass();
                if (ih1Var5.U(intValue5 & 1, (intValue5 & 17) != 16)) {
                    u44 a5 = t44.a(new np(12.0f, true, new kp((byte) 0)), g70.y, ih1Var5, 6);
                    int hashCode5 = Long.hashCode(ih1Var5.T);
                    to3 l6 = ih1Var5.l();
                    d53 d53Var2 = d53.a;
                    g53 U5 = w70.U(ih1Var5, d53Var2);
                    sb0.d.getClass();
                    ih1Var5.g0();
                    if (ih1Var5.S) {
                        ih1Var5.k(sf2Var);
                    } else {
                        ih1Var5.p0();
                    }
                    eb0 eb0Var6 = c53.t;
                    lo4.d(eb0Var6, ih1Var5, a5);
                    eb0 eb0Var7 = c53.s;
                    lo4.d(eb0Var7, ih1Var5, l6);
                    Integer valueOf = Integer.valueOf(hashCode5);
                    eb0 eb0Var8 = c53.u;
                    lo4.d(eb0Var8, ih1Var5, valueOf);
                    lo4.c(ih1Var5);
                    eb0 eb0Var9 = c53.r;
                    lo4.d(eb0Var9, ih1Var5, U5);
                    d52 d52Var = cz4Var.a;
                    t11 t11Var = vd0.a;
                    r32.a(d52Var, null, th4.k(u42.G(d53Var2, 0.0f, 2.0f, 0.0f, 0.0f, 13), 28.0f), tw4.b(x92.H(((b80) ih1Var5.j(t11Var)).a) > 0.5f, ih1Var5), ih1Var5, 432, 0);
                    wl2 wl2Var = new wl2(1.0f, true);
                    y80 a6 = w80.a(new np(2.0f, true, new kp((byte) 0)), g70.B, ih1Var5, 6);
                    int hashCode6 = Long.hashCode(ih1Var5.T);
                    to3 l7 = ih1Var5.l();
                    g53 U6 = w70.U(ih1Var5, wl2Var);
                    ih1Var5.g0();
                    if (ih1Var5.S) {
                        ih1Var5.k(sf2Var);
                    } else {
                        ih1Var5.p0();
                    }
                    lo4.d(eb0Var6, ih1Var5, a6);
                    lo4.d(eb0Var7, ih1Var5, l7);
                    ru3.u(hashCode6, ih1Var5, eb0Var8, ih1Var5);
                    lo4.d(eb0Var9, ih1Var5, U6);
                    nv4.b(ho4.d(cz4Var.b, ih1Var5), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var5, 0, 0, 131070);
                    nv4.b(ho4.d(cz4Var.c, ih1Var5), null, b80.b(0.6f, ((b80) ih1Var5.j(t11Var)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var5, 0, 0, 131066);
                    ih1Var5.q(true);
                    uy6.a(zf1Var, str2, ih1Var5, 0);
                    ih1Var5.q(true);
                    break;
                } else {
                    ih1Var5.X();
                    break;
                }
            case 5:
                mo1 mo1Var = (mo1) obj7;
                si1 si1Var2 = (si1) obj6;
                al1 al1Var = (al1) obj5;
                ih1 ih1Var6 = (ih1) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var6.U(intValue6 & 1, (intValue6 & 17) != 16)) {
                    List Q = w70.Q(null);
                    x41 x41Var = mo1.t;
                    x41Var.getClass();
                    if (x41Var.b() <= 1) {
                        P0 = v70.N0(x41Var);
                    } else {
                        P0 = v70.P0(x41Var);
                        Collections.reverse(P0);
                    }
                    bx6.a(null, new np(8.0f, true, new kp((byte) 0)), new np(8.0f, true, new kp((byte) 0)), null, 0, 0, d7.I(-1007910846, new vj((Object) v70.F0(Q, P0), (Object) mo1Var, (Object) si1Var2, (Object) al1Var, (byte) 5), ih1Var6), ih1Var6, 1573296, 57);
                    break;
                } else {
                    ih1Var6.X();
                    break;
                }
            case 6:
                zf1 zf1Var2 = (zf1) obj7;
                si1 si1Var3 = (si1) obj6;
                String str3 = (String) obj5;
                ih1 ih1Var7 = (ih1) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                ((yf) obj).getClass();
                if (ih1Var7.U(intValue7 & 1, (intValue7 & 17) != 16)) {
                    hj1.a(zf1Var2, si1Var3, th4.g(th4.n(d53Var, rf3.z, 0.0f, 2), rf3.y, 0.0f, 2), false, vi1.o, wi1.Large, null, d7.I(-1864501210, new op4(str3, b5), ih1Var7), ih1Var7, 12804480, 72);
                    break;
                } else {
                    ih1Var7.X();
                    break;
                }
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                List list4 = (List) obj7;
                String str4 = (String) obj6;
                bg1 bg1Var = (bg1) obj5;
                z80 z80Var = (z80) obj;
                ih1 ih1Var8 = (ih1) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                z80Var.getClass();
                if ((intValue8 & 6) == 0) {
                    intValue8 |= ih1Var8.f(z80Var) ? 4 : 2;
                }
                if (ih1Var8.U(intValue8 & 1, (intValue8 & 19) != 18)) {
                    String d2 = ho4.d(2131756018, ih1Var8);
                    iw4 a7 = iw4.a(uo.b, 0L, 0L, qe1.w, null, 0L, null, 0L, null, 0, 16777211);
                    g53 G = u42.G(th4.d(d53Var, 1.0f), 0.0f, rf3.S, 0.0f, 0.0f, 13);
                    Object P3 = ih1Var8.P();
                    if (P3 == obj4) {
                        P3 = new zd3(r7 ? (byte) 1 : (byte) 0);
                        ih1Var8.m0(P3);
                    }
                    nv4.b(d2, va4.b(G, false, (bg1) P3), 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, a7, ih1Var8, 0, 0, 130044);
                    nv4.b(ho4.d(2131756017, ih1Var8), u42.G(u42.E(th4.d(d53Var, 1.0f), rf3.T, 0.0f, 2), 0.0f, rf3.V, 0.0f, rf3.W, 5), b80.b(0.74f, b80.d), 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, uo.h, ih1Var8, 432, 0, 130040);
                    vl1.d(kp0.V(ef6.c(z80Var.a(d53Var, false), ef6.b(ih1Var8), true), "onboarding_languages"), null, null, 0.0f, d7.I(-810775489, new kl((Object) list4, (Object) str4, (Object) bg1Var, (byte) 27), ih1Var8), ih1Var8, 24576, 14);
                    break;
                } else {
                    ih1Var8.X();
                    break;
                }
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                List list5 = (List) obj7;
                DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) obj6;
                iw4 iw4Var = (iw4) obj5;
                e00 e00Var4 = (e00) obj;
                ih1 ih1Var9 = (ih1) obj2;
                int intValue9 = ((Integer) obj3).intValue();
                e00Var4.getClass();
                if ((intValue9 & 6) == 0) {
                    intValue9 |= ih1Var9.f(e00Var4) ? 4 : 2;
                }
                if (ih1Var9.U(intValue9 & 1, (intValue9 & 19) != 18)) {
                    float c = e00Var4.c() - 24.0f;
                    Iterator it2 = list5.iterator();
                    while (it2.hasNext()) {
                        int intValue10 = ((Number) it2.next()).intValue();
                        String format = LocalTime.of(intValue10, 0).format(dateTimeFormatter);
                        format.getClass();
                        nv4.b(format, ux5.A(d53Var, ((intValue10 * c) / 24.0f) + 2.0f, 0.0f, 2), 0L, 0L, 0L, null, 0L, 0, false, 1, 0, iw4Var, ih1Var9, 0, 24576, 114684);
                    }
                    break;
                } else {
                    ih1Var9.X();
                    break;
                }
            case 9:
                s20 s20Var = (s20) obj7;
                si1 si1Var4 = (si1) obj6;
                nu nuVar = (nu) obj5;
                ih1 ih1Var10 = (ih1) obj2;
                int intValue11 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var10.U(intValue11 & 1, (intValue11 & 17) != 16)) {
                    xf6.k(ho4.d(2131756052, ih1Var10), false, d7.I(-1437302816, new l74(s20Var, si1Var4, nuVar, b3), ih1Var10), ih1Var10, 432, 0);
                    break;
                } else {
                    ih1Var10.X();
                    break;
                }
            case 10:
                ug0 ug0Var = (ug0) obj7;
                si1 si1Var5 = (si1) obj6;
                nu nuVar2 = (nu) obj5;
                ih1 ih1Var11 = (ih1) obj2;
                int intValue12 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var11.U(intValue12 & 1, (intValue12 & 17) != 16)) {
                    ug0Var.getClass();
                    BigDecimal bigDecimal = s20.c;
                    String q = ru3.q(ru3.t(sp6.a(ug0Var.a), " ", ug0Var.b.a, " = ", ug0.a(ug0Var.c)), " ", ug0Var.d.a);
                    int A = ko4.A(q, " = ", 0, false, 6);
                    if (A != -1) {
                        q = q.substring(0, A);
                    }
                    xf6.k(ho4.d(2131756057, ih1Var11), false, d7.I(-1366759656, new b(q, ug0Var, si1Var5, nuVar2, (byte) 25), ih1Var11), ih1Var11, 432, 0);
                    break;
                } else {
                    ih1Var11.X();
                    break;
                }
            case 11:
                List list6 = (List) obj7;
                nu nuVar3 = (nu) obj6;
                s32 s32Var2 = (s32) obj5;
                ih1 ih1Var12 = (ih1) obj2;
                int intValue13 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var12.U(intValue13 & 1, (intValue13 & 17) != 16)) {
                    xf6.k("Liquid OS", false, d7.I(-2087340750, new l74(list6, nuVar3, s32Var2, b2), ih1Var12), ih1Var12, 390, 2);
                    break;
                } else {
                    ih1Var12.X();
                    break;
                }
            case w17.c /* 12 */:
                f94 f94Var = (f94) obj7;
                nu nuVar4 = (nu) obj6;
                s32 s32Var3 = (s32) obj5;
                ih1 ih1Var13 = (ih1) obj2;
                int intValue14 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var13.U(intValue14 & 1, (intValue14 & 17) != 16)) {
                    xf6.k(ho4.d(2131756076, ih1Var13), false, d7.I(1901992017, new l74(f94Var, nuVar4, s32Var3, (byte) 7), ih1Var13), ih1Var13, 384, 2);
                    break;
                } else {
                    ih1Var13.X();
                    break;
                }
            case 13:
                yj4 yj4Var = (yj4) obj6;
                qg1 qg1Var = (qg1) obj5;
                bz4 bz4Var = (bz4) obj;
                String str5 = (String) obj2;
                vy3 vy3Var = (vy3) obj3;
                bz4Var.getClass();
                ((mc1) ((kc1) obj7)).b(8, false, true);
                if (yj4Var != null) {
                    ((qr0) yj4Var).a();
                }
                qg1Var.e(bz4Var, str5, vy3Var);
                break;
            default:
                ab0 ab0Var = (ab0) obj7;
                w83 w83Var = (w83) obj6;
                w83 w83Var2 = (w83) obj5;
                Object obj9 = (yf) obj;
                ih1 ih1Var14 = (ih1) obj2;
                int intValue15 = ((Integer) obj3).intValue();
                obj9.getClass();
                if ((intValue15 & 6) == 0) {
                    intValue15 |= (intValue15 & 8) == 0 ? ih1Var14.f(obj9) : ih1Var14.h(obj9) ? 4 : 2;
                }
                if (ih1Var14.U(intValue15 & 1, (intValue15 & 19) != 18)) {
                    Object obj10 = (wd4) w83Var2.getValue();
                    Boolean bool = Boolean.FALSE;
                    boolean f7 = ih1Var14.f(w83Var) | ih1Var14.f(w83Var2);
                    Object P4 = ih1Var14.P();
                    if (f7 || P4 == obj4) {
                        P4 = new pf0(w83Var, w83Var2, b3);
                        ih1Var14.m0(P4);
                    }
                    ab0Var.j(obj10, null, bool, obj9, (zf1) P4, ih1Var14, Integer.valueOf(((intValue15 << 9) & 7168) | 197040));
                    break;
                } else {
                    ih1Var14.X();
                    break;
                }
        }
        return t45Var;
    }
}
