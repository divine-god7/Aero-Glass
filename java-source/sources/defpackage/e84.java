package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class e84 extends m53 {
    public final q84 a;
    public final li3 b;
    public final boolean c;
    public final u91 d;
    public final u73 e;
    public final s00 f;
    public final boolean g;
    public final mj3 h;

    public e84(s00 s00Var, u91 u91Var, u73 u73Var, li3 li3Var, mj3 mj3Var, q84 q84Var, boolean z, boolean z2) {
        this.a = q84Var;
        this.b = li3Var;
        this.c = z;
        this.d = u91Var;
        this.e = u73Var;
        this.f = s00Var;
        this.g = z2;
        this.h = mj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e84.class != obj.getClass()) {
            return false;
        }
        e84 e84Var = (e84) obj;
        return this.a.equals(e84Var.a) && this.b == e84Var.b && this.c == e84Var.c && x92.j(this.d, e84Var.d) && x92.j(this.e, e84Var.e) && x92.j(this.f, e84Var.f) && this.g == e84Var.g && x92.j(this.h, e84Var.h);
    }

    @Override // defpackage.m53
    public final f53 h() {
        f84 f84Var = new f84();
        f84Var.E = this.a;
        f84Var.F = this.b;
        f84Var.G = this.c;
        f84Var.H = this.d;
        f84Var.I = this.e;
        f84Var.J = this.f;
        f84Var.K = this.g;
        f84Var.L = this.h;
        return f84Var;
    }

    public final int hashCode() {
        int c = yk2.c(yk2.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, false);
        u91 u91Var = this.d;
        int hashCode = (c + (u91Var != null ? u91Var.hashCode() : 0)) * 31;
        u73 u73Var = this.e;
        int hashCode2 = (hashCode + (u73Var != null ? u73Var.hashCode() : 0)) * 31;
        s00 s00Var = this.f;
        int c2 = yk2.c((hashCode2 + (s00Var != null ? s00Var.hashCode() : 0)) * 31, 31, this.g);
        mj3 mj3Var = this.h;
        return c2 + (mj3Var != null ? mj3Var.hashCode() : 0);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ((f84) f53Var).j1(this.f, this.d, this.e, this.b, this.h, this.a, this.g, this.c);
    }
}
