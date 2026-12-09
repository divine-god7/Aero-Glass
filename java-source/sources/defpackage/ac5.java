package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ac5 {
    public static final List a = w70.R(new i35(uf2.i(), 2131756025, 2131756026), new i35(uf2.n(), 2131756023, 2131756024), new i35(uf2.m(), 2131756021, 2131756022));
    public static final float b = 66.0f;
    public static final float c = 82.0f;
    public static final float d = 19.0f;
    public static final float e = 44.0f;
    public static final float f = 40.0f;
    public static final float g = 26.0f;
    public static final float h = 48.0f;
    public static final float i = 30.0f;
    public static final float j = 9.5f;
    public static final float k = 17.0f;
    public static final long l = x92.c(4280032286L);
    public static final long m = x92.c(4294111991L);
    public static final long n = x92.c(4281084974L);
    public static final float o = 38.0f;
    public static final float p = 54.0f;

    public static final void a(d52 d52Var, int i2, int i3, long j2, ih1 ih1Var, int i4) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1910398346);
        int i5 = i4 | (ih1Var2.f(d52Var) ? 4 : 2) | (ih1Var2.d(i2) ? 32 : 16) | (ih1Var2.d(i3) ? 256 : 128) | (ih1Var2.e(j2) ? 2048 : 1024);
        if (ih1Var2.U(i5 & 1, (i5 & 1171) != 1170)) {
            u44 a2 = t44.a(new np(j, true, new kp((byte) 0)), g70.y, ih1Var2, 6);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            d53 d53Var = d53.a;
            g53 U = w70.U(ih1Var2, d53Var);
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
            lo4.d(eb0Var, ih1Var2, a2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            r32.a(d52Var, null, th4.k(d53Var, i), j2, ih1Var2, (i5 & 7168) | (i5 & 14) | 432, 0);
            y80 a3 = w80.a(x92.b, g70.B, ih1Var2, 0);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, d53Var);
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
            nv4.b(ho4.d(i2, ih1Var2), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, 0, 0, 131070);
            nv4.b(ho4.d(i3, ih1Var), null, b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.f, ih1Var, 0, 0, 131066);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new hz4(d52Var, i2, i3, j2, i4);
        }
    }

    public static final void b(final si1 si1Var, final zf1 zf1Var, g53 g53Var, final z8 z8Var, yf yfVar, ih1 ih1Var, int i2) {
        int i3;
        zf1Var.getClass();
        ih1Var.e0(-444989990);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(si1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.f(g53Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? ih1Var.f(z8Var) : ih1Var.h(z8Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 16384 : 8192;
        }
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            float H = x92.H(((o80) ih1Var.j(p80.a)).n);
            ri1 ri1Var = ri1.q;
            final boolean z = ((H > 0.5f ? 1 : (H == 0.5f ? 0 : -1)) < 0 ? ri1Var : ri1.p) == ri1Var;
            final long b2 = tw4.b(z, ih1Var);
            g53 V = kp0.V(g53Var.f(th4.c), "whatsNew");
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, V);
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
            b33.d(yfVar, null, ih1Var, (i3 >> 12) & 14);
            final pf4 M = ux5.M(new vn1(rm1.i(0, 1, ih1Var)));
            b33.a(vd0.a.a(new b80(z ? b80.d : b80.b)), d7.I(428393120, new pg1() { // from class: zb5
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    eb0 eb0Var;
                    fy fyVar;
                    long j2;
                    boolean z2;
                    ih1 ih1Var2 = (ih1) obj;
                    int intValue = ((Integer) obj2).intValue();
                    float f2 = ac5.d;
                    float f3 = ac5.c;
                    if (ih1Var2.U(intValue & 1, (intValue & 3) != 2)) {
                        c81 c81Var = th4.c;
                        g53 e0 = or4.e0(c81Var);
                        pf4 pf4Var = pf4.this;
                        g53 g2 = d7.g(e0, pf4Var);
                        boolean z3 = z;
                        g53 p2 = b33.p(g2, z3 ? ac5.l : b80.d, pf4Var);
                        i33 c3 = wz.c(g70.p, false);
                        int hashCode2 = Long.hashCode(ih1Var2.T);
                        to3 l3 = ih1Var2.l();
                        g53 U2 = w70.U(ih1Var2, p2);
                        sb0.d.getClass();
                        ih1Var2.g0();
                        boolean z4 = ih1Var2.S;
                        sf2 sf2Var = gl2.g0;
                        if (z4) {
                            ih1Var2.k(sf2Var);
                        } else {
                            ih1Var2.p0();
                        }
                        eb0 eb0Var2 = c53.t;
                        lo4.d(eb0Var2, ih1Var2, c3);
                        eb0 eb0Var3 = c53.s;
                        lo4.d(eb0Var3, ih1Var2, l3);
                        Integer valueOf = Integer.valueOf(hashCode2);
                        eb0 eb0Var4 = c53.u;
                        lo4.d(eb0Var4, ih1Var2, valueOf);
                        lo4.c(ih1Var2);
                        eb0 eb0Var5 = c53.r;
                        lo4.d(eb0Var5, ih1Var2, U2);
                        g53 K = or4.K(c81Var);
                        lp lpVar = x92.b;
                        fy fyVar2 = g70.B;
                        y80 a2 = w80.a(lpVar, fyVar2, ih1Var2, 0);
                        int hashCode3 = Long.hashCode(ih1Var2.T);
                        to3 l4 = ih1Var2.l();
                        g53 U3 = w70.U(ih1Var2, K);
                        ih1Var2.g0();
                        if (ih1Var2.S) {
                            ih1Var2.k(sf2Var);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(eb0Var2, ih1Var2, a2);
                        lo4.d(eb0Var3, ih1Var2, l4);
                        ru3.u(hashCode3, ih1Var2, eb0Var4, ih1Var2);
                        lo4.d(eb0Var5, ih1Var2, U3);
                        g53 c4 = ef6.c(th4.d(new wl2(1.0f, true), 1.0f), ef6.b(ih1Var2), true);
                        y80 a3 = w80.a(lpVar, g70.C, ih1Var2, 48);
                        int hashCode4 = Long.hashCode(ih1Var2.T);
                        to3 l5 = ih1Var2.l();
                        g53 U4 = w70.U(ih1Var2, c4);
                        ih1Var2.g0();
                        if (ih1Var2.S) {
                            ih1Var2.k(sf2Var);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(eb0Var2, ih1Var2, a3);
                        lo4.d(eb0Var3, ih1Var2, l5);
                        ru3.u(hashCode4, ih1Var2, eb0Var4, ih1Var2);
                        lo4.d(eb0Var5, ih1Var2, U4);
                        float f4 = ac5.b;
                        d53 d53Var = d53.a;
                        ik4.a(ih1Var2, th4.e(d53Var, f4));
                        z8 z8Var2 = z8Var;
                        long j3 = b2;
                        if (z8Var2 != null) {
                            ih1Var2.d0(-1902053056);
                            fyVar = fyVar2;
                            eb0Var = eb0Var5;
                            o35.e(z8Var2, d7.g(th4.k(d53Var, f3), ux5.M(new vn1(f2))), null, 0.0f, null, ih1Var2, 48, 248);
                            ih1Var2.q(false);
                            j2 = j3;
                            z2 = true;
                        } else {
                            eb0Var = eb0Var5;
                            fyVar = fyVar2;
                            ih1Var2.d0(-1901733229);
                            g53 p3 = b33.p(th4.k(d53Var, f3), z3 ? ac5.n : ac5.m, ux5.M(new vn1(f2)));
                            i33 c5 = wz.c(g70.t, false);
                            int hashCode5 = Long.hashCode(ih1Var2.T);
                            to3 l6 = ih1Var2.l();
                            g53 U5 = w70.U(ih1Var2, p3);
                            ih1Var2.g0();
                            if (ih1Var2.S) {
                                ih1Var2.k(sf2Var);
                            } else {
                                ih1Var2.p0();
                            }
                            lo4.d(eb0Var2, ih1Var2, c5);
                            lo4.d(eb0Var3, ih1Var2, l6);
                            ru3.u(hashCode5, ih1Var2, eb0Var4, ih1Var2);
                            lo4.d(eb0Var, ih1Var2, U5);
                            r32.a(uf2.n(), null, th4.k(d53Var, ac5.e), j3, ih1Var2, 432, 0);
                            j2 = j3;
                            z2 = true;
                            ih1Var2.q(true);
                            ih1Var2.q(false);
                        }
                        String d2 = ho4.d(2131756049, ih1Var2);
                        iw4 a4 = iw4.a(uo.c, 0L, 0L, qe1.w, null, 0L, null, 0L, null, 0, 16777211);
                        float f5 = ac5.f;
                        float f6 = ac5.o;
                        g53 G = u42.G(d53Var, f6, f5, f6, 0.0f, 8);
                        Object P = ih1Var2.P();
                        if (P == yb0.a) {
                            P = new gv4((byte) 27);
                            ih1Var2.m0(P);
                        }
                        eb0 eb0Var6 = eb0Var;
                        nv4.b(d2, va4.b(G, false, (bg1) P), 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, a4, ih1Var2, 0, 0, 130044);
                        g53 d3 = th4.d(d53Var, 1.0f);
                        float f7 = ac5.h;
                        float f8 = ac5.g;
                        g53 F = u42.F(d3, f7, f8, f6, f8);
                        y80 a5 = w80.a(new np(ac5.k, true, new kp((byte) 0)), fyVar, ih1Var2, 6);
                        int hashCode6 = Long.hashCode(ih1Var2.T);
                        to3 l7 = ih1Var2.l();
                        g53 U6 = w70.U(ih1Var2, F);
                        ih1Var2.g0();
                        if (ih1Var2.S) {
                            ih1Var2.k(sf2Var);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(eb0Var2, ih1Var2, a5);
                        lo4.d(eb0Var3, ih1Var2, l7);
                        ru3.u(hashCode6, ih1Var2, eb0Var4, ih1Var2);
                        lo4.d(eb0Var6, ih1Var2, U6);
                        ih1Var2.d0(-1326767441);
                        for (i35 i35Var : ac5.a) {
                            ac5.a((d52) i35Var.o, ((Number) i35Var.p).intValue(), ((Number) i35Var.q).intValue(), j2, ih1Var2, 0);
                        }
                        ge.n(ih1Var2, false, true, true);
                        float f9 = ac5.o;
                        hj1.a(zf1Var, si1Var, th4.e(th4.d(u42.G(u42.E(d53Var, f9, 0.0f, 2), 0.0f, 0.0f, 0.0f, f9, 7), 1.0f), ac5.p), false, vi1.p, wi1.Large, null, hz5.a, ih1Var2, 12804480, 72);
                        ih1Var2.q(true);
                        ih1Var2.q(true);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 56);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ya0(si1Var, zf1Var, g53Var, z8Var, yfVar, i2, (byte) 9);
        }
    }

    public static final void c(si1 si1Var, zf1 zf1Var, g53 g53Var, yf yfVar, ih1 ih1Var, int i2) {
        int i3;
        g53 g53Var2;
        Object k24Var;
        zf1Var.getClass();
        ih1Var.e0(443187921);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(si1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 2048 : 1024;
        }
        int i5 = i4;
        if (ih1Var.U(i5 & 1, (i5 & 1171) != 1170)) {
            Context context = (Context) ih1Var.j(e7.b);
            int d0 = ((tu0) ih1Var.j(qc0.h)).d0(c);
            boolean f2 = ih1Var.f(context) | ih1Var.d(d0);
            Object P = ih1Var.P();
            if (f2 || P == yb0.a) {
                f44 f44Var = xf3.a;
                context.getClass();
                try {
                    Drawable applicationIcon = context.getPackageManager().getApplicationIcon(context.getApplicationInfo());
                    applicationIcon.getClass();
                    k24Var = new z8(su6.a(applicationIcon, d0, d0));
                } catch (Throwable th) {
                    k24Var = new k24(th);
                }
                if (k24Var instanceof k24) {
                    k24Var = null;
                }
                P = (z8) k24Var;
                ih1Var.m0(P);
            }
            int i6 = (i5 & 1022) | ((i5 << 3) & 57344);
            g53Var2 = d53.a;
            b(si1Var, zf1Var, g53Var2, (z8) P, yfVar, ih1Var, i6);
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new xa0(si1Var, zf1Var, g53Var2, yfVar, i2, (byte) 7);
        }
    }
}
