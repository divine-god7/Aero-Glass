package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class j04 {
    public static final String a;
    public static final long b;
    public static final long c;
    public static final float d;
    public static final long e;
    public static final float f;
    public static final float g;
    public static final long h;
    public static final float i;
    public static final float j;
    public static final float k;
    public static final float l;
    public static final float m;
    public static final float n;
    public static final float o;
    public static final float p;
    public static final float q;
    public static final float r;
    public static final float s;
    public static final float t;

    static {
        String lowerCase = "REMINDERS".toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        a = lowerCase;
        b = x92.c(4278879487L);
        c = wn4.f(24);
        d = 12.0f;
        e = wn4.f(13);
        f = 40.0f;
        g = 43.0f;
        h = wn4.f(30);
        i = 34.0f;
        j = 250.0f;
        k = 12.0f;
        l = 4.0f;
        m = 41.5f;
        n = 4.0f;
        o = 12.0f;
        p = 0.5f;
        q = 23.0f;
        r = 1.5f;
        s = 11.0f;
        t = 12.0f;
    }

    public static final void a(int i2, int i3, ih1 ih1Var) {
        ih1Var.e0(1453676137);
        int i4 = (ih1Var.d(i2) ? 4 : 2) | i3;
        if (ih1Var.U(i4 & 1, (i4 & 3) != 2)) {
            String valueOf = String.valueOf(i2);
            iw4 iw4Var = uo.a;
            qe1 qe1Var = qe1.w;
            long j2 = h;
            nv4.b(valueOf, null, 0L, 0L, 0L, null, 0L, 0, false, 1, 0, iw4.a(iw4Var, 0L, j2, qe1Var, null, 0L, null, j2, null, 0, 16646137), ih1Var, 0, 24576, 114686);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new q50(i2, i3, (byte) 4);
        }
    }

    public static final void b(int i2, ih1 ih1Var) {
        ih1Var.e0(-1504845366);
        if (ih1Var.U(i2 & 1, i2 != 0)) {
            nv4.b(ho4.d(2131755229, ih1Var), u42.G(d53.a, 0.0f, 4.0f, 0.0f, 0.0f, 13), b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var, 48, 0, 131064);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new nk3(i2, (byte) 17);
        }
    }

    public static final void c(g53 g53Var, ih1 ih1Var, int i2, int i3) {
        int i4;
        g53 g53Var2;
        ih1Var.e0(-1360578560);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (ih1Var.f(g53Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        byte b2 = 1;
        if (ih1Var.U(i4 & 1, (i4 & 3) != 2)) {
            d53 d53Var = d53.a;
            g53 g53Var3 = i5 != 0 ? d53Var : g53Var;
            float f2 = i;
            g53 p2 = b33.p(th4.k(g53Var3, f2), b, q44.a);
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, p2);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            r32.a((d52) uf2.t.getValue(), null, th4.k(d53Var, f2 * 0.6f), b80.d, ih1Var, 3504, 0);
            ih1Var.q(true);
            g53Var2 = g53Var3;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new f04(g53Var2, i2, i3, b2);
        }
    }

    public static final void d(g53 g53Var, ih1 ih1Var, int i2, int i3) {
        g53 g53Var2;
        int i4;
        g53 g53Var3;
        ih1Var.e0(282297641);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            g53Var2 = g53Var;
        } else if ((i2 & 6) == 0) {
            g53Var2 = g53Var;
            i4 = (ih1Var.f(g53Var2) ? 4 : 2) | i2;
        } else {
            g53Var2 = g53Var;
            i4 = i2;
        }
        byte b2 = 0;
        if (ih1Var.U(i4 & 1, (i4 & 3) != 2)) {
            g53Var3 = i5 != 0 ? d53.a : g53Var2;
            String d2 = ho4.d(2131755273, ih1Var);
            iw4 iw4Var = uo.e;
            e44.f(d2, g53Var3, iw4.a(iw4Var, b, 0L, null, null, 0L, null, 0L, null, 0, 16777214), 0, false, 1, 0, new ps(e, iw4Var.a.b, wn4.e(0.25d)), ih1Var, ((i4 << 3) & 112) | 1769472, 408);
        } else {
            ih1Var.X();
            g53Var3 = g53Var2;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new f04(g53Var3, i2, i3, b2);
        }
    }

    public static final void e(final String str, final boolean z, final float f2, final zf1 zf1Var, ih1 ih1Var, final int i2) {
        int i3;
        float f3;
        eb0 eb0Var;
        eb0 eb0Var2;
        long j2;
        g53 g53Var;
        ih1Var.e0(1041301898);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.c(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 2048 : 1024;
        }
        int i4 = i3;
        if (ih1Var.U(i4 & 1, (i4 & 1171) != 1170)) {
            long j3 = ((b80) ih1Var.j(vd0.a)).a;
            d53 d53Var = d53.a;
            g53 e2 = th4.e(th4.d(d53Var, 1.0f), f2);
            u44 a2 = t44.a(x92.a, g70.z, ih1Var, 48);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, e2);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z2 = ih1Var.S;
            sf2 sf2Var = gl2.g0;
            if (z2) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            eb0 eb0Var3 = c53.t;
            lo4.d(eb0Var3, ih1Var, a2);
            eb0 eb0Var4 = c53.s;
            lo4.d(eb0Var4, ih1Var, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var5 = c53.u;
            lo4.d(eb0Var5, ih1Var, valueOf);
            lo4.c(ih1Var);
            eb0 eb0Var6 = c53.r;
            lo4.d(eb0Var6, ih1Var, U);
            String d2 = ho4.d(2131755228, ih1Var);
            g53 e3 = th4.e(d53Var, f2);
            float f4 = s;
            float f5 = q;
            g53 m2 = th4.m(e3, f5 + f4);
            if (zf1Var != null) {
                eb0Var = eb0Var4;
                eb0Var2 = eb0Var6;
                j2 = j3;
                f3 = f5;
                g53Var = e44.p(d53Var, false, d2, new t34(1), zf1Var, 9);
            } else {
                f3 = f5;
                eb0Var = eb0Var4;
                eb0Var2 = eb0Var6;
                j2 = j3;
                g53Var = d53Var;
            }
            g53 f6 = m2.f(g53Var);
            i33 c2 = wz.c(g70.s, false);
            int hashCode2 = Long.hashCode(ih1Var.T);
            to3 l3 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, f6);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var3, ih1Var, c2);
            lo4.d(eb0Var, ih1Var, l3);
            ru3.u(hashCode2, ih1Var, eb0Var5, ih1Var);
            lo4.d(eb0Var2, ih1Var, U2);
            g53 k2 = th4.k(d53Var, f3);
            final long j4 = j2;
            boolean e4 = ih1Var.e(j4) | ((i4 & 112) == 32);
            Object P = ih1Var.P();
            if (e4 || P == yb0.a) {
                P = new bg1() { // from class: d04
                    @Override // defpackage.bg1
                    public final Object k(Object obj) {
                        h01 h01Var = (h01) obj;
                        float f7 = j04.r;
                        h01Var.getClass();
                        if (z) {
                            h01.a0(h01Var, j04.b, 0.0f, 0L, 0.0f, null, 126);
                            ha a3 = ka.a();
                            a3.h(Float.intBitsToFloat((int) (h01Var.d() >> 32)) * 0.28f, Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * 0.52f);
                            a3.g(Float.intBitsToFloat((int) (h01Var.d() >> 32)) * 0.44f, Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * 0.68f);
                            a3.g(Float.intBitsToFloat((int) (h01Var.d() >> 32)) * 0.73f, Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * 0.36f);
                            h01.E(h01Var, a3, b80.d, 0.0f, new to4(h01Var.D(f7) * 1.4f, 0.0f, 1, 1, 18), 52);
                        } else {
                            float D = h01Var.D(f7);
                            long b2 = b80.b(0.45f, j4);
                            float b3 = (rh4.b(h01Var.d()) - D) / 2.0f;
                            float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() >> 32)) / 2.0f;
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) / 2.0f;
                            h01.a0(h01Var, b2, b3, (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), 0.0f, new to4(D, 0.0f, 0, 0, 30), 104);
                        }
                        return t45.a;
                    }
                };
                ih1Var.m0(P);
            }
            n63.b(k2, (bg1) P, ih1Var, 6);
            ih1Var.q(true);
            nv4.b(str, null, z ? b80.b(0.6f, j4) : j4, 0L, 0L, null, 0L, 2, false, 1, 0, uo.h, ih1Var, i4 & 14, 24960, 110586);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: e04
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    j04.e(str, z, f2, zf1Var, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void f(c04 c04Var, bg1 bg1Var, ih1 ih1Var, int i2) {
        ih1Var.e0(-1661016649);
        byte b2 = 2;
        int i3 = (ih1Var.f(c04Var) ? 4 : 2) | i2 | (ih1Var.h(bg1Var) ? 32 : 16);
        byte b3 = 0;
        byte b4 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            y4 y4Var = (y4) ih1Var.j(g5.a);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(null);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            Integer num = (Integer) w83Var.getValue();
            boolean z = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object P2 = ih1Var.P();
            if (z || P2 == g70Var) {
                P2 = new i04(bg1Var, c04Var, w83Var, null);
                ih1Var.m0(P2);
            }
            kp0.n((pg1) P2, ih1Var, num);
            ArrayList arrayList = c04Var.a;
            ArrayList arrayList2 = new ArrayList();
            k62 k62Var = new k62(arrayList.iterator());
            while (((Iterator) k62Var.q).hasNext()) {
                Object next = k62Var.next();
                b04 b04Var = (b04) ((i62) next).b;
                if (!b04Var.b && !ko4.C(b04Var.a)) {
                    arrayList2.add(next);
                }
            }
            ux5.a(th4.c, null, d7.I(1650385933, new g04(arrayList2, d7.I(-86501257, new jx2(bg1Var, w83Var, y4Var, b4), ih1Var), b3), ih1Var), ih1Var, 3078, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new nq1(c04Var, bg1Var, i2, b2);
        }
    }

    public static final void g(ArrayList arrayList, ab0 ab0Var, ih1 ih1Var, int i2) {
        byte b2;
        ih1Var.e0(-2136014496);
        int i3 = (ih1Var.f(arrayList) ? 4 : 2) | i2;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            g53 G = u42.G(u42.E(th4.c, 16.0f, 0.0f, 2), 0.0f, k, 0.0f, 0.0f, 13);
            lp lpVar = x92.b;
            fy fyVar = g70.B;
            y80 a2 = w80.a(lpVar, fyVar, ih1Var, 0);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, G);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z = ih1Var.S;
            sf2 sf2Var = gl2.g0;
            if (z) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var, a2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var, valueOf);
            lo4.c(ih1Var);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var, U);
            ih1Var.d0(-548951133);
            u44 a3 = t44.a(x92.a, g70.y, ih1Var, 48);
            int hashCode2 = Long.hashCode(ih1Var.T);
            to3 l3 = ih1Var.l();
            d53 d53Var = d53.a;
            g53 U2 = w70.U(ih1Var, d53Var);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, a3);
            lo4.d(eb0Var2, ih1Var, l3);
            ru3.u(hashCode2, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U2);
            wl2 wl2Var = new wl2(1.0f, true);
            y80 a4 = w80.a(lpVar, fyVar, ih1Var, 0);
            int hashCode3 = Long.hashCode(ih1Var.T);
            to3 l4 = ih1Var.l();
            g53 U3 = w70.U(ih1Var, wl2Var);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, a4);
            lo4.d(eb0Var2, ih1Var, l4);
            ru3.u(hashCode3, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U3);
            a(arrayList.size(), 0, ih1Var);
            d(null, ih1Var, 0, 1);
            ih1Var.q(true);
            c(u42.G(d53Var, 0.0f, l, 0.0f, 0.0f, 13), ih1Var, 6, 0);
            ih1Var.q(true);
            boolean z2 = false;
            wz.a(b33.p(th4.e(th4.d(u42.G(d53Var, 0.0f, o, 0.0f, 0.0f, 13), 1.0f), p), b80.b(0.2f, ((b80) ih1Var.j(vd0.a)).a), e44.c), ih1Var, 0);
            if (arrayList.isEmpty()) {
                ih1Var.d0(-548532045);
                b(0, ih1Var);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-548477268);
                ih1Var.q(false);
                ux5.a(u42.G(th4.d(new wl2(1.0f, true), 1.0f), 0.0f, n, 0.0f, 0.0f, 13), null, d7.I(1074700332, new g04(arrayList, ab0Var, (byte) 2), ih1Var), ih1Var, 3072, 6);
                z2 = false;
            }
            ih1Var.q(z2);
            b2 = 1;
            ih1Var.q(true);
        } else {
            b2 = 1;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new h04(arrayList, ab0Var, i2, b2);
        }
    }

    public static final void h(ArrayList arrayList, ab0 ab0Var, ih1 ih1Var, int i2) {
        ab0 ab0Var2;
        ArrayList arrayList2;
        byte b2;
        boolean z;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(1741939988);
        int i3 = i2 | (ih1Var2.f(arrayList) ? 4 : 2);
        if (ih1Var2.U(i3 & 1, (i3 & 19) != 18)) {
            c81 c81Var = th4.c;
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, c81Var);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z2 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z2) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, c2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            String valueOf2 = String.valueOf(arrayList.size());
            iw4 a2 = iw4.a(uo.c, 0L, c, qe1.w, null, 0L, null, 0L, null, 0, 16777209);
            d53 d53Var = d53.a;
            nv4.b(valueOf2, u42.G(th4.d(d53Var, 1.0f), 0.0f, d, 16.0f, 0.0f, 9), 0L, 0L, 0L, new vs4(6), 0L, 0, false, 0, 0, a2, ih1Var, 48, 0, 130044);
            ih1Var2 = ih1Var;
            g53 C = u42.C(c81Var, 16.0f);
            y80 a3 = w80.a(x92.b, g70.B, ih1Var2, 0);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a3);
            lo4.d(eb0Var2, ih1Var2, l3);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            ih1Var2.d0(-2016947374);
            b2 = 0;
            d(u42.G(d53Var, 0.0f, 0.0f, f, 0.0f, 11), ih1Var2, 6, 0);
            if (arrayList.isEmpty()) {
                ih1Var2.d0(-2016892691);
                b(0, ih1Var2);
                ih1Var2.q(false);
                ih1Var2.q(false);
                z = true;
                arrayList2 = arrayList;
                ab0Var2 = ab0Var;
            } else {
                ih1Var2.d0(-2016826382);
                ih1Var2.q(false);
                z = true;
                arrayList2 = arrayList;
                ab0Var2 = ab0Var;
                ux5.a(th4.d(new wl2(1.0f, true), 1.0f), null, d7.I(1417479782, new g04(arrayList2, ab0Var2, 1 == true ? 1 : 0), ih1Var2), ih1Var2, 3072, 6);
                b2 = 0;
                ih1Var2.q(false);
            }
            ih1Var2.q(z);
            ih1Var2.q(z);
        } else {
            ab0Var2 = ab0Var;
            arrayList2 = arrayList;
            b2 = 0;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new h04(arrayList2, ab0Var2, i2, b2);
        }
    }

    public static final void i(ArrayList arrayList, float f2, ab0 ab0Var, ih1 ih1Var, int i2) {
        ab0 ab0Var2;
        ih1Var.e0(1190962202);
        int i3 = i2 | (ih1Var.f(arrayList) ? 4 : 2) | (ih1Var.c(f2) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            c81 c81Var = th4.c;
            u44 a2 = t44.a(x92.a, g70.y, ih1Var, 0);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, c81Var);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z = ih1Var.S;
            sf2 sf2Var = gl2.g0;
            if (z) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var, a2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var, valueOf);
            lo4.c(ih1Var);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var, U);
            d53 d53Var = d53.a;
            g53 C = u42.C(th4.d(th4.b(d53Var, 1.0f), 0.36f), 16.0f);
            lp lpVar = x92.b;
            fy fyVar = g70.B;
            y80 a3 = w80.a(lpVar, fyVar, ih1Var, 0);
            int hashCode2 = Long.hashCode(ih1Var.T);
            to3 l3 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, C);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, a3);
            lo4.d(eb0Var2, ih1Var, l3);
            ru3.u(hashCode2, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U2);
            c(null, ih1Var, 0, 1);
            ik4.a(ih1Var, new wl2(1.0f, true));
            a(arrayList.size(), 0, ih1Var);
            d(null, ih1Var, 0, 1);
            ih1Var.q(true);
            float f3 = 0.23f * f2;
            g53 G = u42.G(th4.b(new wl2(1.0f, true), 1.0f), 0.0f, 0.0f, 16.0f, 0.0f, 11);
            i33 c2 = wz.c(g70.s, false);
            int hashCode3 = Long.hashCode(ih1Var.T);
            to3 l4 = ih1Var.l();
            g53 U3 = w70.U(ih1Var, G);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, c2);
            lo4.d(eb0Var2, ih1Var, l4);
            ru3.u(hashCode3, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U3);
            g53 e2 = th4.e(d53Var, 4.0f * f3);
            y80 a4 = w80.a(lpVar, fyVar, ih1Var, 0);
            int hashCode4 = Long.hashCode(ih1Var.T);
            to3 l5 = ih1Var.l();
            g53 U4 = w70.U(ih1Var, e2);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, a4);
            lo4.d(eb0Var2, ih1Var, l5);
            ru3.u(hashCode4, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U4);
            if (arrayList.isEmpty()) {
                ih1Var.d0(-1241540159);
                b(0, ih1Var);
                ih1Var.q(false);
                ab0Var2 = ab0Var;
            } else {
                ih1Var.d0(166995054);
                Iterator it = v70.K0(arrayList, 4).iterator();
                while (it.hasNext()) {
                    ab0Var.n((i62) it.next(), new ey0(f3), ih1Var, 384);
                }
                ab0Var2 = ab0Var;
                ih1Var.q(false);
            }
            ge.n(ih1Var, true, true, true);
        } else {
            ab0Var2 = ab0Var;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new vr1(arrayList, f2, ab0Var2, i2, (byte) 2);
        }
    }
}
