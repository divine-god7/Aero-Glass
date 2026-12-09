package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class ld3 extends m53 {
    public final bg1 a;

    public ld3(bg1 bg1Var) {
        this.a = bg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ld3) {
            return this.a == ((ld3) obj).a;
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        md3 md3Var = new md3();
        md3Var.C = this.a;
        return md3Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ((md3) f53Var).C = this.a;
    }
}
