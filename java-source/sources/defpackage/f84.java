package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class f84 extends gr0 implements lc0, nc3 {
    public q84 E;
    public li3 F;
    public boolean G;
    public u91 H;
    public u73 I;
    public s00 J;
    public boolean K;
    public mj3 L;
    public p84 M;
    public fr0 N;
    public nj3 O;
    public mj3 P;
    public boolean Q;

    @Override // defpackage.fr0
    public final void N0() {
        boolean i1 = i1();
        if (this.Q != i1) {
            this.Q = i1;
            q84 q84Var = this.E;
            li3 li3Var = this.F;
            boolean z = this.K;
            mj3 mj3Var = z ? this.P : this.L;
            j1(this.J, this.H, this.I, li3Var, mj3Var, q84Var, z, this.G);
        }
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.nc3
    public final void U() {
        nj3 nj3Var = (nj3) x92.s(this, oj3.a);
        if (x92.j(nj3Var, this.O)) {
            return;
        }
        this.O = nj3Var;
        this.P = null;
        fr0 fr0Var = this.N;
        if (fr0Var != null) {
            f1(fr0Var);
        }
        this.N = null;
        h1();
        p84 p84Var = this.M;
        if (p84Var != null) {
            q84 q84Var = this.E;
            li3 li3Var = this.F;
            mj3 mj3Var = this.K ? this.P : this.L;
            p84Var.u1(this.J, this.H, this.I, li3Var, mj3Var, q84Var, this.G, this.Q);
        }
    }

    @Override // defpackage.f53
    public final void W0() {
        this.Q = i1();
        h1();
        if (this.M == null) {
            q84 q84Var = this.E;
            mj3 mj3Var = this.K ? this.P : this.L;
            p84 p84Var = new p84(this.J, this.H, this.I, this.F, mj3Var, q84Var, this.G, this.Q);
            e1(p84Var);
            this.M = p84Var;
        }
    }

    @Override // defpackage.f53
    public final void X0() {
        fr0 fr0Var = this.N;
        if (fr0Var != null) {
            f1(fr0Var);
        }
    }

    public final void h1() {
        fr0 fr0Var = this.N;
        if (fr0Var != null) {
            if (((f53) fr0Var).o.B) {
                return;
            }
            e1(fr0Var);
            return;
        }
        if (this.K) {
            d7.E(this, new e9(this, (byte) 27));
        }
        mj3 mj3Var = this.K ? this.P : this.L;
        if (mj3Var != null) {
            fr0 c = mj3Var.c();
            if (((f53) c).o.B) {
                return;
            }
            e1(c);
            this.N = c;
        }
    }

    public final boolean i1() {
        return (this.B ? x92.X(this).N : pk2.o) != pk2.p || this.F == li3.o;
    }

    public final void j1(s00 s00Var, u91 u91Var, u73 u73Var, li3 li3Var, mj3 mj3Var, q84 q84Var, boolean z, boolean z2) {
        boolean z3;
        this.E = q84Var;
        this.F = li3Var;
        boolean z4 = true;
        if (this.K != z) {
            this.K = z;
            z3 = true;
        } else {
            z3 = false;
        }
        if (x92.j(this.L, mj3Var)) {
            z4 = false;
        } else {
            this.L = mj3Var;
        }
        if (z3 || (z4 && !z)) {
            fr0 fr0Var = this.N;
            if (fr0Var != null) {
                f1(fr0Var);
            }
            this.N = null;
            h1();
        }
        this.G = z2;
        this.H = u91Var;
        this.I = u73Var;
        this.J = s00Var;
        boolean i1 = i1();
        this.Q = i1;
        p84 p84Var = this.M;
        if (p84Var != null) {
            p84Var.u1(s00Var, u91Var, u73Var, li3Var, this.K ? this.P : this.L, q84Var, z2, i1);
        }
    }
}
