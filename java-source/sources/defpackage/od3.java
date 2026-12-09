package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class od3 extends m53 {
    public final bg1 a;

    public od3(bg1 bg1Var) {
        this.a = bg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof od3) {
            return this.a == ((od3) obj).a;
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        pd3 pd3Var = new pd3();
        pd3Var.C = this.a;
        return pd3Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ((pd3) f53Var).C = this.a;
    }
}
