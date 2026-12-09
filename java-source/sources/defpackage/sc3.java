package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class sc3 extends m53 {
    public final float a;
    public final float b;

    public sc3(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        sc3 sc3Var = obj instanceof sc3 ? (sc3) obj : null;
        return sc3Var != null && ey0.b(this.a, sc3Var.a) && ey0.b(this.b, sc3Var.b);
    }

    @Override // defpackage.m53
    public final f53 h() {
        tc3 tc3Var = new tc3();
        tc3Var.C = this.a;
        tc3Var.D = this.b;
        tc3Var.E = true;
        return tc3Var;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ge.c(this.b, Float.hashCode(this.a) * 31, 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        tc3 tc3Var = (tc3) f53Var;
        float f = tc3Var.C;
        float f2 = this.a;
        boolean b = ey0.b(f, f2);
        float f3 = this.b;
        if (!b || !ey0.b(tc3Var.D, f3) || !tc3Var.E) {
            x92.X(tc3Var).V(false);
        }
        tc3Var.C = f2;
        tc3Var.D = f3;
        tc3Var.E = true;
    }

    public final String toString() {
        return ru3.p("OffsetModifierElement(x=", ey0.c(this.a), ", y=", ey0.c(this.b), ", rtlAware=true)");
    }
}
