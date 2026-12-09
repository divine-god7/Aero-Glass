package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class g84 extends m53 {
    public final q84 a;
    public final li3 b;
    public final boolean c;
    public final boolean d;

    public g84(q84 q84Var, li3 li3Var, boolean z, boolean z2) {
        this.a = q84Var;
        this.b = li3Var;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g84)) {
            return false;
        }
        g84 g84Var = (g84) obj;
        return x92.j(this.a, g84Var.a) && this.b == g84Var.b && this.c == g84Var.c && this.d == g84Var.d;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new p84(null, null, null, this.b, null, this.a, this.c, this.d);
    }

    public final int hashCode() {
        return yk2.c(yk2.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 961, 31, this.c), 29791, this.d);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ((p84) f53Var).u1(null, null, null, this.b, null, this.a, this.c, this.d);
    }
}
