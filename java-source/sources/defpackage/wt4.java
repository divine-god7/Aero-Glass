package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class wt4 extends m53 {
    public final q72 a;
    public final nu4 b;
    public final ou4 c;
    public final dh0 d;

    public wt4(q72 q72Var, nu4 nu4Var, ou4 ou4Var, dh0 dh0Var) {
        this.a = q72Var;
        this.b = nu4Var;
        this.c = ou4Var;
        this.d = dh0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt4)) {
            return false;
        }
        wt4 wt4Var = (wt4) obj;
        return this.a == wt4Var.a && this.b == wt4Var.b && this.c == wt4Var.c && this.d == wt4Var.d;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new xt4(this.a, this.b, this.c, this.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        xt4 xt4Var = (xt4) f53Var;
        xt4Var.E.p = null;
        q72 q72Var = this.a;
        xt4Var.E = q72Var;
        q72Var.p = xt4Var;
        q72Var.q = xt4Var.B ? x05.q : x05.p;
        xt4Var.F = this.b;
        xt4Var.G = this.c;
        xt4Var.H = this.d;
    }
}
