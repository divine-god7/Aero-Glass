package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class oe2 implements xz3, uh0 {
    public final rh0 o;
    public final pg1 p;
    public final me0 q;
    public zm4 r;

    public oe2(rh0 rh0Var, pg1 pg1Var) {
        this.o = rh0Var;
        this.p = pg1Var;
        this.q = n63.c(rh0Var.l(this));
    }

    @Override // defpackage.xz3
    public final void a() {
        zm4 zm4Var = this.r;
        if (zm4Var != null) {
            zm4Var.e(yv6.a("Old job was still running!", null));
        }
        this.r = kp0.M(this.q, null, this.p, 3);
    }

    @Override // defpackage.xz3
    public final void c() {
        zm4 zm4Var = this.r;
        if (zm4Var != null) {
            zm4Var.G(new np2());
        }
        this.r = null;
    }

    @Override // defpackage.xz3
    public final void d() {
        zm4 zm4Var = this.r;
        if (zm4Var != null) {
            zm4Var.G(new np2());
        }
        this.r = null;
    }

    @Override // defpackage.ph0
    public final qh0 getKey() {
        return g70.E;
    }

    @Override // defpackage.rh0
    public final rh0 l(rh0 rh0Var) {
        return w70.Z(this, rh0Var);
    }

    @Override // defpackage.rh0
    public final ph0 q(qh0 qh0Var) {
        return w70.C(this, qh0Var);
    }

    @Override // defpackage.uh0
    public final void r(rh0 rh0Var, Throwable th) {
        ic0 ic0Var = (ic0) rh0Var.q(ic0.p);
        if (ic0Var != null) {
            as6.b(th, new v5(ic0Var, this, (byte) 9));
        }
        uh0 uh0Var = (uh0) this.o.q(g70.E);
        if (uh0Var == null) {
            throw th;
        }
        uh0Var.r(rh0Var, th);
    }

    @Override // defpackage.rh0
    public final Object t(pg1 pg1Var, Object obj) {
        return pg1Var.f(obj, this);
    }

    @Override // defpackage.rh0
    public final rh0 x(qh0 qh0Var) {
        return w70.V(this, qh0Var);
    }
}
