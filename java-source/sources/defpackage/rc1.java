package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class rc1 extends m53 {
    public final qc1 a;

    public rc1(qc1 qc1Var) {
        this.a = qc1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rc1) && x92.j(this.a, ((rc1) obj).a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        tc1 tc1Var = new tc1();
        tc1Var.C = this.a;
        return tc1Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        tc1 tc1Var = (tc1) f53Var;
        tc1Var.C.a.j(tc1Var);
        qc1 qc1Var = this.a;
        tc1Var.C = qc1Var;
        qc1Var.a.b(tc1Var);
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.a + ")";
    }
}
