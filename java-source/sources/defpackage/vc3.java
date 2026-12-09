package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class vc3 extends m53 {
    public final bg1 a;
    public final boolean b;

    public vc3(bg1 bg1Var, boolean z) {
        this.a = bg1Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        vc3 vc3Var = obj instanceof vc3 ? (vc3) obj : null;
        return vc3Var != null && this.a == vc3Var.a && this.b == vc3Var.b;
    }

    @Override // defpackage.m53
    public final f53 h() {
        wc3 wc3Var = new wc3();
        wc3Var.C = this.a;
        wc3Var.D = this.b;
        return wc3Var;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        wc3 wc3Var = (wc3) f53Var;
        bg1 bg1Var = wc3Var.C;
        bg1 bg1Var2 = this.a;
        boolean z = this.b;
        if (bg1Var != bg1Var2 || wc3Var.D != z) {
            x92.X(wc3Var).V(false);
        }
        wc3Var.C = bg1Var2;
        wc3Var.D = z;
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.a + ", rtlAware=" + this.b + ")";
    }
}
