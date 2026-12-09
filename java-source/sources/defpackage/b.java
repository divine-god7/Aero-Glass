package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import android.text.format.DateFormat;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class b implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ b(bm4 bm4Var, y4 y4Var, hm4 hm4Var, w83 w83Var) {
        this.o = (byte) 28;
        this.q = bm4Var;
        this.p = y4Var;
        this.r = hm4Var;
        this.s = w83Var;
    }

    private final Object d(Object obj, Object obj2) {
        d53 d53Var;
        ih1 ih1Var;
        nu nuVar = (nu) this.p;
        String str = (String) this.q;
        String str2 = (String) this.r;
        String str3 = (String) this.s;
        ih1 ih1Var2 = (ih1) obj;
        int intValue = ((Integer) obj2).intValue();
        if (ih1Var2.U(intValue & 1, (intValue & 3) != 2)) {
            u44 a = t44.a(x92.a, g70.z, ih1Var2, 48);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            d53 d53Var2 = d53.a;
            g53 U = w70.U(ih1Var2, d53Var2);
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
            wl2 wl2Var = new wl2(1.0f, true);
            y80 a2 = w80.a(x92.b, g70.B, ih1Var2, 0);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, wl2Var);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a2);
            lo4.d(eb0Var2, ih1Var2, l2);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            nv4.b(str2, null, 0L, 0L, 0L, null, 0L, 2, false, 1, 0, uo.h, ih1Var2, 0, 24960, 110590);
            nv4.b(str, null, 0L, 0L, 0L, null, 0L, 0, false, 1, 0, iw4.a(uo.a, 0L, 0L, qe1.t, null, 0L, null, 0L, null, 0, 16777211), ih1Var2, 0, 24576, 114686);
            ih1 ih1Var3 = ih1Var2;
            if (str3 == null) {
                ih1Var3.d0(-1686779986);
                ih1Var3.q(false);
                d53Var = d53Var2;
                ih1Var = ih1Var3;
            } else {
                ih1Var3.d0(-1686779985);
                d53Var = d53Var2;
                nv4.b(str3, kp0.V(d53Var2, "spotlightRatesDate"), b80.b(0.6f, b80.d), 0L, 0L, null, 0L, 0, false, 1, 0, uo.k, ih1Var3, 432, 24576, 114680);
                ih1 ih1Var4 = ih1Var3;
                ih1Var4.q(false);
                ih1Var = ih1Var4;
            }
            ih1Var.q(true);
            String d = ho4.d(2131756059, ih1Var);
            g53 p = b33.p(th4.k(d53Var, 42.0f), b80.b(0.18f, b80.d), q44.a);
            t34 t34Var = new t34(0);
            boolean f = ih1Var.f(nuVar) | ih1Var.f(str);
            Object P = ih1Var.P();
            Object obj3 = yb0.a;
            if (f || P == obj3) {
                P = new qq3((Object) nuVar, (Object) str, (byte) 9);
                ih1Var.m0(P);
            }
            g53 p2 = e44.p(p, false, null, t34Var, (zf1) P, 11);
            boolean f2 = ih1Var.f(d);
            Object P2 = ih1Var.P();
            if (f2 || P2 == obj3) {
                P2 = new ab2(d, (byte) 10);
                ih1Var.m0(P2);
            }
            g53 b = va4.b(p2, false, (bg1) P2);
            i33 c = wz.c(g70.t, false);
            int hashCode3 = Long.hashCode(ih1Var.T);
            to3 l3 = ih1Var.l();
            g53 U3 = w70.U(ih1Var, b);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, c);
            lo4.d(eb0Var2, ih1Var, l3);
            ru3.u(hashCode3, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U3);
            r32.a((d52) uf2.R.getValue(), null, th4.k(d53Var, 18.0f), 0L, ih1Var, 432, 8);
            ih1Var.q(true);
            ih1Var.q(true);
        } else {
            ih1Var2.X();
        }
        return t45.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v139, types: [ih1] */
    /* JADX WARN: Type inference failed for: r3v45, types: [k24] */
    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        boolean z;
        g53 g53Var;
        boolean z2;
        boolean z3;
        Object obj3;
        String l;
        String k24Var;
        String str;
        byte b = this.o;
        sf2 sf2Var = gl2.g0;
        byte b2 = 4;
        byte b3 = 8;
        d53 d53Var = d53.a;
        Object obj4 = yb0.a;
        byte b4 = 2;
        byte b5 = 1;
        t45 t45Var = t45.a;
        Object obj5 = this.s;
        ne0 ne0Var = null;
        Object obj6 = this.r;
        Object obj7 = this.q;
        Object obj8 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                y4 y4Var = (y4) obj8;
                Context context = (Context) obj7;
                od odVar = (od) obj6;
                uf4 uf4Var = (uf4) obj5;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    String d = ho4.d(2131755700, ih1Var);
                    boolean h = ih1Var.h(y4Var) | ih1Var.h(context) | ih1Var.h(odVar);
                    Object P = ih1Var.P();
                    if (h || P == obj4) {
                        P = new c((Object) y4Var, (Object) context, (Object) odVar, (byte) 0);
                        ih1Var.m0(P);
                    }
                    vl1.a(d, (zf1) P, kp0.V(d53Var, "rateOnPlay"), false, false, ih1Var, 384, 24);
                    String str2 = uf4Var.a;
                    boolean h2 = ih1Var.h(y4Var) | ih1Var.h(context) | ih1Var.f(uf4Var);
                    Object P2 = ih1Var.P();
                    if (h2 || P2 == obj4) {
                        P2 = new d(y4Var, context, uf4Var, (byte) 0);
                        ih1Var.m0(P2);
                    }
                    vl1.a(str2, (zf1) P2, null, false, false, ih1Var, 0, 28);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                ((Integer) obj2).getClass();
                qm.i((bk) obj8, (s32) obj7, (pg1) obj6, (pg1) obj5, (ih1) obj, e44.Z(1));
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                g53 g53Var2 = (g53) obj8;
                w83 w83Var = (w83) obj7;
                ab0 ab0Var = (ab0) obj6;
                nx nxVar = (nx) obj5;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    Object P3 = ih1Var2.P();
                    if (P3 == obj4) {
                        P3 = new uc(w83Var, b3);
                        ih1Var2.m0(P3);
                    }
                    g53 F = d7.F(g53Var2, (bg1) P3);
                    i33 c = wz.c(g70.p, true);
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l2 = ih1Var2.l();
                    g53 U = w70.U(ih1Var2, F);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(c53.t, ih1Var2, c);
                    lo4.d(c53.s, ih1Var2, l2);
                    lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                    lo4.c(ih1Var2);
                    lo4.d(c53.r, ih1Var2, U);
                    ab0Var.f(ih1Var2, 0);
                    Object P4 = ih1Var2.P();
                    if (P4 == obj4) {
                        P4 = new tc(w83Var, b2);
                        ih1Var2.m0(P4);
                    }
                    nxVar.b((zf1) P4, ih1Var2, 6);
                    ih1Var2.q(true);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                j12 j12Var = (j12) obj8;
                bg1 bg1Var = (bg1) obj7;
                rd4 rd4Var = (rd4) obj6;
                bg1 bg1Var2 = (bg1) obj5;
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    yy1 yy1Var = j12Var.k;
                    List list = re4.a;
                    boolean h3 = ih1Var3.h(rd4Var);
                    Object P5 = ih1Var3.P();
                    if (h3 || P5 == obj4) {
                        w8 w8Var = new w8(1, rd4Var, rd4.class, "setSwipeDown", "setSwipeDown(Lcom/siddastic/launcher/core/datastore/HomeGesture;)V", 0, (byte) 15);
                        ih1Var3.m0(w8Var);
                        P5 = w8Var;
                    }
                    re4.i(2131755729, yy1Var, list, (bg1) bg1Var.k((ah1) P5), bg1Var2, ih1Var3, 0);
                    yy1 yy1Var2 = j12Var.l;
                    boolean h4 = ih1Var3.h(rd4Var);
                    Object P6 = ih1Var3.P();
                    if (h4 || P6 == obj4) {
                        w8 w8Var2 = new w8(1, rd4Var, rd4.class, "setSwipeDownEnd", "setSwipeDownEnd(Lcom/siddastic/launcher/core/datastore/HomeGesture;)V", 0, (byte) 16);
                        ih1Var3.m0(w8Var2);
                        P6 = w8Var2;
                    }
                    re4.i(2131755730, yy1Var2, list, (bg1) bg1Var.k((ah1) P6), bg1Var2, ih1Var3, 0);
                    yy1 yy1Var3 = j12Var.m;
                    List list2 = re4.b;
                    boolean h5 = ih1Var3.h(rd4Var);
                    Object P7 = ih1Var3.P();
                    if (h5 || P7 == obj4) {
                        w8 w8Var3 = new w8(1, rd4Var, rd4.class, "setDoubleTap", "setDoubleTap(Lcom/siddastic/launcher/core/datastore/HomeGesture;)V", 0, (byte) 17);
                        ih1Var3.m0(w8Var3);
                        P7 = w8Var3;
                    }
                    re4.i(2131755590, yy1Var3, list2, (bg1) bg1Var.k((ah1) P7), bg1Var2, ih1Var3, 0);
                    yy1 yy1Var4 = j12Var.n;
                    boolean h6 = ih1Var3.h(rd4Var);
                    Object P8 = ih1Var3.P();
                    if (h6 || P8 == obj4) {
                        w8 w8Var4 = new w8(1, rd4Var, rd4.class, "setPinch", "setPinch(Lcom/siddastic/launcher/core/datastore/HomeGesture;)V", 0, (byte) 18);
                        ih1Var3.m0(w8Var4);
                        P8 = w8Var4;
                    }
                    re4.i(2131755696, yy1Var4, list2, (bg1) bg1Var.k((ah1) P8), bg1Var2, ih1Var3, 0);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                rl0.g((j12) obj8, (rd4) obj7, (ij3) obj6, (bg1) obj5, (ih1) obj, e44.Z(3073));
                return t45Var;
            case 5:
                ((Integer) obj2).getClass();
                wm0.h((n32) obj8, (v42) obj7, (bg1) obj6, (g53) obj5, (ih1) obj, e44.Z(1));
                return t45Var;
            case 6:
                ((Integer) obj2).getClass();
                ou0.a((gu0) obj8, (zf1) obj7, (g53) obj6, (ab0) obj5, (ih1) obj, e44.Z(3073));
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                mw6.b((j12) obj8, (rd4) obj7, (zf1) obj6, (bg1) obj5, (ih1) obj, e44.Z(3073));
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                mw6.a((j12) obj8, (rd4) obj7, (si1) obj6, (ij3) obj5, (ih1) obj, e44.Z(1));
                return t45Var;
            case 9:
                ((Integer) obj2).getClass();
                uy6.b((hi1) obj8, (si1) obj7, (zf1) obj6, (g53) obj5, (ih1) obj, e44.Z(1));
                return t45Var;
            case 10:
                ((Integer) obj2).getClass();
                yy6.b((LocalDate) obj8, (bg1) obj7, (g53) obj6, (LocalDate) obj5, (ih1) obj, e44.Z(1));
                return t45Var;
            case 11:
                ((Integer) obj2).getClass();
                rm1.f((String) obj8, (zf1) obj7, (zf1) obj6, (zf1) obj5, (ih1) obj, e44.Z(1));
                return t45Var;
            case w17.c /* 12 */:
                vu1 vu1Var = (vu1) obj7;
                pm3 pm3Var = (pm3) obj6;
                w83 w83Var2 = (w83) obj5;
                float floatValue = ((Float) obj).floatValue();
                float floatValue2 = ((Float) obj2).floatValue();
                float x = b33.x(pm3Var.h(), 0.0f, 1.0f);
                pm3Var.i((floatValue / floatValue2) + pm3Var.h());
                float x2 = b33.x(pm3Var.h(), 0.0f, 1.0f);
                ((rj3) obj8).a((pm3Var.h() - x2) * floatValue2);
                if (x2 != x && (x2 == 0.0f || x2 == 1.0f)) {
                    vu1Var.a(26);
                }
                if (x2 != x) {
                    ((bg1) w83Var2.getValue()).k(Float.valueOf(x2));
                }
                return t45Var;
            case 13:
                bg1 bg1Var3 = (bg1) obj8;
                ob5 ob5Var = (ob5) obj7;
                pb5 pb5Var = (pb5) obj6;
                String str3 = (String) obj5;
                ih1 ih1Var4 = (ih1) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if (ih1Var4.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                    d52 d52Var = (d52) uf2.q.getValue();
                    long j = ro.e;
                    g53 k = th4.k(d53Var, sq1.b);
                    t34 t34Var = new t34(0);
                    boolean f = ih1Var4.f(bg1Var3) | ih1Var4.f(ob5Var) | ih1Var4.f(pb5Var);
                    Object P9 = ih1Var4.P();
                    if (f || P9 == obj4) {
                        P9 = new c((Object) bg1Var3, (Object) ob5Var, (Object) pb5Var, (byte) 18);
                        ih1Var4.m0(P9);
                    }
                    r32.a(d52Var, str3, e44.p(k, false, null, t34Var, (zf1) P9, 11), j, ih1Var4, 0, 0);
                } else {
                    ih1Var4.X();
                }
                return t45Var;
            case 14:
                ((Integer) obj2).getClass();
                yz6.a((ku1) obj8, (si1) obj7, (zf1) obj6, (g53) obj5, (ih1) obj, e44.Z(1));
                return t45Var;
            case ho4.e /* 15 */:
                ((Integer) obj2).getClass();
                q07.a((u32) obj8, (si1) obj7, (bg1) obj6, (zf1) obj5, (ih1) obj, e44.Z(1));
                return t45Var;
            case 16:
                bg1 bg1Var4 = (bg1) obj8;
                List list3 = (List) obj7;
                String str4 = (String) obj6;
                s32 s32Var = (s32) obj5;
                ih1 ih1Var5 = (ih1) obj;
                int intValue5 = ((Integer) obj2).intValue();
                if (ih1Var5.U(intValue5 & 1, (intValue5 & 3) != 2)) {
                    String d2 = ho4.d(2131755464, ih1Var5);
                    g53 V = kp0.V(d53Var, "iconPackOwn");
                    boolean f2 = ih1Var5.f(bg1Var4);
                    Object P10 = ih1Var5.P();
                    if (f2 || P10 == obj4) {
                        P10 = new hi(bg1Var4, (byte) 7);
                        ih1Var5.m0(P10);
                    }
                    vl1.c(d2, V, null, (zf1) P10, false, null, 0L, null, d7.I(588688849, new ir1(str4, (byte) 6), ih1Var5), ih1Var5, 100663344, 244);
                    o26.b(list3, d7.I(2133684011, new qi1(s32Var, b4), ih1Var5), ih1Var5, 48);
                } else {
                    ih1Var5.X();
                }
                return t45Var;
            case 17:
                bz3 bz3Var = (bz3) obj8;
                bv2 bv2Var = (bv2) obj7;
                ai0 ai0Var = (ai0) obj6;
                w83 w83Var3 = (w83) obj5;
                float floatValue3 = ((Float) obj2).floatValue();
                ((xs3) obj).getClass();
                bz3Var.o -= floatValue3;
                if (bv2Var.c.h() > 0.0f && floatValue3 < 0.0f && ((Number) bv2Var.a.d()).floatValue() > 0.0f) {
                    lm4 lm4Var = mv2.a;
                    ((zf1) w83Var3.getValue()).a();
                }
                kp0.M(ai0Var, null, new gy1((Object) bv2Var, (Object) bz3Var, ne0Var, (byte) 12), 1);
                return t45Var;
            case 18:
                eb0 eb0Var = c53.r;
                eb0 eb0Var2 = c53.u;
                eb0 eb0Var3 = c53.s;
                eb0 eb0Var4 = c53.t;
                cz2 cz2Var = (cz2) obj8;
                lu2 lu2Var = (lu2) obj7;
                si1 si1Var = (si1) obj6;
                ZonedDateTime zonedDateTime = (ZonedDateTime) obj5;
                ih1 ih1Var6 = (ih1) obj;
                int intValue6 = ((Integer) obj2).intValue();
                if (!ih1Var6.U(intValue6 & 1, (intValue6 & 3) != 2)) {
                    ih1Var6.X();
                    return t45Var;
                }
                u44 a = t44.a(new np(bz2.c, true, new kp((byte) 0)), g70.y, ih1Var6, 6);
                int hashCode2 = Long.hashCode(ih1Var6.T);
                to3 l3 = ih1Var6.l();
                d53 d53Var2 = d53.a;
                g53 U2 = w70.U(ih1Var6, d53Var2);
                sb0.d.getClass();
                ih1Var6.g0();
                if (ih1Var6.S) {
                    ih1Var6.k(sf2Var);
                } else {
                    ih1Var6.p0();
                }
                lo4.d(eb0Var4, ih1Var6, a);
                lo4.d(eb0Var3, ih1Var6, l3);
                ru3.u(hashCode2, ih1Var6, eb0Var2, ih1Var6);
                lo4.d(eb0Var, ih1Var6, U2);
                ih1Var6.d0(-696210069);
                List list4 = cz2Var.g;
                Set set = cz2Var.j;
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    sz2 sz2Var = (sz2) it.next();
                    boolean z4 = (lu2Var == null || lu2Var.b) ? r13 : true;
                    String d3 = ho4.d(set.contains(sz2Var) ? 2131755217 : 2131755218, ih1Var6);
                    g53 V2 = kp0.V(d53Var2, "lockWidget");
                    Iterator it2 = it;
                    hy hyVar = g70.p;
                    boolean z5 = z4;
                    i33 c2 = wz.c(hyVar, r13);
                    d53 d53Var3 = d53Var2;
                    int hashCode3 = Long.hashCode(ih1Var6.T);
                    to3 l4 = ih1Var6.l();
                    g53 U3 = w70.U(ih1Var6, V2);
                    sb0.d.getClass();
                    ih1Var6.g0();
                    Set set2 = set;
                    if (ih1Var6.S) {
                        ih1Var6.k(sf2Var);
                    } else {
                        ih1Var6.p0();
                    }
                    lo4.d(eb0Var4, ih1Var6, c2);
                    lo4.d(eb0Var3, ih1Var6, l4);
                    ru3.u(hashCode3, ih1Var6, eb0Var2, ih1Var6);
                    lo4.d(eb0Var, ih1Var6, U3);
                    if (z5) {
                        ih1Var6.d0(-2140209743);
                        t34 t34Var2 = new t34(0);
                        boolean h7 = ih1Var6.h(lu2Var) | ih1Var6.d(sz2Var.ordinal());
                        Object P11 = ih1Var6.P();
                        if (h7 || P11 == obj4) {
                            P11 = new by2(lu2Var, sz2Var, (byte) 0);
                            ih1Var6.m0(P11);
                        }
                        g53 p = e44.p(d53Var3, false, null, t34Var2, (zf1) P11, 11);
                        boolean f3 = ih1Var6.f(d3) | ih1Var6.h(lu2Var) | ih1Var6.d(sz2Var.ordinal());
                        Object P12 = ih1Var6.P();
                        if (f3 || P12 == obj4) {
                            z = false;
                            P12 = new cy2(d3, lu2Var, sz2Var, false ? 1 : 0);
                            ih1Var6.m0(P12);
                        } else {
                            z = false;
                        }
                        g53Var = va4.b(p, z, (bg1) P12);
                        ih1Var6.q(z);
                    } else {
                        z = false;
                        ih1Var6.d0(-2139779928);
                        ih1Var6.q(false);
                        g53Var = d53Var3;
                    }
                    i33 c3 = wz.c(hyVar, z);
                    int hashCode4 = Long.hashCode(ih1Var6.T);
                    to3 l5 = ih1Var6.l();
                    g53 U4 = w70.U(ih1Var6, g53Var);
                    ih1Var6.g0();
                    if (ih1Var6.S) {
                        ih1Var6.k(sf2Var);
                    } else {
                        ih1Var6.p0();
                    }
                    lo4.d(eb0Var4, ih1Var6, c3);
                    lo4.d(eb0Var3, ih1Var6, l5);
                    ru3.u(hashCode4, ih1Var6, eb0Var2, ih1Var6);
                    lo4.d(eb0Var, ih1Var6, U4);
                    set = set2;
                    ih1 ih1Var7 = ih1Var6;
                    bz2.i(si1Var, sz2Var, zonedDateTime, set.contains(sz2Var), ih1Var7, 0);
                    ih1Var7.q(true);
                    if (z5) {
                        ih1Var7.d0(1039359395);
                        boolean h8 = ih1Var7.h(lu2Var) | ih1Var7.d(sz2Var.ordinal());
                        Object P13 = ih1Var7.P();
                        if (h8 || P13 == obj4) {
                            z2 = true;
                            P13 = new by2(lu2Var, sz2Var, (byte) 1);
                            ih1Var7.m0(P13);
                        } else {
                            z2 = true;
                        }
                        ou2.b(0.0f, (zf1) P13, ih1Var7, 6, z2 ? 1 : 0);
                        z3 = false;
                    } else {
                        z2 = true;
                        z3 = false;
                        ih1Var7.d0(-2139557720);
                    }
                    ih1Var7.q(z3);
                    ih1Var7.q(z2);
                    ih1Var6 = ih1Var7;
                    r13 = z3;
                    d53Var2 = d53Var3;
                    it = it2;
                }
                ih1 ih1Var8 = ih1Var6;
                ih1Var8.q(r13);
                ih1Var8.q(true);
                return t45Var;
            case 19:
                ((Integer) obj2).getClass();
                rf3.g((String) obj8, (ym4) obj7, (xe4) obj6, (si1) obj5, (ih1) obj, e44.Z(1));
                return t45Var;
            case 20:
                bz3 bz3Var2 = (bz3) obj8;
                bz3 bz3Var3 = (bz3) obj7;
                ym4 ym4Var = (ym4) obj6;
                xe4 xe4Var = (xe4) obj5;
                xs3 xs3Var = (xs3) obj;
                float floatValue4 = ((Float) obj2).floatValue();
                xs3Var.getClass();
                if (bz3Var2.o >= 0.0f) {
                    xs3Var.a();
                    float f4 = bz3Var3.o + floatValue4;
                    bz3Var3.o = f4;
                    ym4Var.j.i(b33.x((f4 / (xe4Var.b * 0.35f)) + bz3Var2.o, 0.0f, 1.0f));
                }
                return t45Var;
            case 21:
                p12 p12Var = (p12) obj;
                p12Var.getClass();
                ng3.f((w83) obj7, (w83) obj6, (w83) obj5);
                ((bg1) obj8).k(p12Var);
                return t45Var;
            case 22:
                bg1 bg1Var5 = (bg1) obj8;
                String str5 = (String) obj7;
                ss4 ss4Var = (ss4) obj6;
                f70 f70Var = (f70) obj5;
                ih1 ih1Var9 = (ih1) obj;
                int intValue7 = ((Integer) obj2).intValue();
                if (ih1Var9.U(intValue7 & 1, (intValue7 & 3) != 2)) {
                    d52 d52Var2 = (d52) uf2.c0.getValue();
                    long j2 = re4.m;
                    re4.o(wd4.u, d52Var2, j2, bg1Var5, null, null, ih1Var9, 390, 48);
                    d52 d52Var3 = (d52) uf2.Y.getValue();
                    List list5 = xk.a;
                    if (str5 == null) {
                        ih1Var9.d0(1838965815);
                        LocaleList locales = ((Configuration) ih1Var9.j(e7.a)).getLocales();
                        locales.getClass();
                        String c4 = xk.c(locales);
                        if (c4 == null) {
                            c4 = "en";
                        }
                        str5 = c4;
                    } else {
                        ih1Var9.d0(1838965443);
                    }
                    ih1Var9.q(false);
                    Iterator it3 = xk.a.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            obj3 = it3.next();
                            if (((vk) obj3).a.equals(str5)) {
                            }
                        } else {
                            obj3 = null;
                        }
                    }
                    vk vkVar = (vk) obj3;
                    if (vkVar != null) {
                        str5 = vkVar.b;
                    }
                    re4.o(wd4.w, d52Var3, j2, bg1Var5, kp0.V(d53Var, "settingsLanguage"), str5, ih1Var9, 24966, 0);
                    d52 d52Var4 = (d52) uf2.Z.getValue();
                    long j3 = re4.v;
                    for (dm3 dm3Var : re4.g) {
                        if (((f70) dm3Var.o) == f70Var) {
                            re4.o(wd4.x, d52Var4, j3, bg1Var5, kp0.V(d53Var, "settingsDateTime"), ho4.d(((Number) dm3Var.p).intValue(), ih1Var9), ih1Var9, 24966, 0);
                            d52 d52Var5 = (d52) uf2.a0.getValue();
                            long j4 = re4.u;
                            int ordinal = ss4Var.ordinal();
                            if (ordinal == 0) {
                                l = ru3.l(ih1Var9, -1909545932, 2131755550, ih1Var9, false);
                            } else if (ordinal == 1) {
                                ih1Var9.d0(933709707);
                                ih1Var9.q(false);
                                l = "°C";
                            } else {
                                if (ordinal != 2) {
                                    throw ge.e(-1909547293, ih1Var9, false);
                                }
                                ih1Var9.d0(933756427);
                                ih1Var9.q(false);
                                l = "°F";
                            }
                            re4.o(wd4.y, d52Var5, j4, bg1Var5, kp0.V(d53Var, "settingsTemperature"), l, ih1Var9, 24966, 0);
                        }
                    }
                    kp.g("Collection contains no element matching the predicate.");
                    return null;
                }
                ih1Var9.X();
                return t45Var;
            case 23:
                f94 f94Var = (f94) obj8;
                si1 si1Var2 = (si1) obj7;
                s32 s32Var2 = (s32) obj6;
                nu nuVar = (nu) obj5;
                ih1 ih1Var10 = (ih1) obj;
                int intValue8 = ((Integer) obj2).intValue();
                if (ih1Var10.U(intValue8 & 1, (intValue8 & 3) != 2)) {
                    xf6.d(f94Var.d, si1Var2, s32Var2, nuVar, true, ih1Var10, 24576);
                } else {
                    ih1Var10.X();
                }
                return t45Var;
            case 24:
                bm4 bm4Var = (bm4) obj8;
                si1 si1Var3 = (si1) obj7;
                s32 s32Var3 = (s32) obj6;
                nu nuVar2 = (nu) obj5;
                ih1 ih1Var11 = (ih1) obj;
                int intValue9 = ((Integer) obj2).intValue();
                if (ih1Var11.U(intValue9 & 1, (intValue9 & 3) != 2)) {
                    xf6.d(v70.K0(bm4Var.c, 4), si1Var3, s32Var3, nuVar2, false, ih1Var11, 24576);
                } else {
                    ih1Var11.X();
                }
                return t45Var;
            case 25:
                String str6 = (String) obj8;
                ug0 ug0Var = (ug0) obj7;
                si1 si1Var4 = (si1) obj6;
                nu nuVar3 = (nu) obj5;
                ih1 ih1Var12 = (ih1) obj;
                int intValue10 = ((Integer) obj2).intValue();
                if (ih1Var12.U(intValue10 & 1, (intValue10 & 3) != 2)) {
                    String e = ho4.e(2131756062, new Object[]{str6}, ih1Var12);
                    String b6 = ug0Var.b();
                    String str7 = ug0Var.e;
                    if (str7 == null) {
                        ih1Var12.d0(-846693630);
                        ih1Var12.q(false);
                        str = null;
                    } else {
                        ih1Var12.d0(-846693629);
                        Locale locale = ((Configuration) ih1Var12.j(e7.a)).getLocales().get(0);
                        boolean f5 = ih1Var12.f(locale);
                        Object P14 = ih1Var12.P();
                        Object obj9 = P14;
                        if (f5 || P14 == obj4) {
                            String bestDateTimePattern = DateFormat.getBestDateTimePattern(locale, "dMMM");
                            ih1Var12.m0(bestDateTimePattern);
                            obj9 = bestDateTimePattern;
                        }
                        try {
                            k24Var = LocalDate.parse(str7).format(DateTimeFormatter.ofPattern((String) obj9, locale));
                        } catch (Throwable th) {
                            k24Var = new k24(th);
                        }
                        if (!(k24Var instanceof k24)) {
                            str7 = k24Var;
                        }
                        String e2 = ho4.e(2131756074, new Object[]{str7}, ih1Var12);
                        ih1Var12.q(false);
                        str = e2;
                    }
                    xf6.a(e, b6, si1Var4, nuVar3, str, ih1Var12, 0, 0);
                } else {
                    ih1Var12.X();
                }
                return t45Var;
            case 26:
                f94 f94Var2 = (f94) obj8;
                nu nuVar4 = (nu) obj7;
                bm4 bm4Var2 = (bm4) obj6;
                s32 s32Var4 = (s32) obj5;
                ?? r0 = (ih1) obj;
                int intValue11 = ((Integer) obj2).intValue();
                if (r0.U(intValue11 & 1, (intValue11 & 3) != 2)) {
                    int i = 0;
                    for (Object obj10 : f94Var2.f) {
                        int i2 = i + 1;
                        if (i < 0) {
                            w70.g0();
                            throw null;
                        }
                        xd4 xd4Var = (xd4) obj10;
                        String str8 = xd4Var.b;
                        boolean z6 = i == 0;
                        boolean f6 = r0.f(nuVar4) | r0.f(xd4Var);
                        Object P15 = r0.P();
                        if (f6 || P15 == obj4) {
                            P15 = new qq3(nuVar4, xd4Var, b3);
                            r0.m0(P15);
                        }
                        xf6.j(str8, (zf1) P15, null, null, z6, false, true, null, null, null, d7.I(-607964144, new bl4(bm4Var2, s32Var4, b5), r0), r0, 1572864, 940);
                        i = i2;
                    }
                } else {
                    r0.X();
                }
                return t45Var;
            case 27:
                return d(obj, obj2);
            case 28:
                y4 y4Var2 = (y4) obj8;
                hm4 hm4Var = (hm4) obj6;
                w83 w83Var4 = (w83) obj5;
                bk bkVar = (bk) obj;
                bkVar.getClass();
                Map singletonMap = Collections.singletonMap("source", (!ko4.C(((bm4) obj7).a) ? tn.s : tn.t).o);
                singletonMap.getClass();
                y4Var2.a(new c5("app_drag_out", singletonMap));
                hm4Var.Z();
                bg1 bg1Var6 = (bg1) w83Var4.getValue();
                if (bg1Var6 != null) {
                    bg1Var6.k(bkVar);
                }
                return t45Var;
            default:
                ((Integer) obj2).getClass();
                wm4.b((ym4) obj8, (xe4) obj7, (si1) obj6, (g53) obj5, (ih1) obj, e44.Z(3073));
                return t45Var;
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
    }
}
