package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ns0 {
    public static final z05 a = new z05(mt0.o(5), 0, 250.0f, 1250.0f, 0.0f, 1750.0f, 1706);
    public static final z05 b = new z05(mt0.o(0), mt0.o(5), 200.0f, 760.0f, 1850.0f, 2350.0f, 1672);
    public static final z05 c = new z05(mt0.o(1), mt0.o(6), 250.0f, 600.0f, 1800.0f, 1950.0f, 1928);
    public static final z05 d = y(nz5.j(201.0f, 565.0f), nz5.j(201.0f, 250.0f));
    public static final z05 e = y(nz5.j(70.0f, 330.0f), nz5.j(330.0f, 330.0f));
    public static final z05 f = y(nz5.j(330.0f, 330.0f), nz5.j(70.0f, 330.0f));
    public static final z05 g = y(nz5.j(352.0f, 24.0f), nz5.j(352.0f, 300.0f));
    public static final z05 h = y(nz5.j(52.0f, 24.0f), nz5.j(52.0f, 300.0f));
    public static final z05 i = nz5.l(250.0f, nz5.j(201.0f, 470.0f));
    public static final z05 j = nz5.l(470.0f, nz5.j(201.0f, 470.0f));
    public static final z05 k = new z05(nz5.j(106.0f, 214.0f), nz5.j(176.0f, 292.0f), 250.0f, 520.0f, 1250.0f, 0.0f, 1992);
    public static final z05 l = new z05(nz5.j(296.0f, 466.0f), nz5.j(226.0f, 388.0f), 250.0f, 520.0f, 1250.0f, 0.0f, 1992);
    public static final z05 m = new z05(nz5.j(54.0f, 803.0f), nz5.j(348.0f, 803.0f), 250.0f, 560.0f, 2300.0f, 0.0f, 1480);
    public static final z05 n = new z05(nz5.j(200.0f, 205.0f), nz5.j(200.0f, 105.0f), 250.0f, 500.0f, 1050.0f, 0.0f, 1992);
    public static final z05 o = nz5.l(500.0f, w(4));
    public static final z05 p = new z05(nz5.j(201.0f, 590.0f), nz5.j(201.0f, 330.0f), 450.0f, 650.0f, 1250.0f, 0.0f, 1992);
    public static final z05 q = new z05(mt0.o(6), 0, 250.0f, 900.0f, 0.0f, 1450.0f, 1706);
    public static final List r = w70.R((d52) uf2.T.getValue(), uf2.k(), (d52) uf2.s.getValue(), (d52) uf2.q.getValue());
    public static final List s = w70.R(uf2.b(), uf2.c(), (d52) uf2.C0.getValue());
    public static final List t;
    public static final List u;
    public static final long v;
    public static final long w;
    public static final long x;

    static {
        b80 b80Var = new b80(ro.e);
        b80 b80Var2 = new b80(ro.c);
        long j2 = ro.a;
        t = w70.R(b80Var, b80Var2, new b80(j2));
        u = w70.R(new b80(ro.k), new b80(j2));
        v = b80.b(0.32f, b80.b);
        w = b80.b(0.6f, b80.d);
        x = b80.b(0.55f, x92.c(4294964438L));
    }

    public static final void a(fu0 fu0Var, d52 d52Var, bg1 bg1Var, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(-160866717);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(d52Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            boolean z = (i3 & 896) == 256;
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new l60(bg1Var, (byte) 6);
                ih1Var.m0(P);
            }
            mt0.j(fu0Var, 157.0f, 540.0f, 88.0f, 48.0f, 24.0f, fu0Var.b((pg1) P), fo1.a(mt0.m(b33.C(ih1Var), fu0Var.a), b80.b, 0.35f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, null, 0.0f, 0.0f, null, 0L, 1048572), null, null, g70.t, d7.I(201485816, new ls0(d52Var, fu0Var), ih1Var), ih1Var, (i3 & 14) | 224688, 54, 384);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new kb((byte) 5, i2, fu0Var, d52Var, bg1Var);
        }
    }

    public static final void b(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2 = fu0Var;
        ih1Var.e0(-1109787721);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 0;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new vm0((byte) 5);
                ih1Var.m0(P);
            }
            bg1 bg1Var = (bg1) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new l60(bg1Var, (byte) 3);
                ih1Var.m0(P2);
            }
            g53 b3 = fu0Var2.b((pg1) P2);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object P3 = ih1Var.P();
            if (z || P3 == g70Var) {
                P3 = new bs0(fu0Var2, b2);
                ih1Var.m0(P3);
            }
            bg1 bg1Var2 = (bg1) P3;
            Object P4 = ih1Var.P();
            if (P4 == g70Var) {
                P4 = xa.t;
                ih1Var.m0(P4);
            }
            mt0.e(fu0Var2, b3, 0, null, bg1Var2, (bg1) P4, null, false, false, ih1Var, i4 | 196608, 230);
            long n2 = mt0.n(6);
            c81 c81Var = th4.c;
            boolean e2 = (i4 == 4) | ih1Var.e(n2);
            Object P5 = ih1Var.P();
            if (e2 || P5 == g70Var) {
                in inVar = new in((byte) 2, n2, bg1Var, fu0Var);
                ih1Var.m0(inVar);
                P5 = inVar;
            }
            ik4.a(ih1Var, d7.p(c81Var, (bg1) P5));
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.Q(p), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final defpackage.fu0 r28, final defpackage.z05 r29, final java.util.List r30, final defpackage.zf1 r31, final defpackage.bg1 r32, java.util.List r33, float r34, defpackage.ih1 r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ns0.c(fu0, z05, java.util.List, zf1, bg1, java.util.List, float, ih1, int, int):void");
    }

    public static final void d(fu0 fu0Var, ih1 ih1Var, int i2) {
        ih1Var.e0(1934353369);
        byte b2 = 1;
        if (ih1Var.U(i2 & 1, (i2 & 17) != 16)) {
            c81 c81Var = th4.c;
            Object P = ih1Var.P();
            if (P == yb0.a) {
                P = new vm0((byte) 25);
                ih1Var.m0(P);
            }
            ik4.a(ih1Var, d7.p(c81Var, (bg1) P));
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new is0(fu0Var, i2, b2);
        }
    }

    public static final void e(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2 = fu0Var;
        ih1Var.e0(1559411146);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            int i4 = i3 & 14;
            mt0.e(fu0Var2, null, 0, null, null, null, null, false, false, ih1Var, i4 | 12583296, 189);
            boolean z = i4 == 4;
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new bs0(fu0Var2, b2);
                ih1Var.m0(P);
            }
            mt0.a(fu0Var2, null, null, (bg1) P, null, null, ih1Var, i4, 27);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.Q(m), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 7);
        }
    }

    public static final void f(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(1859865390);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (ih1Var2.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var2.U(i3 & 1, (i3 & 3) != 2)) {
            int i4 = i3 & 14;
            int i5 = i4 | 384;
            mt0.e(fu0Var, null, 3, null, null, null, null, false, false, ih1Var, i5, 253);
            ih1Var2 = ih1Var;
            nz5.a(fu0Var, w70.R(i, j), null, 0L, null, ih1Var2, i4 | 48, 14);
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new vm0((byte) 17);
                ih1Var2.m0(P);
            }
            bg1 bg1Var = (bg1) P;
            c81 c81Var = th4.c;
            Object P2 = ih1Var2.P();
            if (P2 == g70Var) {
                P2 = new l60(bg1Var, b2);
                ih1Var2.m0(P2);
            }
            g53 f2 = c81Var.f(fu0Var.b((pg1) P2));
            Object P3 = ih1Var2.P();
            if (P3 == g70Var) {
                P3 = new vm0((byte) 18);
                ih1Var2.m0(P3);
            }
            ik4.a(ih1Var2, d7.p(f2, (bg1) P3));
            d52 i6 = uf2.i();
            Object P4 = ih1Var2.P();
            if (P4 == g70Var) {
                P4 = new vm0((byte) 19);
                ih1Var2.m0(P4);
            }
            a(fu0Var, i6, (bg1) P4, ih1Var2, i5);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var, i2, (byte) 11);
        }
    }

    public static final void g(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        byte b2;
        final bg1 bg1Var;
        final bg1 bg1Var2;
        final byte b3;
        byte b4;
        final fu0 fu0Var2 = fu0Var;
        ih1Var.e0(2116817455);
        if ((i2 & 6) == 0) {
            i3 = i2 | (ih1Var.f(fu0Var2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        byte b5 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new vm0(b5);
                ih1Var.m0(P);
            }
            bg1 bg1Var3 = (bg1) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new vm0((byte) 6);
                ih1Var.m0(P2);
            }
            bg1 bg1Var4 = (bg1) P2;
            Object P3 = ih1Var.P();
            byte b6 = 8;
            if (P3 == g70Var) {
                P3 = new vm0(b6);
                ih1Var.m0(P3);
            }
            int i4 = i3 & 14;
            mt0.e(fu0Var2, null, 0, (bg1) P3, null, null, null, false, false, ih1Var, i4 | 3072, 251);
            long n2 = mt0.n(5);
            int i5 = (int) (n2 >> 32);
            float intBitsToFloat = Float.intBitsToFloat(i5);
            int i6 = (int) (n2 & 4294967295L);
            float intBitsToFloat2 = Float.intBitsToFloat(i6);
            Object P4 = ih1Var.P();
            if (P4 == g70Var) {
                b2 = 0;
                P4 = new fs0(bg1Var4, bg1Var3, b2);
                ih1Var.m0(P4);
            } else {
                b2 = 0;
            }
            mt0.j(fu0Var2, intBitsToFloat, intBitsToFloat2, 64.0f, 64.0f, 14.3168f, fu0Var2.b((pg1) P4), u(fu0Var, ih1Var), null, null, null, null, ih1Var, 224256 | i4, 0, 1920);
            d52 k2 = mt0.k(5);
            float intBitsToFloat3 = Float.intBitsToFloat(i5);
            float intBitsToFloat4 = Float.intBitsToFloat(i6);
            boolean z = i4 == 4;
            Object P5 = ih1Var.P();
            if (z || P5 == g70Var) {
                bg1Var = bg1Var3;
                bg1Var2 = bg1Var4;
                b3 = 0;
                P5 = new pg1() { // from class: hs0
                    @Override // defpackage.pg1
                    public final Object f(Object obj, Object obj2) {
                        float f2;
                        long j2;
                        char c2;
                        int i7;
                        long c3;
                        byte b7 = b3;
                        t45 t45Var = t45.a;
                        bg1 bg1Var5 = bg1Var;
                        fu0 fu0Var3 = fu0Var2;
                        bg1 bg1Var6 = bg1Var2;
                        switch (b7) {
                            case u42.s /* 0 */:
                                t24 t24Var = (t24) obj;
                                Float f3 = (Float) obj2;
                                float floatValue = f3.floatValue();
                                t24Var.getClass();
                                float floatValue2 = ((Number) bg1Var6.k(f3)).floatValue();
                                long e2 = qc3.e(ns0.t(0), mt0.o(5));
                                float intBitsToFloat5 = Float.intBitsToFloat((int) (e2 >> 32));
                                float f4 = fu0Var3.a;
                                t24Var.I(t24Var.H.b() * intBitsToFloat5 * f4 * floatValue2);
                                t24Var.K(t24Var.H.b() * Float.intBitsToFloat((int) (e2 & 4294967295L)) * f4 * floatValue2);
                                float f5 = 1.0f - floatValue2;
                                float e3 = ((floatValue2 * (-0.78f)) + 1.0f) * (1.0f - ((f5 * nz5.e(nz5.i(floatValue, 1850.0f, 2100.0f))) * 0.18f));
                                t24Var.p(e3);
                                t24Var.q(e3);
                                t24Var.c(1.0f - ((Number) bg1Var5.k(f3)).floatValue());
                                break;
                            default:
                                float f6 = fu0Var3.a;
                                t24 t24Var2 = (t24) obj;
                                Float f7 = (Float) obj2;
                                float floatValue3 = f7.floatValue();
                                z05 z05Var = ns0.b;
                                t24Var2.getClass();
                                float floatValue4 = ((Number) bg1Var6.k(f7)).floatValue();
                                if (floatValue3 < 2350.0f) {
                                    c3 = z05Var.a(floatValue3);
                                    f2 = -0.78f;
                                    j2 = 4294967295L;
                                    c2 = ' ';
                                    i7 = 0;
                                } else {
                                    f2 = -0.78f;
                                    j2 = 4294967295L;
                                    c2 = ' ';
                                    i7 = 0;
                                    c3 = a43.c(mt0.o(5), ns0.t(1), floatValue4);
                                }
                                long e4 = qc3.e(c3, mt0.o(i7));
                                t24Var2.I(t24Var2.H.b() * Float.intBitsToFloat((int) (e4 >> c2)) * f6);
                                t24Var2.K(t24Var2.H.b() * Float.intBitsToFloat((int) (e4 & j2)) * f6);
                                float i8 = ((floatValue4 * f2) + 1.0f) * ((nz5.i(floatValue3, z05Var.c, z05Var.e) * 0.1f) + 1.0f);
                                t24Var2.p(i8);
                                t24Var2.q(i8);
                                t24Var2.c(1.0f - ((Number) bg1Var5.k(f7)).floatValue());
                                break;
                        }
                        return t45Var;
                    }
                };
                ih1Var.m0(P5);
            } else {
                bg1Var = bg1Var3;
                bg1Var2 = bg1Var4;
                b3 = 0;
            }
            byte b7 = b3;
            mt0.c(fu0Var2, k2, intBitsToFloat3, intBitsToFloat4, fu0Var2.b((pg1) P5), 0.0f, null, false, null, ih1Var, i4, 240);
            long n3 = mt0.n(b7);
            d52 k3 = mt0.k(b7);
            int i7 = (int) (n3 >> 32);
            float intBitsToFloat5 = Float.intBitsToFloat(i7);
            int i8 = (int) (n3 & 4294967295L);
            float intBitsToFloat6 = Float.intBitsToFloat(i8);
            byte b8 = i4 == 4 ? (byte) 1 : b7;
            Object P6 = ih1Var.P();
            if (b8 != 0 || P6 == g70Var) {
                final byte b9 = 1;
                P6 = new pg1() { // from class: hs0
                    @Override // defpackage.pg1
                    public final Object f(Object obj, Object obj2) {
                        float f2;
                        long j2;
                        char c2;
                        int i72;
                        long c3;
                        byte b72 = b9;
                        t45 t45Var = t45.a;
                        bg1 bg1Var5 = bg1Var;
                        fu0 fu0Var3 = fu0Var2;
                        bg1 bg1Var6 = bg1Var2;
                        switch (b72) {
                            case u42.s /* 0 */:
                                t24 t24Var = (t24) obj;
                                Float f3 = (Float) obj2;
                                float floatValue = f3.floatValue();
                                t24Var.getClass();
                                float floatValue2 = ((Number) bg1Var6.k(f3)).floatValue();
                                long e2 = qc3.e(ns0.t(0), mt0.o(5));
                                float intBitsToFloat52 = Float.intBitsToFloat((int) (e2 >> 32));
                                float f4 = fu0Var3.a;
                                t24Var.I(t24Var.H.b() * intBitsToFloat52 * f4 * floatValue2);
                                t24Var.K(t24Var.H.b() * Float.intBitsToFloat((int) (e2 & 4294967295L)) * f4 * floatValue2);
                                float f5 = 1.0f - floatValue2;
                                float e3 = ((floatValue2 * (-0.78f)) + 1.0f) * (1.0f - ((f5 * nz5.e(nz5.i(floatValue, 1850.0f, 2100.0f))) * 0.18f));
                                t24Var.p(e3);
                                t24Var.q(e3);
                                t24Var.c(1.0f - ((Number) bg1Var5.k(f3)).floatValue());
                                break;
                            default:
                                float f6 = fu0Var3.a;
                                t24 t24Var2 = (t24) obj;
                                Float f7 = (Float) obj2;
                                float floatValue3 = f7.floatValue();
                                z05 z05Var = ns0.b;
                                t24Var2.getClass();
                                float floatValue4 = ((Number) bg1Var6.k(f7)).floatValue();
                                if (floatValue3 < 2350.0f) {
                                    c3 = z05Var.a(floatValue3);
                                    f2 = -0.78f;
                                    j2 = 4294967295L;
                                    c2 = ' ';
                                    i72 = 0;
                                } else {
                                    f2 = -0.78f;
                                    j2 = 4294967295L;
                                    c2 = ' ';
                                    i72 = 0;
                                    c3 = a43.c(mt0.o(5), ns0.t(1), floatValue4);
                                }
                                long e4 = qc3.e(c3, mt0.o(i72));
                                t24Var2.I(t24Var2.H.b() * Float.intBitsToFloat((int) (e4 >> c2)) * f6);
                                t24Var2.K(t24Var2.H.b() * Float.intBitsToFloat((int) (e4 & j2)) * f6);
                                float i82 = ((floatValue4 * f2) + 1.0f) * ((nz5.i(floatValue3, z05Var.c, z05Var.e) * 0.1f) + 1.0f);
                                t24Var2.p(i82);
                                t24Var2.q(i82);
                                t24Var2.c(1.0f - ((Number) bg1Var5.k(f7)).floatValue());
                                break;
                        }
                        return t45Var;
                    }
                };
                ih1Var.m0(P6);
            }
            g53 b10 = fu0Var2.b((pg1) P6);
            long j2 = ro.a;
            mt0.c(fu0Var2, k3, intBitsToFloat5, intBitsToFloat6, b10, 0.0f, new b80(j2), false, null, ih1Var, i4, 208);
            d52 k4 = mt0.k(b7);
            float intBitsToFloat7 = Float.intBitsToFloat(i7);
            float intBitsToFloat8 = Float.intBitsToFloat(i8);
            Object P7 = ih1Var.P();
            if (P7 == g70Var) {
                b4 = 5;
                P7 = new l60(bg1Var, b4);
                ih1Var.m0(P7);
            } else {
                b4 = 5;
            }
            mt0.c(fu0Var2, k4, intBitsToFloat7, intBitsToFloat8, fu0Var2.b((pg1) P7), 0.0f, new b80(j2), false, null, ih1Var, i4, 208);
            d52 k5 = mt0.k(b4);
            float intBitsToFloat9 = Float.intBitsToFloat(i5);
            float intBitsToFloat10 = Float.intBitsToFloat(i6);
            Object P8 = ih1Var.P();
            if (P8 == g70Var) {
                P8 = new l60(bg1Var, (byte) 8);
                ih1Var.m0(P8);
            }
            mt0.c(fu0Var2, k5, intBitsToFloat9, intBitsToFloat10, fu0Var2.b((pg1) P8), 0.0f, null, false, null, ih1Var, i4, 240);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.Q(b), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 14);
        }
    }

    public static final void h(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2 = fu0Var;
        ih1Var.e0(-1398643438);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new vm0((byte) 15);
                ih1Var.m0(P);
            }
            bg1 bg1Var = (bg1) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new vm0((byte) 16);
                ih1Var.m0(P2);
            }
            bg1 bg1Var2 = (bg1) P2;
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object P3 = ih1Var.P();
            if (z || P3 == g70Var) {
                P3 = new ds0(fu0Var2, bg1Var, b2);
                ih1Var.m0(P3);
            }
            boolean z2 = true;
            mt0.e(fu0Var2, null, 0, bg1Var2, (bg1) P3, null, d7.I(-2004904943, new es0(fu0Var2, b2), ih1Var), false, false, ih1Var, i4 | 1575936, 211);
            long n2 = mt0.n(1);
            d52 k2 = mt0.k(1);
            float intBitsToFloat = Float.intBitsToFloat((int) (n2 >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (n2 & 4294967295L));
            if (i4 != 4) {
                z2 = false;
            }
            Object P4 = ih1Var.P();
            if (z2 || P4 == g70Var) {
                P4 = new is0(fu0Var2, (byte) 0);
                ih1Var.m0(P4);
            }
            mt0.c(fu0Var2, k2, intBitsToFloat, intBitsToFloat2, fu0Var2.b((pg1) P4), 0.0f, new b80(ro.q), false, d7.I(1067798982, new ps0(fu0Var2, (byte) 7), ih1Var), ih1Var, i4 | 100663296, 80);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.Q(c), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 10);
        }
    }

    public static final void i(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2;
        ih1 ih1Var2;
        ih1Var.e0(1502389821);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new f5((byte) 21);
                ih1Var.m0(P);
            }
            zf1 zf1Var = (zf1) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new vm0((byte) 20);
                ih1Var.m0(P2);
            }
            fu0Var2 = fu0Var;
            ih1Var2 = ih1Var;
            c(fu0Var2, q, r, zf1Var, (bg1) P2, null, 0.0f, ih1Var2, (i3 & 14) | 27696, 48);
        } else {
            fu0Var2 = fu0Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 12);
        }
    }

    public static final void j(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(1119315606);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 0;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new vm0((byte) 10);
                ih1Var.m0(P);
            }
            bg1 bg1Var = (bg1) P;
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object P2 = ih1Var.P();
            if (z || P2 == g70Var) {
                P2 = new ds0(fu0Var, bg1Var, b2);
                ih1Var.m0(P2);
            }
            mt0.e(fu0Var, null, 0, null, (bg1) P2, null, d7.I(513054101, new es0(fu0Var, b2), ih1Var), false, false, ih1Var, i4 | 1572864, 215);
            nz5.a(fu0Var, w70.Q(a), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var, i2, (byte) 6);
        }
    }

    public static final void k(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        g70 g70Var;
        boolean z;
        g53 g53Var;
        fu0 fu0Var2 = fu0Var;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1957034505);
        if ((i2 & 6) == 0) {
            i3 = i2 | (ih1Var2.f(fu0Var2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (ih1Var2.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var2.P();
            byte b2 = 9;
            g70 g70Var2 = yb0.a;
            if (P == g70Var2) {
                P = new vm0(b2);
                ih1Var2.m0(P);
            }
            int i4 = i3 & 14;
            mt0.e(fu0Var2, null, 0, (bg1) P, null, null, null, false, false, ih1Var2, i4 | 3072, 251);
            int i5 = i4;
            g70 g70Var3 = g70Var2;
            fu0 fu0Var3 = fu0Var;
            mt0.j(fu0Var3, 30.25f, 72.0f, 156.5f, 168.0f, 36.0f, null, u(fu0Var, ih1Var), null, null, null, null, ih1Var, 224688 | i4, 0, 1952);
            ih1Var2 = ih1Var;
            ih1Var2.d0(485522896);
            int i6 = 0;
            while (true) {
                byte b3 = 9;
                if (i6 >= 9) {
                    break;
                }
                long w2 = w(i6);
                d52 k2 = mt0.k((i6 + 7) % 20);
                float intBitsToFloat = Float.intBitsToFloat((int) (w2 >> 32)) - 17.0f;
                float intBitsToFloat2 = Float.intBitsToFloat((int) (w2 & 4294967295L)) - 17.0f;
                b80 b80Var = i6 == 4 ? new b80(ro.k) : null;
                if (i6 == 4) {
                    ih1Var2.d0(128948307);
                    Object P2 = ih1Var2.P();
                    g70Var = g70Var3;
                    if (P2 == g70Var) {
                        P2 = new se0(b3);
                        ih1Var2.m0(P2);
                    }
                    g53Var = fu0Var3.b((pg1) P2);
                    z = false;
                    ih1Var2.q(false);
                } else {
                    g70Var = g70Var3;
                    z = false;
                    ih1Var2.d0(129239955);
                    ih1Var2.q(false);
                    g53Var = d53.a;
                }
                int i7 = i5;
                mt0.c(fu0Var3, k2, intBitsToFloat, intBitsToFloat2, g53Var, 34.0f, b80Var, false, null, ih1Var2, i7 | 196608, 192);
                i6++;
                fu0Var3 = fu0Var;
                g70Var3 = g70Var;
                i5 = i7;
            }
            int i8 = i5;
            g70 g70Var4 = g70Var3;
            byte b4 = 0;
            ih1Var2.q(false);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.Q(o), null, 0L, null, ih1Var2, i8 | 48, 14);
            long e2 = qc3.e(w(4), (Float.floatToRawIntBits(32.0f) << 32) | (Float.floatToRawIntBits(32.0f) & 4294967295L));
            c81 c81Var = th4.c;
            boolean e3 = (i8 == 4) | ih1Var2.e(e2);
            Object P3 = ih1Var2.P();
            if (e3 || P3 == g70Var4) {
                P3 = new cs0(fu0Var2, e2, b4);
                ih1Var2.m0(P3);
            }
            ik4.a(ih1Var2, d7.p(c81Var, (bg1) P3));
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 5);
        }
    }

    public static final void l(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1143020458);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var2.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var2.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new se0((byte) 10);
                ih1Var2.m0(P);
            }
            int i4 = i3 & 14;
            int i5 = i4 | 384;
            mt0.e(fu0Var, fu0Var.b((pg1) P), 4, null, null, null, null, false, false, ih1Var, i5, 252);
            ih1Var2 = ih1Var;
            c81 c81Var = th4.c;
            Object P2 = ih1Var2.P();
            if (P2 == g70Var) {
                P2 = new se0((byte) 11);
                ih1Var2.m0(P2);
            }
            g53 f2 = c81Var.f(fu0Var.b((pg1) P2));
            Object P3 = ih1Var2.P();
            if (P3 == g70Var) {
                P3 = new vm0((byte) 21);
                ih1Var2.m0(P3);
            }
            ik4.a(ih1Var2, d7.p(f2, (bg1) P3));
            nz5.a(fu0Var, w70.R(k, l), null, 0L, null, ih1Var2, i4 | 48, 14);
            d52 g2 = uf2.g();
            Object P4 = ih1Var2.P();
            if (P4 == g70Var) {
                P4 = new vm0((byte) 22);
                ih1Var2.m0(P4);
            }
            a(fu0Var, g2, (bg1) P4, ih1Var2, i5);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var, i2, (byte) 13);
        }
    }

    public static final void m(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2 = fu0Var;
        ih1Var.e0(1911533007);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b3 = 3;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new se0(b2);
                ih1Var.m0(P);
            }
            int i4 = i3 & 14;
            mt0.e(fu0Var2, fu0Var2.b((pg1) P), 0, null, null, null, null, false, false, ih1Var, i4, 254);
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new se0((byte) 5);
                ih1Var.m0(P2);
            }
            mt0.b(fu0Var2, fu0Var2.b((pg1) P2), ih1Var, i4, 0);
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = new se0((byte) 6);
                ih1Var.m0(P3);
            }
            et0.c(fu0Var2, fu0Var2.b((pg1) P3), null, null, null, null, null, ih1Var, i4, 62);
            List Q = w70.Q(g);
            Object P4 = ih1Var.P();
            if (P4 == g70Var) {
                P4 = new fb0((byte) 3);
                ih1Var.m0(P4);
            }
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, Q, null, 0L, (rg1) P4, ih1Var, i4 | 24624, 6);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, b3);
        }
    }

    public static final void n(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(-1032808968);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b3 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new vm0((byte) 3);
                ih1Var.m0(P);
            }
            int i4 = i3 & 14;
            mt0.e(fu0Var, fu0Var.c((bg1) P), 0, null, null, null, null, false, false, ih1Var, i4, 254);
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new vm0(b2);
                ih1Var.m0(P2);
            }
            et0.g(fu0Var, fu0Var.c((bg1) P2), ih1Var, i4);
            nz5.a(fu0Var, w70.Q(f), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var, i2, b3);
        }
    }

    public static final void o(fu0 fu0Var, ih1 ih1Var, int i2) {
        fu0 fu0Var2 = fu0Var;
        ih1Var.e0(-1393133403);
        byte b2 = 2;
        int i3 = (i2 & 6) == 0 ? (ih1Var.f(fu0Var2) ? 4 : 2) | i2 : i2;
        byte b3 = 0;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new se0((byte) 13);
                ih1Var.m0(P);
            }
            int i4 = i3 & 14;
            mt0.e(fu0Var2, fu0Var2.b((pg1) P), 0, null, null, null, null, false, false, ih1Var, i4, 254);
            ih1 ih1Var2 = ih1Var;
            c81 c81Var = th4.c;
            Object P2 = ih1Var2.P();
            if (P2 == g70Var) {
                P2 = new vm0(b2);
                ih1Var2.m0(P2);
            }
            g53 f2 = c81Var.f(fu0Var2.c((bg1) P2));
            Object P3 = ih1Var2.P();
            if (P3 == g70Var) {
                P3 = new se0((byte) 3);
                ih1Var2.m0(P3);
            }
            g53 f3 = f2.f(fu0Var2.b((pg1) P3));
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, f3);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, c2);
            lo4.d(c53.s, ih1Var2, l2);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            mt0.b(fu0Var2, null, ih1Var2, i4, 1);
            et0.h(i4, 3, fu0Var2, null, ih1Var2, null);
            fu0 fu0Var3 = fu0Var2;
            ih1Var2.d0(1637111006);
            int i5 = 0;
            for (Object obj : s) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    w70.g0();
                    throw null;
                }
                d52 d52Var = (d52) obj;
                float f4 = (i5 * 84.0f) + 300.0f;
                long j2 = ((b80) t.get(i5)).a;
                boolean d2 = ih1Var2.d(i5);
                Object P4 = ih1Var2.P();
                if (d2 || P4 == g70Var) {
                    P4 = new y5(i5, b2);
                    ih1Var2.m0(P4);
                }
                et0.j(fu0Var3, f4, d52Var, j2, fu0Var3.c((bg1) P4), 0.0f, ih1Var, i4 | 48, 32);
                fu0Var3 = fu0Var;
                ih1Var2 = ih1Var;
                i5 = i6;
            }
            ih1Var2.q(false);
            ih1Var2.q(true);
            List Q = w70.Q(h);
            Object P5 = ih1Var2.P();
            if (P5 == g70Var) {
                P5 = new fb0((byte) 2);
                ih1Var2.m0(P5);
            }
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, Q, null, 0L, (rg1) P5, ih1Var, i4 | 24624, 6);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, b3);
        }
    }

    public static final void p(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(175818750);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new vm0((byte) 13);
                ih1Var.m0(P);
            }
            byte b2 = 14;
            int i4 = i3 & 14;
            mt0.e(fu0Var, fu0Var.c((bg1) P), 0, null, null, null, null, false, false, ih1Var, i4, 254);
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new vm0(b2);
                ih1Var.m0(P2);
            }
            et0.n(fu0Var, fu0Var.c((bg1) P2), ih1Var, i4);
            nz5.a(fu0Var, w70.Q(e), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var, i2, (byte) 9);
        }
    }

    public static final void q(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(-332192157);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            byte b3 = 7;
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new se0(b3);
                ih1Var.m0(P);
            }
            int i4 = i3 & 14;
            mt0.e(fu0Var, fu0Var.b((pg1) P), 0, null, null, null, null, false, false, ih1Var, i4, 254);
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new vm0(b3);
                ih1Var.m0(P2);
            }
            g53 c2 = fu0Var.c((bg1) P2);
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = new se0((byte) 8);
                ih1Var.m0(P3);
            }
            et0.d(fu0Var, c2.f(fu0Var.b((pg1) P3)), ih1Var, i4);
            nz5.a(fu0Var, w70.Q(d), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var, i2, b2);
        }
    }

    public static final void r(fu0 fu0Var, ih1 ih1Var, int i2) {
        ih1Var.e0(322563605);
        if (ih1Var.U(i2 & 1, (i2 & 17) != 16)) {
            c81 c81Var = th4.c;
            Object P = ih1Var.P();
            if (P == yb0.a) {
                P = new vm0((byte) 26);
                ih1Var.m0(P);
            }
            ik4.a(ih1Var, d7.p(c81Var, (bg1) P));
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new is0(fu0Var, i2, (byte) 2);
        }
    }

    public static final void s(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2 = fu0Var;
        ih1Var.e0(1335080064);
        if ((i2 & 6) == 0) {
            i3 = i2 | (ih1Var.f(fu0Var2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        byte b2 = 0;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new vm0((byte) 11);
                ih1Var.m0(P);
            }
            bg1 bg1Var = (bg1) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new vm0((byte) 12);
                ih1Var.m0(P2);
            }
            int i4 = i3 & 14;
            mt0.e(fu0Var2, null, 0, (bg1) P2, null, null, null, false, false, ih1Var, i4 | 3072, 251);
            mt0.j(fu0Var2, 30.25f, 72.0f, 341.5f, 168.0f, 34.0f, null, mt0.m(b33.i0(0.0f, ih1Var, 48, 1), fu0Var2.a), null, null, null, d7.I(220237333, new gs0(fu0Var2, bg1Var, b2), ih1Var), ih1Var, i4 | 224688, 48, 928);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.Q(n), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 8);
        }
    }

    public static final long t(int i2) {
        return qc3.f(mt0.n(5), (Float.floatToRawIntBits(((i2 % 3) * 17.08f) + 14.920001f) << 32) | (Float.floatToRawIntBits(((i2 / 3) * 17.08f) + 14.920001f) & 4294967295L));
    }

    public static final fo1 u(fu0 fu0Var, ih1 ih1Var) {
        return fo1.a(mt0.m(b33.C(ih1Var), fu0Var.a), b80.d, 0.32f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, null, 0.0f, 0.0f, null, 0L, 1048572);
    }

    public static final float v(float f2, int i2) {
        return ((float) Math.sin(ru3.z(i2, 0.37f, f2 / 260.0f, 6.2831855f))) * 2.2f;
    }

    public static final long w(int i2) {
        return (Float.floatToRawIntBits(((i2 % 3) * 47.25f) + 61.25f) << 32) | (Float.floatToRawIntBits(((i2 / 3) * 47.0f) + 103.0f) & 4294967295L);
    }

    public static final float x(float f2) {
        return (1.0f - nz5.d(nz5.i(f2, 2700.0f, 3150.0f))) * nz5.d(nz5.i(f2, 560.0f, 1350.0f));
    }

    public static final z05 y(long j2, long j3) {
        return new z05(j2, j3, 300.0f, 560.0f, 1250.0f, 0.0f, 1992);
    }
}
