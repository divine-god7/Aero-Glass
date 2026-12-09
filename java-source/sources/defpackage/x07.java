package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class x07 {
    public static final b72 a(c72 c72Var, float f, float f2, a72 a72Var, String str, ih1 ih1Var, int i) {
        Float valueOf = Float.valueOf(f);
        Float valueOf2 = Float.valueOf(f2);
        int i2 = (i & 1022) | 229376;
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (P == obj) {
            P = new b72(c72Var, valueOf, valueOf2, a72Var);
            ih1Var.m0(P);
        }
        b72 b72Var = (b72) P;
        boolean z = true;
        boolean z2 = (((i2 & 112) ^ 48) > 32 && ih1Var.h(valueOf)) || (i2 & 48) == 32;
        if ((((i2 & 896) ^ 384) <= 256 || !ih1Var.h(valueOf2)) && (i2 & 384) != 256) {
            z = false;
        }
        boolean h = z2 | z | ih1Var.h(a72Var);
        Object P2 = ih1Var.P();
        if (h || P2 == obj) {
            Object j5Var = new j5(valueOf, b72Var, valueOf2, a72Var, (byte) 9);
            ih1Var.m0(j5Var);
            P2 = j5Var;
        }
        kp0.t((zf1) P2, ih1Var);
        boolean h2 = ih1Var.h(c72Var);
        Object P3 = ih1Var.P();
        if (h2 || P3 == obj) {
            P3 = new ow1(c72Var, b72Var, (byte) 11);
            ih1Var.m0(P3);
        }
        kp0.i(b72Var, (bg1) P3, ih1Var);
        return b72Var;
    }

    public static final c72 b(String str, ih1 ih1Var) {
        Object P = ih1Var.P();
        if (P == yb0.a) {
            P = new c72();
            ih1Var.m0(P);
        }
        c72 c72Var = (c72) P;
        c72Var.a(0, ih1Var);
        return c72Var;
    }
}
