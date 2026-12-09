package defpackage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class t61 {
    public static final List a = w70.R(new b80(x92.c(4281020267L)), new b80(x92.c(4287253900L)), new b80(x92.c(4293954141L)));
    public static final long b = b80.b(0.35f, b80.d);
    public static final long c = x92.c(4283403765L);
    public static final long d = ro.d;
    public static final long e = x92.c(4293418357L);
    public static final LocalDate f = LocalDate.of(2007, 1, 9);
    public static final float g = 14.0f;
    public static final float h = 92.0f;
    public static final float i = 220.0f;
    public static final float j = 30.0f;
    public static final float k = 6.0f;
    public static final float l = 18.0f;
    public static final float m = 5.0f;
    public static final float n = 22.0f;
    public static final float o = 12.0f;
    public static final float p = 3.0f;
    public static final float q = 3.0f;
    public static final float r = 14.0f;
    public static final float s = 6.0f;
    public static final float t = 22.0f;
    public static final float u = 11.0f;
    public static final float v = 3.0f;
    public static final float w = 3.0f;
    public static final float x = 2.0f;
    public static final float y = 4.0f;
    public static final float z = 14.0f;
    public static final float A = 16.0f;
    public static final float B = 40.0f;
    public static final float C = 130.0f;
    public static final float D = 20.0f;
    public static final float E = 8.0f;
    public static final float F = 56.0f;
    public static final float G = 26.0f;
    public static final float H = 26.0f;
    public static final float I = 8.0f;
    public static final float J = 60.0f;
    public static final float K = 34.0f;
    public static final float L = 10.0f;
    public static final float M = 12.0f;
    public static final float N = 34.0f;
    public static final float O = 12.0f;
    public static final float P = 200.0f;
    public static final float Q = 30.0f;
    public static final float R = 16.0f;
    public static final float S = 10.0f;
    public static final float T = 12.0f;
    public static final long U = wn4.f(52);
    public static final float V = 8.0f;
    public static final float W = 220.0f;
    public static final float X = 34.0f;
    public static final float Y = 12.0f;

    public static final void a(a00 a00Var, o50 o50Var, si1 si1Var, ih1 ih1Var, int i2) {
        int i3;
        ih1 ih1Var2 = ih1Var;
        hy hyVar = g70.t;
        o50Var.getClass();
        si1Var.getClass();
        ih1Var2.e0(2024612905);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var2.f(a00Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var2.d(o50Var.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var2.f(si1Var) ? 256 : 128;
        }
        if (ih1Var2.U(i3 & 1, (i3 & 147) != 146)) {
            o50 o50Var2 = o50.q;
            d53 d53Var = d53.a;
            if (o50Var == o50Var2) {
                ih1Var2.d0(1017453854);
                r32.a((d52) uf2.x.getValue(), null, th4.k(a00Var.a(d53Var, hyVar), F), b80.b(0.45f, b80.d), ih1Var, 3120, 0);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
            } else {
                ih1Var2.d0(1017683161);
                g53 a2 = a00Var.a(d53Var, hyVar);
                Object P2 = ih1Var2.P();
                if (P2 == yb0.a) {
                    P2 = new cu0((byte) 25);
                    ih1Var2.m0(P2);
                }
                g53 C2 = n63.C(a2, (bg1) P2);
                i33 c2 = wz.c(g70.p, false);
                int hashCode = Long.hashCode(ih1Var2.T);
                to3 l2 = ih1Var2.l();
                g53 U2 = w70.U(ih1Var2, C2);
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
                lo4.d(c53.r, ih1Var2, U2);
                y50.e(o50Var, si1Var, null, 0, ih1Var2, (i3 >> 3) & 126);
                ih1Var2.q(true);
                ih1Var2.q(false);
            }
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new kb((byte) 8, i2, a00Var, o50Var, si1Var);
        }
    }

    public static final void b(a00 a00Var, yy1 yy1Var, ih1 ih1Var, int i2) {
        int i3;
        yy1Var.getClass();
        ih1Var.e0(412426934);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(a00Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.d(yy1Var.ordinal()) ? 32 : 16;
        }
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            float m2 = m(1400, ih1Var);
            hy hyVar = g70.r;
            d53 d53Var = d53.a;
            wz.a(b33.p(th4.k(ux5.z(a00Var.a(d53Var, hyVar), -H, (J * m2) + I), G), b80.b((1.0f - m2) * 0.8f, b80.d), q44.a), ih1Var, 0);
            boolean z2 = m2 > 0.6f;
            int ordinal = yy1Var.ordinal();
            if (ordinal == 1) {
                ih1Var.d0(1205314346);
                d(0, ih1Var, a00Var.a(d53Var, g70.w), z2);
                ih1Var.q(false);
            } else if (ordinal == 2) {
                ih1Var.d0(1205311783);
                h(0, ih1Var, a00Var.a(d53Var, g70.q), z2);
                ih1Var.q(false);
            } else if (ordinal != 3) {
                ih1Var.d0(1205316506);
                ih1Var.q(false);
            } else {
                ih1Var.d0(1205309123);
                e(0, ih1Var, a00Var.a(d53Var, g70.t), z2);
                ih1Var.q(false);
            }
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new tg(a00Var, yy1Var, i2, (byte) 6);
        }
    }

    public static final void c(String str, String str2, ab0 ab0Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2 = ih1Var;
        str.getClass();
        str2.getClass();
        ih1Var2.e0(-312119604);
        int i3 = i2 | (ih1Var2.f(str) ? 4 : 2) | (ih1Var2.f(str2) ? 32 : 16);
        if (ih1Var2.U(i3 & 1, (i3 & 147) != 146)) {
            ll1 a2 = ml1.a(ih1Var2);
            d53 d53Var = d53.a;
            g53 C2 = u42.C(b33.p(d7.g(th4.d(d53Var, 1.0f), q44.a(26.0f)), a2.a, e44.c), 20.0f);
            y80 a3 = w80.a(x92.b, g70.B, ih1Var2, 0);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C2);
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
            lo4.d(eb0Var, ih1Var2, a3);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U2);
            Object P2 = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P2 == g70Var) {
                P2 = ux5.x(Boolean.TRUE);
                ih1Var2.m0(P2);
            }
            w83 w83Var = (w83) P2;
            g53 o2 = b33.o(d7.g(th4.e(th4.d(d53Var, 1.0f), 180.0f), q44.a(16.0f)), o63.u(a, 0.0f, 0.0f, 14), null, 6);
            Object P3 = ih1Var2.P();
            if (P3 == g70Var) {
                P3 = new uc(w83Var, (byte) 14);
                ih1Var2.m0(P3);
            }
            g53 f2 = o2.f(new wd3((bg1) P3));
            Object P4 = ih1Var2.P();
            if (P4 == g70Var) {
                P4 = new cu0((byte) 29);
                ih1Var2.m0(P4);
            }
            g53 a4 = va4.a(f2, (bg1) P4);
            i33 c2 = wz.c(g70.p, false);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U3 = w70.U(ih1Var2, a4);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, c2);
            lo4.d(eb0Var2, ih1Var2, l3);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U3);
            t11 t11Var = hm0.a;
            Boolean bool = (Boolean) w83Var.getValue();
            bool.getClass();
            b33.a(t11Var.a(bool), d7.I(-670207216, new be4(ab0Var, (byte) 1), ih1Var2), ih1Var2, 56);
            ih1Var2.q(true);
            nv4.b(str, u42.G(d53Var, 0.0f, 16.0f, 0.0f, 0.0f, 13), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.c, 0L, 0L, qe1.w, null, 0L, null, 0L, null, 0, 16777211), ih1Var2, (i3 & 14) | 48, 0, 131068);
            nv4.b(str2, u42.G(d53Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), a2.b, 0L, 0L, null, 0L, 0, false, 0, 0, uo.f, ih1Var, ((i3 >> 3) & 14) | 48, 0, 131064);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new kl(str, str2, ab0Var, false, i2, (byte) 14);
        }
    }

    public static final void d(int i2, ih1 ih1Var, g53 g53Var, boolean z2) {
        ih1Var.e0(89845934);
        int i3 = (ih1Var.g(z2) ? 4 : 2) | i2 | (ih1Var.f(g53Var) ? 32 : 16);
        byte b2 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            e44.c(z2, u42.G(g53Var, 0.0f, 0.0f, 0.0f, R, 7), o41.c(null, 3), o41.d(null, 3), null, nx5.c, ih1Var, (i3 & 14) | 200064, 16);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new p7(z2, g53Var, i2, b2);
        }
    }

    public static final void e(int i2, ih1 ih1Var, g53 g53Var, boolean z2) {
        ih1Var.e0(-1010596202);
        byte b2 = 2;
        int i3 = (ih1Var.g(z2) ? 4 : 2) | i2 | (ih1Var.f(g53Var) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            t41 c2 = o41.c(null, 3);
            Object P2 = ih1Var.P();
            if (P2 == yb0.a) {
                P2 = new cu0((byte) 26);
                ih1Var.m0(P2);
            }
            e44.c(z2, g53Var, c2.a(o41.f((bg1) P2)), o41.d(null, 3), null, nx5.a, ih1Var, (i3 & 14) | 200064 | (i3 & 112), 16);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new p7(z2, g53Var, i2, b2);
        }
    }

    public static final void f(a00 a00Var, fb2 fb2Var, ih1 ih1Var, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        hy hyVar = g70.t;
        fb2Var.getClass();
        ih1Var.e0(-1604875391);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(a00Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.d(fb2Var.ordinal()) ? 32 : 16;
        }
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            boolean n2 = n(1800L, ih1Var);
            boolean z4 = fb2Var == fb2.o || (fb2Var == fb2.p && n2);
            boolean z5 = n2 && fb2Var != fb2.q;
            hy hyVar2 = g70.q;
            d53 d53Var = d53.a;
            g53 G2 = u42.G(th4.d(a00Var.a(d53Var, hyVar2), 1.0f), 0.0f, g, 0.0f, 0.0f, 13);
            i33 c2 = wz.c(g70.p, false);
            boolean z6 = z4;
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, G2);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z7 = ih1Var.S;
            sf2 sf2Var = gl2.g0;
            if (z7) {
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
            lo4.d(eb0Var4, ih1Var, U2);
            b00 b00Var = b00.a;
            if (z6) {
                ih1Var.d0(512224999);
            } else {
                ih1Var.d0(16522054);
                i(b00Var.a(d53Var, hyVar), ih1Var, 0);
            }
            ih1Var.q(false);
            if (z6) {
                ih1Var.d0(512265175);
                boolean z8 = z5;
                g53 E2 = u42.E(b33.p(th4.e(th4.m(b00Var.a(d53Var, hyVar), ((ey0) te.a(z5 ? i : h, or4.c0(0.72f, 300.0f, null, 4), "island", ih1Var, 432).getValue()).o), j), b80.b, q44.a), k, 0.0f, 2);
                u44 a2 = t44.a(x92.a, g70.z, ih1Var, 48);
                int hashCode2 = Long.hashCode(ih1Var.T);
                to3 l3 = ih1Var.l();
                g53 U3 = w70.U(ih1Var, E2);
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(sf2Var);
                } else {
                    ih1Var.p0();
                }
                lo4.d(eb0Var, ih1Var, a2);
                lo4.d(eb0Var2, ih1Var, l3);
                ru3.u(hashCode2, ih1Var, eb0Var3, ih1Var);
                lo4.d(eb0Var4, ih1Var, U3);
                if (z8) {
                    ih1Var.d0(-2010655496);
                    z3 = false;
                    wz.a(b33.p(th4.k(d53Var, l), e, q44.a(m)), ih1Var, 0);
                    z2 = true;
                    ik4.a(ih1Var, new wl2(1.0f, true));
                    l(0, ih1Var);
                    ih1Var.q(false);
                } else {
                    z3 = false;
                    z2 = true;
                    ih1Var.d0(-2010466179);
                    ih1Var.q(false);
                }
                ih1Var.q(z2);
                ih1Var.q(z3);
            } else {
                z2 = true;
                ih1Var.d0(512926343);
                ih1Var.q(false);
            }
            ih1Var.q(z2);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new tg(a00Var, fb2Var, i2, (byte) 5);
        }
    }

    public static final void g(a00 a00Var, boolean z2, ih1 ih1Var, int i2) {
        int i3;
        byte b2;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1328097173);
        if ((i2 & 6) == 0) {
            i3 = i2 | (ih1Var2.f(a00Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var2.g(z2) ? 32 : 16;
        }
        if (ih1Var2.U(i3 & 1, (i3 & 19) != 18)) {
            hy hyVar = g70.q;
            d53 d53Var = d53.a;
            g53 G2 = u42.G(a00Var.a(d53Var, hyVar), 0.0f, S, 0.0f, 0.0f, 13);
            boolean z3 = (i3 & 112) == 32;
            Object P2 = ih1Var2.P();
            if (z3 || P2 == yb0.a) {
                P2 = new gi((byte) 3, z2);
                ih1Var2.m0(P2);
            }
            g53 C2 = n63.C(G2, (bg1) P2);
            y80 a2 = w80.a(x92.b, g70.C, ih1Var2, 48);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C2);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, a2);
            lo4.d(c53.s, ih1Var2, l2);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U2);
            d52 i4 = uf2.i();
            long j2 = b80.d;
            r32.a(i4, null, th4.k(d53Var, T), j2, ih1Var2, 3504, 0);
            String format = f.format(DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.getDefault()));
            format.getClass();
            nv4.b(format, null, j2, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.k, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var, 384, 0, 131066);
            nv4.b("9:41", null, j2, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.a, 0L, U, qe1.w, null, 0L, null, 0L, null, 0, 16777209), ih1Var, 390, 0, 131066);
            ih1Var2 = ih1Var;
            wz.a(b33.p(th4.e(th4.m(u42.G(d53Var, 0.0f, V, 0.0f, 0.0f, 13), W), X), b, q44.a(Y)), ih1Var2, 0);
            b2 = 1;
            ih1Var2.q(true);
        } else {
            b2 = 1;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new r61(a00Var, z2, i2, b2);
        }
    }

    public static final void h(int i2, ih1 ih1Var, g53 g53Var, boolean z2) {
        ih1Var.e0(-1792914015);
        int i3 = (ih1Var.g(z2) ? 4 : 2) | i2 | (ih1Var.f(g53Var) ? 32 : 16);
        byte b2 = 3;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            Object P2 = ih1Var.P();
            if (P2 == yb0.a) {
                P2 = new cu0((byte) 27);
                ih1Var.m0(P2);
            }
            e44.c(z2, g53Var, o41.f((bg1) P2).a(o41.c(null, 3)), o41.d(null, 3), null, nx5.b, ih1Var, (i3 & 14) | 200064 | (i3 & 112), 16);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new p7(z2, g53Var, i2, b2);
        }
    }

    public static final void i(g53 g53Var, ih1 ih1Var, int i2) {
        byte b2;
        ih1 ih1Var2;
        ih1Var.e0(484553689);
        int i3 = i2 | (ih1Var.f(g53Var) ? 4 : 2);
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            g53 E2 = u42.E(th4.d(g53Var, 1.0f), n, 0.0f, 2);
            u44 a2 = t44.a(x92.a, g70.z, ih1Var, 48);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, E2);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, a2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U2);
            iw4 a3 = iw4.a(uo.k, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211);
            long j2 = b80.d;
            nv4.b("9:41", null, j2, 0L, 0L, null, 0L, 0, false, 0, 0, a3, ih1Var, 390, 0, 131066);
            ik4.a(ih1Var, new wl2(1.0f, true));
            d52 r2 = uf2.r();
            float f2 = r;
            d53 d53Var = d53.a;
            r32.a(r2, null, th4.k(d53Var, f2), j2, ih1Var, 3504, 0);
            ih1Var2 = ih1Var;
            b2 = 0;
            wz.a(b33.p(th4.l(u42.G(d53Var, s, 0.0f, 0.0f, 0.0f, 14), t, u), j2, q44.a(v)), ih1Var2, 0);
            ih1Var2.q(true);
        } else {
            b2 = 0;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new q61(g53Var, i2, b2);
        }
    }

    public static final void j(a00 a00Var, boolean z2, ih1 ih1Var, int i2) {
        byte b2;
        d53 d53Var;
        ih1 ih1Var2 = ih1Var;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        ih1Var2.e0(1555903463);
        int i3 = (i2 & 6) == 0 ? i2 | (ih1Var2.f(a00Var) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i3 |= ih1Var2.g(z2) ? 32 : 16;
        }
        if (ih1Var2.U(i3 & 1, (i3 & 19) != 18)) {
            hy hyVar = g70.q;
            d53 d53Var2 = d53.a;
            g53 d2 = th4.d(a00Var.a(d53Var2, hyVar), 1.0f);
            float f2 = n;
            g53 G2 = u42.G(d2, f2, g, f2, 0.0f, 8);
            u44 a2 = t44.a(x92.a, g70.z, ih1Var2, 48);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, G2);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z3 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z3) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var4, ih1Var2, a2);
            lo4.d(eb0Var3, ih1Var2, l2);
            ru3.u(hashCode, ih1Var2, eb0Var2, ih1Var2);
            lo4.d(eb0Var, ih1Var2, U2);
            b2 = 0;
            nv4.b("9:41", null, b80.d, 0L, 0L, null, 0L, 0, false, 0, 0, z2 ? uo.e : iw4.a(uo.k, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var, 390, 0, 131066);
            ih1Var2 = ih1Var;
            if (z2) {
                d53Var = d53Var2;
                ih1Var2.d0(663147487);
                ih1Var2.q(false);
            } else {
                ih1Var2.d0(662973546);
                for (int i4 = 0; i4 < 3; i4++) {
                    wz.a(b33.p(th4.k(u42.G(d53Var2, s, 0.0f, 0.0f, 0.0f, 14), o), b, q44.a), ih1Var2, 0);
                }
                d53Var = d53Var2;
                ih1Var2.q(false);
            }
            ik4.a(ih1Var2, new wl2(1.0f, true));
            if (z2) {
                ih1Var2.d0(663210076);
                kp kpVar = new kp((byte) 0);
                float f3 = p;
                u44 a3 = t44.a(new np(f3, true, kpVar), g70.A, ih1Var2, 54);
                int hashCode2 = Long.hashCode(ih1Var2.T);
                to3 l3 = ih1Var2.l();
                g53 U3 = w70.U(ih1Var2, d53Var);
                sb0.d.getClass();
                ih1Var2.g0();
                if (ih1Var2.S) {
                    ih1Var2.k(sf2Var);
                } else {
                    ih1Var2.p0();
                }
                lo4.d(eb0Var4, ih1Var2, a3);
                lo4.d(eb0Var3, ih1Var2, l3);
                ru3.u(hashCode2, ih1Var2, eb0Var2, ih1Var2);
                lo4.d(eb0Var, ih1Var2, U3);
                ih1Var2.d0(1464018355);
                int i5 = 0;
                while (i5 < 4) {
                    i5++;
                    wz.a(b33.p(th4.l(d53Var, f3, q * i5), b80.d, q44.a), ih1Var2, 0);
                }
                ge.n(ih1Var2, false, true, false);
            } else {
                ih1Var2.d0(663520479);
                ih1Var2.q(false);
            }
            d52 r2 = uf2.r();
            long j2 = b80.d;
            float f4 = s;
            r32.a(r2, null, th4.k(u42.G(d53Var, f4, 0.0f, 0.0f, 0.0f, 14), r), j2, ih1Var2, 3504, 0);
            wz.a(b33.p(th4.l(u42.G(d53Var, f4, 0.0f, 0.0f, 0.0f, 14), t, u), j2, q44.a(v)), ih1Var2, 0);
            ih1Var2.q(true);
        } else {
            b2 = 0;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new r61(a00Var, z2, i2, b2);
        }
    }

    public static final void k(a00 a00Var, boolean z2, ih1 ih1Var, int i2) {
        int i3;
        a00 a00Var2;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        hy hyVar = g70.p;
        hy hyVar2 = g70.u;
        ih1Var.e0(-1420532210);
        if ((i2 & 6) == 0) {
            i3 = i2 | (ih1Var.f(a00Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.g(z2) ? 32 : 16;
        }
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            float m2 = m(1600, ih1Var);
            d53 d53Var = d53.a;
            sf2 sf2Var = gl2.g0;
            if (z2) {
                ih1Var.d0(-762184649);
                boolean n2 = n(900L, ih1Var);
                g53 i4 = th4.i(a00Var.a(d53Var, hyVar2), dq1.r, dq1.s);
                Object P2 = ih1Var.P();
                if (P2 == yb0.a) {
                    P2 = new cu0((byte) 28);
                    ih1Var.m0(P2);
                }
                g53 C2 = n63.C(i4, (bg1) P2);
                i33 c2 = wz.c(hyVar, false);
                int hashCode = Long.hashCode(ih1Var.T);
                to3 l2 = ih1Var.l();
                g53 U2 = w70.U(ih1Var, C2);
                sb0.d.getClass();
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(sf2Var);
                } else {
                    ih1Var.p0();
                }
                lo4.d(eb0Var4, ih1Var, c2);
                lo4.d(eb0Var3, ih1Var, l2);
                lo4.d(eb0Var2, ih1Var, Integer.valueOf(hashCode));
                lo4.c(ih1Var);
                lo4.d(eb0Var, ih1Var, U2);
                dq1.a(n2 ? u85.p : u85.q, m2, ho4.d(2131755757, ih1Var), "", null, null, null, false, null, null, null, null, ih1Var, 12585984, 3952);
                ih1Var.q(true);
                ih1Var.q(false);
                a00Var2 = a00Var;
            } else {
                ih1Var.d0(-761424901);
                a00Var2 = a00Var;
                g53 C3 = u42.C(b33.p(th4.l(u42.G(a00Var2.a(d53Var, hyVar2), 0.0f, 0.0f, A, 0.0f, 11), B, C), b80.b(0.85f, b80.d), q44.a(D)), E);
                i33 c3 = wz.c(hyVar, false);
                int hashCode2 = Long.hashCode(ih1Var.T);
                to3 l3 = ih1Var.l();
                g53 U3 = w70.U(ih1Var, C3);
                sb0.d.getClass();
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(sf2Var);
                } else {
                    ih1Var.p0();
                }
                lo4.d(eb0Var4, ih1Var, c3);
                lo4.d(eb0Var3, ih1Var, l3);
                lo4.d(eb0Var2, ih1Var, Integer.valueOf(hashCode2));
                lo4.c(ih1Var);
                lo4.d(eb0Var, ih1Var, U3);
                wz.a(b33.p(th4.b(th4.d(b00.a.a(d53Var, g70.w), 1.0f), b33.x(m2, 0.0f, 1.0f)), c, q44.a), ih1Var, 0);
                ih1Var.q(true);
                ih1Var.q(false);
            }
        } else {
            a00Var2 = a00Var;
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new r61(a00Var2, z2, i2, (byte) 2);
        }
    }

    public static final void l(int i2, ih1 ih1Var) {
        ih1Var.e0(875121032);
        if (ih1Var.U(i2 & 1, i2 != 0)) {
            float m2 = m(700, ih1Var);
            u44 a2 = t44.a(new np(x, true, new kp((byte) 0)), g70.z, ih1Var, 54);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            d53 d53Var = d53.a;
            g53 U2 = w70.U(ih1Var, d53Var);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, a2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U2);
            ih1Var.d0(-451915059);
            for (int i3 = 0; i3 < 5; i3++) {
                float f2 = z;
                float f3 = y;
                wz.a(b33.p(th4.l(d53Var, w, (((((float) Math.sin(ru3.z(i3, 0.18f, m2, 6.2831855f))) * 0.5f) + 0.5f) * (f2 - f3)) + f3), d, q44.a), ih1Var, 0);
            }
            ih1Var.q(false);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new se0(i2, (byte) 20);
        }
    }

    public static final float m(int i2, ih1 ih1Var) {
        ih1Var.d0(-144276158);
        boolean z2 = true;
        if (((Boolean) ih1Var.j(zy3.a)).booleanValue()) {
            ih1Var.d0(1131301286);
        } else {
            ih1Var.d0(-1210432066);
            z2 = true ^ ((Boolean) ih1Var.j(hm0.a)).booleanValue();
        }
        ih1Var.q(false);
        if (z2) {
            ih1Var.q(false);
            return 0.5f;
        }
        float floatValue = ((Number) x07.a(x07.b("preview", ih1Var), 0.0f, 1.0f, or4.D(or4.m0(i2, 0, d21.a, 2), v04.p, 4), "loop", ih1Var, 29112).q.getValue()).floatValue();
        ih1Var.q(false);
        return floatValue;
    }

    public static final boolean n(long j2, ih1 ih1Var) {
        boolean z2 = true;
        if (((Boolean) ih1Var.j(zy3.a)).booleanValue()) {
            ih1Var.d0(-434067759);
        } else {
            ih1Var.d0(-568191181);
            z2 = true ^ ((Boolean) ih1Var.j(hm0.a)).booleanValue();
        }
        ih1Var.q(false);
        Boolean bool = Boolean.TRUE;
        Long valueOf = Long.valueOf(j2);
        Boolean valueOf2 = Boolean.valueOf(z2);
        boolean g2 = ih1Var.g(z2);
        Object P2 = ih1Var.P();
        if (g2 || P2 == yb0.a) {
            P2 = new s61(z2, j2, null);
            ih1Var.m0(P2);
        }
        return ((Boolean) or4.R(bool, 2400L, valueOf, valueOf2, (pg1) P2, ih1Var, 438).getValue()).booleanValue();
    }
}
