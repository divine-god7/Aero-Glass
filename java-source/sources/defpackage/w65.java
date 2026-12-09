package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class w65 extends m53 {
    public final a25 a;
    public final v15 b;
    public final t41 c;
    public final u51 d;
    public final dg4 e;

    public w65(a25 a25Var, v15 v15Var, t41 t41Var, u51 u51Var, dg4 dg4Var) {
        this.a = a25Var;
        this.b = v15Var;
        this.c = t41Var;
        this.d = u51Var;
        this.e = dg4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w65) {
            w65 w65Var = (w65) obj;
            return x92.j(this.a, w65Var.a) && x92.j(this.b, w65Var.b) && this.c.equals(w65Var.c) && x92.j(this.d, w65Var.d) && this.e == w65Var.e;
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        y65 y65Var = new y65();
        y65Var.C = this.b;
        y65Var.D = this.c;
        y65Var.E = this.d;
        y65Var.F = this.e;
        return y65Var;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        y65 y65Var = (y65) f53Var;
        y65Var.getClass();
        y65Var.C = this.b;
        y65Var.D = this.c;
        y65Var.E = this.d;
        y65Var.F = this.e;
    }

    public final String toString() {
        return "VeilModifierElement(transition=" + this.a + ", veilAnimation=" + this.b + ", enter=" + this.c + ", exit=" + this.d + ", mutableTransformState=" + this.e + ")";
    }
}
