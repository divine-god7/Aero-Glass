package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ou2 {
    public static final long a = x92.c(4291940822L);
    public static final /* synthetic */ int b = 0;

    public static final void a(float f, zf1 zf1Var, ih1 ih1Var, int i) {
        zf1Var.getClass();
        ih1Var.e0(-1649509189);
        int i2 = (ih1Var.h(zf1Var) ? 32 : 16) | i;
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            String d = ho4.d(2131755176, ih1Var);
            d53 d53Var = d53.a;
            g53 k = th4.k(d53Var, f);
            k.getClass();
            g53 g = d7.g(d7.p(k, new ku2((byte) 6)), q44.a);
            int i3 = i2 & 112;
            boolean f2 = ih1Var.f(d) | (i3 == 32);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (f2 || P == obj) {
                P = new dm(d, zf1Var, (byte) 2);
                ih1Var.m0(P);
            }
            g53 b2 = va4.b(g, false, (bg1) P);
            boolean z = i3 == 32;
            Object P2 = ih1Var.P();
            if (z || P2 == obj) {
                P2 = new om(zf1Var, (byte) 10);
                ih1Var.m0(P2);
            }
            g53 a2 = tq4.a(b2, zf1Var, (PointerInputEventHandler) P2);
            i33 c = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, a2);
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
            r32.a(uf2.l(), null, th4.k(d53Var, f / 2.0f), b80.b(0.25f, b80.d), ih1Var, 3120, 0);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new jr1(f, i, zf1Var);
        }
    }

    public static final void b(final float f, final zf1 zf1Var, ih1 ih1Var, final int i, final int i2) {
        int i3;
        zf1Var.getClass();
        ih1Var.e0(1098007313);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 48;
        } else if ((i & 48) == 0) {
            i3 = (ih1Var.c(f) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | (ih1Var.h(zf1Var) ? 256 : 128);
        if (ih1Var.U(i5 & 1, (i5 & 147) != 146)) {
            if (i4 != 0) {
                f = 0.0f;
            }
            String d = ho4.d(2131755209, ih1Var);
            hy hyVar = g70.p;
            b00 b00Var = b00.a;
            d53 d53Var = d53.a;
            g53 a2 = b00Var.a(d53Var, hyVar);
            float f2 = (-6.5f) - f;
            g53 g = d7.g(th4.k(ux5.z(a2, f2, f2), 26.0f), q44.a);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = new ku2((byte) 5);
                ih1Var.m0(P);
            }
            g53 p = d7.p(g, (bg1) P);
            int i6 = i5 & 896;
            boolean f3 = ih1Var.f(d) | (i6 == 256);
            Object P2 = ih1Var.P();
            if (f3 || P2 == obj) {
                P2 = new dm(d, zf1Var, (byte) 3);
                ih1Var.m0(P2);
            }
            g53 b2 = va4.b(p, false, (bg1) P2);
            boolean z = i6 == 256;
            Object P3 = ih1Var.P();
            if (z || P3 == obj) {
                P3 = new om(zf1Var, (byte) 11);
                ih1Var.m0(P3);
            }
            g53 a3 = tq4.a(b2, zf1Var, (PointerInputEventHandler) P3);
            i33 c = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, a3);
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
            r32.a((d52) uf2.o.getValue(), null, th4.k(d53Var, 14.0f), b80.b, ih1Var, 3504, 0);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: nu2
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int Z = e44.Z(i | 1);
                    ou2.b(f, zf1Var, (ih1) obj2, Z, i2 ? 1 : 0);
                    return t45.a;
                }
            };
        }
    }

    public static final void c(final float f, final float f2, final bg1 bg1Var, ih1 ih1Var, final int i) {
        ih1Var.e0(-1649856377);
        int i2 = (ih1Var.c(f) ? 32 : 16) | i | (ih1Var.c(f2) ? 256 : 128) | (ih1Var.c(16.0f) ? 2048 : 1024) | (ih1Var.h(bg1Var) ? 16384 : 8192);
        if (ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            g53 e = e(kp0.V(th4.k(ux5.z(b00.a.a(d53.a, g70.x), 17.0f, 17.0f), 48.0f), "lockResize"), f, f2, bg1Var, ih1Var, (i2 & 1008) | ((i2 >> 3) & 7168));
            boolean z = (i2 & 7168) == 2048;
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new ku2((byte) 4);
                ih1Var.m0(P);
            }
            wz.a(d7.p(e, (bg1) P), ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1(f, f2, bg1Var, i) { // from class: mu2
                public final /* synthetic */ float o;
                public final /* synthetic */ float p;
                public final /* synthetic */ bg1 q;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(7);
                    ou2.c(this.o, this.p, this.q, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final g53 d(g53 g53Var, zf1 zf1Var, String str) {
        g53Var.getClass();
        str.getClass();
        return tq4.a(va4.b(d7.g(zo6.a(g53Var, 3.0f, b80.b(0.25f, b80.d), q44.a(16.0f)), q44.a(16.0f)), false, new dm(str, zf1Var, (byte) 1)), zf1Var, new om(zf1Var, (byte) 12));
    }

    public static final g53 e(g53 g53Var, float f, float f2, bg1 bg1Var, ih1 ih1Var, int i) {
        g53Var.getClass();
        w83 F = ux5.F(Float.valueOf(f), ih1Var);
        w83 F2 = ux5.F(bg1Var, ih1Var);
        vu1 vu1Var = (vu1) ih1Var.j(qc0.l);
        Float valueOf = Float.valueOf(f2);
        boolean f3 = ih1Var.f(F) | ih1Var.c(f2) | ih1Var.h(vu1Var) | ih1Var.f(F2);
        Object P = ih1Var.P();
        if (f3 || P == yb0.a) {
            P = new l80(F, f2, vu1Var, F2);
            ih1Var.m0(P);
        }
        return tq4.a(g53Var, valueOf, (PointerInputEventHandler) P);
    }
}
