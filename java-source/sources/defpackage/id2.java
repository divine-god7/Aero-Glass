package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class id2 extends m53 {
    public final bg1 a;
    public final bg1 b;

    public id2(bg1 bg1Var, bg1 bg1Var2) {
        this.a = bg1Var;
        this.b = bg1Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id2)) {
            return false;
        }
        id2 id2Var = (id2) obj;
        return this.a == id2Var.a && this.b == id2Var.b;
    }

    @Override // defpackage.m53
    public final f53 h() {
        kd2 kd2Var = new kd2();
        kd2Var.C = this.a;
        kd2Var.D = this.b;
        return kd2Var;
    }

    public final int hashCode() {
        bg1 bg1Var = this.a;
        int hashCode = (bg1Var != null ? bg1Var.hashCode() : 0) * 31;
        bg1 bg1Var2 = this.b;
        return hashCode + (bg1Var2 != null ? bg1Var2.hashCode() : 0);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        kd2 kd2Var = (kd2) f53Var;
        kd2Var.C = this.a;
        kd2Var.D = this.b;
    }
}
