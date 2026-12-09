package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class fk3 extends m53 {
    public final ek3 a;

    public fk3(ek3 ek3Var) {
        this.a = ek3Var;
    }

    public final boolean equals(Object obj) {
        fk3 fk3Var = obj instanceof fk3 ? (fk3) obj : null;
        if (fk3Var == null) {
            return false;
        }
        return x92.j(this.a, fk3Var.a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        hk3 hk3Var = new hk3();
        hk3Var.C = this.a;
        return hk3Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ((hk3) f53Var).C = this.a;
    }
}
