package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gl2 implements ib0, xj3, sb0 {
    public static final j44 f0 = new j44("Undefined intrinsics block and it is required", 1);
    public static final sf2 g0 = new sf2(27);
    public static final bl2 h0 = new bl2();
    public static final cb i0 = new cb(4);
    public gl2 A;
    public wj3 B;
    public y75 C;
    public int D;
    public boolean E;
    public boolean F;
    public ta4 G;
    public boolean H;
    public final z83 I;
    public boolean J;
    public i33 K;
    public q72 L;
    public tu0 M;
    public pk2 N;
    public x75 O;
    public nc0 P;
    public el2 Q;
    public el2 R;
    public boolean S;
    public final wa3 T;
    public final kl2 U;
    public ul2 V;
    public cb3 W;
    public boolean X;
    public g53 Y;
    public g53 Z;
    public sd a0;
    public td b0;
    public boolean c0;
    public int d0;
    public boolean e0;
    public final boolean o;
    public int p;
    public boolean q;
    public long r;
    public boolean s;
    public boolean t;
    public int u;
    public gl2 v;
    public int w;
    public final f44 x;
    public z83 y;
    public boolean z;

    public gl2(int i, boolean z) {
        this.o = z;
        this.p = i;
        this.r = 9223372034707292159L;
        this.s = true;
        this.t = true;
        this.u = -4;
        this.x = new f44(new z83(new gl2[16]), new e9(this, (byte) 12), (byte) 8);
        this.I = new z83(new gl2[16]);
        this.J = true;
        this.K = f0;
        this.M = jl2.a;
        this.N = pk2.o;
        this.O = h0;
        nc0.e.getClass();
        this.P = mc0.b;
        el2 el2Var = el2.q;
        this.Q = el2Var;
        this.R = el2Var;
        this.T = new wa3(this);
        this.U = new kl2(this);
        this.X = true;
        this.Y = d53.a;
    }

    public static void U(gl2 gl2Var, boolean z, int i) {
        gl2 u;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (gl2Var.v == null) {
            h72.b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        wj3 wj3Var = gl2Var.B;
        if (wj3Var == null || gl2Var.E || gl2Var.o) {
            return;
        }
        ((n6) wj3Var).z(gl2Var, true, z, z2);
        if (z3) {
            a13 a13Var = gl2Var.U.q;
            a13Var.getClass();
            kl2 kl2Var = a13Var.t;
            gl2 u2 = kl2Var.a.u();
            el2 el2Var = kl2Var.a.Q;
            if (u2 == null || el2Var == el2.q) {
                return;
            }
            while (u2.Q == el2Var && (u = u2.u()) != null) {
                u2 = u;
            }
            int ordinal = el2Var.ordinal();
            if (ordinal == 0) {
                if (u2.v != null) {
                    U(u2, z, 6);
                    return;
                } else {
                    W(u2, z, 6);
                    return;
                }
            }
            if (ordinal != 1) {
                kp.w("Intrinsics isn't used by the parent");
            } else if (u2.v != null) {
                u2.T(z);
            } else {
                u2.V(z);
            }
        }
    }

    public static void W(gl2 gl2Var, boolean z, int i) {
        wj3 wj3Var;
        gl2 u;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (gl2Var.E || gl2Var.o || (wj3Var = gl2Var.B) == null) {
            return;
        }
        ((n6) wj3Var).z(gl2Var, false, z, z2);
        if (z3) {
            kl2 kl2Var = gl2Var.U.p.t;
            gl2 u2 = kl2Var.a.u();
            el2 el2Var = kl2Var.a.Q;
            if (u2 == null || el2Var == el2.q) {
                return;
            }
            while (u2.Q == el2Var && (u = u2.u()) != null) {
                u2 = u;
            }
            int ordinal = el2Var.ordinal();
            if (ordinal == 0) {
                W(u2, z, 6);
            } else if (ordinal == 1) {
                u2.V(z);
            } else {
                kp.w("Intrinsics isn't used by the parent");
            }
        }
    }

    public static void X(gl2 gl2Var) {
        int i = fl2.a[gl2Var.U.d.ordinal()];
        kl2 kl2Var = gl2Var.U;
        if (i != 1) {
            kp.s(kl2Var.d, "Unexpected state ");
            return;
        }
        if (kl2Var.e) {
            U(gl2Var, true, 6);
            return;
        }
        if (kl2Var.f) {
            gl2Var.T(true);
        }
        if (gl2Var.q()) {
            W(gl2Var, true, 6);
        } else if (gl2Var.p()) {
            gl2Var.V(true);
        }
    }

    private final String j(gl2 gl2Var) {
        String g = g(0);
        gl2 gl2Var2 = gl2Var.A;
        return "Cannot insert " + gl2Var + " because it already has a parent or an owner. This tree: " + g + " Other tree: " + (gl2Var2 != null ? gl2Var2.g(0) : null);
    }

    public final void A(long j, tv1 tv1Var, int i, boolean z) {
        wa3 wa3Var = this.T;
        cb3 cb3Var = wa3Var.d;
        tf2 tf2Var = cb3.i0;
        wa3Var.d.q1(cb3.n0, cb3Var.h1(j), tv1Var, i, z);
    }

    public final void B(int i, gl2 gl2Var) {
        if (gl2Var.A != null && gl2Var.B != null) {
            h72.b(j(gl2Var));
        }
        gl2Var.A = this;
        f44 f44Var = this.x;
        ((z83) f44Var.p).a(i, gl2Var);
        ((e9) f44Var.q).a();
        P();
        if (gl2Var.o) {
            this.w++;
        }
        H();
        wj3 wj3Var = this.B;
        if (wj3Var != null) {
            gl2Var.d(wj3Var);
        }
        if (gl2Var.U.l > 0) {
            kl2 kl2Var = this.U;
            kl2Var.d(kl2Var.l + 1);
        }
        if (gl2Var.d0 > 0) {
            b0(this.d0 + 1);
        }
    }

    public final void C() {
        if (this.X) {
            wa3 wa3Var = this.T;
            cb3 cb3Var = wa3Var.c;
            cb3 cb3Var2 = wa3Var.d.K;
            this.W = null;
            while (true) {
                if (x92.j(cb3Var, cb3Var2)) {
                    break;
                }
                if ((cb3Var != null ? cb3Var.h0 : null) != null) {
                    this.W = cb3Var;
                    break;
                }
                cb3Var = cb3Var != null ? cb3Var.K : null;
            }
            this.X = false;
        }
        cb3 cb3Var3 = this.W;
        if (cb3Var3 != null && cb3Var3.h0 == null) {
            throw ru3.d("layer was not set. This error is usually caused by operating off of the UI thread. Did you call invalidate() instead of postInvalidate()?");
        }
        if (cb3Var3 != null) {
            cb3Var3.s1();
            return;
        }
        gl2 u = u();
        if (u != null) {
            u.C();
            return;
        }
        wj3 wj3Var = this.B;
        if (wj3Var != null) {
            ((n6) wj3Var).invalidate();
        }
    }

    public final void D() {
        wa3 wa3Var = this.T;
        cb3 cb3Var = wa3Var.d;
        n72 n72Var = wa3Var.c;
        while (cb3Var != n72Var) {
            cb3Var.getClass();
            al2 al2Var = (al2) cb3Var;
            uj3 uj3Var = al2Var.h0;
            if (uj3Var != null) {
                ((vt1) uj3Var).c();
            }
            cb3Var = al2Var.J;
        }
        uj3 uj3Var2 = n72Var.h0;
        if (uj3Var2 != null) {
            ((vt1) uj3Var2).c();
        }
    }

    public final void E() {
        if (this.o) {
            gl2 u = u();
            if (u != null) {
                u.E();
                return;
            }
            return;
        }
        if (this.v != null) {
            U(this, false, 7);
        } else {
            W(this, false, 7);
        }
    }

    @Override // defpackage.xj3
    public final boolean F() {
        return I();
    }

    public final void G() {
        if (this.H) {
            return;
        }
        if (this.T.b.t != null || this.Z != null) {
            this.F = true;
            return;
        }
        ta4 ta4Var = this.G;
        this.H = true;
        ez3 ez3Var = new ez3();
        ez3Var.o = new ta4();
        yj3 snapshotObserver = ((n6) jl2.a(this)).getSnapshotObserver();
        ic icVar = new ic(this, ez3Var, (byte) 7);
        snapshotObserver.a.d(this, snapshotObserver.d, icVar);
        this.H = false;
        this.G = (ta4) ez3Var.o;
        this.F = false;
        n6 n6Var = (n6) jl2.a(this);
        n6Var.getSemanticsOwner().b(this, ta4Var);
        n6Var.B();
    }

    public final void H() {
        gl2 gl2Var;
        if (this.w > 0) {
            this.z = true;
        }
        if (!this.o || (gl2Var = this.A) == null) {
            return;
        }
        gl2Var.H();
    }

    public final boolean I() {
        return this.B != null;
    }

    public final boolean J() {
        return this.U.p.G;
    }

    public final Boolean K() {
        a13 a13Var = this.U.q;
        if (a13Var != null) {
            return Boolean.valueOf(a13Var.E != z03.q);
        }
        return null;
    }

    public final void L() {
        gl2 u;
        if (this.Q == el2.q) {
            f();
        }
        a13 a13Var = this.U.q;
        a13Var.getClass();
        boolean z = true;
        try {
            a13Var.u = true;
            if (!a13Var.z) {
                h72.b("replace() called on item that was not placed");
            }
            a13Var.P = false;
            if (a13Var.E == z03.q) {
                z = false;
            }
            a13Var.M0(a13Var.C, a13Var.D);
            if (z && !a13Var.P && (u = a13Var.t.a.u()) != null) {
                u.T(false);
            }
            a13Var.u = false;
        } catch (Throwable th) {
            a13Var.u = false;
            throw th;
        }
    }

    public final void M(int i, int i2, int i3) {
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            f44 f44Var = this.x;
            z83 z83Var = (z83) f44Var.p;
            e9 e9Var = (e9) f44Var.q;
            Object k = z83Var.k(i5);
            e9Var.a();
            ((z83) f44Var.p).a(i6, (gl2) k);
            e9Var.a();
        }
        P();
        H();
        E();
    }

    public final void N(gl2 gl2Var) {
        if (gl2Var.U.l > 0) {
            this.U.d(r0.l - 1);
        }
        if (this.B != null) {
            gl2Var.h();
        }
        gl2Var.A = null;
        if (gl2Var.d0 > 0) {
            b0(this.d0 - 1);
        }
        gl2Var.T.d.K = null;
        if (gl2Var.o) {
            this.w--;
            z83 z83Var = (z83) gl2Var.x.p;
            Object[] objArr = z83Var.o;
            int i = z83Var.q;
            for (int i2 = 0; i2 < i; i2++) {
                ((gl2) objArr[i2]).T.d.K = null;
            }
        }
        H();
        P();
    }

    public final void O(cb3 cb3Var) {
        wj3 wj3Var = this.B;
        xy3 rectManager = wj3Var != null ? ((n6) wj3Var).getRectManager() : null;
        kl2 kl2Var = this.U;
        boolean z = kl2Var.d != cl2.s || q() || p();
        if (this.u != -4 && rectManager != null) {
            if (cb3Var == this.T.d) {
                this.t = true;
                if (!z) {
                    rectManager.g(this);
                }
            } else {
                this.s = true;
                z83 z2 = z();
                Object[] objArr = z2.o;
                int i = z2.q;
                for (int i2 = 0; i2 < i; i2++) {
                    gl2 gl2Var = (gl2) objArr[i2];
                    gl2Var.t = true;
                    if (!z) {
                        rectManager.g(gl2Var);
                    }
                }
                if (this.u != -4) {
                    rectManager.f = true;
                    int d = rectManager.d(this);
                    long[] jArr = (long[]) rectManager.c.b;
                    int i3 = d + 2;
                    long j = jArr[i3];
                    jArr[i3] = j | (((j >> 63) & 1) << 60);
                }
                rectManager.j();
            }
        }
        kl2Var.p.N0();
    }

    public final void P() {
        if (!this.o) {
            this.J = true;
            return;
        }
        gl2 u = u();
        if (u != null) {
            u.P();
        }
    }

    public final void Q() {
        f44 f44Var = this.x;
        int i = ((z83) f44Var.p).q;
        while (true) {
            i--;
            z83 z83Var = (z83) f44Var.p;
            if (-1 >= i) {
                z83Var.g();
                ((e9) f44Var.q).a();
                return;
            }
            N((gl2) z83Var.o[i]);
        }
    }

    public final void R(int i, int i2) {
        if (i2 < 0) {
            h72.a("count (" + i2 + ") must be greater than 0");
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            f44 f44Var = this.x;
            N((gl2) ((z83) f44Var.p).o[i3]);
            Object k = ((z83) f44Var.p).k(i3);
            ((e9) f44Var.q).a();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void S() {
        gl2 u;
        if (this.Q == el2.q) {
            f();
        }
        h33 h33Var = this.U.p;
        kl2 kl2Var = h33Var.t;
        try {
            h33Var.u = true;
            if (!h33Var.y) {
                h72.b("replace called on unplaced item");
            }
            boolean z = h33Var.G;
            h33Var.K0(h33Var.B, h33Var.D, h33Var.C);
            if (z && !h33Var.T && (u = kl2Var.a.u()) != null) {
                u.V(false);
            }
        } finally {
        }
    }

    public final void T(boolean z) {
        wj3 wj3Var;
        if (this.o || (wj3Var = this.B) == null) {
            return;
        }
        ((n6) wj3Var).A(this, true, z);
    }

    public final void V(boolean z) {
        wj3 wj3Var;
        if (this.o || (wj3Var = this.B) == null) {
            return;
        }
        ((n6) wj3Var).A(this, false, z);
    }

    public final void Y() {
        z83 z = z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            gl2 gl2Var = (gl2) objArr[i2];
            el2 el2Var = gl2Var.R;
            gl2Var.Q = el2Var;
            if (el2Var != el2.q) {
                gl2Var.Y();
            }
        }
    }

    public final void Z(Throwable th) {
        nc0 nc0Var = this.P;
        t11 a = jc0.a();
        to3 to3Var = (to3) nc0Var;
        to3Var.getClass();
        ic0 ic0Var = (ic0) n63.N(to3Var, a);
        if (ic0Var == null) {
            throw th;
        }
        as6.b(th, new v5(ic0Var, this, (byte) 9));
        throw th;
    }

    @Override // defpackage.ib0
    public final void a() {
        y75 y75Var = this.C;
        if (y75Var != null) {
            y75Var.a();
        }
        ul2 ul2Var = this.V;
        if (ul2Var != null) {
            ul2Var.a();
        }
        wa3 wa3Var = this.T;
        cb3 cb3Var = wa3Var.c.J;
        for (cb3 cb3Var2 = wa3Var.d; !x92.j(cb3Var2, cb3Var) && cb3Var2 != null; cb3Var2 = cb3Var2.J) {
            cb3Var2.x1();
        }
    }

    public final void a0(tu0 tu0Var) {
        if (x92.j(this.M, tu0Var)) {
            return;
        }
        this.M = tu0Var;
        E();
        gl2 u = u();
        if (u != null) {
            u.C();
        } else {
            wj3 wj3Var = this.B;
            if (wj3Var != null) {
                ((n6) wj3Var).invalidate();
            }
        }
        D();
        for (f53 f53Var = this.T.f; f53Var != null; f53Var = f53Var.t) {
            f53Var.a();
        }
    }

    public final void b(g53 g53Var) {
        int i;
        wa3 wa3Var;
        int i2;
        wa3 wa3Var2;
        va3 va3Var;
        h83 h83Var;
        h83 h83Var2;
        h83 h83Var3;
        boolean z;
        wa3 wa3Var3;
        wa3 wa3Var4 = this.T;
        boolean c = wa3Var4.c(16);
        f53 f53Var = wa3Var4.e;
        boolean c2 = wa3Var4.c(1024);
        this.Y = g53Var;
        n72 n72Var = wa3Var4.c;
        gl2 gl2Var = wa3Var4.a;
        f53 f53Var2 = wa3Var4.f;
        va3 va3Var2 = wa3Var4.b;
        if (f53Var2 == va3Var2) {
            h72.b("padChain called on already padded chain");
        }
        f53 f53Var3 = wa3Var4.f;
        f53Var3.s = va3Var2;
        va3Var2.t = f53Var3;
        h83 h83Var4 = wa3Var4.g;
        int i3 = h83Var4.b;
        gl2 gl2Var2 = gl2Var;
        for (gl2 u = gl2Var.u(); u != null; u = u.u()) {
            gl2Var2 = u;
        }
        wa3 wa3Var5 = gl2Var2.T;
        h83 h83Var5 = wa3Var5.h;
        if (h83Var5 == null) {
            h83Var5 = new h83();
            wa3Var5.h = h83Var5;
        }
        int i4 = h83Var5.b - 1;
        h83 h83Var6 = i4 >= 0 ? (h83) h83Var5.l(i4) : new h83();
        h83 h83Var7 = wa3Var5.i;
        if (h83Var7 == null) {
            h83Var7 = new h83();
        }
        boolean z2 = true;
        wa3Var5.i = null;
        h83Var7.a(g53Var);
        e6 e6Var = null;
        while (h83Var7.j()) {
            g53 g53Var2 = (g53) h83Var7.l(h83Var7.b - 1);
            e6 e6Var2 = e6Var;
            if (g53Var2 instanceof j90) {
                j90 j90Var = (j90) g53Var2;
                h83Var7.a(j90Var.b);
                h83Var7.a(j90Var.a);
            } else if (g53Var2 instanceof e53) {
                h83Var6.a(g53Var2);
            } else {
                if (e6Var2 == null) {
                    wa3Var3 = wa3Var4;
                    e6Var = new e6(h83Var6, (byte) 17);
                } else {
                    wa3Var3 = wa3Var4;
                    e6Var = e6Var2;
                }
                g53Var2.b(e6Var);
                wa3Var4 = wa3Var3;
            }
            e6Var = e6Var2;
            wa3Var3 = wa3Var4;
            wa3Var4 = wa3Var3;
        }
        wa3 wa3Var6 = wa3Var4;
        int i5 = h83Var6.b;
        int i6 = 0;
        if (i5 == i3) {
            f53 f53Var4 = va3Var2.t;
            i = 0;
            while (f53Var4 != null && i6 < i3) {
                e53 e53Var = (e53) h83Var4.g(i6);
                e53 e53Var2 = (e53) h83Var6.g(i6);
                if (x92.j(e53Var, e53Var2)) {
                    h83Var2 = h83Var4;
                    h83Var3 = h83Var6;
                    z = 2;
                } else {
                    h83Var2 = h83Var4;
                    h83Var3 = h83Var6;
                    z = e53Var.getClass() == e53Var2.getClass() ? z2 : false;
                }
                if (!z) {
                    f53Var4 = f53Var4.s;
                    break;
                }
                if (z == z2) {
                    wa3.h(e53Var, e53Var2, f53Var4);
                }
                f53Var4 = f53Var4.t;
                i6++;
                h83Var4 = h83Var2;
                h83Var6 = h83Var3;
                z2 = true;
            }
            h83Var2 = h83Var4;
            h83Var3 = h83Var6;
            f53 f53Var5 = f53Var4;
            if (i6 >= i3) {
                wa3Var = wa3Var6;
                h83Var4 = h83Var2;
                h83Var6 = h83Var3;
                wa3Var2 = wa3Var;
                va3Var = va3Var2;
                h83Var = h83Var6;
                i2 = i;
            } else {
                if (f53Var5 == null) {
                    throw ru3.d("structuralUpdate requires a non-null tail");
                }
                boolean z3 = gl2Var.Z != null;
                wa3Var2 = wa3Var6;
                h83Var4 = h83Var2;
                h83Var = h83Var3;
                wa3Var2.f(i6, h83Var4, h83Var, f53Var5, !z3);
                va3Var = va3Var2;
                i2 = 1;
            }
        } else {
            i = 0;
            wa3Var = wa3Var6;
            g53 g53Var3 = gl2Var.Z;
            if (g53Var3 != null && i3 == 0) {
                f53 f53Var6 = va3Var2;
                for (int i7 = 0; i7 < h83Var6.b; i7++) {
                    f53Var6 = wa3.a((e53) h83Var6.g(i7), f53Var6);
                }
                f53 f53Var7 = f53Var.s;
                while (f53Var7 != null && f53Var7 != va3Var2) {
                    int i8 = i | f53Var7.q;
                    f53Var7.r = i8;
                    f53Var7 = f53Var7.s;
                    i = i8;
                }
                wa3Var2 = wa3Var;
                va3Var = va3Var2;
                h83Var = h83Var6;
                i2 = 1;
            } else if (i5 == 0) {
                f53 f53Var8 = va3Var2.t;
                for (int i9 = 0; f53Var8 != null && i9 < h83Var4.b; i9++) {
                    f53Var8 = wa3.b(f53Var8).t;
                }
                gl2 u2 = gl2Var.u();
                n72Var.K = u2 != null ? u2.T.c : null;
                wa3Var.d = n72Var;
                wa3Var2 = wa3Var;
                va3Var = va3Var2;
                h83Var = h83Var6;
                i2 = i;
            } else {
                boolean z4 = g53Var3 != null;
                i2 = 1;
                wa3Var2 = wa3Var;
                va3Var = va3Var2;
                h83Var = h83Var6;
                wa3Var2.f(0, h83Var4, h83Var, va3Var, !z4);
            }
        }
        wa3Var2.g = h83Var;
        h83Var4.d();
        h83Var5.a(h83Var4);
        h83Var7.d();
        wa3Var5.i = h83Var7;
        f53 f53Var9 = va3Var.t;
        if (f53Var9 != null) {
            f53Var = f53Var9;
        }
        f53Var.s = null;
        va3Var.t = null;
        va3Var.r = -1;
        va3Var.v = null;
        if (f53Var == va3Var) {
            h72.b("trimChain did not update the head");
        }
        wa3Var2.f = f53Var;
        if (i2 != 0) {
            wa3Var2.g();
        }
        boolean c3 = wa3Var2.c(16);
        boolean c4 = wa3Var2.c(1024);
        this.U.j();
        if (this.v == null && wa3Var2.c(512)) {
            c0(this);
        }
        if (c == c3 && c2 == c4) {
            return;
        }
        xy3 rectManager = ((n6) jl2.a(this)).getRectManager();
        rectManager.getClass();
        if (!I() || this.u == -4) {
            return;
        }
        v73 v73Var = rectManager.c;
        int d = rectManager.d(this);
        long[] jArr = (long[]) v73Var.b;
        int i10 = d + 2;
        jArr[i10] = (jArr[i10] & (-6917529027641081857L)) | ((c4 ? 1L : 0L) * 2305843009213693952L) | ((c3 ? 1L : 0L) * 4611686018427387904L);
    }

    public final void b0(int i) {
        gl2 u;
        gl2 u2;
        int i2 = this.d0;
        if (i2 != i) {
            if (i > 0 && i2 == 0 && (u2 = u()) != null) {
                u2.b0(u2.d0 + 1);
            }
            if (i == 0 && this.d0 > 0 && (u = u()) != null) {
                u.b0(u.d0 - 1);
            }
            this.d0 = i;
        }
    }

    @Override // defpackage.ib0
    public final void c() {
        n5 m16getAutofillManager;
        y75 y75Var = this.C;
        if (y75Var != null) {
            y75Var.c();
        }
        ul2 ul2Var = this.V;
        if (ul2Var != null) {
            ul2Var.i(true);
        }
        this.e0 = true;
        f53 f53Var = this.T.e;
        for (f53 f53Var2 = f53Var; f53Var2 != null; f53Var2 = f53Var2.s) {
            if (f53Var2.B) {
                f53Var2.Z0();
            }
        }
        for (f53 f53Var3 = f53Var; f53Var3 != null; f53Var3 = f53Var3.s) {
            if (f53Var3.B) {
                f53Var3.b1();
            }
        }
        while (f53Var != null) {
            if (f53Var.B) {
                f53Var.V0();
            }
            f53Var = f53Var.s;
        }
        if (I()) {
            this.G = null;
            this.F = false;
        }
        wj3 wj3Var = this.B;
        if (wj3Var == null || (m16getAutofillManager = ((n6) wj3Var).m16getAutofillManager()) == null || !m16getAutofillManager.v.f(this.p)) {
            return;
        }
        m16getAutofillManager.o.w(m16getAutofillManager.q, this.p, false);
    }

    public final void c0(gl2 gl2Var) {
        if (x92.j(gl2Var, this.v)) {
            return;
        }
        this.v = gl2Var;
        kl2 kl2Var = this.U;
        if (gl2Var != null) {
            if (kl2Var.q == null) {
                kl2Var.q = new a13(kl2Var);
            }
            wa3 wa3Var = this.T;
            cb3 cb3Var = wa3Var.c.J;
            for (cb3 cb3Var2 = wa3Var.d; !x92.j(cb3Var2, cb3Var) && cb3Var2 != null; cb3Var2 = cb3Var2.J) {
                cb3Var2.f1();
            }
        } else {
            kl2Var.q = null;
            kl2Var.f = false;
            kl2Var.e = false;
        }
        E();
    }

    public final void d(wj3 wj3Var) {
        gl2 gl2Var;
        ta4 w;
        if (this.B != null) {
            h72.b("Cannot attach " + this + " as it already is attached.  Tree: " + g(0));
        }
        gl2 gl2Var2 = this.A;
        if (gl2Var2 != null && !x92.j(gl2Var2.B, wj3Var)) {
            gl2 u = u();
            wj3 wj3Var2 = u != null ? u.B : null;
            String g = g(0);
            gl2 gl2Var3 = this.A;
            h72.b("Attaching to a different owner(" + wj3Var + ") than the parent's owner(" + wj3Var2 + "). This tree: " + g + " Parent tree: " + (gl2Var3 != null ? gl2Var3.g(0) : null));
        }
        gl2 u2 = u();
        kl2 kl2Var = this.U;
        if (u2 == null) {
            kl2Var.p.G = true;
            ((n6) wj3Var).getRectManager().g(this);
            a13 a13Var = kl2Var.q;
            if (a13Var != null) {
                a13Var.E = z03.o;
            }
        }
        wa3 wa3Var = this.T;
        wa3Var.d.K = u2 != null ? u2.T.c : null;
        this.B = wj3Var;
        this.D = (u2 != null ? u2.D : -1) + 1;
        g53 g53Var = this.Z;
        if (g53Var != null) {
            b(g53Var);
        }
        this.Z = null;
        ((n6) wj3Var).getLayoutNodes().i(this.p, this);
        gl2 gl2Var4 = this.A;
        if (gl2Var4 == null || (gl2Var = gl2Var4.v) == null) {
            gl2Var = this.v;
        }
        c0(gl2Var);
        if (this.v == null && wa3Var.c(512)) {
            c0(this);
        }
        if (!this.e0) {
            for (f53 f53Var = wa3Var.f; f53Var != null; f53Var = f53Var.t) {
                f53Var.U0();
            }
        }
        z83 z83Var = (z83) this.x.p;
        Object[] objArr = z83Var.o;
        int i = z83Var.q;
        for (int i2 = 0; i2 < i; i2++) {
            ((gl2) objArr[i2]).d(wj3Var);
        }
        if (!this.e0) {
            wa3Var.e();
        }
        E();
        if (u2 != null) {
            u2.E();
        }
        sd sdVar = this.a0;
        if (sdVar != null) {
            sdVar.k(wj3Var);
        }
        kl2Var.j();
        if (!this.e0 && wa3Var.c(8)) {
            G();
        }
        n5 m16getAutofillManager = ((n6) wj3Var).m16getAutofillManager();
        if (m16getAutofillManager == null || (w = w()) == null || !w.o.b(db4.q)) {
            return;
        }
        m16getAutofillManager.v.a(this.p);
        m16getAutofillManager.o.w(m16getAutofillManager.q, this.p, true);
    }

    public final void d0(i33 i33Var) {
        if (x92.j(this.K, i33Var)) {
            return;
        }
        this.K = i33Var;
        q72 q72Var = this.L;
        if (q72Var != null) {
            q72Var.L(i33Var);
        }
        E();
    }

    public final void e() {
        this.R = this.Q;
        el2 el2Var = el2.q;
        this.Q = el2Var;
        z83 z = z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            gl2 gl2Var = (gl2) objArr[i2];
            if (gl2Var.Q != el2Var) {
                gl2Var.e();
            }
        }
    }

    public final void e0(g53 g53Var) {
        if (this.o && this.Y != d53.a) {
            h72.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.e0) {
            h72.a("modifier is updated when deactivated");
        }
        if (!I()) {
            this.Z = g53Var;
            return;
        }
        b(g53Var);
        if (this.F) {
            G();
        }
    }

    public final void f() {
        this.R = this.Q;
        this.Q = el2.q;
        z83 z = z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            gl2 gl2Var = (gl2) objArr[i2];
            if (gl2Var.Q == el2.p) {
                gl2Var.f();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [f53] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final void f0(x75 x75Var) {
        if (x92.j(this.O, x75Var)) {
            return;
        }
        this.O = x75Var;
        f53 f53Var = this.T.f;
        if ((f53Var.r & 16) != 0) {
            while (f53Var != null) {
                if ((f53Var.q & 16) != 0) {
                    gr0 gr0Var = f53Var;
                    ?? r2 = 0;
                    while (gr0Var != 0) {
                        if (gr0Var instanceof bt3) {
                            ((bt3) gr0Var).u0();
                        } else if ((gr0Var.q & 16) != 0 && (gr0Var instanceof gr0)) {
                            f53 f53Var2 = gr0Var.D;
                            int i = 0;
                            gr0Var = gr0Var;
                            r2 = r2;
                            while (f53Var2 != null) {
                                if ((f53Var2.q & 16) != 0) {
                                    i++;
                                    r2 = r2;
                                    if (i == 1) {
                                        gr0Var = f53Var2;
                                    } else {
                                        if (r2 == 0) {
                                            r2 = new z83(new f53[16]);
                                        }
                                        if (gr0Var != 0) {
                                            r2.b(gr0Var);
                                            gr0Var = 0;
                                        }
                                        r2.b(f53Var2);
                                    }
                                }
                                f53Var2 = f53Var2.t;
                                gr0Var = gr0Var;
                                r2 = r2;
                            }
                            if (i == 1) {
                            }
                        }
                        gr0Var = x92.O(r2);
                    }
                }
                if ((f53Var.r & 16) == 0) {
                    return;
                } else {
                    f53Var = f53Var.t;
                }
            }
        }
    }

    public final String g(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        z83 z = z();
        Object[] objArr = z.o;
        int i3 = z.q;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(((gl2) objArr[i4]).g(i + 1));
        }
        String sb2 = sb.toString();
        return i == 0 ? sb2.substring(0, sb2.length() - 1) : sb2;
    }

    public final void g0() {
        if (this.w <= 0 || !this.z) {
            return;
        }
        this.z = false;
        z83 z83Var = this.y;
        if (z83Var == null) {
            z83Var = new z83(new gl2[16]);
            this.y = z83Var;
        }
        z83Var.g();
        z83 z83Var2 = (z83) this.x.p;
        Object[] objArr = z83Var2.o;
        int i = z83Var2.q;
        for (int i2 = 0; i2 < i; i2++) {
            gl2 gl2Var = (gl2) objArr[i2];
            if (gl2Var.o) {
                z83Var.c(z83Var.q, gl2Var.z());
            } else {
                z83Var.b(gl2Var);
            }
        }
        kl2 kl2Var = this.U;
        kl2Var.p.N = true;
        a13 a13Var = kl2Var.q;
        if (a13Var != null) {
            a13Var.H = true;
        }
    }

    public final void h() {
        q03 q03Var;
        wj3 wj3Var = this.B;
        if (wj3Var == null) {
            gl2 u = u();
            h72.c("Cannot detach node that is already detached!  Tree: " + (u != null ? u.g(0) : null));
            kp.o();
            return;
        }
        gl2 u2 = u();
        kl2 kl2Var = this.U;
        if (u2 != null) {
            u2.C();
            u2.E();
            h33 h33Var = kl2Var.p;
            el2 el2Var = el2.q;
            h33Var.z = el2Var;
            a13 a13Var = kl2Var.q;
            if (a13Var != null) {
                a13Var.x = el2Var;
            }
        }
        hl2 hl2Var = kl2Var.p.L;
        hl2Var.b = true;
        hl2Var.c = false;
        hl2Var.e = false;
        hl2Var.d = false;
        hl2Var.f = false;
        hl2Var.g = false;
        hl2Var.h = null;
        a13 a13Var2 = kl2Var.q;
        if (a13Var2 != null && (q03Var = a13Var2.F) != null) {
            q03Var.b = true;
            q03Var.c = false;
            q03Var.e = false;
            q03Var.d = false;
            q03Var.f = false;
            q03Var.g = false;
            q03Var.h = null;
        }
        wa3 wa3Var = this.T;
        f53 f53Var = wa3Var.e;
        cb3 cb3Var = wa3Var.c.J;
        for (cb3 cb3Var2 = wa3Var.d; !x92.j(cb3Var2, cb3Var) && cb3Var2 != null; cb3Var2 = cb3Var2.J) {
            cb3Var2.D1();
            if (cb3Var2.I.J()) {
                cb3Var2.y1();
            }
        }
        td tdVar = this.b0;
        if (tdVar != null) {
            tdVar.k(wj3Var);
        }
        for (f53 f53Var2 = f53Var; f53Var2 != null; f53Var2 = f53Var2.s) {
            if (f53Var2.B) {
                f53Var2.b1();
            }
        }
        this.E = true;
        z83 z83Var = (z83) this.x.p;
        Object[] objArr = z83Var.o;
        int i = z83Var.q;
        for (int i2 = 0; i2 < i; i2++) {
            ((gl2) objArr[i2]).h();
        }
        this.E = false;
        while (f53Var != null) {
            if (f53Var.B) {
                f53Var.V0();
            }
            f53Var = f53Var.s;
        }
        n6 n6Var = (n6) wj3Var;
        n6Var.getLayoutNodes().g(this.p);
        f33 f33Var = n6Var.h0;
        sk skVar = (sk) f33Var.d;
        ((m04) skVar.o).o(this);
        ((m04) skVar.p).o(this);
        ((m04) skVar.q).o(this);
        ((z83) ((f44) f33Var.e).p).j(this);
        n6Var.b0 = true;
        n5 m16getAutofillManager = n6Var.m16getAutofillManager();
        if (m16getAutofillManager != null && m16getAutofillManager.v.f(this.p)) {
            m16getAutofillManager.o.w(m16getAutofillManager.q, this.p, false);
        }
        n6Var.getRectManager().h(this);
        this.B = null;
        c0(null);
        this.D = 0;
        h33 h33Var2 = kl2Var.p;
        h33Var2.w = Integer.MAX_VALUE;
        h33Var2.v = Integer.MAX_VALUE;
        h33Var2.G = false;
        a13 a13Var3 = kl2Var.q;
        if (a13Var3 != null) {
            a13Var3.w = Integer.MAX_VALUE;
            a13Var3.v = Integer.MAX_VALUE;
            a13Var3.E = z03.q;
        }
        if (wa3Var.c(8)) {
            ta4 ta4Var = this.G;
            this.G = null;
            this.F = false;
            n6Var.getSemanticsOwner().b(this, ta4Var);
            n6Var.B();
        }
    }

    public final void i(b40 b40Var, tt1 tt1Var) {
        try {
            this.T.d.d1(b40Var, tt1Var);
        } catch (Throwable th) {
            Z(th);
            throw null;
        }
    }

    public final void k() {
        if (this.v != null) {
            U(this, false, 5);
        } else {
            W(this, false, 5);
        }
        h33 h33Var = this.U.p;
        od0 od0Var = h33Var.x ? new od0(h33Var.r) : null;
        wj3 wj3Var = this.B;
        if (od0Var != null) {
            if (wj3Var != null) {
                ((n6) wj3Var).v(this, od0Var.a);
            }
        } else if (wj3Var != null) {
            ((n6) wj3Var).u(true);
        }
    }

    public final List l() {
        a13 a13Var = this.U.q;
        a13Var.getClass();
        z83 z83Var = a13Var.G;
        kl2 kl2Var = a13Var.t;
        kl2Var.a.n();
        if (!a13Var.H) {
            return z83Var.f();
        }
        gl2 gl2Var = kl2Var.a;
        z83 z = gl2Var.z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            gl2 gl2Var2 = (gl2) objArr[i2];
            if (z83Var.q <= i2) {
                a13 a13Var2 = gl2Var2.U.q;
                a13Var2.getClass();
                z83Var.b(a13Var2);
            } else {
                a13 a13Var3 = gl2Var2.U.q;
                a13Var3.getClass();
                Object[] objArr2 = z83Var.o;
                Object obj = objArr2[i2];
                objArr2[i2] = a13Var3;
            }
        }
        z83Var.l(((y83) gl2Var.n()).o.q, z83Var.q);
        a13Var.H = false;
        return z83Var.f();
    }

    public final List m() {
        return this.U.p.y0();
    }

    public final List n() {
        return z().f();
    }

    public final List o() {
        return ((z83) this.x.p).f();
    }

    public final boolean p() {
        return this.U.p.J;
    }

    public final boolean q() {
        return this.U.p.I;
    }

    public final el2 r() {
        return this.U.p.z;
    }

    public final el2 s() {
        el2 el2Var;
        a13 a13Var = this.U.q;
        return (a13Var == null || (el2Var = a13Var.x) == null) ? el2.q : el2Var;
    }

    public final q72 t() {
        q72 q72Var = this.L;
        if (q72Var != null) {
            return q72Var;
        }
        q72 q72Var2 = new q72(this, this.K);
        this.L = q72Var2;
        return q72Var2;
    }

    public final String toString() {
        return p17.a(this) + " children: " + ((y83) n()).o.q + " measurePolicy: " + this.K + " deactivated: " + this.e0 + " isVirtual: " + this.o + " isPlaced: " + J();
    }

    public final gl2 u() {
        gl2 gl2Var = this.A;
        while (gl2Var != null && gl2Var.o) {
            gl2Var = gl2Var.A;
        }
        return gl2Var;
    }

    public final int v() {
        return this.U.p.w;
    }

    public final ta4 w() {
        if (I() && !this.e0 && this.T.c(8)) {
            return this.G;
        }
        return null;
    }

    public final float x() {
        return this.U.p.S;
    }

    public final z83 y() {
        boolean z = this.J;
        z83 z83Var = this.I;
        if (z) {
            z83Var.g();
            z83Var.c(z83Var.q, z());
            Arrays.sort(z83Var.o, 0, z83Var.q, i0);
            this.J = false;
        }
        return z83Var;
    }

    public final z83 z() {
        g0();
        if (this.w == 0) {
            return (z83) this.x.p;
        }
        z83 z83Var = this.y;
        z83Var.getClass();
        return z83Var;
    }

    public gl2(int i) {
        this(va4.a.addAndGet(1), (i & 1) == 0);
    }
}
