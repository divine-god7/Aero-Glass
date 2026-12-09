package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class lo2 extends m53 {
    public final zf1 a;
    public final io2 b;
    public final li3 c;
    public final boolean d;

    public lo2(zf1 zf1Var, io2 io2Var, li3 li3Var, boolean z) {
        this.a = zf1Var;
        this.b = io2Var;
        this.c = li3Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lo2)) {
            return false;
        }
        lo2 lo2Var = (lo2) obj;
        return this.a == lo2Var.a && x92.j(this.b, lo2Var.b) && this.c == lo2Var.c && this.d == lo2Var.d;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new oo2(this.a, this.b, this.c, this.d);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + yk2.c((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        oo2 oo2Var = (oo2) f53Var;
        oo2Var.C = this.a;
        oo2Var.D = this.b;
        li3 li3Var = oo2Var.E;
        li3 li3Var2 = this.c;
        if (li3Var != li3Var2) {
            oo2Var.E = li3Var2;
            b33.M(oo2Var);
        }
        boolean z = oo2Var.F;
        boolean z2 = this.d;
        if (z == z2) {
            return;
        }
        oo2Var.F = z2;
        oo2Var.e1();
        b33.M(oo2Var);
    }
}
