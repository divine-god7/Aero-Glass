package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class jr4 extends m53 {
    public final bg1 a;

    public jr4(bg1 bg1Var) {
        this.a = bg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jr4) {
            return this.a == ((jr4) obj).a;
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        kr4 kr4Var = new kr4(n63.g);
        kr4Var.F = this.a;
        return kr4Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        kr4 kr4Var = (kr4) f53Var;
        bg1 bg1Var = kr4Var.F;
        bg1 bg1Var2 = this.a;
        if (bg1Var != bg1Var2) {
            kr4Var.F = bg1Var2;
            lf5 lf5Var = kr4Var.G;
            if (lf5Var != null) {
                de5 de5Var = (de5) bg1Var2.k(lf5Var);
                if (x92.j(de5Var, kr4Var.E)) {
                    return;
                }
                kr4Var.E = de5Var;
                kr4Var.f1();
            }
        }
    }
}
