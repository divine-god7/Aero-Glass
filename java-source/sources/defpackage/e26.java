package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class e26 {
    public static c23 a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new c23(new wh6(context));
    }

    public static final g53 b(g53 g53Var, jk2 jk2Var) {
        g53Var.getClass();
        jk2Var.getClass();
        return g53Var.f(new nw(jk2Var));
    }

    public static final jk2 c(si1 si1Var, ih1 ih1Var, int i, int i2) {
        boolean z = true;
        if ((i2 & 1) != 0) {
            si1Var = null;
        }
        Object P = ih1Var.P();
        g70 g70Var = yb0.a;
        if (P == g70Var) {
            P = new jk2();
            ih1Var.m0(P);
        }
        jk2 jk2Var = (jk2) P;
        if ((((i & 14) ^ 6) <= 4 || !ih1Var.f(si1Var)) && (i & 6) != 4) {
            z = false;
        }
        Object P2 = ih1Var.P();
        if (z || P2 == g70Var) {
            P2 = new ti1(jk2Var, si1Var, (byte) 0);
            ih1Var.m0(P2);
        }
        kp0.t((zf1) P2, ih1Var);
        return jk2Var;
    }
}
