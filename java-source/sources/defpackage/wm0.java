package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class wm0 {
    public static final long a = x92.c(4280032286L);
    public static final List b = w70.R(Float.valueOf(0.0f), Float.valueOf(60.0f), Float.valueOf(120.0f), Float.valueOf(180.0f), Float.valueOf(240.0f), Float.valueOf(300.0f), Float.valueOf(360.0f));

    public static final void a(String str, boolean z, g53 g53Var, ih1 ih1Var, int i) {
        ih1 ih1Var2;
        ih1Var.e0(1865589652);
        int i2 = i | (ih1Var.f(str) ? 4 : 2) | (ih1Var.g(z) ? 32 : 16);
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            long j = ((b80) ih1Var.j(vd0.a)).a;
            g53 E = u42.E(b33.p(d7.g(th4.n(th4.e(g53Var, 28.0f), 64.0f, 0.0f, 2), q44.a), z ? b80.b(0.16f, j) : b80.k, e44.c), 12.0f, 0.0f, 2);
            i33 c = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, E);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            iw4 iw4Var = z ? uo.i : uo.h;
            if (!z) {
                j = b80.b(0.7f, j);
            }
            nv4.b(str, null, j, 0L, 0L, null, 0L, 0, false, 1, 0, iw4Var, ih1Var, i2 & 14, 24576, 114682);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new dk((Object) str, z, g53Var, i, (byte) 3);
        }
    }

    public static final void b(final float f, final bs2 bs2Var, final long j, final String str, final bg1 bg1Var, final g53 g53Var, ih1 ih1Var, final int i) {
        ih1Var.e0(-1527225484);
        int i2 = i | (ih1Var.c(f) ? 4 : 2) | (ih1Var.f(bs2Var) ? 32 : 16) | (ih1Var.e(j) ? 256 : 128) | (ih1Var.f(str) ? 2048 : 1024) | (ih1Var.h(bg1Var) ? 16384 : 8192);
        if (ih1Var.U(i2 & 1, (74899 & i2) != 74898)) {
            final w83 F = ux5.F(bg1Var, ih1Var);
            final ts2 c = ss2.c(ih1Var);
            g53 e = th4.e(u42.E(th4.d(g53Var, 1.0f), 29.0f, 0.0f, 2), 33.0f);
            boolean z = (i2 & 7168) == 2048;
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new ti(str, (byte) 13);
                ih1Var.m0(P);
            }
            ux5.a(va4.b(e, false, (bg1) P), null, d7.I(-1745612322, new qg1() { // from class: mm0
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    e00 e00Var = (e00) obj;
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    e00Var.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= ih1Var2.f(e00Var) ? 4 : 2;
                    }
                    boolean U = ih1Var2.U(intValue & 1, (intValue & 19) != 18);
                    t45 t45Var = t45.a;
                    if (!U) {
                        ih1Var2.X();
                        return t45Var;
                    }
                    float h = od0.h(e00Var.b);
                    final float D = ((tu0) ih1Var2.j(qc0.h)).D(32.0f);
                    float f2 = h - D;
                    final float f3 = f2 < 1.0f ? 1.0f : f2;
                    boolean c2 = ih1Var2.c(D) | ih1Var2.c(f3);
                    Object P2 = ih1Var2.P();
                    g70 g70Var = yb0.a;
                    if (c2 || P2 == g70Var) {
                        P2 = new pm0(D, f3, (byte) 0);
                        ih1Var2.m0(P2);
                    }
                    bg1 bg1Var2 = (bg1) P2;
                    g53 g = d7.g(th4.c, q44.a);
                    final bs2 bs2Var2 = bs2.this;
                    g53 o = b33.o(g, bs2Var2, null, 6);
                    lm4 lm4Var = ss2.a;
                    o.getClass();
                    final ts2 ts2Var = c;
                    g53 a2 = tq4.a(o, ts2Var, new qs2(ts2Var, (byte) 0));
                    w83 w83Var = F;
                    boolean f4 = ih1Var2.f(w83Var) | ih1Var2.f(bg1Var2);
                    Object P3 = ih1Var2.P();
                    if (f4 || P3 == g70Var) {
                        P3 = new tm0(bg1Var2, w83Var, (byte) 0);
                        ih1Var2.m0(P3);
                    }
                    g53 a3 = tq4.a(a2, t45Var, (PointerInputEventHandler) P3);
                    boolean f5 = ih1Var2.f(w83Var) | ih1Var2.f(bg1Var2);
                    Object P4 = ih1Var2.P();
                    if (f5 || P4 == g70Var) {
                        P4 = new tm0(bg1Var2, w83Var, (byte) 1);
                        ih1Var2.m0(P4);
                    }
                    wz.a(tq4.a(a3, t45Var, (PointerInputEventHandler) P4), ih1Var2, 0);
                    g53 d = e00Var.d(d53.a);
                    boolean f6 = ih1Var2.f(ts2Var);
                    final float f7 = f;
                    boolean c3 = f6 | ih1Var2.c(f7) | ih1Var2.c(f3) | ih1Var2.c(D);
                    final long j2 = j;
                    boolean e2 = ih1Var2.e(j2) | c3 | ih1Var2.f(bs2Var2);
                    Object P5 = ih1Var2.P();
                    if (e2 || P5 == g70Var) {
                        bg1 bg1Var3 = new bg1() { // from class: qm0
                            @Override // defpackage.bg1
                            public final Object k(Object obj4) {
                                h01 h01Var = (h01) obj4;
                                h01Var.getClass();
                                final float D2 = h01Var.D(3.0f);
                                float f8 = (D / 2.0f) + (f7 * f3);
                                float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) / 2.0f;
                                final long j3 = j2;
                                ss2.a(h01Var, ts2.this, (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(r2) << 32) | (Float.floatToRawIntBits(r2) & 4294967295L), true, new rg1() { // from class: rm0
                                    @Override // defpackage.rg1
                                    public final Object n(Object obj5, Object obj6, Object obj7, Object obj8) {
                                        h01 h01Var2 = (h01) obj5;
                                        qc3 qc3Var = (qc3) obj6;
                                        rh4 rh4Var = (rh4) obj7;
                                        float floatValue = ((Float) obj8).floatValue();
                                        h01Var2.getClass();
                                        float intBitsToFloat2 = (Float.intBitsToFloat((int) (rh4Var.a >> 32)) / 2.0f) + Float.intBitsToFloat((int) (qc3Var.a >> 32));
                                        float intBitsToFloat3 = Float.intBitsToFloat((int) (qc3Var.a & 4294967295L));
                                        long j4 = rh4Var.a;
                                        float intBitsToFloat4 = (Float.intBitsToFloat((int) (j4 & 4294967295L)) / 2.0f) + intBitsToFloat3;
                                        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L);
                                        h01.a0(h01Var2, b80.b(floatValue, b80.d), rh4.b(j4) / 2.0f, floatToRawIntBits, 0.0f, null, 120);
                                        h01.a0(h01Var2, b80.b(floatValue, j3), (rh4.b(j4) / 2.0f) - D2, floatToRawIntBits, 0.0f, null, 120);
                                        return t45.a;
                                    }
                                }, new w(bs2Var2, (byte) 19));
                                return t45.a;
                            }
                        };
                        ih1Var2.m0(bg1Var3);
                        P5 = bg1Var3;
                    }
                    n63.b(d, (bg1) P5, ih1Var2, 0);
                    return t45Var;
                }
            }, ih1Var), ih1Var, 3072, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1(f, bs2Var, j, str, bg1Var, g53Var, i) { // from class: nm0
                public final /* synthetic */ float o;
                public final /* synthetic */ bs2 p;
                public final /* synthetic */ long q;
                public final /* synthetic */ String r;
                public final /* synthetic */ bg1 s;
                public final /* synthetic */ g53 t;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(196609);
                    wm0.b(this.o, this.p, this.q, this.r, this.s, this.t, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final void c(final j12 j12Var, s32 s32Var, si1 si1Var, final bg1 bg1Var, bg1 bg1Var2, final bg1 bg1Var3, zf1 zf1Var, g53 g53Var, yf yfVar, Integer num, final zf1 zf1Var2, ih1 ih1Var, int i) {
        int i2;
        bg1 bg1Var4;
        Integer num2;
        g53 g53Var2;
        ih1 ih1Var2 = ih1Var;
        j12Var.getClass();
        s32Var.getClass();
        bg1Var.getClass();
        bg1Var2.getClass();
        bg1Var3.getClass();
        zf1Var.getClass();
        ih1Var2.e0(413740032);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ih1Var2.f(j12Var) : ih1Var2.h(j12Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var2.f(s32Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var2.f(si1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var2.h(bg1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            bg1Var4 = bg1Var2;
            i2 |= ih1Var2.h(bg1Var4) ? 16384 : 8192;
        } else {
            bg1Var4 = bg1Var2;
        }
        if ((196608 & i) == 0) {
            i2 |= ih1Var2.h(bg1Var3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= ih1Var2.h(zf1Var) ? 1048576 : 524288;
        }
        int i3 = i2 | 12582912;
        if ((100663296 & i) == 0) {
            i3 |= (134217728 & i) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            num2 = num;
            i3 |= ih1Var2.f(num2) ? 536870912 : 268435456;
        } else {
            num2 = num;
        }
        int i4 = i3;
        if (ih1Var2.U(i4 & 1, ((i4 & 306783379) == 306783378 && ((ih1Var2.h(zf1Var2) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            final n32 n32Var = j12Var.t;
            Integer num3 = j12Var.v;
            int intValue = num3 != null ? num3.intValue() : s32Var.h().h;
            c81 c81Var = th4.c;
            boolean z = (i4 & 3670016) == 1048576;
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (z || P == g70Var) {
                P = new om(zf1Var, (byte) 2);
                ih1Var2.m0(P);
            }
            t45 t45Var = t45.a;
            g53 a2 = tq4.a(c81Var, t45Var, (PointerInputEventHandler) P);
            final int i5 = intValue;
            i33 c = wz.c(g70.w, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, a2);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, c);
            lo4.d(c53.s, ih1Var2, l);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            String d = ho4.d(2131755396, ih1Var2);
            d53 d53Var = d53.a;
            g53 V = kp0.V(d53Var, "customize");
            Object P2 = ih1Var2.P();
            if (P2 == g70Var) {
                P2 = fj.g;
                ih1Var2.m0(P2);
            }
            final Integer num4 = num2;
            final bg1 bg1Var5 = bg1Var4;
            rm1.d(si1Var, tq4.a(V, t45Var, (PointerInputEventHandler) P2), d, null, null, false, null, yfVar, null, d7.I(1300296879, new qg1() { // from class: im0
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    n32 n32Var2;
                    n32 n32Var3;
                    int i6;
                    ih1 ih1Var3 = (ih1) obj2;
                    int intValue2 = ((Integer) obj3).intValue();
                    ((z80) obj).getClass();
                    if (ih1Var3.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                        d53 d53Var2 = d53.a;
                        g53 E = u42.E(th4.d(d53Var2, 1.0f), 4.0f, 0.0f, 2);
                        y80 a3 = w80.a(x92.b, g70.C, ih1Var3, 48);
                        int hashCode2 = Long.hashCode(ih1Var3.T);
                        to3 l2 = ih1Var3.l();
                        g53 U2 = w70.U(ih1Var3, E);
                        sb0.d.getClass();
                        ih1Var3.g0();
                        boolean z2 = ih1Var3.S;
                        sf2 sf2Var = gl2.g0;
                        if (z2) {
                            ih1Var3.k(sf2Var);
                        } else {
                            ih1Var3.p0();
                        }
                        eb0 eb0Var = c53.t;
                        lo4.d(eb0Var, ih1Var3, a3);
                        eb0 eb0Var2 = c53.s;
                        lo4.d(eb0Var2, ih1Var3, l2);
                        Integer valueOf = Integer.valueOf(hashCode2);
                        eb0 eb0Var3 = c53.u;
                        lo4.d(eb0Var3, ih1Var3, valueOf);
                        lo4.c(ih1Var3);
                        eb0 eb0Var4 = c53.r;
                        lo4.d(eb0Var4, ih1Var3, U2);
                        g53 G = u42.G(th4.d(d53Var2, 1.0f), 0.0f, 15.0f, 0.0f, 0.0f, 13);
                        u44 a4 = t44.a(x92.e, g70.y, ih1Var3, 6);
                        int hashCode3 = Long.hashCode(ih1Var3.T);
                        to3 l3 = ih1Var3.l();
                        g53 U3 = w70.U(ih1Var3, G);
                        ih1Var3.g0();
                        if (ih1Var3.S) {
                            ih1Var3.k(sf2Var);
                        } else {
                            ih1Var3.p0();
                        }
                        lo4.d(eb0Var, ih1Var3, a4);
                        lo4.d(eb0Var2, ih1Var3, l3);
                        ru3.u(hashCode3, ih1Var3, eb0Var3, ih1Var3);
                        lo4.d(eb0Var4, ih1Var3, U3);
                        ih1Var3.d0(1741262183);
                        Iterator it = n32.t.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            n32 n32Var4 = n32.this;
                            int i7 = i5;
                            if (hasNext) {
                                n32 n32Var5 = (n32) it.next();
                                int ordinal = n32Var5.ordinal();
                                if (ordinal == 0) {
                                    i6 = 2131755389;
                                } else if (ordinal == 1) {
                                    i6 = 2131755388;
                                } else if (ordinal == 2) {
                                    i6 = 2131755387;
                                } else {
                                    if (ordinal != 3) {
                                        g24.c();
                                        return null;
                                    }
                                    i6 = 2131755395;
                                }
                                String d2 = ho4.d(i6, ih1Var3);
                                boolean z3 = n32Var5 == n32Var4;
                                bg1 bg1Var6 = bg1Var;
                                boolean f = ih1Var3.f(bg1Var6) | ih1Var3.d(n32Var5.ordinal());
                                Object P3 = ih1Var3.P();
                                if (f || P3 == yb0.a) {
                                    P3 = new v5(bg1Var6, n32Var5, (byte) 19);
                                    ih1Var3.m0(P3);
                                }
                                ih1 ih1Var4 = ih1Var3;
                                wm0.e(d2, z3, n32Var5, i7, (zf1) P3, ih1Var4, 0);
                                ih1Var3 = ih1Var4;
                            } else {
                                ih1Var3.q(false);
                                ih1Var3.q(true);
                                j12 j12Var2 = j12Var;
                                n32 n32Var6 = n32.r;
                                if (n32Var4 == n32Var6) {
                                    ih1Var3.d0(-233536478);
                                    n32Var2 = n32Var4;
                                    n32Var3 = n32Var6;
                                    ih1 ih1Var5 = ih1Var3;
                                    wm0.g(i7, j12Var2.v, num4, bg1Var3, zf1Var2, u42.G(d53Var2, 0.0f, 31.0f, 0.0f, 0.0f, 13), ih1Var5, 196608);
                                    ih1Var3 = ih1Var5;
                                    ih1Var3.q(false);
                                } else {
                                    n32Var2 = n32Var4;
                                    n32Var3 = n32Var6;
                                    ih1Var3.d0(-233172259);
                                    ih1Var3.q(false);
                                }
                                if (n32Var2 != n32.o) {
                                    ih1Var3.d0(-233095224);
                                    wm0.h(n32Var2, j12Var2.u, bg1Var5, u42.G(d53Var2, 0.0f, n32Var2 == n32Var3 ? 25.0f : 33.0f, 0.0f, 0.0f, 13), ih1Var3, 0);
                                    ih1Var3.q(false);
                                } else {
                                    ih1Var3.d0(-232521507);
                                    ih1Var3.q(false);
                                }
                                ih1Var3.q(true);
                            }
                        }
                    } else {
                        ih1Var3.X();
                    }
                    return t45.a;
                }
            }, ih1Var2), ih1Var, ((i4 >> 6) & 14) | 805306368 | (29360128 & (i4 >> 3)), 376);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
            g53Var2 = d53Var;
        } else {
            ih1Var2.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new km0(j12Var, s32Var, si1Var, bg1Var, bg1Var2, bg1Var3, zf1Var, g53Var2, yfVar, num, zf1Var2, i);
        }
    }

    public static final void d(final n32 n32Var, final long j, final g53 g53Var, ih1 ih1Var, final int i) {
        int i2;
        long j2;
        dm3 dm3Var;
        long j3;
        ih1Var.e0(-461552107);
        if ((i & 6) == 0) {
            i2 = (ih1Var.d(n32Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.e(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.f(g53Var) ? 256 : 128;
        }
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            p44 a2 = q44.a(13.724999f);
            int ordinal = n32Var.ordinal();
            if (ordinal == 0) {
                j2 = b80.d;
                dm3Var = new dm3(new b80(j2), new b80(b80.b(0.18f, b80.b)));
            } else if (ordinal != 1) {
                if (ordinal == 2) {
                    j3 = b80.d;
                    dm3Var = new dm3(new b80(b80.b(0.08f, j3)), new b80(b80.b(0.22f, j3)));
                } else if (ordinal != 3) {
                    g24.c();
                    return;
                } else {
                    b80 b80Var = new b80(b80.b(0.55f, j));
                    j3 = b80.d;
                    dm3Var = new dm3(b80Var, new b80(b80.b(0.22f, j3)));
                }
                j2 = j3;
            } else {
                b80 b80Var2 = new b80(a);
                long j4 = b80.d;
                dm3Var = new dm3(b80Var2, new b80(b80.b(0.22f, j4)));
                j2 = j4;
            }
            long j5 = ((b80) dm3Var.o).a;
            long j6 = ((b80) dm3Var.p).a;
            boolean z = n32Var == n32.q || n32Var == n32.r;
            g53 p = b33.p(d7.g(g53Var, a2), j5, e44.c);
            g53 g53Var2 = d53.a;
            if (z) {
                g53Var2 = zo6.a(g53Var2, 0.0f, b80.b(0.3f, j2), a2);
            }
            g53 f = p.f(g53Var2);
            boolean e = ih1Var.e(j6);
            Object P = ih1Var.P();
            if (e || P == yb0.a) {
                P = new q7(j6, (byte) 3);
                ih1Var.m0(P);
            }
            n63.b(f, (bg1) P, ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: om0
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    wm0.d(n32.this, j, g53Var, (ih1) obj, e44.Z(i | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void e(String str, boolean z, n32 n32Var, int i, zf1 zf1Var, ih1 ih1Var, int i2) {
        ih1Var.e0(850002375);
        int i3 = i2 | (ih1Var.f(str) ? 4 : 2) | (ih1Var.g(z) ? 32 : 16) | (ih1Var.d(n32Var.ordinal()) ? 256 : 128) | (ih1Var.d(i) ? 2048 : 1024) | (ih1Var.h(zf1Var) ? 16384 : 8192);
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            fy fyVar = g70.C;
            t34 t34Var = new t34(0);
            d53 d53Var = d53.a;
            g53 p = e44.p(d53Var, false, null, t34Var, zf1Var, 11);
            int i4 = i3 & 112;
            int i5 = i3 & 14;
            boolean z2 = (i5 == 4) | (i4 == 32);
            Object P = ih1Var.P();
            if (z2 || P == yb0.a) {
                P = new jm0(z, str);
                ih1Var.m0(P);
            }
            g53 b2 = va4.b(p, false, (bg1) P);
            y80 a2 = w80.a(x92.b, fyVar, ih1Var, 48);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, b2);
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
            d(n32Var, x92.b(i), th4.k(d53Var, 61.0f), ih1Var, ((i3 >> 6) & 14) | 384);
            a(str, z, u42.G(d53Var, 0.0f, 11.0f, 0.0f, 0.0f, 13), ih1Var, i5 | 384 | i4);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new df0(str, z, n32Var, i, zf1Var, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final defpackage.d52 r18, final java.lang.String r19, final boolean r20, final defpackage.zf1 r21, defpackage.g53 r22, defpackage.b80 r23, long r24, defpackage.ih1 r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm0.f(d52, java.lang.String, boolean, zf1, g53, b80, long, ih1, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0349 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x03a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(int r39, java.lang.Integer r40, java.lang.Integer r41, defpackage.bg1 r42, defpackage.zf1 r43, defpackage.g53 r44, defpackage.ih1 r45, int r46) {
        /*
            Method dump skipped, instructions count: 1006
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm0.g(int, java.lang.Integer, java.lang.Integer, bg1, zf1, g53, ih1, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b2, code lost:
    
        if (r10 != r13) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(defpackage.n32 r25, defpackage.v42 r26, defpackage.bg1 r27, defpackage.g53 r28, defpackage.ih1 r29, int r30) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm0.h(n32, v42, bg1, g53, ih1, int):void");
    }
}
