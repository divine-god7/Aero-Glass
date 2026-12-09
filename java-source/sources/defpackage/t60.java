package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class t60 extends m53 implements ua4 {
    public final bg1 a;

    public t60(bg1 bg1Var) {
        this.a = bg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t60) {
            return this.a == ((t60) obj).a;
        }
        return false;
    }

    @Override // defpackage.ua4
    public final ta4 g() {
        ta4 ta4Var = new ta4();
        ta4Var.q = false;
        ta4Var.r = true;
        this.a.k(ta4Var);
        return ta4Var;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new vg0(false, true, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ((vg0) f53Var).E = this.a;
    }
}
