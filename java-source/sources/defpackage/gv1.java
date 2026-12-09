package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gv1 extends f53 implements lc0, xk2, nc3 {
    public iw4 C;
    public int D;
    public int E;
    public boolean F;
    public int G;
    public int H;
    public iw4 I;
    public a45 J;

    @Override // defpackage.xk2
    public final int K(u03 u03Var, d33 d33Var, int i) {
        f1(u03Var);
        int i2 = this.G;
        if (i2 == this.H) {
            return i2;
        }
        int j0 = d33Var.j0(i);
        int i3 = this.G;
        int i4 = this.H;
        if (j0 < i3) {
            j0 = i3;
        }
        return j0 > i4 ? i4 : j0;
    }

    @Override // defpackage.fr0
    public final void N0() {
        this.I = tn4.f(this.C, x92.X(this).N);
        this.F = true;
        x92.E(this);
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.nc3
    public final void U() {
        if (this.J != null) {
            d7.E(this, new fv1(this, (byte) 1));
        }
        this.F = true;
        x92.E(this);
    }

    @Override // defpackage.f53
    public final void W0() {
        od1 od1Var = (od1) x92.s(this, qc0.k);
        this.I = tn4.f(this.C, x92.X(this).N);
        pd1 pd1Var = g1().a.f;
        qe1 qe1Var = g1().a.c;
        if (qe1Var == null) {
            qe1Var = qe1.t;
        }
        me1 me1Var = g1().a.d;
        int i = me1Var != null ? me1Var.a : 0;
        ne1 ne1Var = g1().a.e;
        this.J = ((qd1) od1Var).b(pd1Var, qe1Var, i, ne1Var != null ? ne1Var.a : 65535);
        d7.E(this, new fv1(this, (byte) 0));
        this.F = true;
    }

    @Override // defpackage.f53
    public final void X0() {
        this.I = null;
        this.J = null;
        this.F = false;
    }

    @Override // defpackage.fr0
    public final void a() {
        this.F = true;
        x92.E(this);
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        if (this.F) {
            e1(k33Var, g1(), (od1) x92.s(this, qc0.k));
            this.F = false;
        }
        int i = this.G;
        int y = i != -1 ? b33.y(i, od0.i(j), od0.g(j)) : od0.i(j);
        int i2 = this.H;
        ar3 e = d33Var.e(od0.a(j, 0, 0, y, i2 != -1 ? b33.y(i2, od0.i(j), od0.g(j)) : od0.g(j), 3));
        return k33Var.z0(e.o, e.p, t31.o, new eq(e, (byte) 3));
    }

    public final void e1(k33 k33Var, iw4 iw4Var, od1 od1Var) {
        ov4 ov4Var = du4.b(iw4Var, k33Var, od1Var, 3, true).d;
        float g = ov4Var.g(0);
        float g2 = ov4Var.g(1);
        float g3 = ov4Var.g(2);
        this.G = w70.v(g, g2, g3, this.D, 1);
        this.H = w70.v(g, g2, g3, this.E, Integer.MAX_VALUE);
    }

    public final void f1(u03 u03Var) {
        if (this.F) {
            e1(u03Var, g1(), (od1) x92.s(this, qc0.k));
            this.F = false;
        }
        int i = this.G;
        this.G = i >= 0 ? i : 0;
        int i2 = this.H;
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        this.H = i2;
    }

    public final iw4 g1() {
        iw4 iw4Var = this.I;
        if (iw4Var != null) {
            return iw4Var;
        }
        throw ru3.A("Resolved style is not set.");
    }

    @Override // defpackage.xk2
    public final int p(u03 u03Var, d33 d33Var, int i) {
        f1(u03Var);
        int i2 = this.G;
        int i3 = this.H;
        if (i2 == i3) {
            return i3;
        }
        int g = d33Var.g(i);
        int i4 = this.G;
        int i5 = this.H;
        if (g < i4) {
            g = i4;
        }
        return g > i5 ? i5 : g;
    }
}
