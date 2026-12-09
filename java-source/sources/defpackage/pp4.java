package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class pp4 {
    public static final List a = w70.R(new b80(x92.c(4282549748L)), new b80(x92.c(4288377547L)), new b80(x92.c(4292437360L)), new b80(x92.c(4294092300L)), new b80(x92.c(4282549748L)));

    public static final void a(g53 g53Var, ih1 ih1Var, int i) {
        ih1Var.e0(-350967853);
        int i2 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            float i3 = rm1.i(0, 1, ih1Var);
            ey0 ey0Var = new ey0(i3);
            if (ey0.a(i3, 0.0f) <= 0) {
                ey0Var = null;
            }
            float f = ey0Var != null ? ey0Var.o : 28.0f;
            c72 b = x07.b("glow", ih1Var);
            b72 a2 = x07.a(b, 0.0f, booleanValue ? 0.0f : 360.0f, or4.D(or4.m0(3200, 0, d21.d, 2), v04.o, 4), "turn", ih1Var, 28728);
            b72 a3 = x07.a(b, 0.7f, 1.0f, or4.D(or4.m0(1400, 0, null, 6), v04.p, 4), "breath", ih1Var, 29112);
            boolean c = ih1Var.c(f) | ih1Var.f(a2) | ih1Var.f(a3);
            Object P = ih1Var.P();
            if (c || P == yb0.a) {
                P = new r7(f, a2, a3, (byte) 9);
                ih1Var.m0(P);
            }
            wz.a(d7.p(g53Var, (bg1) P), ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new q61(g53Var, i, (byte) 4);
        }
    }

    public static final void b(int i, ih1 ih1Var, g53 g53Var, boolean z) {
        ih1 ih1Var2;
        ih1Var.e0(343761821);
        int i2 = (ih1Var.g(z) ? 4 : 2) | i | 48;
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(Boolean.FALSE);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            Boolean valueOf = Boolean.valueOf(z);
            boolean z2 = (i2 & 14) == 4;
            Object P2 = ih1Var.P();
            if (z2 || P2 == g70Var) {
                P2 = new ky1(null, w83Var, z);
                ih1Var.m0(P2);
            }
            kp0.n((pg1) P2, ih1Var, valueOf);
            ih1Var2 = ih1Var;
            b33.f(((Boolean) w83Var.getValue()).booleanValue(), null, false, d7.I(831918165, new op4(ho4.d(2131755316, ih1Var)), ih1Var), ih1Var2, 3072, 6);
            g53Var = d53.a;
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new p7(z, g53Var, i, (byte) 7);
        }
    }
}
