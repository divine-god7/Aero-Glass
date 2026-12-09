package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class c25 extends xi4 {
    public final xi4 e;
    public final boolean f;
    public final boolean g;
    public bg1 h;
    public final long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c25(xi4 xi4Var, bg1 bg1Var, boolean z, boolean z2) {
        super(0L, cj4.s);
        bg1 e;
        n64 n64Var = ej4.a;
        this.e = xi4Var;
        this.f = z;
        this.g = z2;
        this.h = ej4.i(bg1Var, (xi4Var == null || (e = xi4Var.e()) == null) ? ej4.j.e : e, z);
        this.i = ho4.a();
    }

    @Override // defpackage.xi4
    public final void c() {
        xi4 xi4Var;
        this.c = true;
        if (!this.g || (xi4Var = this.e) == null) {
            return;
        }
        xi4Var.c();
    }

    @Override // defpackage.xi4
    public final cj4 d() {
        return v().d();
    }

    @Override // defpackage.xi4
    public final bg1 e() {
        return this.h;
    }

    @Override // defpackage.xi4
    public final boolean f() {
        return v().f();
    }

    @Override // defpackage.xi4
    public final long g() {
        return v().g();
    }

    @Override // defpackage.xi4
    public final bg1 i() {
        return null;
    }

    @Override // defpackage.xi4
    public final void k() {
        tf6.c();
        throw null;
    }

    @Override // defpackage.xi4
    public final void l() {
        tf6.c();
        throw null;
    }

    @Override // defpackage.xi4
    public final void m() {
        v().m();
    }

    @Override // defpackage.xi4
    public final void n(qn4 qn4Var) {
        v().n(qn4Var);
    }

    @Override // defpackage.xi4
    public final xi4 u(bg1 bg1Var) {
        bg1 i = ej4.i(bg1Var, this.h, true);
        return !this.f ? ej4.e(v().u(null), i, true) : v().u(i);
    }

    public final xi4 v() {
        xi4 xi4Var = this.e;
        return xi4Var == null ? ej4.j : xi4Var;
    }
}
