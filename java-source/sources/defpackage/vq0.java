package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class vq0 {
    public static final au3 a;

    static {
        a = new au3((30 & 1) == 0, t94.o, true);
    }

    public static final void a(ut4 ut4Var, gt4 gt4Var, ih1 ih1Var, int i) {
        ih1 ih1Var2;
        ih1Var.e0(1904307118);
        byte b = 16;
        int i2 = (ih1Var.f(ut4Var) ? 4 : 2) | i | (ih1Var.h(gt4Var) ? 32 : 16);
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            ih1Var.d0(-1009482584);
            Context context = (Context) ih1Var.j(e7.b);
            ih1Var.q(false);
            boolean h = ih1Var.h(gt4Var) | ((i2 & 14) == 4) | ih1Var.h(context);
            Object P = ih1Var.P();
            if (h || P == yb0.a) {
                P = new rd((Object) gt4Var, (Object) context, (Object) ut4Var, (byte) 9);
                ih1Var.m0(P);
            }
            ih1Var2 = ih1Var;
            le0.b(null, null, (bg1) P, ih1Var2, 0, 3);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new kk3(ut4Var, gt4Var, i, b);
        }
    }

    public static final void b(final int i, final long j, ih1 ih1Var, final int i2) {
        final int i3;
        int i4;
        ey3 u;
        pg1 pg1Var;
        ih1Var.e0(-1240244237);
        if ((i2 & 6) == 0) {
            i3 = i;
            i4 = i2 | (ih1Var.d(i3) ? 4 : 2);
        } else {
            i3 = i;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ih1Var.e(j) ? 32 : 16;
        }
        if (ih1Var.U(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) ih1Var.j(e7.b);
            boolean f = ((i4 & 14) == 4) | ih1Var.f(context);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (f || P == obj) {
                P = Integer.valueOf(context.obtainStyledAttributes(new int[]{i3}).getResourceId(0, -1));
                ih1Var.m0(P);
            }
            int intValue = ((Number) P).intValue();
            if (intValue == -1) {
                u = ih1Var.u();
                if (u != null) {
                    final byte b = 1;
                    pg1Var = new pg1() { // from class: tq0
                        @Override // defpackage.pg1
                        public final Object f(Object obj2, Object obj3) {
                            byte b2 = b;
                            t45 t45Var = t45.a;
                            int i5 = i2;
                            long j2 = j;
                            int i6 = i3;
                            ih1 ih1Var2 = (ih1) obj2;
                            ((Integer) obj3).getClass();
                            switch (b2) {
                                case u42.s /* 0 */:
                                    vq0.b(i6, j2, ih1Var2, e44.Z(i5 | 1));
                                    break;
                                default:
                                    vq0.b(i6, j2, ih1Var2, e44.Z(i5 | 1));
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    u.d = pg1Var;
                }
                return;
            }
            am3 a2 = bx5.a(intValue, 0, ih1Var);
            boolean z = (i4 & 112) == 32;
            Object P2 = ih1Var.P();
            if (z || P2 == obj) {
                P2 = j == 16 ? null : new jy(5, j);
                ih1Var.m0(P2);
            }
            wz.a(w70.Y(th4.k(d53.a, ie0.e), a2, null, ae0.b, 0.0f, (d80) P2, 22), ih1Var, 0);
        } else {
            ih1Var.X();
        }
        u = ih1Var.u();
        if (u != null) {
            final byte b2 = 0;
            pg1Var = new pg1() { // from class: tq0
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    byte b22 = b2;
                    t45 t45Var = t45.a;
                    int i5 = i2;
                    long j2 = j;
                    int i6 = i;
                    ih1 ih1Var2 = (ih1) obj2;
                    ((Integer) obj3).getClass();
                    switch (b22) {
                        case u42.s /* 0 */:
                            vq0.b(i6, j2, ih1Var2, e44.Z(i5 | 1));
                            break;
                        default:
                            vq0.b(i6, j2, ih1Var2, e44.Z(i5 | 1));
                            break;
                    }
                    return t45Var;
                }
            };
            u.d = pg1Var;
        }
    }

    public static final void c(ut4 ut4Var, ht4 ht4Var, zf1 zf1Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(-2040393164);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ih1Var.f(ut4Var) : ih1Var.h(ut4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ih1Var.f(ht4Var) : ih1Var.h(ht4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 256 : 128;
        }
        boolean z = false;
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & 112) == 32 || ((i2 & 64) != 0 && ih1Var.f(ht4Var));
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (z2 || P == g70Var) {
                P = new j13(new qs1(new v5(ht4Var, zf1Var, (byte) 20)));
                ih1Var.m0(P);
            }
            j13 j13Var = (j13) P;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && ih1Var.h(ut4Var))) {
                z = true;
            }
            Object P2 = ih1Var.P();
            byte b = 15;
            if (z || P2 == g70Var) {
                P2 = new la(ut4Var, (byte) 15);
                ih1Var.m0(P2);
            }
            bb.a(j13Var, (zf1) P2, a, d7.I(1315155414, new kk3(ht4Var, ut4Var, b), ih1Var), ih1Var, 3456, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kb((byte) 4, i, ut4Var, ht4Var, zf1Var);
        }
    }

    public static final void d(g53 g53Var, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(1392105195);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 32 : 16;
        }
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            oo6.a(g53Var, st4.a, ab0Var, ih1Var, ((i2 << 6) & 7168) | (i2 & 14) | 432);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new sc(g53Var, ab0Var, i, b);
        }
    }
}
