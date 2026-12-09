package defpackage;

import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class nm6 {
    public static final void a(g53 g53Var, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(2064964257);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 32 : 16;
        }
        byte b = 0;
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            b(g53Var, ab0Var, ih1Var, ((i2 << 3) & 896) | (i2 & 14) | 48);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new sc(g53Var, ab0Var, i, b);
        }
    }

    public static final void b(g53 g53Var, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(771959668);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(null) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 256 : 128;
        }
        byte b2 = 1;
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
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
                P2 = new tc(w83Var, (byte) 0);
                ih1Var.m0(P2);
            }
            b33.a(st4.b.a(e((zf1) P2, ih1Var, 0)), d7.I(-291176396, new kl(g53Var, w83Var, ab0Var, b), ih1Var), ih1Var, 56);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new sc(g53Var, ab0Var, i, b2);
        }
    }

    public static void c(ViewConfiguration viewConfiguration) {
        viewConfiguration.getScaledHorizontalScrollFactor();
    }

    public static void d(ViewConfiguration viewConfiguration) {
        viewConfiguration.getScaledVerticalScrollFactor();
    }

    public static final rc e(zf1 zf1Var, ih1 ih1Var, int i) {
        View view = (View) ih1Var.j(e7.f);
        boolean f = ih1Var.f(view);
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (f || P == obj) {
            P = new rc(view, null, zf1Var);
            ih1Var.m0(P);
        }
        rc rcVar = (rc) P;
        boolean h = ih1Var.h(rcVar);
        Object P2 = ih1Var.P();
        if (h || P2 == obj) {
            P2 = new jc(rcVar, (byte) 3);
            ih1Var.m0(P2);
        }
        kp0.i(rcVar, (bg1) P2, ih1Var);
        return rcVar;
    }
}
