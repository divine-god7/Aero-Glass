package defpackage;

import android.widget.RemoteViews;
import com.siddastic.launcher.pin.PinWidgetActivity;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class tt0 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ tt0(fu0 fu0Var, String str, String str2, List list, String str3) {
        this.o = (byte) 0;
        this.q = fu0Var;
        this.r = str;
        this.s = str2;
        this.p = list;
        this.t = str3;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        fu0 fu0Var;
        float f;
        ih1 ih1Var;
        byte b = 22;
        byte b2 = 9;
        byte b3 = 2;
        switch (this.o) {
            case u42.s /* 0 */:
                fu0 fu0Var2 = (fu0) this.q;
                String str = (String) this.r;
                String str2 = (String) this.s;
                List list = (List) this.p;
                String str3 = (String) this.t;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                    long j = b80.d;
                    mt0.g(fu0Var2, str, 22.0f, 22.0f, 17.0f, null, null, b80.b(0.6f, j), null, 0, ih1Var2, 12610944, 432);
                    boolean h = ih1Var2.h(list);
                    Object P = ih1Var2.P();
                    if (h || P == yb0.a) {
                        P = new iz4(list, (byte) 3);
                        ih1Var2.m0(P);
                    }
                    mt0.g(fu0Var2, str2, 22.0f, 42.4f, 52.0f, fu0Var2.b((pg1) P), qe1.u, 0L, null, 0, ih1Var2, 1600896, 448);
                    if (str3 != null) {
                        ih1Var2.d0(-330222385);
                        mt0.g(fu0Var2, str3, 22.0f, 121.0f, 18.0f, null, null, b80.b(0.6f, j), null, 0, ih1Var2, 12610944, 432);
                        fu0Var = fu0Var2;
                        ih1Var2.q(false);
                    } else {
                        fu0Var = fu0Var2;
                        ih1Var2.d0(-330102260);
                        ih1Var2.q(false);
                    }
                    mt0.j(fu0Var, 304.0f, 44.0f, 44.0f, 44.0f, 22.0f, null, mt0.l(fu0Var, null, true, ih1Var2, 1), null, null, g70.t, d7.I(916194177, new ps0(fu0Var, b2), ih1Var2), ih1Var2, 224688, 54, 416);
                } else {
                    ih1Var2.X();
                }
                return t45.a;
            case 1:
                eb0 eb0Var = c53.r;
                eb0 eb0Var2 = c53.u;
                eb0 eb0Var3 = c53.s;
                eb0 eb0Var4 = c53.t;
                d53 d53Var = d53.a;
                List list2 = (List) this.p;
                wv4 wv4Var = (wv4) this.q;
                iw4 iw4Var = (iw4) this.r;
                List list3 = (List) this.s;
                ab0 ab0Var = (ab0) this.t;
                e00 e00Var = (e00) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                sf2 sf2Var = gl2.g0;
                e00Var.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var3.f(e00Var) ? 4 : 2;
                }
                if (ih1Var3.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    tu0 tu0Var = (tu0) ih1Var3.j(qc0.h);
                    int h2 = ((od0.h(e00Var.b) - tu0Var.d0(8.0f)) / 2) - (tu0Var.d0(16.0f) * 2);
                    if (list2.size() == 2) {
                        List list4 = list2;
                        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                            Iterator it = list4.iterator();
                            while (it.hasNext()) {
                                if (((int) (wv4.a(wv4Var, ((g4) it.next()).a, iw4Var, 0L, null, 1020).c >> 32)) > h2) {
                                    f = 1.0f;
                                }
                            }
                        }
                        ih1Var3.d0(1519872752);
                        g53 d = th4.d(d53Var, 1.0f);
                        u44 a = t44.a(new np(8.0f, true, new kp((byte) 0)), g70.y, ih1Var3, 6);
                        int hashCode = Long.hashCode(ih1Var3.T);
                        to3 l = ih1Var3.l();
                        g53 U = w70.U(ih1Var3, d);
                        sb0.d.getClass();
                        ih1Var3.g0();
                        if (ih1Var3.S) {
                            ih1Var3.k(sf2Var);
                        } else {
                            ih1Var3.p0();
                        }
                        lo4.d(eb0Var4, ih1Var3, a);
                        lo4.d(eb0Var3, ih1Var3, l);
                        ru3.u(hashCode, ih1Var3, eb0Var2, ih1Var3);
                        lo4.d(eb0Var, ih1Var3, U);
                        ih1Var3.d0(744935350);
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            ab0Var.n((g4) it2.next(), new wl2(1.0f, true), ih1Var3, 384);
                        }
                        ge.n(ih1Var3, false, true, false);
                    } else {
                        f = 1.0f;
                    }
                    ih1Var3.d0(1520075864);
                    g53 d2 = th4.d(d53Var, f);
                    y80 a2 = w80.a(new np(8.0f, true, new kp((byte) 0)), g70.B, ih1Var3, 6);
                    int hashCode2 = Long.hashCode(ih1Var3.T);
                    to3 l2 = ih1Var3.l();
                    g53 U2 = w70.U(ih1Var3, d2);
                    sb0.d.getClass();
                    ih1Var3.g0();
                    if (ih1Var3.S) {
                        ih1Var3.k(sf2Var);
                    } else {
                        ih1Var3.p0();
                    }
                    lo4.d(eb0Var4, ih1Var3, a2);
                    lo4.d(eb0Var3, ih1Var3, l2);
                    ru3.u(hashCode2, ih1Var3, eb0Var2, ih1Var3);
                    lo4.d(eb0Var, ih1Var3, U2);
                    ih1Var3.d0(1718385653);
                    Iterator it3 = v70.J0(list2, new cd1((byte) 22)).iterator();
                    while (it3.hasNext()) {
                        ab0Var.n((g4) it3.next(), th4.d(d53Var, 1.0f), ih1Var3, 432);
                    }
                    ge.n(ih1Var3, false, true, false);
                } else {
                    ih1Var3.X();
                }
                return t45.a;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                vq1 vq1Var = (vq1) this.q;
                LocalDate localDate = (LocalDate) this.r;
                w83 w83Var = (w83) this.s;
                qs1 qs1Var = (qs1) this.t;
                bg1 bg1Var = (bg1) this.p;
                ih1 ih1Var4 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                g70 g70Var = yb0.a;
                ((z80) obj).getClass();
                if (ih1Var4.U(intValue3 & 1, (intValue3 & 17) != 16)) {
                    g53 c = ef6.c(d53.a, ef6.b(ih1Var4), true);
                    float f2 = ip1.a;
                    g53 G = u42.G(c, 0.0f, 5.0f, 0.0f, 0.0f, 13);
                    y80 a3 = w80.a(new np(22.0f, true, new kp((byte) 0)), g70.B, ih1Var4, 0);
                    int hashCode3 = Long.hashCode(ih1Var4.T);
                    to3 l3 = ih1Var4.l();
                    g53 U3 = w70.U(ih1Var4, G);
                    sb0.d.getClass();
                    sf2 sf2Var2 = gl2.g0;
                    ih1Var4.g0();
                    if (ih1Var4.S) {
                        ih1Var4.k(sf2Var2);
                    } else {
                        ih1Var4.p0();
                    }
                    lo4.d(c53.t, ih1Var4, a3);
                    lo4.d(c53.s, ih1Var4, l3);
                    lo4.d(c53.u, ih1Var4, Integer.valueOf(hashCode3));
                    lo4.c(ih1Var4);
                    lo4.d(c53.r, ih1Var4, U3);
                    int ordinal = vq1Var.b.ordinal();
                    if (ordinal == 0) {
                        ih1Var = ih1Var4;
                        ih1Var.d0(-674209379);
                        vl1.d(null, ho4.d(2131755959, ih1Var), null, 0.0f, d7.I(864249382, new el(w83Var, (byte) 2), ih1Var), ih1Var, 24576, 13);
                        ih1Var.q(false);
                    } else if (ordinal == 3) {
                        ih1Var = ih1Var4;
                        ih1Var.d0(-674194821);
                        vl1.d(null, ho4.d(2131755959, ih1Var), null, 0.0f, d7.I(-401627003, new el(w83Var, (byte) 3), ih1Var), ih1Var, 24576, 13);
                        ih1Var.q(false);
                    } else if (ordinal == 7) {
                        ih1Var = ih1Var4;
                        ih1Var.d0(-674291985);
                        vl1.d(null, null, ho4.d(2131755966, ih1Var), 0.0f, d7.I(-368190944, new el(w83Var, (byte) 1), ih1Var), ih1Var, 24576, 11);
                        ih1Var.q(false);
                    } else if (ordinal == 8) {
                        ih1Var = ih1Var4;
                        ih1Var.d0(-674275263);
                        hi0 a4 = et6.a((String) w83Var.getValue());
                        boolean f3 = ih1Var.f(w83Var);
                        Object P2 = ih1Var.P();
                        if (f3 || P2 == g70Var) {
                            P2 = new uc(w83Var, (byte) 26);
                            ih1Var.m0(P2);
                        }
                        sq1.a(a4, localDate, (bg1) P2, ih1Var, 0);
                        ih1Var.q(false);
                    } else if (ordinal != 9) {
                        switch (ordinal) {
                            case 14:
                                ih1Var4.d0(-674214756);
                                ob5 b4 = bn6.b((String) w83Var.getValue());
                                boolean f4 = ih1Var4.f(w83Var);
                                Object P3 = ih1Var4.P();
                                if (f4 || P3 == g70Var) {
                                    P3 = new uc(w83Var, (byte) 27);
                                    ih1Var4.m0(P3);
                                }
                                sq1.e(b4, (bg1) P3, ih1Var4, 0);
                                ih1Var4.q(false);
                                break;
                            case ho4.e /* 15 */:
                                ih1Var4.d0(-674180710);
                                c04 a5 = q16.a((String) w83Var.getValue());
                                boolean f5 = ih1Var4.f(w83Var);
                                Object P4 = ih1Var4.P();
                                if (f5 || P4 == g70Var) {
                                    P4 = new uc(w83Var, b);
                                    ih1Var4.m0(P4);
                                }
                                sq1.c(a5, (bg1) P4, ih1Var4, 0);
                                ih1Var4.q(false);
                                break;
                            case 16:
                                ih1Var4.d0(-674175535);
                                jd5 a6 = vn6.a((String) w83Var.getValue());
                                boolean f6 = ih1Var4.f(w83Var);
                                Object P5 = ih1Var4.P();
                                if (f6 || P5 == g70Var) {
                                    P5 = new uc(w83Var, (byte) 23);
                                    ih1Var4.m0(P5);
                                }
                                sq1.d(a6, qs1Var, (bg1) P5, ih1Var4, 0);
                                ih1Var4.q(false);
                                break;
                            default:
                                ih1Var4.d0(-674170448);
                                ih1Var4.q(false);
                                break;
                        }
                        ih1Var = ih1Var4;
                    } else {
                        ih1Var4.d0(572515369);
                        lc5 b5 = kn6.b((String) w83Var.getValue());
                        List list5 = b5.a;
                        vl1.d(null, null, ho4.c(2131623949, list5.size(), new Object[]{Integer.valueOf(list5.size()), 12}, ih1Var4), 0.0f, d7.I(-898965144, new kl(bg1Var, w83Var, b5, b), ih1Var4), ih1Var4, 24576, 11);
                        ih1Var = ih1Var4;
                        ih1Var.q(false);
                    }
                    ih1Var.q(true);
                } else {
                    ih1Var4.X();
                }
                return t45.a;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                r12 r12Var = (r12) this.q;
                ai0 ai0Var = (ai0) this.r;
                gk2 gk2Var = (gk2) this.s;
                bg1 bg1Var2 = (bg1) this.t;
                zf1 zf1Var = (zf1) this.p;
                yf yfVar = (yf) obj;
                ih1 ih1Var5 = (ih1) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                g70 g70Var2 = yb0.a;
                yfVar.getClass();
                if ((intValue4 & 6) == 0) {
                    intValue4 |= (intValue4 & 8) == 0 ? ih1Var5.f(yfVar) : ih1Var5.h(yfVar) ? 4 : 2;
                }
                if (ih1Var5.U(intValue4 & 1, (intValue4 & 19) != 18)) {
                    String d3 = ho4.d(2131756167, ih1Var5);
                    String d4 = ho4.d(2131756165, ih1Var5);
                    String d5 = ho4.d(2131756168, ih1Var5);
                    String d6 = ho4.d(2131756166, ih1Var5);
                    si1 a7 = r12Var.a();
                    boolean h3 = ih1Var5.h(ai0Var) | ih1Var5.h(gk2Var) | ih1Var5.f(bg1Var2);
                    Object P6 = ih1Var5.P();
                    if (h3 || P6 == g70Var2) {
                        P6 = new c((Object) ai0Var, (Object) bg1Var2, (Object) gk2Var, (byte) 21);
                        ih1Var5.m0(P6);
                    }
                    zf1 zf1Var2 = (zf1) P6;
                    boolean f7 = ih1Var5.f(zf1Var);
                    Object P7 = ih1Var5.P();
                    if (f7 || P7 == g70Var2) {
                        P7 = new em(zf1Var, (byte) 3);
                        ih1Var5.m0(P7);
                    }
                    rm1.a(d3, d5, zf1Var2, a7, (zf1) P7, null, d4, d6, null, yfVar, zx5.e, ih1Var5, (intValue4 << 27) & 1879048192, 288);
                } else {
                    ih1Var5.X();
                }
                return t45.a;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                z8 z8Var = (z8) this.q;
                yq3 yq3Var = (yq3) this.r;
                zf1 zf1Var3 = (zf1) this.s;
                si1 si1Var = (si1) this.t;
                zf1 zf1Var4 = (zf1) this.p;
                ih1 ih1Var6 = (ih1) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                ((z80) obj).getClass();
                if (ih1Var6.U(intValue5 & 1, (intValue5 & 17) != 16)) {
                    vl1.d(null, null, null, 0.0f, d7.I(-1226088202, new dm2(z8Var, yq3Var, b2), ih1Var6), ih1Var6, 24576, 15);
                    np npVar = new np(8.0f, true, new kp((byte) 0));
                    d53 d53Var2 = d53.a;
                    u44 a8 = t44.a(npVar, g70.y, ih1Var6, 6);
                    int hashCode4 = Long.hashCode(ih1Var6.T);
                    to3 l4 = ih1Var6.l();
                    g53 U4 = w70.U(ih1Var6, d53Var2);
                    sb0.d.getClass();
                    sf2 sf2Var3 = gl2.g0;
                    ih1Var6.g0();
                    if (ih1Var6.S) {
                        ih1Var6.k(sf2Var3);
                    } else {
                        ih1Var6.p0();
                    }
                    lo4.d(c53.t, ih1Var6, a8);
                    lo4.d(c53.s, ih1Var6, l4);
                    lo4.d(c53.u, ih1Var6, Integer.valueOf(hashCode4));
                    lo4.c(ih1Var6);
                    lo4.d(c53.r, ih1Var6, U4);
                    vi1 vi1Var = vi1.q;
                    wi1 wi1Var = wi1.Large;
                    hj1.a(zf1Var3, si1Var, new wl2(1.0f, true), false, vi1Var, wi1Var, null, ny5.a, ih1Var6, 12804096, 72);
                    hj1.a(zf1Var4, si1Var, new wl2(1.0f, true), false, vi1.p, wi1Var, null, ny5.b, ih1Var6, 12804096, 72);
                    ih1Var6.q(true);
                } else {
                    ih1Var6.X();
                }
                return t45.a;
            case 5:
                ic5 ic5Var = (ic5) this.q;
                PinWidgetActivity pinWidgetActivity = (PinWidgetActivity) this.r;
                hn4 hn4Var = (hn4) this.s;
                hn4 hn4Var2 = (hn4) this.t;
                hn4 hn4Var3 = (hn4) this.p;
                yf yfVar2 = (yf) obj;
                ih1 ih1Var7 = (ih1) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                int i = PinWidgetActivity.T;
                yfVar2.getClass();
                if ((intValue6 & 6) == 0) {
                    intValue6 |= (intValue6 & 8) == 0 ? ih1Var7.f(yfVar2) : ih1Var7.h(yfVar2) ? 4 : 2;
                }
                if (ih1Var7.U(intValue6 & 1, (intValue6 & 19) != 18)) {
                    z8 z8Var2 = (z8) hn4Var.getValue();
                    RemoteViews remoteViews = (RemoteViews) hn4Var2.getValue();
                    q12 q12Var = pinWidgetActivity.Q;
                    if (q12Var == null) {
                        x92.g0("viewport");
                        throw null;
                    }
                    r40 r40Var = q12Var.b;
                    cu1 cu1Var = (cu1) hn4Var3.getValue();
                    Object P8 = ih1Var7.P();
                    g70 g70Var3 = yb0.a;
                    if (P8 == g70Var3) {
                        P8 = new nr4(b80.c);
                        ih1Var7.m0(P8);
                    }
                    nr4 nr4Var = (nr4) P8;
                    boolean h4 = ih1Var7.h(pinWidgetActivity) | ih1Var7.f(ic5Var);
                    Object P9 = ih1Var7.P();
                    if (h4 || P9 == g70Var3) {
                        P9 = new qq3((Object) pinWidgetActivity, (Object) ic5Var, (byte) 1);
                        ih1Var7.m0(P9);
                    }
                    zf1 zf1Var5 = (zf1) P9;
                    boolean h5 = ih1Var7.h(pinWidgetActivity);
                    Object P10 = ih1Var7.P();
                    if (h5 || P10 == g70Var3) {
                        P10 = new je(0, pinWidgetActivity, PinWidgetActivity.class, "finish", "finish()V", 0, (byte) 29);
                        ih1Var7.m0(P10);
                    }
                    m46.a(ic5Var, z8Var2, remoteViews, r40Var, cu1Var, nr4Var, zf1Var5, (zf1) ((ah1) P10), null, yfVar2, ih1Var7, ((intValue6 << 27) & 1879048192) | 196608);
                } else {
                    ih1Var7.X();
                }
                return t45.a;
            case 6:
                zf1 zf1Var6 = (zf1) this.q;
                zf1 zf1Var7 = (zf1) this.r;
                w83 w83Var2 = (w83) this.s;
                y4 y4Var = (y4) this.t;
                si1 si1Var2 = (si1) this.p;
                yf yfVar3 = (yf) obj;
                ih1 ih1Var8 = (ih1) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                g70 g70Var4 = yb0.a;
                yfVar3.getClass();
                if ((intValue7 & 6) == 0) {
                    intValue7 |= (intValue7 & 8) == 0 ? ih1Var8.f(yfVar3) : ih1Var8.h(yfVar3) ? 4 : 2;
                }
                if (ih1Var8.U(intValue7 & 1, (intValue7 & 19) != 18)) {
                    String d7 = ho4.d(2131755513, ih1Var8);
                    String d8 = ho4.d(2131755512, ih1Var8);
                    String d9 = ho4.d(2131755510, ih1Var8);
                    boolean f8 = ih1Var8.f(w83Var2) | ih1Var8.h(y4Var) | ih1Var8.f(zf1Var6) | ih1Var8.f(zf1Var7);
                    Object P11 = ih1Var8.P();
                    if (f8 || P11 == g70Var4) {
                        P11 = new j5(y4Var, zf1Var6, zf1Var7, w83Var2, (byte) 15);
                        ih1Var8.m0(P11);
                    }
                    g4 g4Var = new g4(d9, false, (zf1) P11, 6);
                    String d10 = ho4.d(2131755511, ih1Var8);
                    boolean f9 = ih1Var8.f(w83Var2) | ih1Var8.h(y4Var);
                    Object P12 = ih1Var8.P();
                    if (f9 || P12 == g70Var4) {
                        P12 = new ww1(y4Var, w83Var2, b3);
                        ih1Var8.m0(P12);
                    }
                    List R = w70.R(g4Var, new g4(d10, false, (zf1) P12, 4));
                    g53 V = kp0.V(d53.a, "overlaysDisclosure");
                    boolean f10 = ih1Var8.f(w83Var2) | ih1Var8.h(y4Var);
                    Object P13 = ih1Var8.P();
                    if (f10 || P13 == g70Var4) {
                        P13 = new ww1(y4Var, w83Var2, (byte) 3);
                        ih1Var8.m0(P13);
                    }
                    b26.b(d7, R, si1Var2, (zf1) P13, V, d8, yfVar3, ih1Var8, (3670016 & (intValue7 << 18)) | 24576, 0);
                } else {
                    ih1Var8.X();
                }
                return t45.a;
            default:
                zf1 zf1Var8 = (zf1) this.q;
                vy3 vy3Var = (vy3) this.r;
                vy3 vy3Var2 = (vy3) this.s;
                tu0 tu0Var2 = (tu0) this.t;
                vy3 vy3Var3 = (vy3) this.p;
                k33 k33Var = (k33) obj;
                d33 d33Var = (d33) obj2;
                od0 od0Var = (od0) obj3;
                k33Var.getClass();
                d33Var.getClass();
                ar3 e = d33Var.e(od0Var.a);
                long j2 = od0Var.a;
                return k33Var.z0(od0.h(j2), od0.g(j2), t31.o, new ol(e, zf1Var8, vy3Var, vy3Var2, tu0Var2, vy3Var3, (byte) 7));
        }
    }

    public /* synthetic */ tt0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
        this.t = obj4;
        this.p = obj5;
    }

    public /* synthetic */ tt0(List list, wv4 wv4Var, iw4 iw4Var, List list2, ab0 ab0Var) {
        this.o = (byte) 1;
        this.p = list;
        this.q = wv4Var;
        this.r = iw4Var;
        this.s = list2;
        this.t = ab0Var;
    }
}
