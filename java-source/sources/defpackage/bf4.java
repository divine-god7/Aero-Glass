package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class bf4 {
    public static final long a = x92.c(4278519303L);

    public static final void a(final ym4 ym4Var, final xe4 xe4Var, float f, boolean z, g53 g53Var, ih1 ih1Var, int i) {
        int i2;
        float f2;
        boolean z2;
        ih1Var.e0(-1558270578);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(ym4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ih1Var.f(xe4Var) : ih1Var.h(xe4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            f2 = f;
            i2 |= ih1Var.c(f2) ? 256 : 128;
        } else {
            f2 = f;
        }
        if ((i & 3072) == 0) {
            z2 = z;
            i2 |= ih1Var.g(z2) ? 2048 : 1024;
        } else {
            z2 = z;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var.f(g53Var) ? 16384 : 8192;
        }
        if (ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = new gr3();
                ih1Var.m0(P);
            }
            final gr3 gr3Var = (gr3) P;
            boolean h = ((i2 & 14) == 4) | ((i2 & 112) == 32 || ((i2 & 64) != 0 && ih1Var.h(xe4Var))) | ((i2 & 896) == 256) | ih1Var.h(gr3Var) | ((i2 & 7168) == 2048);
            Object P2 = ih1Var.P();
            if (h || P2 == obj) {
                final float f3 = f2;
                final boolean z3 = z2;
                Object obj2 = new bg1() { // from class: af4
                    /* JADX WARN: Removed duplicated region for block: B:33:0x01ab  */
                    /* JADX WARN: Removed duplicated region for block: B:50:0x022c  */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x0290  */
                    /* JADX WARN: Removed duplicated region for block: B:56:0x02ba  */
                    /* JADX WARN: Removed duplicated region for block: B:70:0x0341  */
                    /* JADX WARN: Removed duplicated region for block: B:74:0x0220  */
                    @Override // defpackage.bg1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object k(java.lang.Object r32) {
                        /*
                            Method dump skipped, instructions count: 875
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.af4.k(java.lang.Object):java.lang.Object");
                    }
                };
                ih1Var.m0(obj2);
                P2 = obj2;
            }
            ik4.a(ih1Var, d7.p(g53Var, (bg1) P2));
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new lp1(ym4Var, xe4Var, f, z, g53Var, i);
        }
    }

    public static final void b(ym4 ym4Var, xe4 xe4Var, g53 g53Var, ih1 ih1Var, int i) {
        ym4Var.getClass();
        xe4Var.getClass();
        ih1Var.e0(-1750719129);
        int i2 = (ih1Var.f(ym4Var) ? 4 : 2) | i | (ih1Var.f(xe4Var) ? 32 : 16);
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            float b = ((tu0) ih1Var.j(qc0.h)).b();
            mo1 a2 = ((xi1) ih1Var.j(kl1.a)).a();
            if (Build.VERSION.SDK_INT < 33 || a2 != mo1.r) {
                ih1Var.d0(-1885372511);
                a(ym4Var, xe4Var, b, a2 == mo1.o, g53Var, ih1Var, (i2 & 126) | 24576);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-1885436991);
                c(ym4Var, xe4Var, b, g53Var, ih1Var, (i2 & 126) | 3072);
                ih1Var.q(false);
            }
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new l74((byte) 2, i, ym4Var, xe4Var, g53Var);
        }
    }

    public static final void c(ym4 ym4Var, xe4 xe4Var, float f, g53 g53Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(1663923809);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(ym4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ih1Var.f(xe4Var) : ih1Var.h(xe4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.c(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.f(g53Var) ? 2048 : 1024;
        }
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = new xm4();
                ih1Var.m0(P);
            }
            xm4 xm4Var = (xm4) P;
            boolean h = ((i2 & 14) == 4) | ((i2 & 112) == 32 || ((i2 & 64) != 0 && ih1Var.h(xe4Var))) | ((i2 & 896) == 256) | ih1Var.h(xm4Var);
            Object P2 = ih1Var.P();
            if (h || P2 == obj) {
                P2 = new k80(ym4Var, xe4Var, f, xm4Var);
                ih1Var.m0(P2);
            }
            ik4.a(ih1Var, d7.p(g53Var, (bg1) P2));
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new xe0(ym4Var, xe4Var, f, g53Var, i, (byte) 1);
        }
    }
}
