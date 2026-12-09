package defpackage;

import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ik {
    public static final long a = x92.c(4294111991L);
    public static final long b = x92.c(4280032286L);
    public static final long c = x92.c(4294440954L);
    public static final long d = x92.c(4281545525L);
    public static final float e = 0.5f;
    public static final long f;
    public static final long g;
    public static final float h;
    public static final float i;
    public static final float j;
    public static final float k;
    public static final float l;
    public static final long m;
    public static final float n;
    public static final float o;
    public static final long p;
    public static final long q;
    public static final long r;
    public static final long s;
    public static final float t;
    public static final float u;
    public static final float v;

    static {
        long j2 = b80.b;
        f = b80.b(0.22f, j2);
        g = b80.b(0.8f, j2);
        h = 44.0f;
        i = 16.0f;
        j = 44.0f;
        k = 20.0f;
        l = 4.0f;
        m = b80.b(0.12f, j2);
        n = 54.0f;
        o = 1.0f;
        p = x92.c(4294638332L);
        q = x92.c(4278913803L);
        r = x92.c(4293059558L);
        s = x92.c(4280427299L);
        t = 10.0f;
        u = 1.0f;
        v = 27.5f;
    }

    public static final void a(final String str, final boolean z, final zf1 zf1Var, final g53 g53Var, final boolean z2, final ab0 ab0Var, ih1 ih1Var, final int i2) {
        str.getClass();
        ih1Var.e0(-300419395);
        int i3 = (ih1Var.f(str) ? 4 : 2) | i2 | (ih1Var.g(z) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.f(g53Var) ? 2048 : 1024;
        }
        int i4 = i3 | (ih1Var.g(z2) ? 16384 : 8192);
        if (ih1Var.U(i4 & 1, (74899 & i4) != 74898)) {
            ih1Var.Z();
            if ((i2 & 1) != 0 && !ih1Var.B()) {
                ih1Var.X();
            }
            ih1Var.r();
            float H = x92.H(((o80) ih1Var.j(p80.a)).n);
            ri1 ri1Var = ri1.q;
            final boolean z3 = ((H > 0.5f ? 1 : (H == 0.5f ? 0 : -1)) < 0 ? ri1Var : ri1.p) == ri1Var;
            final long j2 = z3 ? b80.b : a;
            b33.b(new yw3[]{vd0.a.a(new b80(z3 ? b80.d : b80.b)), vl1.a.a(new b80(z3 ? b : b80.d))}, d7.I(1690049405, new pg1() { // from class: fk
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ih1 ih1Var2 = (ih1) obj;
                    int intValue = ((Integer) obj2).intValue();
                    byte b2 = 1;
                    if (ih1Var2.U(intValue & 1, (intValue & 3) != 2)) {
                        g53 f2 = g53.this.f(th4.c);
                        g22 g22Var = e44.c;
                        long j3 = j2;
                        g53 p2 = b33.p(f2, j3, g22Var);
                        hy hyVar = g70.p;
                        i33 c2 = wz.c(hyVar, false);
                        int hashCode = Long.hashCode(ih1Var2.T);
                        to3 l2 = ih1Var2.l();
                        g53 U = w70.U(ih1Var2, p2);
                        sb0.d.getClass();
                        ih1Var2.g0();
                        boolean z4 = ih1Var2.S;
                        sf2 sf2Var = gl2.g0;
                        if (z4) {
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
                        ab0Var.f(ih1Var2, 0);
                        d53 d53Var = d53.a;
                        g53 d2 = th4.d(d53Var, 1.0f);
                        WeakHashMap weakHashMap = lf5.w;
                        wz.a(b33.p(o35.b0(d2, wn4.c(ih1Var2).f), j3, g22Var), ih1Var2, 0);
                        t41 c3 = o41.c(null, 3);
                        u51 d3 = o41.d(null, 3);
                        boolean z5 = z3;
                        e44.c(z2, null, c3, d3, null, d7.I(-393766565, new yi(b2, z5), ih1Var2), ih1Var2, 200064, 18);
                        g53 e2 = th4.e(or4.e0(th4.d(d53Var, 1.0f)), ik.h);
                        i33 c4 = wz.c(hyVar, false);
                        int hashCode2 = Long.hashCode(ih1Var2.T);
                        to3 l3 = ih1Var2.l();
                        g53 U2 = w70.U(ih1Var2, e2);
                        ih1Var2.g0();
                        if (ih1Var2.S) {
                            ih1Var2.k(sf2Var);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(eb0Var, ih1Var2, c4);
                        lo4.d(eb0Var2, ih1Var2, l3);
                        ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
                        lo4.d(eb0Var4, ih1Var2, U2);
                        zf1 zf1Var2 = zf1Var;
                        b00 b00Var = b00.a;
                        if (zf1Var2 == null) {
                            ih1Var2.d0(-60835659);
                            ih1Var2.q(false);
                        } else {
                            ih1Var2.d0(-60835658);
                            ik.c(0, zf1Var2, ih1Var2, u42.G(b00Var.a(d53Var, g70.s), ik.i, 0.0f, 0.0f, 0.0f, 14), z5);
                            ih1Var2.q(false);
                        }
                        e44.c(z, b00Var.a(d53Var, g70.t), o41.c(null, 3), o41.d(null, 3), null, d7.I(1900578776, new op4(str, (byte) 1), ih1Var2), ih1Var2, 200064, 16);
                        ih1Var2.q(true);
                        ih1Var2.q(true);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 48);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: gk
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ik.a(str, z, zf1Var, g53Var, z2, ab0Var, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void b(String str, g53 g53Var, ih1 ih1Var, int i2) {
        g53 g53Var2;
        str.getClass();
        ih1Var.e0(1252938074);
        int i3 = i2 | (ih1Var.f(str) ? 4 : 2) | 48;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            iw4 a2 = iw4.a(uo.a, 0L, 0L, qe1.w, null, 0L, null, 0L, null, 0, 16777211);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new w5((byte) 18);
                ih1Var.m0(P);
            }
            d53 d53Var = d53.a;
            g53 b2 = va4.b(d53Var, false, (bg1) P);
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new ek((byte) 0);
                ih1Var.m0(P2);
            }
            nv4.b(str, u42.z(b2, (qg1) P2), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, a2, ih1Var, i3 & 14, 0, 131068);
            g53Var2 = d53Var;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new kk3(str, g53Var2, i2, (byte) 7);
        }
    }

    public static final void c(int i2, zf1 zf1Var, ih1 ih1Var, g53 g53Var, boolean z) {
        zf1 zf1Var2;
        ih1 ih1Var2;
        ih1Var.e0(-1144275388);
        int i3 = (ih1Var.g(z) ? 4 : 2) | i2 | (ih1Var.h(zf1Var) ? 32 : 16) | (ih1Var.f(g53Var) ? 256 : 128);
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            String d2 = ho4.d(2131755140, ih1Var);
            g53 k2 = th4.k(g53Var, j);
            p44 p44Var = q44.a;
            long j2 = m;
            g53 p2 = e44.p(zo6.a(b33.p(q46.a(k2, l, p44Var, j2, j2, 4), z ? d : c, p44Var), e, z ? g : f, p44Var), false, null, new t34(0), zf1Var, 11);
            zf1Var2 = zf1Var;
            boolean f2 = ih1Var.f(d2);
            Object P = ih1Var.P();
            if (f2 || P == yb0.a) {
                P = new ti(d2, (byte) 2);
                ih1Var.m0(P);
            }
            g53 b2 = va4.b(p2, false, (bg1) P);
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, b2);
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
            r32.a((d52) uf2.k.getValue(), null, th4.k(d53.a, k), 0L, ih1Var2, 432, 8);
            ih1Var2.q(true);
        } else {
            zf1Var2 = zf1Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new dk(i2, zf1Var2, g53Var, z);
        }
    }
}
