package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class s7 {
    public static final float a = (25.0f * 2.0f) / 2.4142137f;

    public static final void a(uc3 uc3Var, g53 g53Var, long j, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(1776202187);
        int i3 = (ih1Var.f(uc3Var) ? 4 : 2) | i | (ih1Var.f(g53Var) ? 32 : 16) | 128;
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            ih1Var.Z();
            if ((i & 1) == 0 || ih1Var.B()) {
                i2 = i3 & (-897);
                j = 9205357640488583168L;
            } else {
                ih1Var.X();
                i2 = i3 & (-897);
            }
            ih1Var.r();
            int i4 = i2 & 14;
            boolean z = i4 == 4;
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new w(uc3Var, (byte) 7);
                ih1Var.m0(P);
            }
            jm6.a(uc3Var, g70.q, d7.I(-1653527038, new n7(j, va4.b(g53Var, false, (bg1) P)), ih1Var), ih1Var, i4 | 432);
        } else {
            ih1Var.X();
        }
        long j2 = j;
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new o7(uc3Var, g53Var, j2, i, (byte) 0);
        }
    }

    public static final void b(g53 g53Var, ih1 ih1Var, int i, int i2) {
        int i3;
        ih1Var.e0(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        }
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                g53Var = d53.a;
            }
            ik4.a(ih1Var, d7.q(th4.l(g53Var, a, 25.0f), new q7(((cw4) ih1Var.j(dw4.a)).a, (byte) 0)));
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new p7(g53Var, i, i2);
        }
    }
}
