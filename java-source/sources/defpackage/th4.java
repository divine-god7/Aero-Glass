package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class th4 {
    public static final c81 a;
    public static final c81 b;
    public static final c81 c;
    public static final gl5 d;
    public static final gl5 e;

    static {
        mw0 mw0Var = mw0.p;
        a = new c81(mw0Var, 1.0f);
        mw0 mw0Var2 = mw0.o;
        b = new c81(mw0Var2, 1.0f);
        mw0 mw0Var3 = mw0.q;
        c = new c81(mw0Var3, 1.0f);
        fy fyVar = g70.C;
        byte b2 = 11;
        d = new gl5(mw0Var, false, new y(fyVar, b2), fyVar);
        fy fyVar2 = g70.B;
        e = new gl5(mw0Var, false, new y(fyVar2, b2), fyVar2);
        gy gyVar = g70.z;
        byte b3 = 12;
        new gl5(mw0Var2, false, new y(gyVar, b3), gyVar);
        gy gyVar2 = g70.y;
        new gl5(mw0Var2, false, new y(gyVar2, b3), gyVar2);
        hy hyVar = g70.t;
        byte b4 = 13;
        new gl5(mw0Var3, false, new y(hyVar, b4), hyVar);
        hy hyVar2 = g70.p;
        new gl5(mw0Var3, false, new y(hyVar2, b4), hyVar2);
    }

    public static final g53 a(g53 g53Var, float f, float f2) {
        return g53Var.f(new i55(f, f2));
    }

    public static final g53 b(g53 g53Var, float f) {
        return g53Var.f(f == 1.0f ? b : new c81(mw0.o, f));
    }

    public static g53 c(g53 g53Var) {
        return g53Var.f(c);
    }

    public static final g53 d(g53 g53Var, float f) {
        return g53Var.f(f == 1.0f ? a : new c81(mw0.p, f));
    }

    public static final g53 e(g53 g53Var, float f) {
        return g53Var.f(new sh4(0.0f, f, 0.0f, f, true, 5));
    }

    public static final g53 f(g53 g53Var, float f, float f2) {
        return g53Var.f(new sh4(0.0f, f, 0.0f, f2, true, 5));
    }

    public static g53 g(g53 g53Var, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Float.NaN;
        }
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        return f(g53Var, f, f2);
    }

    public static final g53 h(g53 g53Var, float f) {
        return g53Var.f(new sh4(f, f, f, f, false));
    }

    public static final g53 i(g53 g53Var, float f, float f2) {
        return g53Var.f(new sh4(f, f2, f, f2, false));
    }

    public static g53 j(g53 g53Var, float f, float f2, float f3, float f4, int i) {
        return g53Var.f(new sh4(f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, false));
    }

    public static final g53 k(g53 g53Var, float f) {
        return g53Var.f(new sh4(f, f, f, f, true));
    }

    public static final g53 l(g53 g53Var, float f, float f2) {
        return g53Var.f(new sh4(f, f2, f, f2, true));
    }

    public static final g53 m(g53 g53Var, float f) {
        return g53Var.f(new sh4(f, 0.0f, f, 0.0f, true, 10));
    }

    public static g53 n(g53 g53Var, float f, float f2, int i) {
        return g53Var.f(new sh4((i & 1) != 0 ? Float.NaN : f, 0.0f, (i & 2) != 0 ? Float.NaN : f2, 0.0f, true, 10));
    }

    public static final g53 o() {
        gy gyVar = g70.y;
        gyVar.equals(g70.z);
        gyVar.equals(gyVar);
        return new gl5(mw0.o, true, new y(gyVar, (byte) 12), gyVar);
    }

    public static final g53 p(g53 g53Var) {
        hy hyVar = g70.p;
        hyVar.equals(g70.t);
        hyVar.equals(hyVar);
        return g53Var.f(new gl5(mw0.q, true, new y(hyVar, (byte) 13), hyVar));
    }

    public static final g53 q(g53 g53Var, fy fyVar, boolean z) {
        gl5 gl5Var;
        if (fyVar.equals(g70.C) && !z) {
            gl5Var = d;
        } else if (!fyVar.equals(g70.B) || z) {
            gl5Var = new gl5(mw0.p, z, new y(fyVar, (byte) 11), fyVar);
        } else {
            gl5Var = e;
        }
        return g53Var.f(gl5Var);
    }

    public static g53 r(g53 g53Var, int i) {
        return q(g53Var, g70.C, (i & 2) == 0);
    }
}
