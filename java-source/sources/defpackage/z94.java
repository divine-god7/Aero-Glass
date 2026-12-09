package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class z94 extends m53 {
    public final boolean a;
    public final u73 b;
    public final boolean c;
    public final t34 d;
    public final zf1 e;

    public z94(boolean z, u73 u73Var, boolean z2, t34 t34Var, zf1 zf1Var) {
        this.a = z;
        this.b = u73Var;
        this.c = z2;
        this.d = t34Var;
        this.e = zf1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z94.class != obj.getClass()) {
            return false;
        }
        z94 z94Var = (z94) obj;
        return this.a == z94Var.a && x92.j(this.b, z94Var.b) && this.c == z94Var.c && this.d.equals(z94Var.d) && this.e == z94Var.e;
    }

    @Override // defpackage.m53
    public final f53 h() {
        aa4 aa4Var = new aa4(this.b, this.c, true, null, this.d, this.e);
        aa4Var.Z = this.a;
        return aa4Var;
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.a) * 31;
        u73 u73Var = this.b;
        return this.e.hashCode() + ru3.c(this.d.a, yk2.c(yk2.c((hashCode + (u73Var != null ? u73Var.hashCode() : 0)) * 961, 31, this.c), 31, true), 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        aa4 aa4Var = (aa4) f53Var;
        boolean z = aa4Var.Z;
        boolean z2 = this.a;
        if (z != z2) {
            aa4Var.Z = z2;
            b33.M(aa4Var);
        }
        aa4Var.t1(this.b, this.c, true, null, this.d, this.e);
    }
}
