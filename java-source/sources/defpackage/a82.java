package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class a82 extends m53 {
    public final de5 a;

    public a82(de5 de5Var) {
        this.a = de5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a82) {
            return x92.j(((a82) obj).a, this.a);
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new c82(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        c82 c82Var = (c82) f53Var;
        de5 de5Var = c82Var.E;
        de5 de5Var2 = this.a;
        if (x92.j(de5Var2, de5Var)) {
            return;
        }
        c82Var.E = de5Var2;
        c82Var.f1();
    }
}
