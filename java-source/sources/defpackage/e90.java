package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class e90 extends m53 {
    public final u73 a;
    public final boolean b;
    public final boolean c;
    public final t34 d;
    public final zf1 e;
    public final zf1 f;

    public e90(zf1 zf1Var, zf1 zf1Var2, u73 u73Var, t34 t34Var, boolean z, boolean z2) {
        this.a = u73Var;
        this.b = z;
        this.c = z2;
        this.d = t34Var;
        this.e = zf1Var;
        this.f = zf1Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e90.class != obj.getClass()) {
            return false;
        }
        e90 e90Var = (e90) obj;
        return x92.j(this.a, e90Var.a) && this.b == e90Var.b && this.c == e90Var.c && x92.j(this.d, e90Var.d) && this.e == e90Var.e && this.f == e90Var.f;
    }

    @Override // defpackage.m53
    public final f53 h() {
        boolean z = this.c;
        return new h90(this.e, this.f, this.a, this.d, this.b, z);
    }

    public final int hashCode() {
        u73 u73Var = this.a;
        int c = yk2.c(yk2.c((u73Var != null ? u73Var.hashCode() : 0) * 961, 31, this.b), 961, this.c);
        t34 t34Var = this.d;
        int hashCode = (this.e.hashCode() + ((c + (t34Var != null ? Integer.hashCode(t34Var.a) : 0)) * 31)) * 961;
        zf1 zf1Var = this.f;
        return Boolean.hashCode(true) + ((hashCode + (zf1Var != null ? zf1Var.hashCode() : 0)) * 961);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        boolean z;
        h90 h90Var = (h90) f53Var;
        h90Var.Y = true;
        boolean z2 = h90Var.X == null;
        zf1 zf1Var = this.f;
        if (z2 != (zf1Var == null)) {
            h90Var.i1();
            b33.M(h90Var);
            z = true;
        } else {
            z = false;
        }
        h90Var.X = zf1Var;
        boolean z3 = h90Var.I;
        boolean z4 = this.c;
        boolean z5 = z3 != z4 ? true : z;
        h90Var.t1(this.a, this.b, z4, null, this.d, this.e);
        if (z5) {
            h90Var.u1(false);
            h90Var.u1(true);
        }
    }
}
