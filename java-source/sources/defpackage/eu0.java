package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class eu0 {
    public static final z05 A;
    public static final List B;
    public static final z05 C;
    public static final z05 D;
    public static final List E;
    public static final float[] F;
    public static final List G;
    public static final long H;
    public static final long I;
    public static final long J;
    public static final long K;
    public static final long L;
    public static final z05 a = nz5.l(300.0f, nz5.j(201.0f, 712.0f));
    public static final z05 b = new z05(nz5.j(140.0f, 305.0f), 0, 300.0f, 1000.0f, 0.0f, 1350.0f, 1706);
    public static final z05 c = nz5.l(1600.0f, nz5.j(170.0f, 383.0f));
    public static final z05 d = new z05(nz5.j(201.0f, 590.0f), nz5.j(201.0f, 300.0f), 600.0f, 850.0f, 1450.0f, 0.0f, 1992);
    public static final z05 e = nz5.l(1650.0f, nz5.j(201.0f, 457.0f));
    public static final float[] f = {1100.0f, 700.0f, 300.0f};
    public static final List g;
    public static final List h;
    public static final z05 i;
    public static final z05 j;
    public static final z05 k;
    public static final z05 l;
    public static final List m;
    public static final z05 n;
    public static final z05 o;
    public static final z05 p;
    public static final z05 q;
    public static final z05 r;
    public static final List s;
    public static final List t;
    public static final d20 u;
    public static final z05 v;
    public static final List w;
    public static final z05 x;
    public static final z05 y;
    public static final List z;

    static {
        d52 b2 = uf2.b();
        gr4 gr4Var = uf2.C0;
        g = w70.R(b2, (d52) gr4Var.getValue(), (d52) uf2.A0.getValue());
        b80 b80Var = new b80(ro.e);
        long j2 = ro.a;
        b80 b80Var2 = new b80(j2);
        long j3 = ro.i;
        h = w70.R(b80Var, b80Var2, new b80(j3));
        i = new z05(nz5.j(340.0f, 430.0f), nz5.j(80.0f, 430.0f), 300.0f, 560.0f, 1250.0f, 0.0f, 1992);
        j = new z05(nz5.j(201.0f, 330.0f), 0L, 250.0f, 950.0f, 0.0f, 1200.0f, 1706);
        k = nz5.l(1900.0f, H(2));
        l = nz5.l(2600.0f, H(3));
        b80 b80Var3 = new b80(b80.d);
        b80 b80Var4 = new b80(j3);
        b80 b80Var5 = new b80(ro.m);
        b80 b80Var6 = new b80(x92.c(4284797695L));
        long j4 = ro.c;
        m = w70.R(b80Var3, b80Var4, b80Var5, b80Var6, new b80(j4));
        n = nz5.l(600.0f, uk6.c());
        o = nz5.l(2000.0f, uk6.c());
        float intBitsToFloat = Float.intBitsToFloat((int) (uk6.a(11) & 4294967295L));
        p = new z05(qc3.f(uk6.a(3), (Float.floatToRawIntBits(34.0f) & 4294967295L) | (Float.floatToRawIntBits(34.0f) << 32)), qc3.f((Float.floatToRawIntBits(297.0f) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(34.0f) << 32) | (Float.floatToRawIntBits(34.0f) & 4294967295L)), 250.0f, 620.0f, 1700.0f, 1850.0f, 1928);
        q = nz5.l(450.0f, qc3.f(uk6.a(10), (Float.floatToRawIntBits(34.0f) << 32) | (Float.floatToRawIntBits(34.0f) & 4294967295L)));
        r = new z05(nz5.j(201.0f, 560.0f), nz5.j(108.5f, 156.0f), 300.0f, 600.0f, 1700.0f, 1850.0f, 1928);
        s = w70.R(null, new b80(x92.c(4282354943L)), new b80(x92.c(4280032286L)));
        t = w70.R(uf2.n(), (d52) uf2.C.getValue(), uf2.j());
        d20 d20Var = d20.B;
        u = d20Var;
        v = nz5.l(600.0f, I(1));
        w = w70.R(d20.v, d20Var, d20.y);
        x = new z05(mt0.o(6), 0L, 250.0f, 900.0f, 0.0f, 1400.0f, 1706);
        y = nz5.l(1550.0f, nz5.j(174.0f, 275.0f));
        d52 d52Var = (d52) uf2.F.getValue();
        d52 k2 = uf2.k();
        gr4 gr4Var2 = uf2.T;
        z = w70.R(d52Var, k2, (d52) gr4Var2.getValue(), (d52) uf2.q.getValue());
        A = nz5.l(550.0f, mt0.o(5));
        B = w70.R(2131165292, 2131165293, 2131165291, 2131165294);
        C = nz5.l(450.0f, G());
        D = nz5.l(1700.0f, nz5.j(170.0f, F(3) + 26.0f));
        E = w70.R(new dm3((d52) uf2.Y.getValue(), new b80(j2)), new dm3(uf2.a(), new b80(ro.q)), new dm3((d52) gr4Var.getValue(), new b80(x92.c(4281511398L))), new dm3((d52) uf2.V.getValue(), new b80(j4)), new dm3((d52) gr4Var2.getValue(), new b80(ro.k)));
        F = new float[]{0.0f, 330.0f, 46.0f, 296.0f, 88.0f, 268.0f, 126.0f, 222.0f, 158.0f, 196.0f, 186.0f, 150.0f, 204.0f, 128.0f, 222.0f, 146.0f, 246.0f, 170.0f, 272.0f, 186.0f, 300.0f, 216.0f, 334.0f, 236.0f, 368.0f, 266.0f, 402.0f, 290.0f};
        G = w70.R(new b80(x92.c(4284173194L)), new b80(x92.c(4280951112L)), new b80(x92.c(4279504934L)));
        H = x92.c(4294111991L);
        I = x92.c(4287532691L);
        J = x92.c(4280032286L);
        K = x92.c(4293519850L);
        L = x92.c(4281940285L);
    }

    public static final void A(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2;
        ih1 ih1Var2;
        ih1Var.e0(-617318361);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            fu0Var2 = fu0Var;
            ih1Var2 = ih1Var;
            x(fu0Var2, "1680 ÷ 4 × 3", "1680 ÷ 4 × 3 =", "1260", null, ih1Var2, (i3 & 14) | 3120, 8);
        } else {
            fu0Var2 = fu0Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new au0(fu0Var2, i2, (byte) 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void B(final defpackage.fu0 r22, final float r23, defpackage.g53 r24, defpackage.ih1 r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu0.B(fu0, float, g53, ih1, int, int):void");
    }

    public static final void C(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(319323693);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            int i4 = i3 & 14;
            mt0.e(fu0Var, null, 0, null, null, null, null, false, false, ih1Var, i4, 255);
            i(fu0Var, jx5.c, ih1Var, i4 | 432);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var, i2, (byte) 26);
        }
    }

    public static final void D(fu0 fu0Var, ih1 ih1Var, int i2) {
        fu0 fu0Var2 = fu0Var;
        float f2 = fu0Var2.a;
        ih1Var.e0(2129446994);
        int i3 = (i2 & 6) == 0 ? i2 | (ih1Var.f(fu0Var2) ? 4 : 2) : i2;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            ru0 g2 = ou0.g(u, ih1Var, 6);
            g70 g70Var = yb0.a;
            if (g2 != null) {
                ih1Var.d0(1688572457);
                c81 c81Var = th4.c;
                boolean h2 = ih1Var.h(g2) | ((i3 & 14) == 4);
                Object P = ih1Var.P();
                if (h2 || P == g70Var) {
                    P = new m(g2, fu0Var2, (byte) 21);
                    ih1Var.m0(P);
                }
                ik4.a(ih1Var, d7.q(c81Var, (bg1) P));
                ih1Var.q(false);
            } else {
                ih1Var.d0(1689532496);
                ih1Var.q(false);
            }
            int i4 = i3 & 14;
            et0.h(i4, 3, fu0Var, null, ih1Var, null);
            fu0Var2 = fu0Var;
            mt0.j(fu0Var2, 24.0f, 440.0f, 354.0f, 150.0f, 36.0f, null, fo1.a(mt0.m(b33.C(ih1Var), f2), b80.b, 0.25f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, null, 0.0f, 0.0f, null, 0L, 1048572), null, null, null, null, ih1Var, i4 | 224688, 0, 1952);
            ih1Var.d0(1994172007);
            int i5 = 0;
            for (Object obj : w) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    w70.g0();
                    throw null;
                }
                long I2 = I(i5);
                e20.a((d20) obj, d7.g(th4.l(ux5.z(d53.a, (Float.intBitsToFloat((int) (I2 >> 32)) - 48.333332f) * f2, (Float.intBitsToFloat((int) (I2 & 4294967295L)) - 57.0f) * f2), 96.666664f * f2, 114.0f * f2), new qe0(16.0f * f2)), ih1Var, 0);
                i5 = i6;
            }
            ih1Var.q(false);
            c81 c81Var2 = th4.c;
            boolean z2 = i4 == 4;
            Object P2 = ih1Var.P();
            if (z2 || P2 == g70Var) {
                P2 = new bs0(fu0Var2, (byte) 5);
                ih1Var.m0(P2);
            }
            ik4.a(ih1Var, d7.q(c81Var2, (bg1) P2));
            nz5.a(fu0Var2, w70.Q(v), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new au0(fu0Var2, i2, (byte) 6);
        }
    }

    public static final void E(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2 = fu0Var;
        ih1Var.e0(1905024524);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = i2 | (ih1Var.f(fu0Var2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new at0((byte) 23);
                ih1Var.m0(P);
            }
            bg1 bg1Var = (bg1) P;
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object P2 = ih1Var.P();
            byte b3 = 3;
            if (z2 || P2 == g70Var) {
                P2 = new bs0(fu0Var2, b3);
                ih1Var.m0(P2);
            }
            mt0.e(fu0Var2, null, 0, bg1Var, (bg1) P2, null, d7.I(1608373037, new es0(fu0Var2, b2), ih1Var), false, false, ih1Var, i4 | 1575936, 211);
            fo1 m2 = mt0.m(b33.i0(0.0f, ih1Var, 48, 1), fu0Var2.a);
            boolean z3 = i4 == 4;
            Object P3 = ih1Var.P();
            if (z3 || P3 == g70Var) {
                P3 = new is0(fu0Var2, b3);
                ih1Var.m0(P3);
            }
            mt0.j(fu0Var2, 30.25f, 72.0f, 156.5f, 168.0f, 34.0f, fu0Var2.b((pg1) P3), m2, null, null, null, d7.I(-1707304735, new ps0(fu0Var2, (byte) 6), ih1Var), ih1Var, i4 | 224688, 48, 896);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.Q(r), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new au0(fu0Var2, i2, (byte) 1);
        }
    }

    public static final float F(int i2) {
        return (i2 * 52.0f) + 150.0f + (i2 >= 2 ? 34.0f : 0.0f);
    }

    public static final long G() {
        float F2 = F(1) + 26.0f;
        return (Float.floatToRawIntBits(338.0f) << 32) | (Float.floatToRawIntBits(F2) & 4294967295L);
    }

    public static final long H(int i2) {
        return (Float.floatToRawIntBits((i2 * 54.0f) + 93.0f) << 32) | (Float.floatToRawIntBits(470.0f) & 4294967295L);
    }

    public static final long I(int i2) {
        return (Float.floatToRawIntBits((i2 * 110.666664f) + 90.33333f) << 32) | (Float.floatToRawIntBits(515.0f) & 4294967295L);
    }

    public static final void a(fu0 fu0Var, g53 g53Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2 = fu0Var;
        ih1 ih1Var2 = ih1Var;
        float f2 = fu0Var2.a;
        ih1Var2.e0(2031335454);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var2.f(fu0Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var2.f(g53Var) ? 32 : 16;
        }
        int i4 = i3;
        byte b2 = 0;
        if (ih1Var2.U(i4 & 1, (i4 & 19) != 18)) {
            ru0 g2 = ou0.g(d20.C, ih1Var2, 6);
            c81 c81Var = th4.c;
            g53 f3 = g53Var.f(c81Var);
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new at0((byte) 29);
                ih1Var2.m0(P);
            }
            g53 p2 = d7.p(f3, (bg1) P);
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, p2);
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
            if (g2 != null) {
                ih1Var2.d0(-1537418257);
                o35.e(g2.a, th4.l(ux5.z(d53.a, 0.0f, 110.0f * f2), 402.0f * f2, 520.0f * f2), ae0.a, 0.0f, null, ih1Var, 24624, 232);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
            } else {
                ih1Var2.d0(-1537167126);
                ih1Var2.q(false);
            }
            int i5 = (i4 & 14) | 28032;
            mt0.d(fu0Var2, uf2.g(), 26.0f, 62.0f, 24.0f, null, 0L, ih1Var2, i5, 48);
            fu0Var2 = fu0Var;
            ih1Var2 = ih1Var;
            mt0.d(fu0Var2, uf2.q(), 352.0f, 62.0f, 24.0f, null, 0L, ih1Var2, i5, 48);
            Object P2 = ih1Var2.P();
            if (P2 == g70Var) {
                P2 = new cu0(b2);
                ih1Var2.m0(P2);
            }
            ik4.a(ih1Var2, d7.p(c81Var, (bg1) P2));
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new qs0(fu0Var2, g53Var, i2, (byte) 3);
        }
    }

    public static final void b(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2;
        ih1 ih1Var2;
        ih1Var.e0(-1773628924);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            c81 c81Var = th4.c;
            Object P = ih1Var.P();
            if (P == yb0.a) {
                P = new at0((byte) 26);
                ih1Var.m0(P);
            }
            ik4.a(ih1Var, d7.p(c81Var, (bg1) P));
            int i4 = i3 & 14;
            ih1Var2 = ih1Var;
            et0.h(i4, 3, fu0Var, null, ih1Var2, null);
            fu0Var2 = fu0Var;
            i(fu0Var2, d7.I(-1894577650, new ps0(fu0Var2, (byte) 10), ih1Var2), ih1Var2, i4 | 432);
            mt0.f(fu0Var2, null, 0L, ih1Var2, i4, 3);
        } else {
            fu0Var2 = fu0Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new au0(fu0Var2, i2, (byte) 7);
        }
    }

    public static final void c(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2 = fu0Var;
        ih1Var.e0(1170575343);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new se0((byte) 18);
                ih1Var.m0(P);
            }
            int i4 = i3 & 14;
            boolean z2 = true;
            mt0.e(fu0Var2, fu0Var2.b((pg1) P), 0, null, null, null, null, false, false, ih1Var, i4, 254);
            mt0.b(fu0Var2, null, ih1Var, i4, 1);
            if (i4 != 4) {
                z2 = false;
            }
            Object P2 = ih1Var.P();
            if (z2 || P2 == g70Var) {
                P2 = new js0(fu0Var2, (byte) 5);
                ih1Var.m0(P2);
            }
            et0.c(fu0Var2, null, (zf1) P2, null, null, null, null, ih1Var, i4, 61);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.R(n, o), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new au0(fu0Var2, i2, (byte) 2);
        }
    }

    public static final void d(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2 = fu0Var;
        ih1Var.e0(-2470186);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new se0((byte) 19);
                ih1Var.m0(P);
            }
            int i4 = i3 & 14;
            mt0.e(fu0Var2, fu0Var2.b((pg1) P), 0, null, null, null, null, false, false, ih1Var, i4, 254);
            mt0.b(fu0Var2, null, ih1Var, i4, 1);
            boolean z2 = i4 == 4;
            Object P2 = ih1Var.P();
            if (z2 || P2 == g70Var) {
                P2 = new bs0(fu0Var2, b2);
                ih1Var.m0(P2);
            }
            bg1 bg1Var = (bg1) P2;
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = new f5((byte) 28);
                ih1Var.m0(P3);
            }
            et0.c(fu0Var2, null, null, null, bg1Var, null, (zf1) P3, ih1Var, i4 | 1572864, 23);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.Q(p), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new au0(fu0Var2, i2, b2);
        }
    }

    public static final void e(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2;
        ih1 ih1Var2;
        ih1Var.e0(133932430);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            int i4 = i3 & 14;
            ih1Var2 = ih1Var;
            et0.h(i4, 3, fu0Var, null, ih1Var2, null);
            fu0Var2 = fu0Var;
            c81 c81Var = th4.c;
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new at0((byte) 24);
                ih1Var2.m0(P);
            }
            g53 f2 = c81Var.f(fu0Var2.c((bg1) P));
            Object P2 = ih1Var2.P();
            if (P2 == g70Var) {
                P2 = new at0((byte) 25);
                ih1Var2.m0(P2);
            }
            ik4.a(ih1Var2, d7.q(f2, (bg1) P2));
            mt0.f(fu0Var2, null, 0L, ih1Var2, i4, 3);
        } else {
            fu0Var2 = fu0Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new au0(fu0Var2, i2, (byte) 5);
        }
    }

    public static final void f(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        ih1 ih1Var2;
        float f2 = fu0Var.a;
        ih1Var.e0(542049478);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            g53 l2 = th4.l(ux5.z(d53.a, 0.0f, 589.0f * f2), 402.0f * f2, 285.0f * f2);
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l3 = ih1Var.l();
            g53 U = w70.U(ih1Var, l2);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c2);
            lo4.d(c53.s, ih1Var, l3);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ih1Var2 = ih1Var;
            hm0.b(b00.a, qx0.p, 4, true, true, ih1Var2, 28086);
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var, i2, (byte) 20);
        }
    }

    public static final void g(fu0 fu0Var, ih1 ih1Var, int i2) {
        ih1Var.e0(558521885);
        int i3 = i2 & 1;
        if (ih1Var.U(i3, i3 != 0)) {
            c81 c81Var = th4.c;
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, c81Var);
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
            hm0.c(b00.a, true, true, ih1Var, 438);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new au0(fu0Var, i2, (byte) 9);
        }
    }

    public static final void h(final fu0 fu0Var, final int i2, final float f2, final float f3, final float f4, ih1 ih1Var, final int i3) {
        int i4;
        ih1Var.e0(1662568478);
        if ((i3 & 6) == 0) {
            i4 = (ih1Var.f(fu0Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= ih1Var.d(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= ih1Var.c(f2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= ih1Var.c(f3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= ih1Var.c(f4) ? 16384 : 8192;
        }
        if (ih1Var.U(i4 & 1, (i4 & 9363) != 9362)) {
            am3 a2 = bx5.a(i2, (i4 >> 3) & 14, ih1Var);
            float f5 = fu0Var.a;
            o35.d(a2, d7.g(th4.k(ux5.z(d53.a, f2 * f5, f3 * f5), f4 * f5), new qe0(0.2237f * f4 * f5)), null, ae0.a, 0.0f, null, ih1Var, 24632, 104);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: vt0
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    eu0.h(fu0.this, i2, f2, f3, f4, (ih1) obj, e44.Z(i3 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void i(fu0 fu0Var, ab0 ab0Var, ih1 ih1Var, int i2) {
        int i3;
        ab0 ab0Var2;
        ih1 ih1Var2;
        ih1Var.e0(23402571);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.c(0.55f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.h(ab0Var) ? 256 : 128;
        }
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            ab0Var2 = ab0Var;
            ih1Var2 = ih1Var;
            ou0.c(221.1f, 480.7f, fu0Var.a / 0.55f, null, ab0Var2, ih1Var2, (i3 << 6) & 57344, 8);
        } else {
            ab0Var2 = ab0Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new tg(fu0Var, ab0Var2, i2, b2);
        }
    }

    public static final void j(fu0 fu0Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        ih1Var.e0(-128537639);
        int i3 = i2 & 1;
        if (ih1Var.U(i3, i3 != 0)) {
            c81 c81Var = th4.c;
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, c81Var);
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
            ih1Var2 = ih1Var;
            hm0.e(b00.a, 0.5f, false, true, true, ih1Var2, 28086);
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var, i2, (byte) 22);
        }
    }

    public static final void k(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(-145678567);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object P = ih1Var.P();
            byte b2 = 9;
            g70 g70Var = yb0.a;
            if (z2 || P == g70Var) {
                P = new js0(fu0Var, b2);
                ih1Var.m0(P);
            }
            zf1 zf1Var = (zf1) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new at0(b2);
                ih1Var.m0(P2);
            }
            ns0.c(fu0Var, x, z, zf1Var, (bg1) P2, w70.Q(y), 1900.0f, ih1Var, i4 | 1794096, 0);
            long n2 = mt0.n(6);
            d52 d52Var = (d52) uf2.F.getValue();
            float intBitsToFloat = Float.intBitsToFloat((int) (n2 >> 32)) + 15.0f;
            float intBitsToFloat2 = Float.intBitsToFloat((int) (n2 & 4294967295L)) + 15.0f;
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = new se0((byte) 15);
                ih1Var.m0(P3);
            }
            mt0.d(fu0Var, d52Var, intBitsToFloat, intBitsToFloat2, 34.0f, fu0Var.b((pg1) P3), 0L, ih1Var, i4 | 24576, 32);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var, i2, (byte) 17);
        }
    }

    public static final void l(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        ih1 ih1Var2;
        ih1Var.e0(-855166946);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            if (P == yb0.a) {
                P = mj4.b(new js0(fu0Var, b2));
                ih1Var.m0(P);
            }
            hn4 hn4Var = (hn4) P;
            c81 c81Var = th4.c;
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, c81Var);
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
            ih1Var2 = ih1Var;
            hm0.i(b00.a, (m42) hn4Var.getValue(), ((m42) hn4Var.getValue()) == m42.p, true, ih1Var2, 3078);
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var, i2, (byte) 18);
        }
    }

    public static final void m(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        Object obj;
        ih1Var.e0(1930045003);
        if ((i2 & 6) == 0) {
            i3 = i2 | (ih1Var.f(fu0Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        byte b2 = 0;
        byte b3 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            ih1Var.d0(-652621293);
            w82 g0 = b33.g0(0, 20);
            ArrayList arrayList = new ArrayList(w70.s(g0, 10));
            Iterator it = g0.iterator();
            while (true) {
                v82 v82Var = (v82) it;
                boolean z2 = v82Var.q;
                obj = yb0.a;
                if (!z2) {
                    break;
                }
                int nextInt = v82Var.nextInt();
                int i4 = nextInt < 16 ? (nextInt / 4) + (nextInt % 4) : nextInt - 12;
                boolean d2 = ih1Var.d(nextInt);
                Object P = ih1Var.P();
                if (d2 || P == obj) {
                    P = mj4.b(new nl0(fu0Var, i4, b3));
                    ih1Var.m0(P);
                }
                arrayList.add((hn4) P);
            }
            ih1Var.q(false);
            boolean h2 = ih1Var.h(arrayList);
            Object P2 = ih1Var.P();
            if (h2 || P2 == obj) {
                P2 = new za(arrayList, b3);
                ih1Var.m0(P2);
            }
            int i5 = i3 & 14;
            mt0.e(fu0Var, null, 3, null, null, (bg1) P2, null, false, false, ih1Var, i5 | 384, 237);
            mt0.j(fu0Var, 81.0f, 474.0f, 240.0f, 50.0f, 25.0f, null, null, null, null, null, d7.I(-1095975722, new zt0(fu0Var, 232.0f / s.size(), b2), ih1Var), ih1Var, i5 | 224688, 48, 992);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var, i2, (byte) 24);
        }
    }

    public static final void n(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2;
        ih1 ih1Var2;
        ih1Var.e0(-392758424);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            fu0Var2 = fu0Var;
            mt0.e(fu0Var2, null, 3, null, null, null, null, false, false, ih1Var, (i3 & 14) | 384, 253);
            ih1Var2 = ih1Var;
            ou0.c(301.5f, 90.0f, fu0Var2.a / 0.75f, null, jx5.b, ih1Var2, 24630, 8);
        } else {
            fu0Var2 = fu0Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 25);
        }
    }

    public static final void o(fu0 fu0Var, ih1 ih1Var, int i2) {
        bg1 bg1Var;
        fu0 fu0Var2 = fu0Var;
        float f2 = fu0Var2.a;
        ih1Var.e0(2034535002);
        int i3 = (i2 & 6) == 0 ? i2 | (ih1Var.f(fu0Var2) ? 4 : 2) : i2;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new at0((byte) 17);
                ih1Var.m0(P);
            }
            bg1 bg1Var2 = (bg1) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new at0((byte) 20);
                ih1Var.m0(P2);
            }
            int i4 = i3 & 14;
            mt0.e(fu0Var2, null, 0, (bg1) P2, null, null, null, false, false, ih1Var, i4 | 3072, 251);
            long n2 = mt0.n(5);
            int i5 = (int) (n2 >> 32);
            int i6 = (int) (n2 & 4294967295L);
            mt0.j(fu0Var, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), 64.0f, 64.0f, 14.3168f, null, fo1.a(mt0.m(b33.C(ih1Var), f2), b80.d, 0.22f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, null, 0.0f, 0.0f, null, 0L, 1048572), null, null, null, null, ih1Var, 224256 | i4, 0, 1952);
            ih1Var.d0(978034980);
            List list = B;
            int i7 = 0;
            for (Object obj : list) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    w70.g0();
                    throw null;
                }
                h(fu0Var, ((Number) obj).intValue(), ((i7 % 3) * 17.08f) + Float.intBitsToFloat(i5) + 8.0f, ((i7 / 3) * 17.08f) + Float.intBitsToFloat(i6) + 8.0f, 14.08f, ih1Var, i4 | 24576);
                i7 = i8;
            }
            ih1Var.q(false);
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                bg1Var = bg1Var2;
                P3 = new l60(bg1Var, (byte) 18);
                ih1Var.m0(P3);
            } else {
                bg1Var = bg1Var2;
            }
            mt0.b(fu0Var, fu0Var.b((pg1) P3), ih1Var, i4, 0);
            Object P4 = ih1Var.P();
            if (P4 == g70Var) {
                P4 = new l60(bg1Var, (byte) 19);
                ih1Var.m0(P4);
            }
            bg1 bg1Var3 = bg1Var;
            mt0.g(fu0Var, "Liquid OS", 0.0f, 140.0f, 30.0f, fu0Var.b((pg1) P4), qe1.w, 0L, Float.valueOf(402.0f), 3, ih1Var, i4 | 102264240, 64);
            long a2 = ok4.a((Float.intBitsToFloat((int) (mt0.o(5) >> 32)) - 46.0f) / 310.0f, (Float.intBitsToFloat((int) (mt0.o(5) & 4294967295L)) - 200.0f) / 310.0f);
            c81 c81Var = th4.c;
            boolean e2 = ih1Var.e(a2);
            Object P5 = ih1Var.P();
            if (e2 || P5 == g70Var) {
                P5 = new n7(a2, bg1Var3);
                ih1Var.m0(P5);
            }
            g53 f3 = c81Var.f(fu0Var.b((pg1) P5));
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, f3);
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
            mt0.j(fu0Var, 46.0f, 200.0f, 310.0f, 310.0f, 44.0f, null, fo1.a(mt0.m(b33.C(ih1Var), f2), b80.d, 0.22f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, null, 0.0f, 0.0f, null, 0L, 1048572), null, null, null, null, ih1Var, i4 | 224688, 0, 1952);
            ih1Var.d0(-945665483);
            int i9 = 0;
            for (Object obj2 : list) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    w70.g0();
                    throw null;
                }
                h(fu0Var, ((Number) obj2).intValue(), ((i9 % 2) * 138.0f) + 80.0f, ((i9 / 2) * 138.0f) + 234.0f, 104.0f, ih1Var, i4 | 24576);
                i9 = i10;
            }
            ih1Var.q(false);
            ih1Var.q(true);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.Q(A), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new au0(fu0Var2, i2, (byte) 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void p(fu0 fu0Var, ih1 ih1Var, int i2) {
        fu0 fu0Var2 = fu0Var;
        ih1Var.e0(557547592);
        char c2 = 4;
        int i3 = (i2 & 6) == 0 ? i2 | (ih1Var.f(fu0Var2) ? 4 : 2) : i2;
        boolean z2 = false;
        Object[] objArr = 0;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            byte b2 = 14;
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new at0(b2);
                ih1Var.m0(P);
            }
            bg1 bg1Var = (bg1) P;
            c81 c81Var = th4.c;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new l60(bg1Var, (byte) 13);
                ih1Var.m0(P2);
            }
            g53 f2 = c81Var.f(fu0Var2.b((pg1) P2));
            Object P3 = ih1Var.P();
            byte b3 = 15;
            if (P3 == g70Var) {
                P3 = new at0(b3);
                ih1Var.m0(P3);
            }
            ik4.a(ih1Var, d7.p(f2, (bg1) P3));
            int i4 = i3 & 14;
            Object[] objArr2 = i4 == 4;
            Object P4 = ih1Var.P();
            if (objArr2 != false || P4 == g70Var) {
                P4 = new du0(fu0Var2, objArr == true ? 1 : 0);
                ih1Var.m0(P4);
            }
            et0.h(i4, 1, fu0Var, (zf1) P4, ih1Var, null);
            int i5 = i4;
            Object P5 = ih1Var.P();
            if (P5 == g70Var) {
                P5 = new l60(bg1Var, b2);
                ih1Var.m0(P5);
            }
            g53 f3 = c81Var.f(fu0Var.b((pg1) P5));
            Object P6 = ih1Var.P();
            if (P6 == g70Var) {
                P6 = new at0((byte) 16);
                ih1Var.m0(P6);
            }
            ik4.a(ih1Var, d7.q(f3, (bg1) P6));
            ih1Var.d0(-1067633842);
            for (dm3 dm3Var : w70.R(new dm3(uf2.f(), Float.valueOf(22.0f)), new dm3(uf2.e(), Float.valueOf(310.0f)))) {
                d52 d52Var = (d52) dm3Var.o;
                float floatValue = ((Number) dm3Var.p).floatValue();
                Object P7 = ih1Var.P();
                if (P7 == g70Var) {
                    P7 = new l60(bg1Var, b3);
                    ih1Var.m0(P7);
                }
                mt0.j(fu0Var, floatValue, 16.0f, 70.0f, 36.0f, 18.0f, fu0Var.b((pg1) P7), null, null, null, g70.t, d7.I(763878820, new ls0(fu0Var, d52Var), ih1Var), ih1Var, 224640 | i5, 54, 448);
                b3 = b3;
                bg1Var = bg1Var;
                i5 = i5;
                g70Var = g70Var;
                c2 = 4;
                z2 = false;
            }
            int i6 = i5;
            boolean z3 = z2;
            g70 g70Var2 = g70Var;
            bg1 bg1Var2 = bg1Var;
            ih1Var.q(z3);
            float size = 32.0f + ((m.size() - 1) * 54.0f) + 34.0f;
            boolean z4 = i6 == 4 ? true : z3;
            Object P8 = ih1Var.P();
            if (z4 || P8 == g70Var2) {
                P8 = new rt0(bg1Var2, fu0Var);
                ih1Var.m0(P8);
            }
            mt0.j(fu0Var, 60.0f, 439.0f, size, 62.0f, 31.0f, fu0Var.b((pg1) P8), null, null, null, null, d7.I(1826494163, new ps0(fu0Var, (byte) 5), ih1Var), ih1Var, i6 | 221616, 48, 960);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.R(j, k, l), null, 0L, null, ih1Var, i6 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 27);
        }
    }

    public static final void q(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2 = fu0Var;
        ih1Var.e0(1411036133);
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
                P = new at0((byte) 22);
                ih1Var.m0(P);
            }
            bg1 bg1Var = (bg1) P;
            c81 c81Var = th4.c;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new ml(bg1Var, (byte) 5);
                ih1Var.m0(P2);
            }
            g53 f2 = c81Var.f(fu0Var2.c((bg1) P2));
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, f2);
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
            int i4 = i3 & 14;
            et0.h(i4, 3, fu0Var, null, ih1Var, null);
            fu0Var2 = fu0Var;
            et0.j(fu0Var2, 420.0f, uf2.b(), ro.e, null, 0.0f, ih1Var, i4 | 432, 48);
            mt0.f(fu0Var2, null, 0L, ih1Var, i4, 3);
            ih1Var.q(true);
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = new ml(bg1Var, (byte) 6);
                ih1Var.m0(P3);
            }
            a(fu0Var2, fu0Var2.c((bg1) P3), ih1Var, i4);
            nz5.a(fu0Var2, w70.Q(i), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new au0(fu0Var2, i2, b2);
        }
    }

    public static final void r(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        int i4;
        fu0 fu0Var2 = fu0Var;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1525456297);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var2.f(fu0Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var2.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new at0((byte) 12);
                ih1Var2.m0(P);
            }
            bg1 bg1Var = (bg1) P;
            int i5 = i3 & 14;
            et0.h(i5, 3, fu0Var, null, ih1Var2, null);
            int i6 = i5;
            fu0 fu0Var3 = fu0Var;
            ih1Var2.d0(-1379645264);
            List list = g;
            int size = list.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i7 = size - 1;
                    d52 d52Var = (d52) list.get(size);
                    long j2 = ((b80) h.get(size)).a;
                    boolean d2 = ih1Var2.d(size) | (i6 == 4);
                    Object P2 = ih1Var2.P();
                    if (d2 || P2 == g70Var) {
                        P2 = new ks0(bg1Var, size, fu0Var3);
                        ih1Var2.m0(P2);
                    }
                    i4 = i6;
                    List list2 = list;
                    et0.j(fu0Var3, 420.0f, d52Var, j2, fu0Var3.b((pg1) P2), 0.0f, ih1Var, i6 | 432, 32);
                    ih1Var2 = ih1Var;
                    if (i7 < 0) {
                        break;
                    }
                    fu0Var3 = fu0Var;
                    size = i7;
                    i6 = i4;
                    list = list2;
                }
            } else {
                i4 = i6;
            }
            ih1Var2.q(false);
            int i8 = i4;
            mt0.f(fu0Var, null, 0L, ih1Var2, i8, 3);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.Q(e), null, 0L, null, ih1Var, i8 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 19);
        }
    }

    public static final void s(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2 = fu0Var;
        ih1Var.e0(1675466442);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new at0((byte) 27);
                ih1Var.m0(P);
            }
            bg1 bg1Var = (bg1) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new l60(bg1Var, (byte) 20);
                ih1Var.m0(P2);
            }
            int i4 = i3 & 14;
            mt0.e(fu0Var2, fu0Var2.b((pg1) P2), 0, null, null, null, null, false, false, ih1Var, i4, 254);
            c81 c81Var = th4.c;
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = new ml(bg1Var, (byte) 7);
                ih1Var.m0(P3);
            }
            g53 f2 = c81Var.f(fu0Var2.c((bg1) P3));
            Object P4 = ih1Var.P();
            if (P4 == g70Var) {
                P4 = new l60(bg1Var, (byte) 21);
                ih1Var.m0(P4);
            }
            g53 f3 = f2.f(fu0Var2.b((pg1) P4));
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, f3);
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
            float f4 = fu0Var2.a;
            ou0.c(241.20001f, 198.00002f, f4 / 0.6f, ux5.z(d53.a, 0.0f, 40.0f * f4), jx5.a, ih1Var, 24630, 0);
            mt0.f(fu0Var2, null, 0L, ih1Var, i4, 3);
            ih1Var.q(true);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.Q(d), null, 0L, null, ih1Var, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new au0(fu0Var2, i2, (byte) 8);
        }
    }

    public static final void t(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        c81 c81Var;
        g70 g70Var;
        boolean z2;
        fu0 fu0Var2 = fu0Var;
        float f2 = fu0Var2.a;
        ih1Var.e0(-108521729);
        if ((i2 & 6) == 0) {
            i3 = i2 | (ih1Var.f(fu0Var2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var2 = yb0.a;
            if (P == g70Var2) {
                P = new at0((byte) 18);
                ih1Var.m0(P);
            }
            bg1 bg1Var = (bg1) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var2) {
                P2 = new l60(bg1Var, (byte) 16);
                ih1Var.m0(P2);
            }
            int i4 = i3 & 14;
            mt0.e(fu0Var2, fu0Var2.b((pg1) P2), 0, null, null, null, null, false, false, ih1Var, i4, 254);
            c81 c81Var2 = th4.c;
            Object P3 = ih1Var.P();
            byte b2 = 17;
            if (P3 == g70Var2) {
                P3 = new l60(bg1Var, b2);
                ih1Var.m0(P3);
            }
            g53 f3 = c81Var2.f(fu0Var2.b((pg1) P3));
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, f3);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z3 = ih1Var.S;
            sf2 sf2Var = gl2.g0;
            if (z3) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var, c2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var, valueOf);
            lo4.c(ih1Var);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var, U);
            mt0.b(fu0Var2, null, ih1Var, i4, 1);
            boolean z4 = i4 == 4;
            Object P4 = ih1Var.P();
            if (z4 || P4 == g70Var2) {
                P4 = new js0(fu0Var2, (byte) 3);
                ih1Var.m0(P4);
            }
            et0.c(fu0Var2, null, null, (zf1) P4, null, null, null, ih1Var, i4, 59);
            ih1 ih1Var2 = ih1Var;
            Object P5 = ih1Var2.P();
            if (P5 == g70Var2) {
                P5 = mj4.b(new js0(fu0Var2, (byte) 4));
                ih1Var2.m0(P5);
            }
            hn4 hn4Var = (hn4) P5;
            long a2 = uk6.a(10);
            float intBitsToFloat = Float.intBitsToFloat((int) (a2 >> 32)) * f2;
            float intBitsToFloat2 = Float.intBitsToFloat((int) (a2 & 4294967295L)) * f2;
            d53 d53Var = d53.a;
            g53 z5 = ux5.z(d53Var, intBitsToFloat, intBitsToFloat2);
            float f4 = 68.0f * f2;
            g53 k2 = th4.k(z5, f4);
            hy hyVar = g70.t;
            i33 c3 = wz.c(hyVar, false);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, k2);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, c3);
            lo4.d(eb0Var2, ih1Var2, l3);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            if (((Number) hn4Var.getValue()).intValue() > 0) {
                ih1Var2.d0(-365283465);
                g53 k3 = th4.k(d53Var, f4);
                Object P6 = ih1Var2.P();
                if (P6 == g70Var2) {
                    P6 = new at0((byte) 19);
                    ih1Var2.m0(P6);
                }
                g53 p2 = d7.p(k3, (bg1) P6);
                i33 c4 = wz.c(hyVar, false);
                int hashCode3 = Long.hashCode(ih1Var2.T);
                to3 l4 = ih1Var2.l();
                g53 U3 = w70.U(ih1Var2, p2);
                ih1Var2.g0();
                if (ih1Var2.S) {
                    ih1Var2.k(sf2Var);
                } else {
                    ih1Var2.p0();
                }
                lo4.d(eb0Var, ih1Var2, c4);
                lo4.d(eb0Var2, ih1Var2, l4);
                ru3.u(hashCode3, ih1Var2, eb0Var3, ih1Var2);
                lo4.d(eb0Var4, ih1Var2, U3);
                c81Var = c81Var2;
                g70Var = g70Var2;
                nv4.b(String.valueOf(((Number) hn4Var.getValue()).intValue()), null, b80.d, 0L, 0L, null, 0L, 0, false, 0, 0, mt0.q(fu0Var2, 30.0f, qe1.v, ih1Var2, 4), ih1Var, 384, 0, 131066);
                ih1Var2 = ih1Var;
                z2 = true;
                ih1Var2.q(true);
                ih1Var2.q(false);
            } else {
                c81Var = c81Var2;
                g70Var = g70Var2;
                z2 = true;
                ih1Var2.d0(-364914441);
                ih1Var2.q(false);
            }
            ih1Var2.q(z2);
            ih1Var2.q(z2);
            Object P7 = ih1Var2.P();
            g70 g70Var3 = g70Var;
            if (P7 == g70Var3) {
                P7 = new se0((byte) 17);
                ih1Var2.m0(P7);
            }
            g53 f5 = c81Var.f(fu0Var.b((pg1) P7));
            Object P8 = ih1Var2.P();
            if (P8 == g70Var3) {
                P8 = new at0((byte) 21);
                ih1Var2.m0(P8);
            }
            ik4.a(ih1Var2, d7.p(f5, (bg1) P8));
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.Q(q), null, 0L, null, ih1Var2, i4 | 48, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 28);
        }
    }

    public static final void u(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        byte b2;
        fu0 fu0Var2 = fu0Var;
        ih1Var.e0(-767213300);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new at0((byte) 13);
                ih1Var.m0(P);
            }
            bg1 bg1Var = (bg1) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new l60(bg1Var, (byte) 10);
                ih1Var.m0(P2);
            }
            int i4 = i3 & 14;
            mt0.e(fu0Var2, fu0Var2.b((pg1) P2), 0, null, null, null, null, false, false, ih1Var, i4 | 100663296, 126);
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = new l60(bg1Var, (byte) 11);
                ih1Var.m0(P3);
            }
            mt0.b(fu0Var2, fu0Var2.b((pg1) P3), ih1Var, i4, 0);
            Object P4 = ih1Var.P();
            if (P4 == g70Var) {
                P4 = new l60(bg1Var, (byte) 12);
                ih1Var.m0(P4);
            }
            int i5 = i4 | 48;
            B(fu0Var2, 400.0f, fu0Var2.b((pg1) P4), ih1Var, i5, 0);
            Object P5 = ih1Var.P();
            if (P5 == g70Var) {
                b2 = 4;
                P5 = new ml(bg1Var, b2);
                ih1Var.m0(P5);
            } else {
                b2 = 4;
            }
            et0.f(fu0Var2, fu0Var2.c((bg1) P5), ih1Var, i5, 0);
            f95 f95Var = fu0Var2.b;
            boolean z2 = i4 == b2;
            Object P6 = ih1Var.P();
            if (z2 || P6 == g70Var) {
                P6 = new gs0(bg1Var, fu0Var2);
                ih1Var.m0(P6);
            }
            d7.b(f95Var, u42.z(d53.a, (qg1) P6), un1.a, mt0.l(fu0Var2, null, true, ih1Var, 1), g70.s, null, null, new b80(b80.d), d7.I(2077998025, new gs0(fu0Var2, bg1Var, (byte) 1), ih1Var), ih1Var, 113271168, 96);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.Q(a), null, 0L, null, ih1Var, i5, 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 21);
        }
    }

    public static final void v(final fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        boolean z2;
        fu0 fu0Var2 = fu0Var;
        float f2 = fu0Var2.a;
        ih1Var.e0(988308790);
        int i4 = (i2 & 6) == 0 ? (ih1Var.f(fu0Var2) ? 4 : 2) | i2 : i2;
        if (ih1Var.U(i4 & 1, (i4 & 3) != 2)) {
            float H2 = x92.H(((o80) ih1Var.j(p80.a)).n);
            ri1 ri1Var = ri1.q;
            final boolean z3 = ((H2 > 0.5f ? 1 : (H2 == 0.5f ? 0 : -1)) < 0 ? ri1Var : ri1.p) == ri1Var;
            long j2 = z3 ? b80.b : H;
            final long j3 = z3 ? J : b80.d;
            final long j4 = z3 ? b80.d : b80.b;
            c81 c81Var = th4.c;
            int i5 = i4 & 14;
            boolean e2 = (i5 == 4) | ih1Var.e(j2) | ih1Var.e(j4) | ih1Var.e(j3) | ih1Var.g(z3);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (e2 || P == g70Var) {
                i3 = i5;
                final long j5 = j2;
                bg1 bg1Var = new bg1() { // from class: nt0
                    @Override // defpackage.bg1
                    public final Object k(Object obj) {
                        m20 m20Var = (m20) obj;
                        m20Var.getClass();
                        final float intBitsToFloat = Float.intBitsToFloat((int) (m20Var.o.d() >> 32)) / 402.0f;
                        final fu0 fu0Var3 = fu0.this;
                        final long j6 = j5;
                        final long j7 = j4;
                        final long j8 = j3;
                        final boolean z4 = z3;
                        return m20Var.a(new bg1() { // from class: st0
                            @Override // defpackage.bg1
                            public final Object k(Object obj2) {
                                int i6;
                                float f3;
                                float f4;
                                long j9;
                                char c2;
                                h01 h01Var = (h01) obj2;
                                h01Var.getClass();
                                float a2 = fu0.this.a();
                                h01.Q(h01Var, j6, 0L, 0L, 0.0f, null, 0, 126);
                                long j10 = b80.b;
                                float f5 = intBitsToFloat;
                                float f6 = 18.5f * f5;
                                h01.J(h01Var, j10, (Float.floatToRawIntBits(11.0f * f5) & 4294967295L) | (Float.floatToRawIntBits(138.0f * f5) << 32), (Float.floatToRawIntBits(37.0f * f5) & 4294967295L) | (Float.floatToRawIntBits(126.0f * f5) << 32), (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), null, 240);
                                long j11 = j7;
                                mt0.p(h01Var, 16.0f, 92.0f, 150.0f, 24.0f, f5, j11);
                                long j12 = j11;
                                float f7 = f5 * 16.0f;
                                float f8 = f5 * 370.0f;
                                float f9 = f5 * 26.0f;
                                long j13 = j8;
                                h01.J(h01Var, j13, (Float.floatToRawIntBits(eu0.F(0) * f5) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32), (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(104.0f * f5) & 4294967295L), (Float.floatToRawIntBits(f9) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), null, 240);
                                float f10 = f5;
                                h01.J(h01Var, j13, (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(eu0.F(2) * f5) & 4294967295L), (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(156.0f * f5) & 4294967295L), (Float.floatToRawIntBits(f9) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), null, 240);
                                z05 z05Var = eu0.D;
                                float f11 = z05Var.c;
                                float h2 = nz5.h(a2, f11, 140.0f + f11, z05Var.g + 250.0f, z05Var.h + 250.0f);
                                if (h2 > 0.0f) {
                                    h01.Q(h01Var, b80.b(h2 * 0.1f, j12), (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(eu0.F(3) * f10) & 4294967295L), (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(52.0f * f10) & 4294967295L), 0.0f, null, 0, 120);
                                }
                                int i7 = 0;
                                while (i7 < 5) {
                                    float F2 = eu0.F(i7);
                                    long j14 = j12;
                                    float f12 = f10;
                                    mt0.p(h01Var, 78.0f, F2 + 20.5f, 130.0f - ((i7 % 3) * 26.0f), 11.0f, f12, j14);
                                    if (i7 != 1) {
                                        float f13 = (F2 + 26.0f) * f12;
                                        float f14 = (f12 * 6.0f * 0.7f) + (f12 * 364.0f);
                                        f4 = f12;
                                        float f15 = f4 * 2.0f;
                                        i6 = i7;
                                        f3 = a2;
                                        j9 = j14;
                                        h01.H0(h01Var, b80.b(0.3f, j14), (Float.floatToRawIntBits(f13 - r24) & 4294967295L) | (Float.floatToRawIntBits(r22) << 32), (Float.floatToRawIntBits(f14) << 32) | (Float.floatToRawIntBits(f13) & 4294967295L), f15, 1, null, 480);
                                        h01.H0(h01Var, b80.b(0.3f, j9), (Float.floatToRawIntBits(f14) << 32) | (Float.floatToRawIntBits(f13) & 4294967295L), (Float.floatToRawIntBits(r22) << 32) | (Float.floatToRawIntBits(f13 + r24) & 4294967295L), f15, 1, null, 480);
                                    } else {
                                        i6 = i7;
                                        f3 = a2;
                                        f4 = f12;
                                        j9 = j14;
                                    }
                                    int i8 = i6;
                                    if (i6 <= 0) {
                                        c2 = 2;
                                    } else if (i8 != 2) {
                                        c2 = 2;
                                        h01.Q(h01Var, b80.b(0.12f, j9), (Float.floatToRawIntBits(f4 * 78.0f) << 32) | (Float.floatToRawIntBits(F2 * f4) & 4294967295L), (Float.floatToRawIntBits(f4 * 0.7f) & 4294967295L) | (Float.floatToRawIntBits(308.0f * f4) << 32), 0.0f, null, 0, 120);
                                    } else {
                                        c2 = 2;
                                    }
                                    i7 = i8 + 1;
                                    j12 = j9;
                                    a2 = f3;
                                    f10 = f4;
                                }
                                float f16 = a2;
                                float f17 = f10;
                                float d2 = (1.0f - nz5.d(nz5.i(f16, 3150.0f, 3450.0f))) * nz5.d(nz5.i(f16, 560.0f, 780.0f));
                                long g2 = qc3.g(f17, eu0.G());
                                long floatToRawIntBits = (Float.floatToRawIntBits(f17 * 64.0f) << 32) | (Float.floatToRawIntBits(28.0f * f17) & 4294967295L);
                                int i9 = (int) (g2 >> 32);
                                int i10 = (int) (g2 & 4294967295L);
                                float intBitsToFloat2 = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) / 2.0f;
                                h01.J(h01Var, x92.G(z4 ? eu0.L : eu0.K, ro.c, d2), (Float.floatToRawIntBits(Float.intBitsToFloat(i9) - (Float.intBitsToFloat(r15) / 2.0f)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i10) - (Float.intBitsToFloat(r4) / 2.0f)) & 4294967295L), floatToRawIntBits, (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), null, 240);
                                float f18 = 24.0f * f17;
                                float intBitsToFloat3 = (Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) - f18) - (4.0f * f17);
                                double d3 = d2 * 3.1415927f;
                                float f19 = f18 / 2.0f;
                                h01.J(h01Var, b80.d, (Float.floatToRawIntBits(((intBitsToFloat3 * d2) + ((f17 * 2.0f) + (Float.intBitsToFloat(i9) - (Float.intBitsToFloat(r15) / 2.0f)))) - ((f17 * 6.0f) * ((float) Math.sin(d3)))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i10) - f19) & 4294967295L), (Float.floatToRawIntBits(f18) & 4294967295L) | (Float.floatToRawIntBits(((f17 * 12.0f) * ((float) Math.sin(d3))) + f18) << 32), (Float.floatToRawIntBits(f19) & 4294967295L) | (Float.floatToRawIntBits(f19) << 32), null, 240);
                                return t45.a;
                            }
                        });
                    }
                };
                z2 = z3;
                ih1Var.m0(bg1Var);
                P = bg1Var;
            } else {
                i3 = i5;
                z2 = z3;
            }
            ik4.a(ih1Var, d7.q(c81Var, (bg1) P));
            ih1Var.d0(577168379);
            int i6 = 0;
            for (Object obj : E) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    w70.g0();
                    throw null;
                }
                dm3 dm3Var = (dm3) obj;
                d52 d52Var = (d52) dm3Var.o;
                long j6 = ((b80) dm3Var.p).a;
                float F2 = (F(i6) + 11.0f) * f2;
                d53 d53Var = d53.a;
                g53 k2 = th4.k(ux5.z(d53Var, 32.0f * f2, F2), 30.0f * f2);
                boolean e3 = ih1Var.e(j6);
                Object P2 = ih1Var.P();
                if (e3 || P2 == g70Var) {
                    P2 = new q7(j6, (byte) 6);
                    ih1Var.m0(P2);
                }
                g53 p2 = d7.p(k2, (bg1) P2);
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
                r32.a(d52Var, null, th4.k(d53Var, 18.6f * f2), b80.d, ih1Var, 3120, 0);
                ih1Var.q(true);
                i6 = i7;
            }
            ih1Var.q(false);
            mt0.g(fu0Var, "9:41", 52.0f, 19.0f, 17.0f, null, qe1.v, j4, null, 0, ih1Var, i3 | 1600944, 400);
            mt0.f(fu0Var, null, j4, ih1Var, i3, 1);
            fu0Var2 = fu0Var;
            nz5.a(fu0Var2, w70.R(C, D), null, z2 ? b80.d : I, null, ih1Var, i3 | 48, 10);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 23);
        }
    }

    public static final void w(final fu0 fu0Var, final int i2, final zf1 zf1Var, ih1 ih1Var, final int i3) {
        int i4;
        ih1Var.e0(-1974633815);
        if ((i3 & 6) == 0) {
            i4 = (ih1Var.f(fu0Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= ih1Var.d(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= ih1Var.h(zf1Var) ? 256 : 128;
        }
        if (ih1Var.U(i4 & 1, (i4 & 147) != 146)) {
            float f2 = (i2 * 76.0f) + 200.0f;
            c81 c81Var = th4.c;
            boolean c2 = ((i4 & 896) == 256) | ih1Var.c(f2) | ((i4 & 112) == 32);
            Object P = ih1Var.P();
            if (c2 || P == yb0.a) {
                P = new ot0(f2, i2, zf1Var);
                ih1Var.m0(P);
            }
            ik4.a(ih1Var, d7.p(c81Var, (bg1) P));
            mt0.c(fu0Var, mt0.k(i2 == 0 ? 18 : 1), 16.0f, 3.0f + f2, null, 52.0f, i2 == 1 ? new b80(ro.k) : null, true, null, ih1Var, (i4 & 14) | 12779904, 136);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: pt0
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(i3 | 1);
                    eu0.w(fu0.this, i2, zf1Var, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void x(defpackage.fu0 r52, java.lang.String r53, java.lang.String r54, java.lang.String r55, java.lang.String r56, defpackage.ih1 r57, int r58, int r59) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu0.x(fu0, java.lang.String, java.lang.String, java.lang.String, java.lang.String, ih1, int, int):void");
    }

    public static final void y(fu0 fu0Var, ih1 ih1Var, int i2) {
        int i3;
        fu0 fu0Var2;
        ih1 ih1Var2;
        ih1Var.e0(-1653519265);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(fu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            fu0Var2 = fu0Var;
            ih1Var2 = ih1Var;
            x(fu0Var2, "100 USD", "100 USD =", "€86.50", "£75.10   ¥15,640", ih1Var2, (i3 & 14) | 27696, 0);
        } else {
            fu0Var2 = fu0Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new as0(fu0Var2, i2, (byte) 29);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0096, code lost:
    
        if (r5 == r4) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void z(defpackage.fu0 r22, defpackage.ih1 r23, int r24) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu0.z(fu0, ih1, int):void");
    }
}
