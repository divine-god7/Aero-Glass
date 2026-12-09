package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class uw extends f53 implements g01, nc3, wa4 {
    public long C;
    public w00 D;
    public float E;
    public pf4 F;
    public long G;
    public pk2 H;
    public n63 I;
    public pf4 J;
    public n63 K;

    @Override // defpackage.nc3
    public final void U() {
        this.G = 9205357640488583168L;
        this.H = null;
        this.I = null;
        this.J = null;
        o35.P(this);
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        n63 n63Var;
        d40 d40Var = il2Var.o;
        if (this.F == e44.c) {
            if (!g45.a(this.C, b80.l)) {
                h01.Q(il2Var, this.C, 0L, 0L, 0.0f, null, 0, 126);
            }
            w00 w00Var = this.D;
            if (w00Var != null) {
                h01.G(il2Var, w00Var, 0L, 0L, this.E, null, 0, 118);
            }
        } else {
            if (rh4.a(d40Var.d(), this.G) && il2Var.getLayoutDirection() == this.H && x92.j(this.J, this.F)) {
                n63Var = this.I;
                n63Var.getClass();
            } else {
                d7.E(this, new ic(this, il2Var, (byte) 3));
                n63Var = this.K;
                this.K = null;
            }
            this.I = n63Var;
            this.G = d40Var.d();
            this.H = il2Var.getLayoutDirection();
            this.J = this.F;
            n63Var.getClass();
            if (!g45.a(this.C, b80.l)) {
                e44.y(il2Var, n63Var, this.C);
            }
            w00 w00Var2 = this.D;
            if (w00Var2 != null) {
                e44.x(il2Var, n63Var, w00Var2, this.E, null, 56);
            }
        }
        il2Var.a();
    }

    @Override // defpackage.wa4
    public final boolean i() {
        return false;
    }

    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
        eb4.l(hb4Var, this.F);
    }
}
