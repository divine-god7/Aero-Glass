package defpackage;

import android.content.Context;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class kl implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ kl(d52 d52Var, String str, zf1 zf1Var, int i) {
        this.o = (byte) 25;
        this.p = d52Var;
        this.r = str;
        this.q = zf1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        sf2 sf2Var = gl2.g0;
        Object obj3 = yb0.a;
        byte b2 = 3;
        byte b3 = 1;
        t45 t45Var = t45.a;
        Object obj4 = this.q;
        Object obj5 = this.p;
        Object obj6 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                si1 si1Var = (si1) obj5;
                zf1 zf1Var = (zf1) obj4;
                hn4 hn4Var = (hn4) obj6;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    c81 c81Var = th4.c;
                    boolean f = ih1Var.f(zf1Var);
                    Object P = ih1Var.P();
                    if (f || P == obj3) {
                        P = new al(zf1Var, b3);
                        ih1Var.m0(P);
                    }
                    d7.b(si1Var, n63.C(c81Var, (bg1) P), new wn1(0.0f), b33.Q(x47.b(0.03f, 0.3f, ((Number) hn4Var.getValue()).floatValue()), ih1Var, 48, 0), null, null, null, new b80(b80.d), kw5.a, ih1Var, 113246208, 112);
                    break;
                } else {
                    ih1Var.X();
                    break;
                }
            case 1:
                p12 p12Var = (p12) obj4;
                si1 si1Var2 = (si1) obj5;
                s32 s32Var = (s32) obj6;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    g53 C = u42.C(th4.c, fl5.b);
                    i33 c = wz.c(g70.p, false);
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
                    lo4.d(c53.t, ih1Var2, c);
                    lo4.d(c53.s, ih1Var2, l);
                    lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                    lo4.c(ih1Var2);
                    lo4.d(c53.r, ih1Var2, U);
                    fl5.i((vd5) p12Var, null, si1Var2, s32Var, true, false, null, false, ih1Var2, 221232, 192);
                    ih1Var2.q(true);
                    break;
                } else {
                    ih1Var2.X();
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                g53 g53Var = (g53) obj5;
                w83 w83Var = (w83) obj4;
                ab0 ab0Var = (ab0) obj6;
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    Object P2 = ih1Var3.P();
                    if (P2 == obj3) {
                        P2 = new uc(w83Var, false ? (byte) 1 : (byte) 0);
                        ih1Var3.m0(P2);
                    }
                    g53 F = d7.F(g53Var, (bg1) P2);
                    i33 c2 = wz.c(g70.p, true);
                    int hashCode2 = Long.hashCode(ih1Var3.T);
                    to3 l2 = ih1Var3.l();
                    g53 U2 = w70.U(ih1Var3, F);
                    sb0.d.getClass();
                    ih1Var3.g0();
                    if (ih1Var3.S) {
                        ih1Var3.k(sf2Var);
                    } else {
                        ih1Var3.p0();
                    }
                    lo4.d(c53.t, ih1Var3, c2);
                    lo4.d(c53.s, ih1Var3, l2);
                    lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode2));
                    lo4.c(ih1Var3);
                    lo4.d(c53.r, ih1Var3, U2);
                    ab0Var.f(ih1Var3, 0);
                    ih1Var3.q(true);
                    break;
                } else {
                    ih1Var3.X();
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                bg1 bg1Var = (bg1) obj5;
                gq2 gq2Var = (gq2) obj;
                vy3 vy3Var = (vy3) obj2;
                gq2Var.getClass();
                vy3Var.getClass();
                j5 j5Var = new j5(vy3Var, gq2Var, (w83) obj4, (w83) obj6, (byte) 1);
                if (x92.j(gq2Var.a, iq2.a)) {
                    bg1Var.k(j5Var);
                    break;
                } else {
                    j5Var.a();
                    break;
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                qm.c((String) obj4, (si1) obj5, (bg1) obj6, (ih1) obj, e44.Z(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                y50.b((o50) obj4, (si1) obj5, (g53) obj6, (ih1) obj, e44.Z(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                xl5.a(e44.Z(1), (bg1) obj5, (bg1) obj4, (ih1) obj, (g53) obj6);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                cg0.m((sg0) obj5, (bg1) obj4, (g53) obj6, (ih1) obj, e44.Z(1));
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                cg0.h((zf1) obj4, (zf1) obj5, (g53) obj6, (ih1) obj, e44.Z(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                vs6.b((g53) obj5, (tu4) obj4, (ab0) obj6, (ih1) obj, e44.Z(385));
                break;
            case 10:
                ((Integer) obj2).getClass();
                rl0.b((j12) obj5, (rd4) obj4, (b80) obj6, (ih1) obj, e44.Z(1));
                break;
            case 11:
                z05 z05Var = (z05) obj5;
                t24 t24Var = (t24) obj;
                Float f2 = (Float) obj2;
                float floatValue = f2.floatValue();
                t24Var.getClass();
                float x = (b33.x(((Number) ((bg1) obj4).k(f2)).floatValue(), 0.0f, 1.0f) * 0.08f) + (nz5.i(floatValue, z05Var.c + z05Var.d, z05Var.e) * 0.06f) + 1.0f;
                float floatValue2 = ((Number) ((bg1) obj6).k(f2)).floatValue();
                float C2 = ru3.C(floatValue2, 0.5f, 1.0f, x);
                t24Var.p(C2);
                t24Var.q(C2);
                t24Var.c(1.0f - floatValue2);
                break;
            case w17.c /* 12 */:
                g11 g11Var = (g11) obj5;
                bg1 bg1Var2 = (bg1) obj4;
                iq3 iq3Var = (iq3) obj6;
                bk bkVar = (bk) obj;
                vy3 vy3Var2 = (vy3) obj2;
                bkVar.getClass();
                vy3Var2.getClass();
                kp0.M(x92.D(g11Var), null, new p((Object) g11Var, (Object) bkVar, (Object) vy3Var2, (ne0) null, (byte) 7), 3);
                if (bg1Var2 != null) {
                    iq3Var.a(bkVar);
                    break;
                }
                break;
            case 13:
                ((Integer) obj2).getClass();
                mw6.g((j12) obj5, (rd4) obj4, (ij3) obj6, (ih1) obj, e44.Z(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                t61.c((String) obj5, (String) obj4, (ab0) obj6, (ih1) obj, e44.Z(385));
                break;
            case ho4.e /* 15 */:
                ((Integer) obj2).getClass();
                b26.a((List) obj4, (si1) obj5, (g53) obj6, (ih1) obj, e44.Z(1));
                break;
            case 16:
                wi1 wi1Var = (wi1) obj5;
                iw4 iw4Var = (iw4) obj4;
                qg1 qg1Var = (qg1) obj6;
                ih1 ih1Var4 = (ih1) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if (ih1Var4.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                    g53 E = u42.E(d53.a, wi1Var.p, 0.0f, 2);
                    u44 a = t44.a(new np(8.0f, true, new jp((byte) 1)), g70.z, ih1Var4, 54);
                    int hashCode3 = Long.hashCode(ih1Var4.T);
                    to3 l3 = ih1Var4.l();
                    g53 U3 = w70.U(ih1Var4, E);
                    sb0.d.getClass();
                    ih1Var4.g0();
                    if (ih1Var4.S) {
                        ih1Var4.k(sf2Var);
                    } else {
                        ih1Var4.p0();
                    }
                    lo4.d(c53.t, ih1Var4, a);
                    lo4.d(c53.s, ih1Var4, l3);
                    lo4.d(c53.u, ih1Var4, Integer.valueOf(hashCode3));
                    lo4.c(ih1Var4);
                    lo4.d(c53.r, ih1Var4, U3);
                    nv4.a(iw4Var, d7.I(-657892014, new pw2(qg1Var, (byte) 6), ih1Var4), ih1Var4, 48);
                    ih1Var4.q(true);
                    break;
                } else {
                    ih1Var4.X();
                    break;
                }
            case 17:
                w83 w83Var2 = (w83) obj5;
                zf1 zf1Var2 = (zf1) obj4;
                LocalDate localDate = (LocalDate) obj6;
                ih1 ih1Var5 = (ih1) obj;
                int intValue5 = ((Integer) obj2).intValue();
                if (ih1Var5.U(intValue5 & 1, (intValue5 & 3) != 2)) {
                    LocalDate localDate2 = (LocalDate) w83Var2.getValue();
                    localDate2.getClass();
                    boolean f3 = ih1Var5.f(w83Var2) | ih1Var5.f(zf1Var2);
                    Object P3 = ih1Var5.P();
                    if (f3 || P3 == obj3) {
                        P3 = new qq1(b2, zf1Var2, w83Var2);
                        ih1Var5.m0(P3);
                    }
                    yy6.b(localDate2, (bg1) P3, null, localDate, ih1Var5, 0);
                    break;
                } else {
                    ih1Var5.X();
                    break;
                }
            case 18:
                ((Integer) obj2).getClass();
                sq1.a((hi0) obj5, (LocalDate) obj4, (bg1) obj6, (ih1) obj, e44.Z(1));
                break;
            case 19:
                w83 w83Var3 = (w83) obj5;
                qs1 qs1Var = (qs1) obj4;
                w83 w83Var4 = (w83) obj6;
                ih1 ih1Var6 = (ih1) obj;
                int intValue6 = ((Integer) obj2).intValue();
                if (ih1Var6.U(intValue6 & 1, (intValue6 & 3) != 2)) {
                    String d = ho4.d(2131755980, ih1Var6);
                    boolean f4 = ih1Var6.f(w83Var3);
                    Object P4 = ih1Var6.P();
                    byte b4 = 16;
                    Object obj7 = P4;
                    if (f4 || P4 == obj3) {
                        Object tcVar = new tc(w83Var3, (byte) 16);
                        ih1Var6.m0(tcVar);
                        obj7 = tcVar;
                    }
                    vl1.a(d, (zf1) obj7, null, false, false, ih1Var6, 0, 28);
                    Object P5 = ih1Var6.P();
                    Object obj8 = P5;
                    if (P5 == obj3) {
                        nh nhVar = (nh) ((jk5) qs1Var.o).q.o.getValue();
                        List a2 = nhVar != null ? nhVar.a() : null;
                        if (a2 == null) {
                            a2 = s31.o;
                        }
                        Object J0 = v70.J0(a2, new fk5((byte) 0));
                        ih1Var6.m0(J0);
                        obj8 = J0;
                    }
                    for (bk bkVar2 : (List) obj8) {
                        String str = bkVar2.b;
                        boolean f5 = ih1Var6.f(w83Var3) | ih1Var6.f(bkVar2);
                        Object P6 = ih1Var6.P();
                        if (f5 || P6 == obj3) {
                            P6 = new c(bkVar2, w83Var3, w83Var4, b4);
                            ih1Var6.m0(P6);
                        }
                        vl1.a(str, (zf1) P6, null, false, false, ih1Var6, 0, 28);
                    }
                    break;
                } else {
                    ih1Var6.X();
                    break;
                }
            case 20:
                ((Integer) obj2).getClass();
                sq1.d((jd5) obj5, (qs1) obj4, (bg1) obj6, (ih1) obj, e44.Z(1));
                break;
            case 21:
                ArrayList arrayList = (ArrayList) obj5;
                bg1 bg1Var3 = (bg1) obj4;
                c04 c04Var = (c04) obj6;
                ih1 ih1Var7 = (ih1) obj;
                int intValue7 = ((Integer) obj2).intValue();
                if (ih1Var7.U(intValue7 & 1, (intValue7 & 3) != 2)) {
                    ih1Var7.d0(-781039608);
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj9 = arrayList.get(i);
                        i++;
                        i62 i62Var = (i62) obj9;
                        int i2 = i62Var.a;
                        String str2 = ((b04) i62Var.b).a;
                        boolean f6 = ih1Var7.f(bg1Var3) | ih1Var7.f(c04Var) | ih1Var7.d(i2);
                        Object P7 = ih1Var7.P();
                        if (f6 || P7 == obj3) {
                            P7 = new oq1(bg1Var3, c04Var, i2, (byte) 0);
                            ih1Var7.m0(P7);
                        }
                        vl1.a(str2, (zf1) P7, null, false, false, ih1Var7, 0, 28);
                    }
                    ih1Var7.q(false);
                    String d2 = ho4.d(2131755972, ih1Var7);
                    boolean f7 = ih1Var7.f(bg1Var3) | ih1Var7.f(c04Var);
                    Object P8 = ih1Var7.P();
                    if (f7 || P8 == obj3) {
                        P8 = new pq1(bg1Var3, c04Var, (byte) 0);
                        ih1Var7.m0(P8);
                    }
                    vl1.a(d2, (zf1) P8, null, false, true, ih1Var7, 24576, 12);
                    break;
                } else {
                    ih1Var7.X();
                    break;
                }
            case 22:
                bg1 bg1Var4 = (bg1) obj5;
                w83 w83Var5 = (w83) obj4;
                lc5 lc5Var = (lc5) obj6;
                ih1 ih1Var8 = (ih1) obj;
                int intValue8 = ((Integer) obj2).intValue();
                if (ih1Var8.U(intValue8 & 1, (intValue8 & 3) != 2)) {
                    String d3 = ho4.d(2131755968, ih1Var8);
                    boolean f8 = ih1Var8.f(bg1Var4) | ih1Var8.f(w83Var5) | ih1Var8.f(lc5Var);
                    Object P9 = ih1Var8.P();
                    byte b5 = 15;
                    if (f8 || P9 == obj3) {
                        P9 = new c(bg1Var4, lc5Var, w83Var5, b5);
                        ih1Var8.m0(P9);
                    }
                    vl1.a(d3, (zf1) P9, null, false, false, ih1Var8, 0, 28);
                    String d4 = ho4.d(2131755970, ih1Var8);
                    boolean z = lc5Var.b;
                    boolean f9 = ih1Var8.f(w83Var5) | ih1Var8.f(lc5Var);
                    Object P10 = ih1Var8.P();
                    if (f9 || P10 == obj3) {
                        P10 = new lq1(lc5Var, w83Var5, false ? (byte) 1 : (byte) 0);
                        ih1Var8.m0(P10);
                    }
                    vl1.f(d4, z, (bg1) P10, null, false, null, ih1Var8, 0, 56);
                    if (lc5Var.a.isEmpty()) {
                        ih1Var8.d0(-1948348742);
                        ih1Var8.q(false);
                        break;
                    } else {
                        ih1Var8.d0(-1948664911);
                        String d5 = ho4.d(2131755969, ih1Var8);
                        boolean f10 = ih1Var8.f(w83Var5);
                        Object P11 = ih1Var8.P();
                        if (f10 || P11 == obj3) {
                            P11 = new tc(w83Var5, (byte) 15);
                            ih1Var8.m0(P11);
                        }
                        vl1.a(d5, (zf1) P11, null, false, true, ih1Var8, 24576, 12);
                        ih1Var8.q(false);
                        break;
                    }
                } else {
                    ih1Var8.X();
                    break;
                }
            case 23:
                ((Integer) obj2).getClass();
                ps1.j((e70) obj5, (String) obj4, (String) obj6, (ih1) obj, e44.Z(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                e44.l((hs3) obj4, (si1) obj5, (g53) obj6, (ih1) obj, e44.Z(1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                bz2.e((d52) obj5, (String) obj6, (zf1) obj4, (ih1) obj, e44.Z(1));
                break;
            case 26:
                p12 p12Var2 = (p12) obj;
                p12Var2.getClass();
                ((vy3) obj2).getClass();
                ((bg1) obj5).k(new c((Context) obj4, p12Var2, (ot2) obj6));
                break;
            case 27:
                List<vk> list = (List) obj5;
                String str3 = (String) obj4;
                bg1 bg1Var5 = (bg1) obj6;
                ih1 ih1Var9 = (ih1) obj;
                int intValue9 = ((Integer) obj2).intValue();
                if (ih1Var9.U(intValue9 & 1, (intValue9 & 3) != 2)) {
                    for (vk vkVar : list) {
                        String str4 = vkVar.b;
                        boolean equals = vkVar.a.equals(str3);
                        boolean f11 = ih1Var9.f(bg1Var5) | ih1Var9.h(vkVar);
                        Object P12 = ih1Var9.P();
                        if (f11 || P12 == obj3) {
                            P12 = new ae3(bg1Var5, vkVar, (byte) 0);
                            ih1Var9.m0(P12);
                        }
                        vl1.b(str4, equals, (zf1) P12, null, null, ih1Var9, 0, 24);
                    }
                    break;
                } else {
                    ih1Var9.X();
                    break;
                }
            case 28:
                ((Integer) obj2).getClass();
                ng3.a((si1) obj5, (zf1) obj4, (g53) obj6, (ih1) obj, e44.Z(1));
                break;
            default:
                ((Integer) obj2).getClass();
                nx5.a((io3) obj6, (si1) obj5, (zf1) obj4, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ kl(p12 p12Var, si1 si1Var, s32 s32Var) {
        this.o = (byte) 1;
        this.q = p12Var;
        this.p = si1Var;
        this.r = s32Var;
    }

    public /* synthetic */ kl(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.o = b;
        this.q = obj;
        this.p = obj2;
        this.r = obj3;
    }

    public /* synthetic */ kl(io3 io3Var, si1 si1Var, zf1 zf1Var, int i) {
        this.o = (byte) 29;
        this.r = io3Var;
        this.p = si1Var;
        this.q = zf1Var;
    }

    public /* synthetic */ kl(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }

    public /* synthetic */ kl(Object obj, Object obj2, Object obj3, boolean z, int i, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }
}
