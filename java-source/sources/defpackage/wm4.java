package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class wm4 {
    public static final List a = w70.R((d52) uf2.e.getValue(), uf2.c(), uf2.b(), uf2.q());

    public static final void a(final ym4 ym4Var, final xe4 xe4Var, final int i, final float f, final float f2, final d52 d52Var, final float f3, final si1 si1Var, final float f4, ih1 ih1Var, final int i2) {
        int i3;
        ih1Var.e0(683694490);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(ym4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? ih1Var.f(xe4Var) : ih1Var.h(xe4Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.d(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.c(f) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var.c(f2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ih1Var.f(d52Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= ih1Var.c(f3) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= ih1Var.f(si1Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= ih1Var.c(f4) ? 67108864 : 33554432;
        }
        if (ih1Var.U(i3 & 1, (38347923 & i3) != 38347922)) {
            final int i4 = i * 4;
            int i5 = i3 & 14;
            int i6 = i3 & 112;
            int i7 = i3 & 234881024;
            boolean d = (i5 == 4) | (i6 == 32 || ((i3 & 64) != 0 && ih1Var.h(xe4Var))) | (i7 == 67108864) | ih1Var.d(i4);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (d || P == g70Var) {
                P = new qg1() { // from class: sm4
                    @Override // defpackage.qg1
                    public final Object e(Object obj, Object obj2, Object obj3) {
                        k33 k33Var = (k33) obj;
                        d33 d33Var = (d33) obj2;
                        k33Var.getClass();
                        d33Var.getClass();
                        final ar3 e = d33Var.e(((od0) obj3).a);
                        int i8 = e.o;
                        int i9 = e.p;
                        final ym4 ym4Var2 = ym4.this;
                        final xe4 xe4Var2 = xe4Var;
                        final float f5 = f4;
                        final int i10 = i4;
                        return k33Var.z0(i8, i9, t31.o, new bg1() { // from class: vm4
                            @Override // defpackage.bg1
                            public final Object k(Object obj4) {
                                zq3 zq3Var = (zq3) obj4;
                                zq3Var.getClass();
                                float[] fArr = ym4.this.b(xe4Var2, f5).l;
                                int i11 = i10;
                                float f6 = fArr[i11];
                                zq3.i(zq3Var, e, b33.W(f6 - (r5.o / 2.0f)), b33.W(fArr[i11 + 1] - (r5.p / 2.0f)));
                                return t45.a;
                            }
                        });
                    }
                };
                ih1Var.m0(P);
            }
            g53 k = th4.k(u42.z(d53.a, (qg1) P), f);
            boolean z = (i6 == 32 || ((i3 & 64) != 0 && ih1Var.h(xe4Var))) | (i5 == 4) | (i7 == 67108864) | ((i3 & 896) == 256);
            Object P2 = ih1Var.P();
            if (z || P2 == g70Var) {
                P2 = new bg1() { // from class: tm4
                    @Override // defpackage.bg1
                    public final Object k(Object obj) {
                        t24 t24Var = (t24) obj;
                        t24Var.getClass();
                        rm4 b = ym4.this.b(xe4Var, f4);
                        float[] fArr = b.l;
                        int i8 = (i * 4) + 2;
                        float f5 = fArr[i8] > 0.0f ? b.m[i8] : 0.0f;
                        t24Var.c(f5);
                        float f6 = ((1.0f - f5) * 0.02f) + 1.0f;
                        t24Var.p(f6);
                        t24Var.q(f6);
                        return t45.a;
                    }
                };
                ih1Var.m0(P2);
            }
            d7.b(si1Var, n63.C(k, (bg1) P2), new vn1(f2), b33.C(ih1Var), g70.t, null, null, new b80(b80.d), d7.I(1659599191, new zt0(f3, d52Var, (byte) 3), ih1Var), ih1Var, ((i3 >> 21) & 14) | 113270784, 96);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: um4
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    wm4.a(ym4.this, xe4Var, i, f, f2, d52Var, f3, si1Var, f4, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void b(ym4 ym4Var, xe4 xe4Var, si1 si1Var, g53 g53Var, ih1 ih1Var, int i) {
        g53 g53Var2;
        xe4 xe4Var2 = xe4Var;
        ym4Var.getClass();
        si1Var.getClass();
        ih1Var.e0(373239873);
        ym4 ym4Var2 = ym4Var;
        int i2 = i | (ih1Var.f(ym4Var2) ? 4 : 2) | (ih1Var.f(xe4Var2) ? 32 : 16) | (ih1Var.f(si1Var) ? 256 : 128);
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            float b = ((tu0) ih1Var.j(qc0.h)).b();
            float f = xe4Var2.d / b;
            i33 c = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53Var2 = g53Var;
            g53 U = w70.U(ih1Var, g53Var2);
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
            ih1Var.d0(588513834);
            int i3 = 0;
            while (i3 < 4) {
                a(ym4Var2, xe4Var2, i3, f, 0.24f * f, (d52) a.get(i3), 0.5f * f, si1Var, b, ih1Var, ((i2 << 15) & 29360128) | (i2 & 126));
                i3++;
                ym4Var2 = ym4Var;
                xe4Var2 = xe4Var;
            }
            ih1Var.q(false);
            ih1Var.q(true);
        } else {
            g53Var2 = g53Var;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new b(ym4Var, xe4Var, si1Var, g53Var2, i, (byte) 29);
        }
    }
}
