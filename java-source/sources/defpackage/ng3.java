package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ng3 {
    public static final t11 a = new t11(new ut2((byte) 7), (byte) 1);
    public static final lm4 b = or4.c0(1.0f, 400.0f, null, 4);
    public static final lm4 c = or4.c0(1.0f, 316.0f, null, 4);
    public static final float d = 420.0f;
    public static final float e = 40.0f;
    public static final float f = 20.0f;
    public static final float g = 7.0f;
    public static final float h = 10.0f;
    public static final float i = 14.0f;
    public static final float j = 63.0f;
    public static final float k = 16.0f;
    public static final float l = 7.0f;
    public static final float m = 32.0f;
    public static final float n = 18.7f;
    public static final float o = 11.0f;
    public static final float p = 22.3f;
    public static final float q = 8.0f;
    public static final long r = x92.c(4282137667L);

    public static final void a(si1 si1Var, zf1 zf1Var, g53 g53Var, ih1 ih1Var, int i2) {
        g53 g53Var2;
        zf1Var.getClass();
        ih1Var.e0(-804073035);
        int i3 = i2 | (ih1Var.f(si1Var) ? 4 : 2) | (ih1Var.h(zf1Var) ? 32 : 16) | 384;
        byte b2 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            c81 c81Var = th4.c;
            boolean z = (i3 & 112) == 32;
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new eg3(zf1Var, b2);
                ih1Var.m0(P);
            }
            d7.b(si1Var, n63.C(c81Var, (bg1) P), new wn1(0.0f), b33.Q(0.0f, ih1Var, 54, 0), null, null, ri1.q, new b80(b80.d), ky5.c, ih1Var, (i3 & 14) | 114819072, 48);
            g53Var2 = d53.a;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kl(si1Var, zf1Var, g53Var2, false, i2, (byte) 28);
        }
    }

    public static final void b(si1 si1Var, zf1 zf1Var, vy3 vy3Var, vy3 vy3Var2, zf1 zf1Var2, ih1 ih1Var, int i2) {
        vy3 vy3Var3;
        float f2;
        float f3;
        float f4 = vy3Var.c;
        float f5 = vy3Var.a;
        ih1Var.e0(-198774382);
        int i3 = i2 | (ih1Var.f(si1Var) ? 4 : 2) | (ih1Var.h(zf1Var) ? 32 : 16) | (ih1Var.f(vy3Var) ? 256 : 128) | (ih1Var.f(vy3Var2) ? 2048 : 1024) | (ih1Var.h(zf1Var2) ? 16384 : 8192);
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
            boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            float floatValue = ((Number) zf1Var.a()).floatValue();
            if (booleanValue) {
                f2 = f4;
                f3 = f5;
                vy3Var3 = vy3Var2;
            } else {
                f2 = f4;
                f3 = f5;
                vy3Var3 = new vy3(x47.b(f5, vy3Var2.a, floatValue), x47.b(vy3Var.b, vy3Var2.b, floatValue), x47.b(f4, vy3Var2.c, floatValue), x47.b(vy3Var.d, vy3Var2.d, floatValue));
            }
            float b2 = x47.b((f2 - f3) * 0.2237f, tu0Var.D(e), ((Number) zf1Var.a()).floatValue());
            boolean f6 = ih1Var.f(vy3Var3);
            Object P = ih1Var.P();
            byte b3 = 3;
            g70 g70Var = yb0.a;
            if (f6 || P == g70Var) {
                P = new dg3(vy3Var3, b3);
                ih1Var.m0(P);
            }
            g53 l2 = th4.l(ux5.y(d53.a, (bg1) P), tu0Var.O0(vy3Var3.c - vy3Var3.a), tu0Var.O0(vy3Var3.d - vy3Var3.b));
            boolean g2 = ih1Var.g(booleanValue) | ((i3 & 112) == 32);
            Object P2 = ih1Var.P();
            if (g2 || P2 == g70Var) {
                P2 = new sf0(booleanValue, zf1Var, b3);
                ih1Var.m0(P2);
            }
            g53 C = n63.C(l2, (bg1) P2);
            boolean z = (57344 & i3) == 16384;
            Object P3 = ih1Var.P();
            if (z || P3 == g70Var) {
                P3 = new om(zf1Var2, (byte) 17);
                ih1Var.m0(P3);
            }
            d7.b(si1Var, tq4.a(C, t45.a, (PointerInputEventHandler) P3), new vn1(tu0Var.O0(b2)), b33.C(ih1Var), null, null, null, null, ky5.a, ih1Var, (i3 & 14) | 100663296, 240);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new nl(si1Var, zf1Var, vy3Var, vy3Var2, zf1Var2, i2);
        }
    }

    public static final void c(md1 md1Var, final int i2, final si1 si1Var, final s32 s32Var, final float f2, final pg1 pg1Var, final pg1 pg1Var2, g53 g53Var, ih1 ih1Var, int i3) {
        ih1Var.e0(-584988846);
        int i4 = i3 | (ih1Var.f(md1Var) ? 4 : 2) | (ih1Var.d(i2) ? 32 : 16) | (ih1Var.f(si1Var) ? 256 : 128) | (ih1Var.f(s32Var) ? 2048 : 1024) | (ih1Var.c(f2) ? 16384 : 8192) | (ih1Var.h(pg1Var) ? 131072 : 65536) | (ih1Var.h(pg1Var2) ? 1048576 : 524288) | (ih1Var.f(g53Var) ? 8388608 : 4194304);
        if (ih1Var.U(i4 & 1, (4793491 & i4) != 4793490)) {
            final ArrayList o0 = v70.o0(md1Var.c, i2 * i2);
            boolean h2 = ih1Var.h(o0);
            Object P = ih1Var.P();
            if (h2 || P == yb0.a) {
                P = new vf3(o0, (byte) 1);
                ih1Var.m0(P);
            }
            final jq0 b2 = wl3.b(0, (zf1) P, ih1Var, 3);
            ux5.a(g53Var, null, d7.I(620905512, new qg1() { // from class: fg3
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    e00 e00Var = (e00) obj;
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    e00Var.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= ih1Var2.f(e00Var) ? 4 : 2;
                    }
                    if (ih1Var2.U(intValue & 1, (intValue & 19) != 18)) {
                        final float c2 = e00Var.c();
                        c81 c81Var = th4.c;
                        i33 c3 = wz.c(g70.p, false);
                        int hashCode = Long.hashCode(ih1Var2.T);
                        to3 l2 = ih1Var2.l();
                        g53 U = w70.U(ih1Var2, c81Var);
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
                        lo4.d(eb0Var, ih1Var2, c3);
                        eb0 eb0Var2 = c53.s;
                        lo4.d(eb0Var2, ih1Var2, l2);
                        Integer valueOf = Integer.valueOf(hashCode);
                        eb0 eb0Var3 = c53.u;
                        lo4.d(eb0Var3, ih1Var2, valueOf);
                        lo4.c(ih1Var2);
                        eb0 eb0Var4 = c53.r;
                        lo4.d(eb0Var4, ih1Var2, U);
                        g53 V = kp0.V(u42.G(c81Var, 0.0f, c2 * 0.0737f, 0.0f, c2 * 0.0805f, 5), "homeFolderPages");
                        final int i5 = i2;
                        final ArrayList arrayList = o0;
                        final si1 si1Var2 = si1Var;
                        final s32 s32Var2 = s32Var;
                        final float f3 = f2;
                        final pg1 pg1Var3 = pg1Var;
                        final pg1 pg1Var4 = pg1Var2;
                        ab0 I = d7.I(-883022545, new rg1() { // from class: gg3
                            @Override // defpackage.rg1
                            public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                                final int intValue2 = ((Integer) obj5).intValue();
                                ih1 ih1Var3 = (ih1) obj6;
                                int intValue3 = ((Integer) obj7).intValue();
                                ((jl3) obj4).getClass();
                                if ((intValue3 & 48) == 0) {
                                    intValue3 |= ih1Var3.d(intValue2) ? 32 : 16;
                                }
                                if (ih1Var3.U(intValue3 & 1, (intValue3 & 145) != 144)) {
                                    g53 E = u42.E(th4.c, c2 * 0.0495f, 0.0f, 2);
                                    final int i6 = i5;
                                    final ArrayList arrayList2 = arrayList;
                                    final si1 si1Var3 = si1Var2;
                                    final s32 s32Var3 = s32Var2;
                                    final float f4 = f3;
                                    final pg1 pg1Var5 = pg1Var3;
                                    final pg1 pg1Var6 = pg1Var4;
                                    ux5.a(E, null, d7.I(-1254528379, new qg1() { // from class: hg3
                                        @Override // defpackage.qg1
                                        public final Object e(Object obj8, Object obj9, Object obj10) {
                                            hg3 hg3Var = this;
                                            e00 e00Var2 = (e00) obj8;
                                            ih1 ih1Var4 = (ih1) obj9;
                                            int intValue4 = ((Integer) obj10).intValue();
                                            e00Var2.getClass();
                                            if ((intValue4 & 6) == 0) {
                                                intValue4 |= ih1Var4.f(e00Var2) ? 4 : 2;
                                            }
                                            boolean z2 = false;
                                            if (ih1Var4.U(intValue4 & 1, (intValue4 & 19) != 18)) {
                                                float c4 = e00Var2.c();
                                                int i7 = i6;
                                                float f5 = i7;
                                                float f6 = c4 / f5;
                                                float b3 = e00Var2.b() / f5;
                                                List list = (List) v70.x0(intValue2, arrayList2);
                                                if (list == null) {
                                                    ih1Var4.d0(1150648975);
                                                    ih1Var4.q(false);
                                                } else {
                                                    ih1Var4.d0(1150648976);
                                                    int i8 = 0;
                                                    for (Object obj11 : list) {
                                                        int i9 = i8 + 1;
                                                        if (i8 < 0) {
                                                            w70.g0();
                                                            throw null;
                                                        }
                                                        p12 p12Var = (p12) obj11;
                                                        ih1Var4.b0(602591215, Long.valueOf(p12Var.getId()));
                                                        ih1 ih1Var5 = ih1Var4;
                                                        boolean z3 = z2;
                                                        li5.l(p12Var, si1Var3, s32Var3, f4, pg1Var5, pg1Var6, th4.l(ux5.z(d53.a, (i8 % i7) * f6, (i8 / i7) * b3), f6, b3), false, false, false, false, false, null, null, null, 0.0f, null, ih1Var5, 0, 130944);
                                                        ih1Var4 = ih1Var5;
                                                        ih1Var4.q(z3);
                                                        z2 = z3;
                                                        i8 = i9;
                                                        f6 = f6;
                                                        i7 = i7;
                                                        hg3Var = this;
                                                    }
                                                    ih1Var4.q(z2);
                                                }
                                            } else {
                                                ih1Var4.X();
                                            }
                                            return t45.a;
                                        }
                                    }, ih1Var3), ih1Var3, 3072, 6);
                                } else {
                                    ih1Var3.X();
                                }
                                return t45.a;
                            }
                        }, ih1Var2);
                        tl3 tl3Var = b2;
                        o35.c(tl3Var, V, null, null, 0, null, null, false, null, null, null, null, I, ih1Var2, 0, 16380);
                        if (arrayList.size() > 1) {
                            ih1Var2.d0(1993310503);
                            hy hyVar = g70.w;
                            b00 b00Var = b00.a;
                            d53 d53Var = d53.a;
                            g53 G = u42.G(b00Var.a(d53Var, hyVar), 0.0f, 0.0f, 0.0f, ng3.i, 7);
                            u44 a2 = t44.a(new np(ng3.h, true, new kp((byte) 0)), g70.y, ih1Var2, 6);
                            int hashCode2 = Long.hashCode(ih1Var2.T);
                            to3 l3 = ih1Var2.l();
                            g53 U2 = w70.U(ih1Var2, G);
                            ih1Var2.g0();
                            if (ih1Var2.S) {
                                ih1Var2.k(sf2Var);
                            } else {
                                ih1Var2.p0();
                            }
                            lo4.d(eb0Var, ih1Var2, a2);
                            lo4.d(eb0Var2, ih1Var2, l3);
                            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
                            lo4.d(eb0Var4, ih1Var2, U2);
                            ih1Var2.d0(-178808980);
                            int size = arrayList.size();
                            int i6 = 0;
                            while (i6 < size) {
                                wz.a(b33.p(th4.k(d53Var, ng3.g), b80.b(i6 == tl3Var.d.b.h() ? 1.0f : 0.4f, b80.d), q44.a), ih1Var2, 0);
                                i6++;
                            }
                            ge.n(ih1Var2, false, true, false);
                        } else {
                            ih1Var2.d0(1993815028);
                            ih1Var2.q(false);
                        }
                        ih1Var2.q(true);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, ((i4 >> 21) & 14) | 3072, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new op1(md1Var, i2, si1Var, s32Var, f2, pg1Var, pg1Var2, g53Var, i3);
        }
    }

    public static final void d(bv4 bv4Var, boolean z, si1 si1Var, bg1 bg1Var, zf1 zf1Var, zf1 zf1Var2, g53 g53Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        Object obj;
        boolean z2;
        ih1 ih1Var3;
        byte b2;
        Object obj2;
        boolean z3;
        Object obj3;
        ih1 ih1Var4 = ih1Var;
        ih1Var4.e0(-1770688100);
        int i3 = i2 | (ih1Var4.f(bv4Var) ? 4 : 2) | (ih1Var4.g(z) ? 32 : 16) | (ih1Var4.f(si1Var) ? 256 : 128) | (ih1Var4.h(bg1Var) ? 2048 : 1024) | (ih1Var4.h(zf1Var) ? 16384 : 8192) | (ih1Var4.h(zf1Var2) ? 131072 : 65536) | (ih1Var4.f(g53Var) ? 1048576 : 524288);
        if (ih1Var4.U(i3 & 1, (599187 & i3) != 599186)) {
            iw4 iw4Var = uo.a;
            long j2 = b80.d;
            iw4 a2 = iw4.a(iw4Var, j2, 0L, qe1.w, null, 0L, null, 0L, null, 0, 16777210);
            String d2 = ho4.d(2131755438, ih1Var4);
            i33 c2 = wz.c(g70.s, false);
            int hashCode = Long.hashCode(ih1Var4.T);
            to3 l2 = ih1Var4.l();
            g53 U = w70.U(ih1Var4, g53Var);
            sb0.d.getClass();
            ih1Var4.g0();
            boolean z4 = ih1Var4.S;
            sf2 sf2Var = gl2.g0;
            if (z4) {
                ih1Var4.k(sf2Var);
            } else {
                ih1Var4.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var4, c2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var4, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var4, valueOf);
            lo4.c(ih1Var4);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var4, U);
            d53 d53Var = d53.a;
            t45 t45Var = t45.a;
            g70 g70Var = yb0.a;
            if (z) {
                ih1Var4.d0(-639435145);
                int i4 = i3 >> 6;
                d7.b(si1Var, th4.c, un1.a, b33.C(ih1Var4), null, null, null, null, ky5.b, ih1Var, (i4 & 14) | 100663728, 240);
                ih1 ih1Var5 = ih1Var;
                Object P = ih1Var5.P();
                Object obj4 = P;
                if (P == g70Var) {
                    qc1 qc1Var = new qc1();
                    ih1Var5.m0(qc1Var);
                    obj4 = qc1Var;
                }
                qc1 qc1Var2 = (qc1) obj4;
                Object P2 = ih1Var5.P();
                ne0 ne0Var = null;
                if (P2 == g70Var) {
                    b2 = 1;
                    a71 a71Var = new a71(qc1Var2, ne0Var, b2);
                    ih1Var5.m0(a71Var);
                    obj2 = a71Var;
                } else {
                    b2 = 1;
                    obj2 = P2;
                }
                kp0.n((pg1) obj2, ih1Var5, t45Var);
                ck4 ck4Var = new ck4(j2);
                od2 od2Var = new od2(7, null, 119);
                byte b3 = (i3 & 458752) == 131072 ? b2 : (byte) 0;
                Object P3 = ih1Var5.P();
                if (b3 != 0 || P3 == g70Var) {
                    z3 = false;
                    eg3 eg3Var = new eg3(zf1Var2, false ? 1 : 0);
                    ih1Var5.m0(eg3Var);
                    obj3 = eg3Var;
                } else {
                    z3 = false;
                    obj3 = P3;
                }
                md2 md2Var = new md2((bg1) obj3, null, 62);
                float f2 = p;
                float f3 = n;
                g53 b4 = w16.b(th4.d(u42.G(d53Var, m, 0.0f, f2 + f3 + q, 0.0f, 10), 1.0f), qc1Var2);
                boolean f4 = ih1Var5.f(d2);
                Object P4 = ih1Var5.P();
                Object obj5 = P4;
                if (f4 || P4 == g70Var) {
                    ab2 ab2Var = new ab2(d2, (byte) 4);
                    ih1Var5.m0(ab2Var);
                    obj5 = ab2Var;
                }
                qx.a(bv4Var, bg1Var, kp0.V(va4.b(b4, z3, (bg1) obj5), "homeFolderName"), false, a2, od2Var, md2Var, true, 0, 0, null, null, ck4Var, null, ih1Var5, 102236160 | (i3 & 14) | (i4 & 112), 24576, 48664);
                String d3 = ho4.d(2131755561, ih1Var5);
                g53 p2 = b33.p(th4.k(u42.G(b00.a.a(d53Var, g70.u), 0.0f, 0.0f, f2, 0.0f, 11), f3), b80.b(0.7f, j2), q44.a);
                t34 t34Var = new t34(0);
                boolean z5 = (i3 & 7168) == 2048;
                Object P5 = ih1Var5.P();
                Object obj6 = P5;
                if (z5 || P5 == g70Var) {
                    hi hiVar = new hi(bg1Var, (byte) 10);
                    ih1Var5.m0(hiVar);
                    obj6 = hiVar;
                }
                g53 p3 = e44.p(p2, false, null, t34Var, (zf1) obj6, 11);
                boolean f5 = ih1Var5.f(d3);
                Object P6 = ih1Var5.P();
                Object obj7 = P6;
                if (f5 || P6 == g70Var) {
                    ab2 ab2Var2 = new ab2(d3, (byte) 5);
                    ih1Var5.m0(ab2Var2);
                    obj7 = ab2Var2;
                }
                g53 b5 = va4.b(p3, false, (bg1) obj7);
                i33 c3 = wz.c(g70.t, false);
                int hashCode2 = Long.hashCode(ih1Var5.T);
                to3 l3 = ih1Var5.l();
                g53 U2 = w70.U(ih1Var5, b5);
                ih1Var5.g0();
                if (ih1Var5.S) {
                    ih1Var5.k(sf2Var);
                } else {
                    ih1Var5.p0();
                }
                lo4.d(eb0Var, ih1Var5, c3);
                lo4.d(eb0Var2, ih1Var5, l3);
                ru3.u(hashCode2, ih1Var5, eb0Var3, ih1Var5);
                lo4.d(eb0Var4, ih1Var5, U2);
                r32.a(uf2.f(), null, th4.k(d53Var, o), r, ih1Var5, 3504, 0);
                ih1Var5.q(true);
                ih1Var5.q(false);
                z2 = true;
                ih1Var3 = ih1Var5;
            } else {
                ih1Var4.d0(-637611353);
                String str = bv4Var.a.p;
                g53 E = u42.E(d53Var, m, 0.0f, 2);
                boolean z6 = (i3 & 57344) == 16384;
                Object P7 = ih1Var4.P();
                if (z6 || P7 == g70Var) {
                    om omVar = new om(zf1Var, (byte) 18);
                    ih1Var4.m0(omVar);
                    obj = omVar;
                } else {
                    obj = P7;
                }
                nv4.b(str, kp0.V(tq4.a(E, t45Var, (PointerInputEventHandler) obj), "homeFolderName"), 0L, 0L, 0L, null, 0L, 2, false, 1, 0, a2, ih1Var, 0, 24960, 110588);
                ih1 ih1Var6 = ih1Var;
                ih1Var6.q(false);
                z2 = true;
                ih1Var3 = ih1Var6;
            }
            ih1Var3.q(z2);
            ih1Var2 = ih1Var3;
        } else {
            ih1Var4.X();
            ih1Var2 = ih1Var4;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new ii(bv4Var, z, si1Var, bg1Var, zf1Var, zf1Var2, g53Var, i2);
        }
    }

    public static final void e(final og3 og3Var, final si1 si1Var, final s32 s32Var, final float f2, final int i2, final s52 s52Var, final yy0 yy0Var, final pg1 pg1Var, final pg1 pg1Var2, final bg1 bg1Var, final bg1 bg1Var2, final bg1 bg1Var3, g53 g53Var, final bg1 bg1Var4, final int i3, ih1 ih1Var, final int i4) {
        final g53 g53Var2;
        w83 w83Var;
        w83 w83Var2;
        md1 md1Var = og3Var.a;
        long j2 = md1Var.a;
        s32Var.getClass();
        s52Var.getClass();
        yy0Var.getClass();
        pg1Var.getClass();
        pg1Var2.getClass();
        bg1Var.getClass();
        bg1Var2.getClass();
        bg1Var3.getClass();
        ih1Var.e0(1948918355);
        int i5 = i4 | (ih1Var.f(og3Var) ? 4 : 2) | (ih1Var.f(si1Var) ? 32 : 16) | (ih1Var.f(s32Var) ? 256 : 128) | (ih1Var.c(f2) ? 2048 : 1024) | (ih1Var.d(i2) ? 16384 : 8192) | (ih1Var.f(s52Var) ? 131072 : 65536) | (ih1Var.f(yy0Var) ? 1048576 : 524288) | (ih1Var.h(pg1Var) ? 8388608 : 4194304) | (ih1Var.h(pg1Var2) ? 67108864 : 33554432) | (ih1Var.h(bg1Var) ? 536870912 : 268435456);
        int i6 = 3072 | (ih1Var.h(bg1Var2) ? (char) 4 : (char) 2) | (ih1Var.h(bg1Var3) ? 32 : 16) | 384 | (ih1Var.d(i3) ? (char) 16384 : (char) 8192);
        if (ih1Var.U(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 9363) == 9362) ? false : true)) {
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = u42.a(0.0f);
                ih1Var.m0(P);
            }
            final re reVar = (re) P;
            Object P2 = ih1Var.P();
            if (P2 == obj) {
                P2 = ux5.x(Boolean.FALSE);
                ih1Var.m0(P2);
            }
            w83 w83Var3 = (w83) P2;
            Object P3 = ih1Var.P();
            if (P3 == obj) {
                P3 = ux5.x(hd1.p);
                ih1Var.m0(P3);
            }
            w83 w83Var4 = (w83) P3;
            boolean e2 = ih1Var.e(j2);
            Object P4 = ih1Var.P();
            if (e2 || P4 == obj) {
                P4 = ux5.x(Boolean.valueOf(og3Var.c));
                ih1Var.m0(P4);
            }
            final w83 w83Var5 = (w83) P4;
            boolean e3 = ih1Var.e(j2);
            Object P5 = ih1Var.P();
            if (e3 || P5 == obj) {
                String str = md1Var.b;
                P5 = ux5.x(new bv4(4, im4.a(0, str.length()), str));
                ih1Var.m0(P5);
            }
            final w83 w83Var6 = (w83) P5;
            Object F = ux5.F(bg1Var3, ih1Var);
            Object F2 = ux5.F(bg1Var4, ih1Var);
            w83 F3 = ux5.F(bg1Var2, ih1Var);
            Boolean valueOf = Boolean.valueOf(((Boolean) w83Var3.getValue()).booleanValue());
            boolean f3 = ih1Var.f(F2) | ih1Var.h(reVar) | ih1Var.f(F);
            Object P6 = ih1Var.P();
            if (f3 || P6 == obj) {
                P6 = new y7(reVar, w83Var3, F2, F, w83Var4, null, (byte) 6);
                w83Var4 = w83Var4;
                ih1Var.m0(P6);
            }
            kp0.n((pg1) P6, ih1Var, valueOf);
            boolean f4 = ih1Var.f(w83Var5) | ih1Var.f(F3) | ih1Var.f(w83Var6);
            Object P7 = ih1Var.P();
            if (f4 || P7 == obj) {
                P7 = new sa(w83Var5, F3, w83Var6, w83Var4, w83Var3, (byte) 8);
                w83Var = F3;
                w83Var3 = w83Var3;
                ih1Var.m0(P7);
            } else {
                w83Var = F3;
            }
            n63.a(false, (zf1) P7, ih1Var, 0, 1);
            Object P8 = ih1Var.P();
            if (P8 == obj) {
                P8 = Integer.valueOf(i3);
                ih1Var.m0(P8);
            }
            int intValue = ((Number) P8).intValue();
            Integer valueOf2 = Integer.valueOf(i3);
            boolean f5 = ((i6 & 57344) == 16384) | ih1Var.f(w83Var5) | ih1Var.f(w83Var) | ih1Var.f(w83Var6);
            Object P9 = ih1Var.P();
            if (f5 || P9 == obj) {
                w83 w83Var7 = w83Var3;
                P9 = new kg3(i3, intValue, w83Var5, w83Var, w83Var6, w83Var4, w83Var7, null);
                w83Var2 = w83Var7;
                ih1Var.m0(P9);
            } else {
                w83Var2 = w83Var3;
            }
            kp0.n((pg1) P9, ih1Var, valueOf2);
            boolean f6 = ih1Var.f(w83Var5) | ih1Var.f(w83Var) | ih1Var.f(w83Var6) | ((i5 & 1879048192) == 536870912);
            Object P10 = ih1Var.P();
            if (f6 || P10 == obj) {
                P10 = new b(bg1Var, w83Var5, w83Var, w83Var6, (byte) 21);
                ih1Var.m0(P10);
            }
            final iq3 T = b33.T(yy0Var, (pg1) P10, ih1Var, (i5 >> 18) & 14);
            Object P11 = ih1Var.P();
            if (P11 == obj) {
                P11 = ux5.x(new qc3(0L));
                ih1Var.m0(P11);
            }
            final w83 w83Var8 = (w83) P11;
            g53 V = kp0.V(th4.c, "homeFolder");
            Object P12 = ih1Var.P();
            if (P12 == obj) {
                P12 = new uw1(w83Var8, (byte) 20);
                ih1Var.m0(P12);
            }
            g53 F4 = d7.F(V, (bg1) P12);
            boolean f7 = ih1Var.f(w83Var5) | ih1Var.f(w83Var) | ih1Var.f(w83Var6);
            Object P13 = ih1Var.P();
            if (f7 || P13 == obj) {
                P13 = new lg3(w83Var5, w83Var, w83Var6, w83Var2);
                ih1Var.m0(P13);
            }
            final w83 w83Var9 = w83Var2;
            final w83 w83Var10 = w83Var;
            ux5.a(tq4.a(F4, t45.a, (PointerInputEventHandler) P13), null, d7.I(65124649, new qg1() { // from class: ig3
                @Override // defpackage.qg1
                public final Object e(Object obj2, Object obj3, Object obj4) {
                    og3 og3Var2;
                    w83 w83Var11;
                    vy3 vy3Var;
                    w83 w83Var12;
                    e00 e00Var = (e00) obj2;
                    ih1 ih1Var2 = (ih1) obj3;
                    int intValue2 = ((Integer) obj4).intValue();
                    e00Var.getClass();
                    if ((intValue2 & 6) == 0) {
                        intValue2 |= ih1Var2.f(e00Var) ? 4 : 2;
                    }
                    if (ih1Var2.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                        tu0 tu0Var = (tu0) ih1Var2.j(qc0.h);
                        long j3 = e00Var.b;
                        float f8 = ((ey0) or4.J(new ey0(e00Var.c() * 0.762f), new ey0(ng3.d))).o;
                        float f9 = f8 * 1.126779f;
                        float D = tu0Var.D(f8);
                        float D2 = tu0Var.D(f9);
                        vy3 i7 = o35.i((Float.floatToRawIntBits((od0.h(j3) - D) / 2.0f) << 32) | (Float.floatToRawIntBits((od0.g(j3) - D2) / 2.0f) & 4294967295L), (Float.floatToRawIntBits(D) << 32) | (Float.floatToRawIntBits(D2) & 4294967295L));
                        og3 og3Var3 = og3.this;
                        vy3 k2 = og3Var3.b.k(((qc3) w83Var8.getValue()).a ^ (-9223372034707292160L));
                        boolean booleanValue = ((Boolean) ih1Var2.j(zy3.a)).booleanValue();
                        w83 w83Var13 = w83Var6;
                        bv4 bv4Var = (bv4) w83Var13.getValue();
                        w83 w83Var14 = w83Var5;
                        boolean booleanValue2 = ((Boolean) w83Var14.getValue()).booleanValue();
                        boolean f10 = ih1Var2.f(w83Var13);
                        Object P14 = ih1Var2.P();
                        Object obj5 = yb0.a;
                        if (f10 || P14 == obj5) {
                            P14 = new uw1(w83Var13, (byte) 21);
                            ih1Var2.m0(P14);
                        }
                        bg1 bg1Var5 = (bg1) P14;
                        boolean f11 = ih1Var2.f(w83Var14);
                        Object P15 = ih1Var2.P();
                        if (f11 || P15 == obj5) {
                            P15 = new by1(w83Var14, (byte) 22);
                            ih1Var2.m0(P15);
                        }
                        zf1 zf1Var = (zf1) P15;
                        boolean f12 = ih1Var2.f(w83Var14);
                        w83 w83Var15 = w83Var10;
                        boolean f13 = f12 | ih1Var2.f(w83Var15) | ih1Var2.f(w83Var13);
                        Object P16 = ih1Var2.P();
                        if (f13 || P16 == obj5) {
                            og3Var2 = og3Var3;
                            P16 = new mg3(w83Var14, w83Var15, w83Var13, (byte) 0);
                            ih1Var2.m0(P16);
                        } else {
                            og3Var2 = og3Var3;
                        }
                        zf1 zf1Var2 = (zf1) ((ah1) P16);
                        boolean f14 = ih1Var2.f(i7);
                        Object P17 = ih1Var2.P();
                        if (f14 || P17 == obj5) {
                            w83Var11 = w83Var13;
                            P17 = new dg3(i7, (byte) 0);
                            ih1Var2.m0(P17);
                        } else {
                            w83Var11 = w83Var13;
                        }
                        d53 d53Var = d53.a;
                        g53 l2 = th4.l(ux5.y(d53Var, (bg1) P17), (ng3.l * 2.0f) + f8, ng3.j);
                        boolean g2 = ih1Var2.g(booleanValue);
                        re reVar2 = reVar;
                        boolean h2 = g2 | ih1Var2.h(reVar2);
                        Object P18 = ih1Var2.P();
                        w83 w83Var16 = w83Var9;
                        byte b2 = 6;
                        if (h2 || P18 == obj5) {
                            P18 = new ij1(booleanValue, reVar2, w83Var16, b2);
                            ih1Var2.m0(P18);
                        }
                        g53 C = n63.C(l2, (bg1) P18);
                        si1 si1Var2 = si1Var;
                        og3 og3Var4 = og3Var2;
                        w83 w83Var17 = w83Var11;
                        ng3.d(bv4Var, booleanValue2, si1Var2, bg1Var5, zf1Var, zf1Var2, C, ih1Var2, 0);
                        boolean h3 = ih1Var2.h(reVar2);
                        Object P19 = ih1Var2.P();
                        if (h3 || P19 == obj5) {
                            P19 = new bl(reVar2, (byte) 8);
                            ih1Var2.m0(P19);
                        }
                        zf1 zf1Var3 = (zf1) P19;
                        boolean f15 = ih1Var2.f(w83Var14) | ih1Var2.f(w83Var15) | ih1Var2.f(w83Var17);
                        Object P20 = ih1Var2.P();
                        if (f15 || P20 == obj5) {
                            P20 = new mg3(w83Var14, w83Var15, w83Var17, (byte) 1);
                            ih1Var2.m0(P20);
                        }
                        ng3.b(si1Var2, zf1Var3, k2, i7, (zf1) ((ah1) P20), ih1Var2, 0);
                        float f16 = k2.c - k2.a;
                        long f17 = qc3.f(k2.f(), qc3.g(0.26696667f * f16, (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L)));
                        int i8 = i2;
                        float f18 = (0.901f * D) / i8;
                        float f19 = f18 / 2.0f;
                        jd1 jd1Var = new jd1(f17, (Float.floatToRawIntBits((0.0495f * D) + f19) << 32) | (Float.floatToRawIntBits((D * 0.0737f) + f19) & 4294967295L), f18 > 0.0f ? (f16 * 0.23303333f) / f18 : 1.0f);
                        md1 md1Var2 = og3Var4.a;
                        Object obj6 = pg1Var2;
                        boolean f20 = ih1Var2.f(obj6);
                        Object obj7 = T;
                        boolean f21 = f20 | ih1Var2.f(obj7);
                        Object P21 = ih1Var2.P();
                        if (f21 || P21 == obj5) {
                            P21 = new dm2(obj6, obj7, (byte) 4);
                            ih1Var2.m0(P21);
                        }
                        pg1 pg1Var3 = (pg1) P21;
                        boolean f22 = ih1Var2.f(i7);
                        Object P22 = ih1Var2.P();
                        if (f22 || P22 == obj5) {
                            P22 = new dg3(i7, (byte) 1);
                            ih1Var2.m0(P22);
                        }
                        g53 l3 = th4.l(ux5.y(d53Var, (bg1) P22), f8, f9);
                        boolean g3 = ih1Var2.g(booleanValue) | ih1Var2.h(reVar2) | ih1Var2.f(jd1Var) | ih1Var2.f(i7);
                        Object P23 = ih1Var2.P();
                        if (g3 || P23 == obj5) {
                            P23 = new lo(booleanValue, reVar2, jd1Var, i7, w83Var16);
                            vy3Var = i7;
                            ih1Var2.m0(P23);
                        } else {
                            vy3Var = i7;
                        }
                        Object obj8 = w83Var15;
                        ng3.c(md1Var2, i8, si1Var2, s32Var, f2, pg1Var, pg1Var3, n63.C(l3, (bg1) P23), ih1Var2, 0);
                        ih1 ih1Var3 = ih1Var2;
                        if (((Boolean) w83Var14.getValue()).booleanValue()) {
                            s52<String> s52Var2 = s52Var;
                            if (!s52Var2.isEmpty()) {
                                ih1Var3.d0(-1193025398);
                                g53 d2 = th4.d(d53Var, 1.0f);
                                boolean f23 = ih1Var3.f(vy3Var);
                                Object P24 = ih1Var3.P();
                                if (f23 || P24 == obj5) {
                                    P24 = new dg3(vy3Var, (byte) 2);
                                    ih1Var3.m0(P24);
                                }
                                g53 V2 = kp0.V(ux5.y(d2, (bg1) P24), "homeFolderSuggestions");
                                u44 a2 = t44.a(new np(8.0f, true, new jp((byte) 1)), g70.y, ih1Var3, 6);
                                int hashCode = Long.hashCode(ih1Var3.T);
                                to3 l4 = ih1Var3.l();
                                g53 U = w70.U(ih1Var3, V2);
                                sb0.d.getClass();
                                ih1Var3.g0();
                                if (ih1Var3.S) {
                                    ih1Var3.k(gl2.g0);
                                } else {
                                    ih1Var3.p0();
                                }
                                lo4.d(c53.t, ih1Var3, a2);
                                lo4.d(c53.s, ih1Var3, l4);
                                lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode));
                                lo4.c(ih1Var3);
                                lo4.d(c53.r, ih1Var3, U);
                                ih1Var3.d0(370547837);
                                for (String str2 : s52Var2) {
                                    Object obj9 = obj8;
                                    boolean f24 = ih1Var3.f(w83Var17) | ih1Var3.f(str2) | ih1Var3.f(w83Var14) | ih1Var3.f(obj9);
                                    Object P25 = ih1Var3.P();
                                    if (f24 || P25 == obj5) {
                                        obj8 = obj9;
                                        w83Var12 = w83Var17;
                                        P25 = new j5(str2, w83Var12, w83Var14, obj8, (byte) 12);
                                        ih1Var3.m0(P25);
                                    } else {
                                        obj8 = obj9;
                                        w83Var12 = w83Var17;
                                    }
                                    ih1 ih1Var4 = ih1Var3;
                                    hj1.c(si1Var2, null, (zf1) P25, null, false, d7.I(383272827, new op4(str2, (byte) 7), ih1Var3), ih1Var4, 196608, 26);
                                    ih1Var3 = ih1Var4;
                                    w83Var17 = w83Var12;
                                }
                                ge.n(ih1Var3, false, true, false);
                            }
                        }
                        ih1Var3.d0(-1192365191);
                        ih1Var3.q(false);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 3072, 6);
            g53Var2 = d53.a;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1(si1Var, s32Var, f2, i2, s52Var, yy0Var, pg1Var, pg1Var2, bg1Var, bg1Var2, bg1Var3, g53Var2, bg1Var4, i3, i4) { // from class: jg3
                public final /* synthetic */ g53 A;
                public final /* synthetic */ bg1 B;
                public final /* synthetic */ int C;
                public final /* synthetic */ si1 p;
                public final /* synthetic */ s32 q;
                public final /* synthetic */ float r;
                public final /* synthetic */ int s;
                public final /* synthetic */ s52 t;
                public final /* synthetic */ yy0 u;
                public final /* synthetic */ pg1 v;
                public final /* synthetic */ pg1 w;
                public final /* synthetic */ bg1 x;
                public final /* synthetic */ bg1 y;
                public final /* synthetic */ bg1 z;

                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int Z = e44.Z(1);
                    ng3.e(og3.this, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (ih1) obj2, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final void f(w83 w83Var, hn4 hn4Var, w83 w83Var2) {
        if (((Boolean) w83Var.getValue()).booleanValue()) {
            ((bg1) hn4Var.getValue()).k(((bv4) w83Var2.getValue()).a.p);
            w83Var.setValue(Boolean.FALSE);
        }
    }
}
