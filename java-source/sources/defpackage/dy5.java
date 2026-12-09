package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class dy5 {
    public static final ab0 a = new ab0(1769300502, false, new ek((byte) 23));
    public static final ab0 b = new ab0(399745215, false, new ek((byte) 24));
    public static final ab0 c = new ab0(133995466, false, new ek((byte) 25));
    public static final ab0 d = new ab0(1940333285, false, new ek((byte) 26));
    public static final ab0 e = new ab0(82740302, false, new ek((byte) 27));

    public static final void a(g53 g53Var, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        g53 g53Var2;
        ab0 ab0Var2;
        ih1Var.e0(790527681);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 32 : 16;
        }
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                tm3 tm3Var = new tm3(null, c53.y);
                ih1Var.m0(tm3Var);
                P = tm3Var;
            }
            w83 w83Var = (w83) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new by1(w83Var, (byte) 23);
                ih1Var.m0(P2);
            }
            zf1 zf1Var = (zf1) P2;
            au3 au3Var = vq0.a;
            nx b2 = oo6.b(xw5.b, ih1Var, 6);
            g53Var2 = g53Var;
            ab0Var2 = ab0Var;
            b33.b(new yw3[]{st4.b.a(nm6.e(zf1Var, ih1Var, 2)), st4.a.a(b2)}, d7.I(1070596993, new nl(g53Var2, w83Var, ab0Var2, b2, zf1Var), ih1Var), ih1Var, 56);
        } else {
            g53Var2 = g53Var;
            ab0Var2 = ab0Var;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new sc(g53Var2, ab0Var2, i, (byte) 5);
        }
    }

    public static final void b(g53 g53Var, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(155925518);
        byte b2 = 4;
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 32 : 16;
        }
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            boolean z = ih1Var.j(st4.a) != null;
            boolean z2 = ih1Var.j(st4.b) != null;
            if (z && z2) {
                ih1Var.d0(-1977187922);
                i33 c2 = wz.c(g70.p, true);
                int hashCode = Long.hashCode(ih1Var.T);
                to3 l = ih1Var.l();
                g53 U = w70.U(ih1Var, g53Var);
                sb0.d.getClass();
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(gl2.g0);
                } else {
                    ih1Var.p0();
                }
                lo4.d(c53.t, ih1Var, c2);
                lo4.d(c53.s, ih1Var, l);
                lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                lo4.c(ih1Var);
                lo4.d(c53.r, ih1Var, U);
                ab0Var.f(ih1Var, Integer.valueOf((i2 >> 3) & 14));
                ih1Var.q(true);
                ih1Var.q(false);
            } else if (z) {
                ih1Var.d0(-1976997706);
                nm6.a(g53Var, ab0Var, ih1Var, i2 & 126);
                ih1Var.q(false);
            } else if (z2) {
                ih1Var.d0(-1976846922);
                vq0.d(g53Var, ab0Var, ih1Var, i2 & 126);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-1976716505);
                a(g53Var, ab0Var, ih1Var, i2 & 126);
                ih1Var.q(false);
            }
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new sc(g53Var, ab0Var, i, b2);
        }
    }
}
