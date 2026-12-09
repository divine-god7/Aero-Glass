package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class k00 extends m53 {
    public final m00 a;

    public k00(m00 m00Var) {
        this.a = m00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k00) {
            return x92.j(this.a, ((k00) obj).a);
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        n00 n00Var = new n00();
        n00Var.C = this.a;
        return n00Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        n00 n00Var = (n00) f53Var;
        m00 m00Var = n00Var.C;
        if (m00Var instanceof m00) {
            m00Var.a.j(n00Var);
        }
        m00 m00Var2 = this.a;
        if (m00Var2 instanceof m00) {
            m00Var2.a.b(n00Var);
        }
        n00Var.C = m00Var2;
    }
}
