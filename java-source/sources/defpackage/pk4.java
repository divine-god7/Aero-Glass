package defpackage;

import android.text.Spanned;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class pk4 {
    public static final /* synthetic */ int a = 0;

    public static final void a(a25 a25Var, y15 y15Var, Float f, Float f2, j81 j81Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(867041821);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(a25Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(y15Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ih1Var.f(f) : ih1Var.h(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? ih1Var.f(f2) : ih1Var.h(f2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? ih1Var.f(j81Var) : ih1Var.h(j81Var) ? 16384 : 8192;
        }
        if (!ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            ih1Var.X();
        } else if (a25Var.g()) {
            y15Var.l(f, f2, j81Var);
        } else {
            y15Var.m(f2, j81Var, null, null);
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ya0((Object) a25Var, (Object) y15Var, (Object) f, (Object) f2, (Object) j81Var, i, (byte) 7);
        }
    }

    public static final v15 b(a25 a25Var, n35 n35Var, String str, ih1 ih1Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean f = ih1Var.f(a25Var);
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (f || P == obj) {
            P = new v15(a25Var, n35Var, str);
            ih1Var.m0(P);
        }
        v15 v15Var = (v15) P;
        boolean f2 = ih1Var.f(a25Var) | ih1Var.h(v15Var);
        Object P2 = ih1Var.P();
        if (f2 || P2 == obj) {
            P2 = new le4((Object) a25Var, (Object) v15Var, (byte) 9);
            ih1Var.m0(P2);
        }
        kp0.i(v15Var, (bg1) P2, ih1Var);
        if (a25Var.g()) {
            v15Var.c();
        }
        return v15Var;
    }

    public static final y15 c(a25 a25Var, Float f, Float f2, j81 j81Var, ih1 ih1Var) {
        n35 n35Var = w70.f;
        boolean f3 = ih1Var.f(a25Var);
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (f3 || P == obj) {
            xi4 x = x92.x();
            bg1 e = x != null ? x.e() : null;
            xi4 I = x92.I(x);
            try {
                lg lgVar = (lg) n35Var.a.k(f2);
                lgVar.d();
                Object y15Var = new y15(a25Var, f, lgVar, n35Var);
                x92.Z(x, I, e);
                ih1Var.m0(y15Var);
                P = y15Var;
            } catch (Throwable th) {
                x92.Z(x, I, e);
                throw th;
            }
        }
        y15 y15Var2 = (y15) P;
        a(a25Var, y15Var2, f, f2, j81Var, ih1Var, 0);
        boolean f4 = ih1Var.f(a25Var) | ih1Var.f(y15Var2);
        Object P2 = ih1Var.P();
        if (f4 || P2 == obj) {
            P2 = new le4((Object) a25Var, (Object) y15Var2, (byte) 10);
            ih1Var.m0(P2);
        }
        kp0.i(y15Var2, (bg1) P2, ih1Var);
        return y15Var2;
    }

    public static final boolean d(long j, long j2) {
        return j == j2;
    }

    public static final boolean e(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static String f(int i) {
        return i == 1 ? "Clip" : i == 2 ? "Ellipsis" : i == 5 ? "MiddleEllipsis" : i == 3 ? "Visible" : i == 4 ? "StartEllipsis" : "Invalid";
    }

    public static final a25 g(Object obj, String str, ih1 ih1Var, int i) {
        Object P = ih1Var.P();
        g70 g70Var = yb0.a;
        if (P == g70Var) {
            P = new a25(new x83(obj), null, str);
            ih1Var.m0(P);
        }
        a25 a25Var = (a25) P;
        a25Var.a(obj, ih1Var, (i & 8) | 48 | (i & 14));
        Object P2 = ih1Var.P();
        if (P2 == g70Var) {
            P2 = new fa4((Object) a25Var, (byte) 13);
            ih1Var.m0(P2);
        }
        kp0.i(a25Var, (bg1) P2, ih1Var);
        return a25Var;
    }

    public static final Object h(pe0 pe0Var) {
        Object obj;
        rh0 g = pe0Var.g();
        or4.q(g);
        ne0 E = n63.E(pe0Var);
        qw0 qw0Var = E instanceof qw0 ? (qw0) E : null;
        Object obj2 = bi0.o;
        Object obj3 = t45.a;
        if (qw0Var == null) {
            obj = obj3;
        } else {
            th0 th0Var = qw0Var.r;
            if (e44.T(th0Var, g)) {
                qw0Var.t = obj3;
                qw0Var.q = 1;
                th0Var.G(g, qw0Var);
            } else {
                rh0 l = g.l(new ul5(ul5.p));
                qw0Var.t = obj3;
                qw0Var.q = 1;
                th0Var.G(l, qw0Var);
            }
            obj = obj2;
        }
        return obj == obj2 ? obj : obj3;
    }
}
