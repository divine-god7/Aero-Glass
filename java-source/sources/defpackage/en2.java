package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class en2 extends m53 {
    public final in2 a;
    public final j00 b;
    public final li3 c;

    public en2(in2 in2Var, j00 j00Var, li3 li3Var) {
        this.a = in2Var;
        this.b = j00Var;
        this.c = li3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof en2)) {
            return false;
        }
        en2 en2Var = (en2) obj;
        return x92.j(this.a, en2Var.a) && x92.j(this.b, en2Var.b) && this.c == en2Var.c;
    }

    @Override // defpackage.m53
    public final f53 h() {
        hn2 hn2Var = new hn2();
        hn2Var.C = this.a;
        hn2Var.D = this.b;
        hn2Var.E = this.c;
        return hn2Var;
    }

    public final int hashCode() {
        return this.c.hashCode() + yk2.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, false);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        hn2 hn2Var = (hn2) f53Var;
        hn2Var.C = this.a;
        hn2Var.D = this.b;
        hn2Var.E = this.c;
    }
}
