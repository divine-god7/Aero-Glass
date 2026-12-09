package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class b25 extends v83 {
    public final v83 o;
    public final boolean p;
    public final boolean q;
    public bg1 r;
    public bg1 s;
    public final long t;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b25(defpackage.v83 r8, defpackage.bg1 r9, defpackage.bg1 r10, boolean r11, boolean r12) {
        /*
            r7 = this;
            n64 r0 = defpackage.ej4.a
            if (r8 == 0) goto La
            bg1 r0 = r8.e()
            if (r0 != 0) goto Le
        La:
            ws1 r0 = defpackage.ej4.j
            bg1 r0 = r0.e
        Le:
            bg1 r5 = defpackage.ej4.i(r9, r0, r11)
            if (r8 == 0) goto L1a
            bg1 r9 = r8.i()
            if (r9 != 0) goto L1e
        L1a:
            ws1 r9 = defpackage.ej4.j
            bg1 r9 = r9.f
        L1e:
            bg1 r6 = defpackage.ej4.j(r10, r9)
            r2 = 0
            cj4 r4 = defpackage.cj4.s
            r1 = r7
            r1.<init>(r2, r4, r5, r6)
            r1.o = r8
            r1.p = r11
            r1.q = r12
            bg1 r7 = r1.e
            r1.r = r7
            bg1 r7 = r1.f
            r1.s = r7
            long r7 = defpackage.ho4.a()
            r1.t = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b25.<init>(v83, bg1, bg1, boolean, boolean):void");
    }

    @Override // defpackage.v83
    public final void B(r83 r83Var) {
        tf6.c();
        throw null;
    }

    @Override // defpackage.v83
    public final v83 C(bg1 bg1Var, bg1 bg1Var2) {
        bg1 i = ej4.i(bg1Var, this.r, true);
        bg1 j = ej4.j(bg1Var2, this.s);
        return !this.p ? new b25(D().C(null, j), i, j, false, true) : D().C(i, j);
    }

    public final v83 D() {
        v83 v83Var = this.o;
        return v83Var == null ? ej4.j : v83Var;
    }

    @Override // defpackage.v83, defpackage.xi4
    public final void c() {
        v83 v83Var;
        this.c = true;
        if (!this.q || (v83Var = this.o) == null) {
            return;
        }
        v83Var.c();
    }

    @Override // defpackage.xi4
    public final cj4 d() {
        return D().d();
    }

    @Override // defpackage.v83, defpackage.xi4
    public final bg1 e() {
        return this.r;
    }

    @Override // defpackage.xi4
    public final boolean f() {
        return D().f();
    }

    @Override // defpackage.xi4
    public final long g() {
        return D().g();
    }

    @Override // defpackage.v83, defpackage.xi4
    public final int h() {
        return D().h();
    }

    @Override // defpackage.v83, defpackage.xi4
    public final bg1 i() {
        return this.s;
    }

    @Override // defpackage.v83, defpackage.xi4
    public final void k() {
        tf6.c();
        throw null;
    }

    @Override // defpackage.v83, defpackage.xi4
    public final void l() {
        tf6.c();
        throw null;
    }

    @Override // defpackage.v83, defpackage.xi4
    public final void m() {
        D().m();
    }

    @Override // defpackage.v83, defpackage.xi4
    public final void n(qn4 qn4Var) {
        D().n(qn4Var);
    }

    @Override // defpackage.xi4
    public final void r(cj4 cj4Var) {
        tf6.c();
        throw null;
    }

    @Override // defpackage.xi4
    public final void s(long j) {
        tf6.c();
        throw null;
    }

    @Override // defpackage.v83, defpackage.xi4
    public final void t(int i) {
        D().t(i);
    }

    @Override // defpackage.v83, defpackage.xi4
    public final xi4 u(bg1 bg1Var) {
        bg1 i = ej4.i(bg1Var, this.r, true);
        return !this.p ? ej4.e(D().u(null), i, true) : D().u(i);
    }

    @Override // defpackage.v83
    public final b33 w() {
        return D().w();
    }

    @Override // defpackage.v83
    public final r83 x() {
        return D().x();
    }

    @Override // defpackage.v83
    /* renamed from: y */
    public final bg1 e() {
        return this.r;
    }
}
