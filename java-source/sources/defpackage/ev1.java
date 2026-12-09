package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class ev1 extends m53 {
    public final iw4 a;
    public final int b;
    public final int c;

    public ev1(iw4 iw4Var, int i, int i2) {
        this.a = iw4Var;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ev1)) {
            return false;
        }
        ev1 ev1Var = (ev1) obj;
        return x92.j(this.a, ev1Var.a) && this.b == ev1Var.b && this.c == ev1Var.c;
    }

    @Override // defpackage.m53
    public final f53 h() {
        gv1 gv1Var = new gv1();
        gv1Var.C = this.a;
        gv1Var.D = this.b;
        gv1Var.E = this.c;
        gv1Var.G = -1;
        gv1Var.H = -1;
        return gv1Var;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + this.c;
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        gv1 gv1Var = (gv1) f53Var;
        iw4 iw4Var = gv1Var.C;
        iw4 iw4Var2 = this.a;
        boolean j = x92.j(iw4Var, iw4Var2);
        int i = this.b;
        int i2 = this.c;
        if (j && gv1Var.D == i && gv1Var.E == i2) {
            return;
        }
        gv1Var.C = iw4Var2;
        gv1Var.D = i;
        gv1Var.E = i2;
        gv1Var.I = tn4.f(iw4Var2, x92.X(gv1Var).N);
        gv1Var.F = true;
        x92.E(gv1Var);
    }
}
