package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class op2 extends m53 {
    public final p9 a;
    public final vp2 b;
    public final tu4 c;

    public op2(p9 p9Var, vp2 vp2Var, tu4 tu4Var) {
        this.a = p9Var;
        this.b = vp2Var;
        this.c = tu4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof op2) {
            op2 op2Var = (op2) obj;
            return x92.j(this.a, op2Var.a) && this.b == op2Var.b && this.c == op2Var.c;
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new pp2(this.a, this.b, this.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        pp2 pp2Var = (pp2) f53Var;
        if (pp2Var.B) {
            pp2Var.C.f();
            pp2Var.C.k(pp2Var);
        }
        p9 p9Var = this.a;
        pp2Var.C = p9Var;
        if (pp2Var.B) {
            if (p9Var.a != null) {
                k72.c("Expected textInputModifierNode to be null");
            }
            p9Var.a = pp2Var;
        }
        pp2Var.D = this.b;
        pp2Var.E = this.c;
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.a + ", legacyTextFieldState=" + this.b + ", textFieldSelectionManager=" + this.c + ")";
    }
}
