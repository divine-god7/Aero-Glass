package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class uy6 {
    public static final void a(zf1 zf1Var, String str, ih1 ih1Var, int i) {
        ih1Var.e0(-890900045);
        int i2 = (ih1Var.h(zf1Var) ? 4 : 2) | i | (ih1Var.f(str) ? 32 : 16);
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            String d = ho4.d(2131755141, ih1Var);
            d53 d53Var = d53.a;
            g53 p = e44.p(th4.k(d53Var, 44.0f), false, null, new t34(0), zf1Var, 11);
            boolean f = ih1Var.f(d);
            Object P = ih1Var.P();
            if (f || P == yb0.a) {
                P = new ti(d, (byte) 14);
                ih1Var.m0(P);
            }
            g53 V = kp0.V(va4.b(p, false, (bg1) P), str);
            i33 c = wz.c(g70.r, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, V);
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
            r32.a(uf2.f(), null, th4.k(d53Var, 14.0f), b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a), ih1Var, 432, 0);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ji1(zf1Var, str, i);
        }
    }

    public static final void b(hi1 hi1Var, si1 si1Var, zf1 zf1Var, g53 g53Var, ih1 ih1Var, int i) {
        g53 g53Var2;
        cz4 cz4Var;
        d52 p;
        int i2;
        int i3;
        zf1Var.getClass();
        ih1Var.e0(1085665253);
        int i4 = i | (ih1Var.d(hi1Var == null ? -1 : hi1Var.ordinal()) ? 4 : 2) | (ih1Var.f(si1Var) ? 32 : 16) | (ih1Var.h(zf1Var) ? 256 : 128) | 3072;
        if (ih1Var.U(i4 & 1, (i4 & 1171) != 1170)) {
            if (hi1Var != null) {
                int ordinal = hi1Var.ordinal();
                if (ordinal == 0) {
                    p = uf2.p();
                } else if (ordinal == 1) {
                    p = (d52) uf2.g.getValue();
                } else if (ordinal == 2) {
                    p = uf2.a();
                } else {
                    if (ordinal != 3) {
                        g24.c();
                        return;
                    }
                    p = (d52) uf2.e.getValue();
                }
                int ordinal2 = hi1Var.ordinal();
                if (ordinal2 == 0) {
                    i2 = 2131756299;
                } else if (ordinal2 == 1) {
                    i2 = 2131756298;
                } else if (ordinal2 == 2) {
                    i2 = 2131756297;
                } else {
                    if (ordinal2 != 3) {
                        g24.c();
                        return;
                    }
                    i2 = 2131756300;
                }
                int ordinal3 = hi1Var.ordinal();
                if (ordinal3 == 0) {
                    i3 = 2131756040;
                } else if (ordinal3 == 1) {
                    i3 = 2131756038;
                } else if (ordinal3 == 2) {
                    i3 = 2131756037;
                } else {
                    if (ordinal3 != 3) {
                        g24.c();
                        return;
                    }
                    i3 = 2131756041;
                }
                cz4Var = new cz4(p, i2, i3);
            } else {
                cz4Var = null;
            }
            c(cz4Var, si1Var, zf1Var, "gestureTip", "gestureTipClose", ih1Var, (i4 & 896) | (i4 & 112) | 27648 | 196608);
            g53Var2 = d53.a;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new b(hi1Var, si1Var, zf1Var, g53Var2, i, (byte) 9);
        }
    }

    public static final void c(cz4 cz4Var, final si1 si1Var, final zf1 zf1Var, final String str, final String str2, ih1 ih1Var, int i) {
        int i2;
        zf1Var.getClass();
        ih1Var.e0(1084329958);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(cz4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(si1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.f(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var.f(str2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ih1Var.f(d53.a) ? 131072 : 65536;
        }
        if (ih1Var.U(i2 & 1, (74899 & i2) != 74898)) {
            final boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            b33.e(cz4Var, null, false, d7.I(-790844260, new rg1() { // from class: ii1
                @Override // defpackage.rg1
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    int i3;
                    u51 d;
                    yf yfVar = (yf) obj;
                    cz4 cz4Var2 = (cz4) obj2;
                    ih1 ih1Var2 = (ih1) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    yfVar.getClass();
                    cz4Var2.getClass();
                    byte b = 4;
                    if ((intValue & 6) == 0) {
                        i3 = ((intValue & 8) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 4 : 2) | intValue;
                    } else {
                        i3 = intValue;
                    }
                    if ((intValue & 48) == 0) {
                        i3 |= ih1Var2.f(cz4Var2) ? 32 : 16;
                    }
                    if (ih1Var2.U(i3 & 1, (i3 & 147) != 146)) {
                        boolean z = booleanValue;
                        t41 c = z ? o41.c(or4.m0(250, 0, null, 6), 2) : o41.e(1.1f, to.a()).a(o41.c(to.a(), 2));
                        if (z) {
                            d = o41.d(or4.m0(200, 0, null, 6), 2);
                        } else {
                            qk0 qk0Var = to.a;
                            d = o41.d(or4.c0(1.0f, 500.0f, null, 4), 2);
                        }
                        rm1.c(si1Var, kp0.V(th4.d(yfVar.b(d53.a, c, d), 1.0f), str), null, null, null, d7.I(1962342226, new hk1(cz4Var2, zf1Var, str2, b), ih1Var2), ih1Var2, 196608, 28);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, (i2 & 14) | 3072, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ya0(cz4Var, si1Var, zf1Var, str, str2, i);
        }
    }
}
