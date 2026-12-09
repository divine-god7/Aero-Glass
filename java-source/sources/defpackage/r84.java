package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r84 extends m53 {
    public final d84 a;
    public final boolean b;

    public r84(d84 d84Var, boolean z) {
        this.a = d84Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r84)) {
            return false;
        }
        r84 r84Var = (r84) obj;
        return x92.j(this.a, r84Var.a) && this.b == r84Var.b;
    }

    @Override // defpackage.m53
    public final f53 h() {
        y74 y74Var = new y74();
        y74Var.C = this.a;
        y74Var.D = this.b;
        return y74Var;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + yk2.c(this.a.hashCode() * 31, 31, false);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        y74 y74Var = (y74) f53Var;
        y74Var.C = this.a;
        y74Var.D = this.b;
    }
}
