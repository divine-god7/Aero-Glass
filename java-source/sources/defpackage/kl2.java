package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kl2 {
    public final gl2 a;
    public boolean b;
    public boolean c;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public a13 q;
    public cl2 d = cl2.s;
    public final h33 p = new h33(this);

    public kl2(gl2 gl2Var) {
        this.a = gl2Var;
    }

    public final cb3 a() {
        return this.a.T.d;
    }

    public final void b() {
        cl2 cl2Var = this.a.U.d;
        cl2 cl2Var2 = cl2.q;
        cl2 cl2Var3 = cl2.r;
        if (cl2Var == cl2Var2 || cl2Var == cl2Var3) {
            if (this.p.O) {
                g(true);
            } else {
                f(true);
            }
        }
        if (cl2Var == cl2Var3) {
            a13 a13Var = this.q;
            if (a13Var == null || !a13Var.I) {
                h(true);
            } else {
                i(true);
            }
        }
    }

    public final void c(long j) {
        a13 a13Var = this.q;
        if (a13Var != null) {
            kl2 kl2Var = a13Var.t;
            kl2Var.d = cl2.p;
            gl2 gl2Var = kl2Var.a;
            kl2Var.e = false;
            a13Var.M = j;
            yj3 snapshotObserver = ((n6) jl2.a(gl2Var)).getSnapshotObserver();
            y03 y03Var = a13Var.N;
            snapshotObserver.a.d(gl2Var, snapshotObserver.b, y03Var);
            kl2Var.f = true;
            kl2Var.g = true;
            boolean N = b33.N(gl2Var);
            h33 h33Var = kl2Var.p;
            if (N) {
                h33Var.J = true;
                h33Var.K = true;
            } else {
                h33Var.I = true;
            }
            kl2Var.d = cl2.s;
        }
    }

    public final void d(int i) {
        int i2 = this.l;
        this.l = i;
        if ((i2 == 0) != (i == 0)) {
            gl2 u = this.a.u();
            kl2 kl2Var = u != null ? u.U : null;
            if (kl2Var != null) {
                int i3 = kl2Var.l;
                if (i == 0) {
                    kl2Var.d(i3 - 1);
                } else {
                    kl2Var.d(i3 + 1);
                }
            }
        }
    }

    public final void e(int i) {
        int i2 = this.o;
        this.o = i;
        if ((i2 == 0) != (i == 0)) {
            gl2 u = this.a.u();
            kl2 kl2Var = u != null ? u.U : null;
            if (kl2Var != null) {
                int i3 = kl2Var.o;
                if (i == 0) {
                    kl2Var.e(i3 - 1);
                } else {
                    kl2Var.e(i3 + 1);
                }
            }
        }
    }

    public final void f(boolean z) {
        if (this.k != z) {
            this.k = z;
            if (z && !this.j) {
                d(this.l + 1);
            } else {
                if (z || this.j) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void g(boolean z) {
        if (this.j != z) {
            this.j = z;
            if (z && !this.k) {
                d(this.l + 1);
            } else {
                if (z || this.k) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void h(boolean z) {
        if (this.n != z) {
            this.n = z;
            if (z && !this.m) {
                e(this.o + 1);
            } else {
                if (z || this.m) {
                    return;
                }
                e(this.o - 1);
            }
        }
    }

    public final void i(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (z && !this.n) {
                e(this.o + 1);
            } else {
                if (z || this.n) {
                    return;
                }
                e(this.o - 1);
            }
        }
    }

    public final void j() {
        h33 h33Var = this.p;
        kl2 kl2Var = h33Var.t;
        Object obj = h33Var.F;
        gl2 gl2Var = this.a;
        if ((obj != null || kl2Var.a().k() != null) && h33Var.E) {
            h33Var.E = false;
            h33Var.F = kl2Var.a().k();
            gl2 u = gl2Var.u();
            if (u != null) {
                gl2.W(u, false, 7);
            }
        }
        a13 a13Var = this.q;
        if (a13Var != null) {
            kl2 kl2Var2 = a13Var.t;
            if (a13Var.L == null) {
                w03 i1 = kl2Var2.a().i1();
                i1.getClass();
                if (i1.k() == null) {
                    return;
                }
            }
            if (a13Var.K) {
                a13Var.K = false;
                w03 i12 = kl2Var2.a().i1();
                i12.getClass();
                a13Var.L = i12.k();
                if (b33.N(gl2Var)) {
                    gl2 u2 = gl2Var.u();
                    if (u2 != null) {
                        gl2.W(u2, false, 7);
                        return;
                    }
                    return;
                }
                gl2 u3 = gl2Var.u();
                if (u3 != null) {
                    gl2.U(u3, false, 7);
                }
            }
        }
    }
}
