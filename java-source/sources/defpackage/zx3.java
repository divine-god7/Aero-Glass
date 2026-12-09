package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zx3 extends xi4 {
    public final bg1 e;
    public int f;

    public zx3(long j, cj4 cj4Var, bg1 bg1Var) {
        super(j, cj4Var);
        this.e = bg1Var;
        this.f = 1;
    }

    @Override // defpackage.xi4
    public final void c() {
        if (this.c) {
            return;
        }
        l();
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
    public final bg1 i() {
        return null;
    }

    @Override // defpackage.xi4
    public final void k() {
        this.f++;
    }

    @Override // defpackage.xi4
    public final void l() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            a();
        }
    }

    @Override // defpackage.xi4
    public final void n(qn4 qn4Var) {
        n64 n64Var = ej4.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // defpackage.xi4
    public final xi4 u(bg1 bg1Var) {
        ej4.v(this);
        return new z93(this.b, this.a, ej4.i(bg1Var, this.e, true), this);
    }

    @Override // defpackage.xi4
    public final void m() {
    }
}
