package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class u22 extends m53 {
    public final u73 a;

    public u22(u73 u73Var) {
        this.a = u73Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u22) && x92.j(((u22) obj).a, this.a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        y22 y22Var = new y22();
        y22Var.C = this.a;
        return y22Var;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        y22 y22Var = (y22) f53Var;
        u73 u73Var = y22Var.C;
        u73 u73Var2 = this.a;
        if (x92.j(u73Var, u73Var2)) {
            return;
        }
        y22Var.g1();
        y22Var.C = u73Var2;
    }
}
