package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class z93 extends xi4 {
    public final bg1 e;
    public final xi4 f;

    public z93(long j, cj4 cj4Var, bg1 bg1Var, xi4 xi4Var) {
        super(j, cj4Var);
        this.e = bg1Var;
        this.f = xi4Var;
        xi4Var.k();
    }

    @Override // defpackage.xi4
    public final void c() {
        xi4 xi4Var = this.f;
        if (this.c) {
            return;
        }
        if (this.b != xi4Var.g()) {
            a();
        }
        xi4Var.l();
        this.c = true;
        synchronized (ej4.c) {
            o();
        }
    }

    @Override // defpackage.xi4
    public final bg1 e() {
        return this.e;
    }

    @Override // defpackage.xi4
    public final boolean f() {
        return true;
    }

    @Override // defpackage.xi4
    public final xi4 u(bg1 bg1Var) {
        return new z93(this.b, this.a, ej4.i(bg1Var, this.e, true), this.f);
    }
}
