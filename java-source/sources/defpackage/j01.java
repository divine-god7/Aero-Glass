package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class j01 extends m53 {
    public final bg1 a;

    public j01(bg1 bg1Var) {
        this.a = bg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j01) {
            return this.a == ((j01) obj).a;
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new l20(new m20(), this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        l20 l20Var = (l20) f53Var;
        l20Var.E = this.a;
        l20Var.e1();
    }
}
