package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qo extends m53 implements ua4 {
    public final boolean a;
    public final bg1 b;

    public qo(bg1 bg1Var, boolean z) {
        this.a = z;
        this.b = bg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qo)) {
            return false;
        }
        qo qoVar = (qo) obj;
        return this.a == qoVar.a && this.b == qoVar.b;
    }

    @Override // defpackage.ua4
    public final ta4 g() {
        ta4 ta4Var = new ta4();
        ta4Var.q = this.a;
        this.b.k(ta4Var);
        return ta4Var;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new vg0(this.a, false, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        vg0 vg0Var = (vg0) f53Var;
        vg0Var.C = this.a;
        vg0Var.E = this.b;
    }
}
