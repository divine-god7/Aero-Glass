package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class le0 {
    public static final ge0 a;

    static {
        t11 t11Var = bb.a;
        long j = b80.d;
        long j2 = b80.b;
        a = new ge0(j, j2, j2, b80.b(0.38f, j2), b80.b(0.38f, j2));
    }

    public static final void a(ge0 ge0Var, g53 g53Var, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        g53 g53Var2;
        ih1Var.e0(-527864079);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(ge0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            g53Var2 = g53Var;
            i2 |= ih1Var.f(g53Var2) ? 32 : 16;
        } else {
            g53Var2 = g53Var;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 256 : 128;
        }
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            gy gyVar = ie0.a;
            g53 c = ef6.c(u42.E(b33.p(q46.a(g53Var2, 3.0f, q44.a(4.0f), 0L, 0L, 28), ge0Var.a, e44.c).f(new u92()), 0.0f, ie0.d, 1), ef6.b(ih1Var), true);
            int i3 = (i2 << 3) & 7168;
            y80 a2 = w80.a(x92.b, g70.B, ih1Var, 0);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, c);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, a2);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ab0Var.e(z80.a, ih1Var, Integer.valueOf(((i3 >> 6) & 112) | 6));
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kb((byte) 3, i, ge0Var, g53Var, ab0Var);
        }
    }

    public static final void b(g53 g53Var, ge0 ge0Var, bg1 bg1Var, ih1 ih1Var, int i, int i2) {
        int i3;
        int i4;
        ih1Var.e0(-625529233);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else {
            i3 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (ih1Var.f(ge0Var) ? 32 : 16);
        }
        int i7 = i4 | (ih1Var.h(bg1Var) ? 256 : 128);
        if (ih1Var.U(i7 & 1, (i7 & 147) != 146)) {
            if (i5 != 0) {
                g53Var = d53.a;
            }
            if (i6 != 0) {
                ge0Var = a;
            }
            a(ge0Var, g53Var, d7.I(-250345048, new my2(bg1Var, ge0Var, (byte) 3), ih1Var), ih1Var, ((i7 << 3) & 112) | ((i7 >> 3) & 14) | 384);
        } else {
            ih1Var.X();
        }
        g53 g53Var2 = g53Var;
        ge0 ge0Var2 = ge0Var;
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new je0(g53Var2, ge0Var2, bg1Var, i, i2);
        }
    }

    public static final void c(String str, boolean z, ge0 ge0Var, g53 g53Var, qg1 qg1Var, zf1 zf1Var, ih1 ih1Var, int i) {
        int i2;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-2001167027);
        if ((i & 6) == 0) {
            i2 = (ih1Var2.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var2.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var2.f(ge0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var2.f(g53Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var2.h(qg1Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ih1Var2.h(zf1Var) ? 131072 : 65536;
        }
        int i3 = i2;
        if (ih1Var2.U(i3 & 1, (74899 & i3) != 74898)) {
            gy gyVar = ie0.a;
            float f = ie0.c;
            np npVar = new np(f, true, new kp((byte) 0));
            boolean z2 = ((i3 & 112) == 32) | ((458752 & i3) == 131072);
            Object P = ih1Var2.P();
            if (z2 || P == yb0.a) {
                P = new ke0(z, zf1Var, (byte) 0);
                ih1Var2.m0(P);
            }
            g53 E = u42.E(th4.d(e44.p(g53Var, z, str, null, (zf1) P, 12), 1.0f).f(new sh4(112.0f, 48.0f, 280.0f, 48.0f, true)), f, 0.0f, 2);
            u44 a2 = t44.a(npVar, gyVar, ih1Var2, 54);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, E);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z3 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z3) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            if (qg1Var == null) {
                ih1Var2.d0(-1597947094);
                ih1Var2.q(false);
            } else {
                ih1Var2.d0(-1597947093);
                float f2 = ie0.e;
                g53 j = th4.j(d53.a, f2, 0.0f, f2, f2, 2);
                i33 c = wz.c(g70.p, false);
                int hashCode2 = Long.hashCode(ih1Var2.T);
                to3 l2 = ih1Var2.l();
                g53 U2 = w70.U(ih1Var2, j);
                ih1Var2.g0();
                if (ih1Var2.S) {
                    ih1Var2.k(sf2Var);
                } else {
                    ih1Var2.p0();
                }
                lo4.d(eb0Var, ih1Var2, c);
                lo4.d(eb0Var2, ih1Var2, l2);
                ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
                lo4.d(eb0Var4, ih1Var2, U2);
                qg1Var.e(new b80(z ? ge0Var.c : ge0Var.e), ih1Var2, 0);
                ih1Var2.q(true);
                ih1Var2.q(false);
            }
            long j2 = z ? ge0Var.b : ge0Var.d;
            e44.f(str, new wl2(1.0f, true), new iw4(j2, ie0.h, ie0.i, null, ie0.k, ie0.b, ie0.j, 16613240), 0, false, 1, 0, null, ih1Var2, (i3 & 14) | 1572864, 952);
            ih1Var2 = ih1Var2;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new rm(str, z, ge0Var, g53Var, qg1Var, zf1Var, i);
        }
    }
}
