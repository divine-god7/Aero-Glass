package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xt4 extends gr0 implements lc0, ht4 {
    public q72 E;
    public nu4 F;
    public ou4 G;
    public dh0 H;
    public zm4 I;
    public final ov0 J = mj4.b(new vf3(this, (byte) 14));
    public vy3 K = vy3.e;

    public xt4(q72 q72Var, nu4 nu4Var, ou4 ou4Var, dh0 dh0Var) {
        this.E = q72Var;
        this.F = nu4Var;
        this.G = ou4Var;
        this.H = dh0Var;
    }

    @Override // defpackage.ht4
    public final gt4 M0() {
        return (gt4) this.J.getValue();
    }

    @Override // defpackage.f53
    public final void W0() {
        q72 q72Var = this.E;
        q72Var.q = x05.q;
        q72Var.p = this;
    }

    @Override // defpackage.f53
    public final void X0() {
        q72 q72Var = this.E;
        q72Var.q = x05.p;
        q72Var.p = null;
    }

    @Override // defpackage.ht4
    public final long h(ok2 ok2Var) {
        return o(ok2Var).f();
    }

    @Override // defpackage.ht4
    public final vy3 o(ok2 ok2Var) {
        if (!this.B) {
            return this.K;
        }
        vy3 vy3Var = (vy3) this.H.k(ok2Var);
        if (vy3Var == null) {
            return this.K;
        }
        this.K = vy3Var;
        return vy3Var;
    }
}
