package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qf0 implements qg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ qf0(w83 w83Var, List list, si1 si1Var, boolean z, String str, boolean z2, bg1 bg1Var, pg1 pg1Var, pg1 pg1Var2) {
        this.p = w83Var;
        this.t = list;
        this.q = si1Var;
        this.r = z;
        this.u = str;
        this.s = z2;
        this.v = bg1Var;
        this.w = pg1Var;
        this.x = pg1Var2;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        lg0 lg0Var;
        w83 w83Var;
        w83 w83Var2;
        ih1 ih1Var;
        w83 w83Var3;
        w83 w83Var4;
        eb0 eb0Var;
        te0 te0Var;
        eb0 eb0Var2;
        eb0 eb0Var3;
        d53 d53Var;
        boolean z;
        d53 d53Var2;
        te0 te0Var2;
        w83 w83Var5;
        si1 si1Var;
        boolean z2;
        String str;
        boolean z3;
        qm3 qm3Var;
        ih1 ih1Var2;
        gy gyVar;
        boolean z4;
        String str2;
        byte b = this.o;
        boolean z5 = this.r;
        d53 d53Var3 = d53.a;
        t45 t45Var = t45.a;
        Object obj4 = yb0.a;
        sf2 sf2Var = gl2.g0;
        Object obj5 = this.x;
        Object obj6 = this.w;
        Object obj7 = this.v;
        Object obj8 = this.p;
        Object obj9 = this.u;
        Object obj10 = this.q;
        Object obj11 = this.t;
        switch (b) {
            case u42.s /* 0 */:
                zf1 zf1Var = (zf1) obj11;
                si1 si1Var2 = (si1) obj10;
                te0 te0Var3 = (te0) obj9;
                w83 w83Var6 = (w83) obj8;
                lg0 lg0Var2 = (lg0) obj6;
                kg0 kg0Var = (kg0) obj5;
                w83 w83Var7 = (w83) obj7;
                e00 e00Var = (e00) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                e00Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var3.f(e00Var) ? 4 : 2;
                }
                if (ih1Var3.U(intValue & 1, (intValue & 19) != 18)) {
                    if (z5) {
                        ih1Var3.d0(1871892335);
                        c81 c81Var = th4.c;
                        boolean f = ih1Var3.f(zf1Var);
                        Object P = ih1Var3.P();
                        if (f || P == obj4) {
                            P = new al(zf1Var, (byte) 3);
                            ih1Var3.m0(P);
                        }
                        g53 C = n63.C(c81Var, (bg1) P);
                        lg0Var = lg0Var2;
                        w83Var = w83Var7;
                        wz.a(b33.p(C, b80.b(0.6f, b80.b), e44.c), ih1Var3, 0);
                        ih1Var3.q(false);
                        ih1Var = ih1Var3;
                        w83Var2 = w83Var6;
                    } else {
                        lg0Var = lg0Var2;
                        w83Var = w83Var7;
                        ih1Var3.d0(1872106545);
                        c81 c81Var2 = th4.c;
                        boolean f2 = ih1Var3.f(zf1Var);
                        Object P2 = ih1Var3.P();
                        if (f2 || P2 == obj4) {
                            P2 = new al(zf1Var, (byte) 4);
                            ih1Var3.m0(P2);
                        }
                        w83Var2 = w83Var6;
                        d7.b(si1Var2, n63.C(c81Var2, (bg1) P2), new wn1(0.0f), b33.Q(0.6f, ih1Var3, 54, 0), null, null, ri1.q, new b80(b80.d), uw5.a, ih1Var3, 114819072, 48);
                        si1Var2 = si1Var2;
                        ih1Var = ih1Var3;
                        ih1Var.q(false);
                    }
                    float c = e00Var.c();
                    float f3 = cg0.b;
                    float min = Math.min(c, f3);
                    float f4 = min / f3;
                    float f5 = cg0.c * f4;
                    w83 w83Var8 = w83Var2;
                    float f6 = cg0.d * f4;
                    da1 da1Var = new da1();
                    da1Var.o = f5;
                    da1Var.p = f6;
                    float f7 = (min - da1Var.f(4)) / 2.0f;
                    lg0 lg0Var3 = lg0Var;
                    Object[] objArr = new Object[0];
                    Object P3 = ih1Var.P();
                    if (P3 == obj4) {
                        w83Var3 = w83Var;
                        P3 = new f5((byte) 19);
                        ih1Var.m0(P3);
                    } else {
                        w83Var3 = w83Var;
                    }
                    w83 w83Var9 = (w83) ux5.C(objArr, (zf1) P3, ih1Var, 48);
                    hy hyVar = g70.r;
                    d53 d53Var4 = d53.a;
                    g53 a = e00Var.a(d53Var4, hyVar);
                    float f8 = cg0.e;
                    g53 l = th4.l(a, min, f8);
                    boolean f9 = ih1Var.f(zf1Var);
                    boolean z6 = this.s;
                    boolean g = f9 | ih1Var.g(z6);
                    Object P4 = ih1Var.P();
                    if (g || P4 == obj4) {
                        P4 = new sf0(zf1Var, z6, (byte) 0);
                        ih1Var.m0(P4);
                    }
                    g53 C2 = n63.C(l, (bg1) P4);
                    Object P5 = ih1Var.P();
                    if (P5 == obj4) {
                        P5 = fj.e;
                        ih1Var.m0(P5);
                    }
                    g53 a2 = tq4.a(C2, t45Var, (PointerInputEventHandler) P5);
                    i33 c2 = wz.c(g70.p, false);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l2 = ih1Var.l();
                    g53 U = w70.U(ih1Var, a2);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    eb0 eb0Var4 = c53.t;
                    lo4.d(eb0Var4, ih1Var, c2);
                    eb0 eb0Var5 = c53.s;
                    lo4.d(eb0Var5, ih1Var, l2);
                    Integer valueOf = Integer.valueOf(hashCode);
                    eb0 eb0Var6 = c53.u;
                    lo4.d(eb0Var6, ih1Var, valueOf);
                    lo4.c(ih1Var);
                    eb0 eb0Var7 = c53.r;
                    lo4.d(eb0Var7, ih1Var, U);
                    if (((Boolean) w83Var8.getValue()).booleanValue()) {
                        w83Var4 = w83Var8;
                        eb0Var = eb0Var6;
                        te0Var = te0Var3;
                        eb0Var2 = eb0Var4;
                        eb0Var3 = eb0Var7;
                        d53Var = d53Var4;
                        z = false;
                        ih1Var.d0(1068647893);
                        ih1Var.q(false);
                    } else {
                        ih1Var.d0(1068302894);
                        boolean f10 = ih1Var.f(w83Var8) | ih1Var.f(te0Var3);
                        eb0Var3 = eb0Var7;
                        Object P6 = ih1Var.P();
                        if (f10 || P6 == obj4) {
                            eb0Var = eb0Var6;
                            P6 = new v5(te0Var3, w83Var8, (byte) 11);
                            ih1Var.m0(P6);
                        } else {
                            eb0Var = eb0Var6;
                        }
                        zf1 zf1Var2 = te0Var3.j;
                        w83Var4 = w83Var8;
                        te0Var = te0Var3;
                        eb0Var2 = eb0Var4;
                        d53Var = d53Var4;
                        g53 E = u42.E(th4.e(th4.d(d53Var4, 1.0f), cg0.f), cg0.h * f4, 0.0f, 2);
                        z = false;
                        cg0.h((zf1) P6, zf1Var2, E, ih1Var, 0);
                        ih1Var.q(false);
                    }
                    if (lg0Var3 == null) {
                        ih1Var.d0(1068680039);
                        ih1Var.q(z);
                        d53Var2 = d53Var;
                    } else {
                        ih1Var.d0(1068680040);
                        boolean z7 = kg0Var.a.h;
                        float f11 = cg0.l;
                        float f12 = cg0.n * f4;
                        d53Var2 = d53Var;
                        cg0.p(lg0Var3, z7, th4.e(th4.d(u42.G(d53Var, f12, f11, f12, 0.0f, 8), 1.0f), cg0.m), ih1Var, 0);
                        ih1Var.q(false);
                    }
                    ih1Var.q(true);
                    g53 G = u42.G(e00Var.a(d53Var2, hyVar), 0.0f, f8, f7, 0.0f, 9);
                    boolean f13 = ih1Var.f(zf1Var) | ih1Var.g(z6);
                    Object P7 = ih1Var.P();
                    if (f13 || P7 == obj4) {
                        P7 = new sf0(zf1Var, z6, (byte) 1);
                        ih1Var.m0(P7);
                    }
                    g53 C3 = n63.C(G, (bg1) P7);
                    Object P8 = ih1Var.P();
                    if (P8 == obj4) {
                        P8 = fj.f;
                        ih1Var.m0(P8);
                    }
                    g53 a3 = tq4.a(C3, t45Var, (PointerInputEventHandler) P8);
                    y80 a4 = w80.a(new np(f6, true, new kp((byte) 0)), g70.B, ih1Var, 0);
                    int hashCode2 = Long.hashCode(ih1Var.T);
                    to3 l3 = ih1Var.l();
                    g53 U2 = w70.U(ih1Var, a3);
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(eb0Var2, ih1Var, a4);
                    lo4.d(eb0Var5, ih1Var, l3);
                    ru3.u(hashCode2, ih1Var, eb0Var, ih1Var);
                    lo4.d(eb0Var3, ih1Var, U2);
                    int ordinal = ((sg0) w83Var9.getValue()).ordinal();
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            te0Var2 = te0Var;
                            ih1Var.d0(691085162);
                            cg0.l(kg0Var.b, da1Var, si1Var2, te0Var2, da1Var.f(4), ih1Var, 0, 0);
                            ih1Var.q(false);
                        } else {
                            if (ordinal != 2) {
                                throw ge.e(691071383, ih1Var, false);
                            }
                            ih1Var.d0(691093906);
                            te0Var2 = te0Var;
                            cg0.c(kg0Var.a, da1Var, si1Var2, te0Var2.a, te0Var2.b, da1Var.f(4), ih1Var, 0, 0);
                            ih1Var.q(false);
                        }
                        w83Var5 = w83Var3;
                        si1Var = si1Var2;
                    } else {
                        te0Var2 = te0Var;
                        ih1Var.d0(691072487);
                        te0 te0Var4 = ((Boolean) w83Var4.getValue()).booleanValue() ? new te0(null, te0Var2.l, 2047) : te0Var2;
                        boolean booleanValue = ((Boolean) w83Var4.getValue()).booleanValue();
                        w83Var5 = w83Var3;
                        boolean f14 = ih1Var.f(w83Var5);
                        Object P9 = ih1Var.P();
                        if (f14 || P9 == obj4) {
                            P9 = new tc(w83Var5, (byte) 8);
                            ih1Var.m0(P9);
                        }
                        cg0.f(kg0Var, da1Var, si1Var2, te0Var4, booleanValue, (zf1) P9, ih1Var, 0);
                        si1Var = si1Var2;
                        ih1Var.q(false);
                    }
                    ih1Var.q(true);
                    sg0 sg0Var = (sg0) w83Var9.getValue();
                    boolean f15 = ih1Var.f(w83Var9) | ih1Var.f(te0Var2);
                    Object P10 = ih1Var.P();
                    if (f15 || P10 == obj4) {
                        P10 = new m(te0Var2, w83Var9, (byte) 16);
                        ih1Var.m0(P10);
                    }
                    bg1 bg1Var = (bg1) P10;
                    g53 G2 = u42.G(e00Var.a(d53Var2, g70.u), 0.0f, 0.0f, 0.0f * f4, 0.0f, 11);
                    boolean f16 = ih1Var.f(zf1Var);
                    Object P11 = ih1Var.P();
                    if (f16 || P11 == obj4) {
                        P11 = new al(zf1Var, (byte) 5);
                        ih1Var.m0(P11);
                    }
                    cg0.m(sg0Var, bg1Var, n63.C(G2, (bg1) P11), ih1Var, 0);
                    b33.f(((Boolean) w83Var5.getValue()).booleanValue(), null, false, d7.I(1496719455, new vj(kg0Var, si1Var, te0Var2, w83Var5), ih1Var), ih1Var, 3072, 6);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            case 1:
                final w83 w83Var10 = (w83) obj8;
                final List list = (List) obj11;
                final si1 si1Var3 = (si1) obj10;
                final String str3 = (String) obj9;
                final bg1 bg1Var2 = (bg1) obj7;
                final pg1 pg1Var = (pg1) obj6;
                final pg1 pg1Var2 = (pg1) obj5;
                final yf yfVar = (yf) obj;
                ih1 ih1Var4 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                yfVar.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= (intValue2 & 8) == 0 ? ih1Var4.f(yfVar) : ih1Var4.h(yfVar) ? 4 : 2;
                }
                if (!ih1Var4.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    ih1Var4.X();
                    return t45Var;
                }
                c81 c81Var3 = th4.c;
                boolean f17 = ih1Var4.f(w83Var10);
                Object P12 = ih1Var4.P();
                if (f17 || P12 == obj4) {
                    P12 = new aq1(w83Var10, (byte) 1);
                    ih1Var4.m0(P12);
                }
                g53 a5 = tq4.a(c81Var3, t45Var, (PointerInputEventHandler) P12);
                i33 c3 = wz.c(g70.p, false);
                int hashCode3 = Long.hashCode(ih1Var4.T);
                to3 l4 = ih1Var4.l();
                g53 U3 = w70.U(ih1Var4, a5);
                sb0.d.getClass();
                ih1Var4.g0();
                if (ih1Var4.S) {
                    ih1Var4.k(sf2Var);
                } else {
                    ih1Var4.p0();
                }
                lo4.d(c53.t, ih1Var4, c3);
                lo4.d(c53.s, ih1Var4, l4);
                lo4.d(c53.u, ih1Var4, Integer.valueOf(hashCode3));
                lo4.c(ih1Var4);
                lo4.d(c53.r, ih1Var4, U3);
                b33.d(yfVar, null, ih1Var4, intValue2 & 14);
                WeakHashMap weakHashMap = lf5.w;
                g53 a0 = e44.a0(c81Var3, new q45(wn4.c(ih1Var4).l, new n91()));
                hy hyVar2 = g70.t;
                final boolean z8 = this.r;
                final boolean z9 = this.s;
                ux5.a(a0, hyVar2, d7.I(561777021, new qg1() { // from class: fq1
                    @Override // defpackage.qg1
                    public final Object e(Object obj12, Object obj13, Object obj14) {
                        e00 e00Var2 = (e00) obj12;
                        ih1 ih1Var5 = (ih1) obj13;
                        int intValue3 = ((Integer) obj14).intValue();
                        e00Var2.getClass();
                        if ((intValue3 & 6) == 0) {
                            intValue3 |= ih1Var5.f(e00Var2) ? 4 : 2;
                        }
                        boolean U4 = ih1Var5.U(intValue3 & 1, (intValue3 & 19) != 18);
                        t45 t45Var2 = t45.a;
                        if (!U4) {
                            ih1Var5.X();
                            return t45Var2;
                        }
                        boolean z10 = ey0.a(e00Var2.c(), e00Var2.b()) > 0;
                        final float f18 = ey0.a(e00Var2.c(), 400.0f) >= 0 ? 14.0f : 6.0f;
                        final float f19 = ((ey0) b33.A(new ey0(e00Var2.b() - 142.0f), new ey0(96.0f), new ey0(170.0f))).o;
                        final List list2 = list;
                        int size = list2.size();
                        if (size < 1) {
                            size = 1;
                        }
                        final float f20 = ((ey0) b33.A(new ey0(((e00Var2.c() - 40.0f) - ((size - 1) * f18)) / size), new ey0(52.0f), new ey0(64.0f))).o;
                        float size2 = list2.size() * f20;
                        int size3 = list2.size() - 1;
                        if (size3 < 0) {
                            size3 = 0;
                        }
                        g53 m = th4.m(b33.n(yfVar, z8), ((ey0) or4.I(new ey0((size3 * f18) + size2), new ey0(200.0f))).o + 40.0f);
                        Object P13 = ih1Var5.P();
                        g70 g70Var = yb0.a;
                        if (P13 == g70Var) {
                            P13 = fj.l;
                            ih1Var5.m0(P13);
                        }
                        g53 a6 = tq4.a(m, t45Var2, (PointerInputEventHandler) P13);
                        final String str4 = str3;
                        boolean f21 = ih1Var5.f(str4);
                        Object P14 = ih1Var5.P();
                        if (f21 || P14 == g70Var) {
                            P14 = new ti(str4, (byte) 26);
                            ih1Var5.m0(P14);
                        }
                        g53 V = kp0.V(va4.b(a6, false, (bg1) P14), z10 ? "volumePanelSideways" : "volumePanel");
                        vn1 vn1Var = new vn1(30.0f);
                        fo1 i0 = b33.i0(0.0f, ih1Var5, 48, 1);
                        b80 b80Var = z9 ? new b80(b80.d) : null;
                        final w83 w83Var11 = w83Var10;
                        final bg1 bg1Var3 = bg1Var2;
                        final pg1 pg1Var3 = pg1Var;
                        final pg1 pg1Var4 = pg1Var2;
                        d7.b(si1Var3, V, vn1Var, i0, null, null, ri1.q, b80Var, d7.I(-809822432, new qg1() { // from class: gq1
                            @Override // defpackage.qg1
                            public final Object e(Object obj15, Object obj16, Object obj17) {
                                ih1 ih1Var6 = (ih1) obj16;
                                int intValue4 = ((Integer) obj17).intValue();
                                ((a00) obj15).getClass();
                                if (ih1Var6.U(intValue4 & 1, (intValue4 & 17) != 16)) {
                                    d53 d53Var5 = d53.a;
                                    g53 F = u42.F(d53Var5, 20.0f, 16.0f, 20.0f, 16.0f);
                                    y80 a7 = w80.a(x92.b, g70.B, ih1Var6, 0);
                                    int hashCode4 = Long.hashCode(ih1Var6.T);
                                    to3 l5 = ih1Var6.l();
                                    g53 U5 = w70.U(ih1Var6, F);
                                    sb0.d.getClass();
                                    ih1Var6.g0();
                                    boolean z11 = ih1Var6.S;
                                    sf2 sf2Var2 = gl2.g0;
                                    if (z11) {
                                        ih1Var6.k(sf2Var2);
                                    } else {
                                        ih1Var6.p0();
                                    }
                                    eb0 eb0Var8 = c53.t;
                                    lo4.d(eb0Var8, ih1Var6, a7);
                                    eb0 eb0Var9 = c53.s;
                                    lo4.d(eb0Var9, ih1Var6, l5);
                                    Integer valueOf2 = Integer.valueOf(hashCode4);
                                    eb0 eb0Var10 = c53.u;
                                    lo4.d(eb0Var10, ih1Var6, valueOf2);
                                    lo4.c(ih1Var6);
                                    eb0 eb0Var11 = c53.r;
                                    lo4.d(eb0Var11, ih1Var6, U5);
                                    g53 e = th4.e(th4.d(d53Var5, 1.0f), 32.0f);
                                    i33 c4 = wz.c(g70.p, false);
                                    int hashCode5 = Long.hashCode(ih1Var6.T);
                                    to3 l6 = ih1Var6.l();
                                    g53 U6 = w70.U(ih1Var6, e);
                                    ih1Var6.g0();
                                    if (ih1Var6.S) {
                                        ih1Var6.k(sf2Var2);
                                    } else {
                                        ih1Var6.p0();
                                    }
                                    lo4.d(eb0Var8, ih1Var6, c4);
                                    lo4.d(eb0Var9, ih1Var6, l6);
                                    ru3.u(hashCode5, ih1Var6, eb0Var10, ih1Var6);
                                    lo4.d(eb0Var11, ih1Var6, U6);
                                    iw4 iw4Var = uo.e;
                                    hy hyVar3 = g70.s;
                                    b00 b00Var = b00.a;
                                    g53 G3 = u42.G(b00Var.a(d53Var5, hyVar3), 0.0f, 0.0f, 44.0f, 0.0f, 11);
                                    Object P15 = ih1Var6.P();
                                    g70 g70Var2 = yb0.a;
                                    if (P15 == g70Var2) {
                                        P15 = new b71((byte) 25);
                                        ih1Var6.m0(P15);
                                    }
                                    nv4.b(str4, va4.b(G3, false, (bg1) P15), 0L, 0L, 0L, null, 0L, 2, false, 1, 0, iw4Var, ih1Var6, 0, 24960, 110588);
                                    w83 w83Var12 = w83Var11;
                                    boolean f22 = ih1Var6.f(w83Var12);
                                    Object P16 = ih1Var6.P();
                                    if (f22 || P16 == g70Var2) {
                                        P16 = new tc(w83Var12, (byte) 14);
                                        ih1Var6.m0(P16);
                                    }
                                    final byte b2 = 0;
                                    g26.a((zf1) P16, b00Var.a(d53Var5, g70.u), ih1Var6, 0);
                                    final byte b3 = 1;
                                    ih1Var6.q(true);
                                    ik4.a(ih1Var6, th4.e(d53Var5, 14.0f));
                                    g53 d = th4.d(d53Var5, 1.0f);
                                    u44 a8 = t44.a(new np(f18, true, new jp((byte) 1)), g70.y, ih1Var6, 0);
                                    int hashCode6 = Long.hashCode(ih1Var6.T);
                                    to3 l7 = ih1Var6.l();
                                    g53 U7 = w70.U(ih1Var6, d);
                                    ih1Var6.g0();
                                    if (ih1Var6.S) {
                                        ih1Var6.k(sf2Var2);
                                    } else {
                                        ih1Var6.p0();
                                    }
                                    lo4.d(eb0Var8, ih1Var6, a8);
                                    lo4.d(eb0Var9, ih1Var6, l7);
                                    ru3.u(hashCode6, ih1Var6, eb0Var10, ih1Var6);
                                    lo4.d(eb0Var11, ih1Var6, U7);
                                    ih1Var6.d0(-278924259);
                                    for (final b95 b95Var : list2) {
                                        float floatValue = ((Number) bg1Var3.k(b95Var)).floatValue();
                                        final pg1 pg1Var5 = pg1Var3;
                                        boolean f23 = ih1Var6.f(pg1Var5) | ih1Var6.d(b95Var.ordinal());
                                        Object P17 = ih1Var6.P();
                                        if (f23 || P17 == g70Var2) {
                                            P17 = new bg1() { // from class: hq1
                                                @Override // defpackage.bg1
                                                public final Object k(Object obj18) {
                                                    byte b4 = b2;
                                                    t45 t45Var3 = t45.a;
                                                    b95 b95Var2 = b95Var;
                                                    pg1 pg1Var6 = pg1Var5;
                                                    switch (b4) {
                                                        case u42.s /* 0 */:
                                                            Float f24 = (Float) obj18;
                                                            f24.floatValue();
                                                            pg1Var6.f(b95Var2, f24);
                                                            break;
                                                        default:
                                                            Boolean bool = (Boolean) obj18;
                                                            bool.booleanValue();
                                                            pg1Var6.f(b95Var2, bool);
                                                            break;
                                                    }
                                                    return t45Var3;
                                                }
                                            };
                                            ih1Var6.m0(P17);
                                        }
                                        bg1 bg1Var4 = (bg1) P17;
                                        final pg1 pg1Var6 = pg1Var4;
                                        boolean f24 = ih1Var6.f(pg1Var6) | ih1Var6.d(b95Var.ordinal());
                                        Object P18 = ih1Var6.P();
                                        if (f24 || P18 == g70Var2) {
                                            P18 = new bg1() { // from class: hq1
                                                @Override // defpackage.bg1
                                                public final Object k(Object obj18) {
                                                    byte b4 = b3;
                                                    t45 t45Var3 = t45.a;
                                                    b95 b95Var2 = b95Var;
                                                    pg1 pg1Var62 = pg1Var6;
                                                    switch (b4) {
                                                        case u42.s /* 0 */:
                                                            Float f242 = (Float) obj18;
                                                            f242.floatValue();
                                                            pg1Var62.f(b95Var2, f242);
                                                            break;
                                                        default:
                                                            Boolean bool = (Boolean) obj18;
                                                            bool.booleanValue();
                                                            pg1Var62.f(b95Var2, bool);
                                                            break;
                                                    }
                                                    return t45Var3;
                                                }
                                            };
                                            ih1Var6.m0(P18);
                                        }
                                        g26.c(b95Var, floatValue, f19, f20, bg1Var4, (bg1) P18, ih1Var6, 0);
                                    }
                                    ge.n(ih1Var6, false, true, true);
                                } else {
                                    ih1Var6.X();
                                }
                                return t45.a;
                            }
                        }, ih1Var5), ih1Var5, 102236160, 48);
                        return t45Var2;
                    }
                }, ih1Var4), ih1Var4, 3120, 4);
                ih1Var4.q(true);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                hn4 hn4Var = (hn4) obj11;
                qm3 qm3Var2 = (qm3) obj10;
                qm3 qm3Var3 = (qm3) obj9;
                String str4 = (String) obj8;
                String str5 = (String) obj7;
                qc1 qc1Var = (qc1) obj6;
                bg1 bg1Var3 = (bg1) obj5;
                ih1 ih1Var5 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var5.U(intValue3 & 1, (intValue3 & 17) != 16)) {
                    boolean z10 = this.r;
                    boolean g2 = ih1Var5.g(z10);
                    Object P13 = ih1Var5.P();
                    if (g2 || P13 == obj4) {
                        P13 = new rl(z10, (w83) qm3Var2, (byte) 0);
                        ih1Var5.m0(P13);
                    }
                    g53 Q = kp0.Q(d53Var3, (bg1) P13);
                    boolean g3 = ih1Var5.g(z10) | ih1Var5.f(hn4Var);
                    boolean z11 = this.s;
                    boolean g4 = g3 | ih1Var5.g(z11);
                    Object P14 = ih1Var5.P();
                    if (g4 || P14 == obj4) {
                        z2 = z10;
                        P14 = new sl(z2, z11, qm3Var3, qm3Var2, hn4Var);
                        ih1Var5.m0(P14);
                    } else {
                        z2 = z10;
                    }
                    g53 E2 = u42.E(n63.C(Q, (bg1) P14), 16.0f, 0.0f, 2);
                    u44 a6 = t44.a(new np(8.0f, true, new kp((byte) 0)), g70.z, ih1Var5, 54);
                    int hashCode4 = Long.hashCode(ih1Var5.T);
                    to3 l5 = ih1Var5.l();
                    g53 U4 = w70.U(ih1Var5, E2);
                    sb0.d.getClass();
                    ih1Var5.g0();
                    if (ih1Var5.S) {
                        ih1Var5.k(sf2Var);
                    } else {
                        ih1Var5.p0();
                    }
                    eb0 eb0Var8 = c53.t;
                    lo4.d(eb0Var8, ih1Var5, a6);
                    eb0 eb0Var9 = c53.s;
                    lo4.d(eb0Var9, ih1Var5, l5);
                    Integer valueOf2 = Integer.valueOf(hashCode4);
                    eb0 eb0Var10 = c53.u;
                    lo4.d(eb0Var10, ih1Var5, valueOf2);
                    lo4.c(ih1Var5);
                    eb0 eb0Var11 = c53.r;
                    lo4.d(eb0Var11, ih1Var5, U4);
                    r32.a(uf2.m(), null, th4.k(d53Var3, 22.0f), 0L, ih1Var5, 432, 8);
                    if (z2) {
                        ih1Var5.d0(-1294213892);
                        r35 a7 = pl6.a(str4, ih1Var5, 0);
                        wl2 wl2Var = new wl2(1.0f, true);
                        i33 c4 = wz.c(g70.s, false);
                        int hashCode5 = Long.hashCode(ih1Var5.T);
                        to3 l6 = ih1Var5.l();
                        g53 U5 = w70.U(ih1Var5, wl2Var);
                        ih1Var5.g0();
                        if (ih1Var5.S) {
                            ih1Var5.k(sf2Var);
                        } else {
                            ih1Var5.p0();
                        }
                        lo4.d(eb0Var8, ih1Var5, c4);
                        lo4.d(eb0Var9, ih1Var5, l6);
                        ru3.u(hashCode5, ih1Var5, eb0Var10, ih1Var5);
                        lo4.d(eb0Var11, ih1Var5, U5);
                        if (a7.b().a.p.length() == 0) {
                            ih1Var5.d0(1228777479);
                            nv4.b(str5, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.d, ih1Var5, 0, 0, 131070);
                            str = str5;
                            z3 = false;
                        } else {
                            str = str5;
                            z3 = false;
                            ih1Var5.d0(-562568256);
                        }
                        ih1Var5.q(z3);
                        bv4 b2 = a7.b();
                        iw4 iw4Var = uo.d;
                        t11 t11Var = vd0.a;
                        iw4 a8 = iw4.a(iw4Var, ((b80) ih1Var5.j(t11Var)).a, 0L, null, null, 0L, null, 0L, null, 0, 16777214);
                        ck4 ck4Var = new ck4(((b80) ih1Var5.j(t11Var)).a);
                        g53 b3 = w16.b(th4.d(d53Var3, 1.0f), qc1Var);
                        boolean f18 = ih1Var5.f(str);
                        Object P15 = ih1Var5.P();
                        if (f18 || P15 == obj4) {
                            P15 = new ti(str, (byte) 3);
                            ih1Var5.m0(P15);
                        }
                        g53 b4 = va4.b(b3, false, (bg1) P15);
                        boolean f19 = ih1Var5.f(a7) | ih1Var5.f(bg1Var3);
                        Object P16 = ih1Var5.P();
                        if (f19 || P16 == obj4) {
                            P16 = new tl(a7, bg1Var3, (byte) 0);
                            ih1Var5.m0(P16);
                        }
                        qx.a(b2, (bg1) P16, b4, false, a8, null, null, true, 0, 0, null, null, ck4Var, null, ih1Var5, 100663296, 0, 48856);
                        ih1Var5.q(true);
                        ih1Var5.q(false);
                    } else {
                        ih1Var5.d0(-1293216684);
                        nv4.b(str5, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.d, ih1Var5, 0, 0, 131070);
                        ih1Var5.q(false);
                    }
                    ih1Var5.q(true);
                } else {
                    ih1Var5.X();
                }
                return t45Var;
            default:
                eb0 eb0Var12 = c53.r;
                eb0 eb0Var13 = c53.u;
                eb0 eb0Var14 = c53.s;
                eb0 eb0Var15 = c53.t;
                zf1 zf1Var3 = (zf1) obj11;
                String str6 = (String) obj10;
                qm3 qm3Var4 = (qm3) obj9;
                String str7 = (String) obj8;
                bg1 bg1Var4 = (bg1) obj7;
                zf1 zf1Var4 = (zf1) obj6;
                qc1 qc1Var2 = (qc1) obj5;
                a00 a00Var = (a00) obj;
                ih1 ih1Var6 = (ih1) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                gy gyVar2 = g70.z;
                a00Var.getClass();
                if ((intValue4 & 6) == 0) {
                    intValue4 |= ih1Var6.f(a00Var) ? 4 : 2;
                }
                if (ih1Var6.U(intValue4 & 1, (intValue4 & 19) != 18)) {
                    if (z5) {
                        ih1Var6.d0(1915296642);
                        g53 a9 = a00Var.a(d53Var3, g70.t);
                        boolean f20 = ih1Var6.f(zf1Var3);
                        Object P17 = ih1Var6.P();
                        if (f20 || P17 == obj4) {
                            P17 = new eg3(zf1Var3, (byte) 8);
                            ih1Var6.m0(P17);
                        }
                        g53 C4 = n63.C(a9, (bg1) P17);
                        qm3Var = qm3Var4;
                        u44 a10 = t44.a(new np(4.0f, true, new kp((byte) 0)), gyVar2, ih1Var6, 54);
                        gyVar = gyVar2;
                        int hashCode6 = Long.hashCode(ih1Var6.T);
                        to3 l7 = ih1Var6.l();
                        g53 U6 = w70.U(ih1Var6, C4);
                        sb0.d.getClass();
                        ih1Var6.g0();
                        if (ih1Var6.S) {
                            ih1Var6.k(sf2Var);
                        } else {
                            ih1Var6.p0();
                        }
                        lo4.d(eb0Var15, ih1Var6, a10);
                        lo4.d(eb0Var14, ih1Var6, l7);
                        ru3.u(hashCode6, ih1Var6, eb0Var13, ih1Var6);
                        lo4.d(eb0Var12, ih1Var6, U6);
                        r32.a(uf2.m(), null, th4.k(d53Var3, 15.0f), 0L, ih1Var6, 432, 8);
                        str2 = str6;
                        nv4.b(str2, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var6, 0, 0, 131070);
                        ih1Var2 = ih1Var6;
                        z4 = true;
                        ih1Var2.q(true);
                        ih1Var2.q(false);
                    } else {
                        qm3Var = qm3Var4;
                        ih1Var2 = ih1Var6;
                        gyVar = gyVar2;
                        z4 = true;
                        str2 = str6;
                        ih1Var2.d0(1915850612);
                        ih1Var2.q(false);
                    }
                    g53 q = th4.q(th4.b(d53Var3, 1.0f), g70.B, z4);
                    boolean g5 = ih1Var2.g(z5) | ih1Var2.f(zf1Var3);
                    Object P18 = ih1Var2.P();
                    if (g5 || P18 == obj4) {
                        P18 = new sf0(z5, zf1Var3, (byte) 4);
                        ih1Var2.m0(P18);
                    }
                    g53 C5 = n63.C(q, (bg1) P18);
                    i33 c5 = wz.c(g70.p, false);
                    int hashCode7 = Long.hashCode(ih1Var2.T);
                    to3 l8 = ih1Var2.l();
                    g53 U7 = w70.U(ih1Var2, C5);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(eb0Var15, ih1Var2, c5);
                    lo4.d(eb0Var14, ih1Var2, l8);
                    ru3.u(hashCode7, ih1Var2, eb0Var13, ih1Var2);
                    lo4.d(eb0Var12, ih1Var2, U7);
                    Object P19 = ih1Var2.P();
                    if (P19 == obj4) {
                        P19 = new fr1(qm3Var, (byte) 14);
                        ih1Var2.m0(P19);
                    }
                    g53 G3 = u42.G(th4.b(u42.z(d53Var3, (qg1) P19), 1.0f), 14.0f, 0.0f, 6.0f, 0.0f, 10);
                    u44 a11 = t44.a(new np(8.0f, true, new kp((byte) 0)), gyVar, ih1Var2, 54);
                    int hashCode8 = Long.hashCode(ih1Var2.T);
                    to3 l9 = ih1Var2.l();
                    g53 U8 = w70.U(ih1Var2, G3);
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(eb0Var15, ih1Var2, a11);
                    lo4.d(eb0Var14, ih1Var2, l9);
                    ru3.u(hashCode8, ih1Var2, eb0Var13, ih1Var2);
                    lo4.d(eb0Var12, ih1Var2, U8);
                    xf6.f(str7, bg1Var4, zf1Var4, str2, qc1Var2, this.s, ih1Var2, 196614);
                    ih1Var2.q(true);
                    ih1Var2.q(true);
                } else {
                    ih1Var6.X();
                }
                return t45Var;
        }
    }

    public /* synthetic */ qf0(boolean z, zf1 zf1Var, si1 si1Var, boolean z2, te0 te0Var, w83 w83Var, lg0 lg0Var, kg0 kg0Var, w83 w83Var2) {
        this.r = z;
        this.t = zf1Var;
        this.q = si1Var;
        this.s = z2;
        this.u = te0Var;
        this.p = w83Var;
        this.w = lg0Var;
        this.x = kg0Var;
        this.v = w83Var2;
    }

    public /* synthetic */ qf0(boolean z, zf1 zf1Var, String str, qm3 qm3Var, String str2, bg1 bg1Var, zf1 zf1Var2, qc1 qc1Var, boolean z2) {
        this.r = z;
        this.t = zf1Var;
        this.q = str;
        this.u = qm3Var;
        this.p = str2;
        this.v = bg1Var;
        this.w = zf1Var2;
        this.x = qc1Var;
        this.s = z2;
    }

    public /* synthetic */ qf0(boolean z, hn4 hn4Var, boolean z2, qm3 qm3Var, qm3 qm3Var2, String str, String str2, qc1 qc1Var, bg1 bg1Var) {
        this.r = z;
        this.t = hn4Var;
        this.s = z2;
        this.q = qm3Var;
        this.u = qm3Var2;
        this.p = str;
        this.v = str2;
        this.w = qc1Var;
        this.x = bg1Var;
    }
}
