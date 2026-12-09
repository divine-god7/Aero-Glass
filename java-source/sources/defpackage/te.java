package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class te {
    public static final lm4 a = or4.c0(0.0f, 0.0f, null, 7);

    static {
        Map map = m85.a;
        or4.c0(0.0f, 0.0f, new ey0(0.4f), 3);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
    }

    public static final hn4 a(float f, j81 j81Var, String str, ih1 ih1Var, int i) {
        return c(new ey0(f), w70.h, j81Var, null, str, ih1Var, ((i << 3) & 896) | 24576, 8);
    }

    public static final hn4 b(float f, j81 j81Var, String str, ih1 ih1Var, int i, int i2) {
        int i3 = i2 & 2;
        lm4 lm4Var = a;
        if (i3 != 0) {
            j81Var = lm4Var;
        }
        if (j81Var == lm4Var) {
            ih1Var.d0(1144115775);
            boolean c = ih1Var.c(0.01f);
            Object P = ih1Var.P();
            if (c || P == yb0.a) {
                P = or4.c0(0.0f, 0.0f, Float.valueOf(0.01f), 3);
                ih1Var.m0(P);
            }
            j81Var = (lm4) P;
            ih1Var.q(false);
        } else {
            ih1Var.d0(1144225701);
            ih1Var.q(false);
        }
        return c(Float.valueOf(f), w70.f, j81Var, null, str, ih1Var, 24576, 0);
    }

    public static final hn4 c(Object obj, n35 n35Var, fg fgVar, Float f, String str, ih1 ih1Var, int i, int i2) {
        if ((i2 & 8) != 0) {
            f = null;
        }
        Object P = ih1Var.P();
        Object obj2 = yb0.a;
        if (P == obj2) {
            P = ux5.x(null);
            ih1Var.m0(P);
        }
        w83 w83Var = (w83) P;
        Object P2 = ih1Var.P();
        if (P2 == obj2) {
            P2 = new re(obj, n35Var, f);
            ih1Var.m0(P2);
        }
        re reVar = (re) P2;
        Object F = ux5.F(null, ih1Var);
        if (f != null && (fgVar instanceof lm4)) {
            lm4 lm4Var = (lm4) fgVar;
            if (!x92.j(lm4Var.c, f)) {
                fgVar = new lm4(lm4Var.a, lm4Var.b, f);
            }
        }
        Object F2 = ux5.F(fgVar, ih1Var);
        Object P3 = ih1Var.P();
        if (P3 == obj2) {
            P3 = e44.g(-1, 6, null);
            ih1Var.m0(P3);
        }
        Object obj3 = (v40) P3;
        boolean h = ih1Var.h(obj3) | ih1Var.h(obj);
        Object P4 = ih1Var.P();
        if (h || P4 == obj2) {
            P4 = new ic(obj3, obj, (byte) 1);
            ih1Var.m0(P4);
        }
        kp0.t((zf1) P4, ih1Var);
        boolean h2 = ih1Var.h(obj3) | ih1Var.h(reVar) | ih1Var.f(F2) | ih1Var.f(F);
        Object P5 = ih1Var.P();
        if (h2 || P5 == obj2) {
            Object seVar = new se(obj3, reVar, F2, F, null, (byte) 0);
            ih1Var.m0(seVar);
            P5 = seVar;
        }
        kp0.n((pg1) P5, ih1Var, obj3);
        hn4 hn4Var = (hn4) w83Var.getValue();
        return hn4Var == null ? reVar.c : hn4Var;
    }
}
