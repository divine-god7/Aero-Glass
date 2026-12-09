package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class nw extends m53 {
    public final jk2 a;

    public nw(jk2 jk2Var) {
        jk2Var.getClass();
        this.a = jk2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nw) && x92.j(this.a, ((nw) obj).a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        jk2 jk2Var = this.a;
        jk2Var.getClass();
        pw pwVar = new pw();
        pwVar.C = jk2Var;
        return pwVar;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        pw pwVar = (pw) f53Var;
        pwVar.getClass();
        jk2 jk2Var = this.a;
        jk2Var.getClass();
        jk2 jk2Var2 = pwVar.C;
        if (jk2Var == jk2Var2) {
            return;
        }
        if (((tt1) jk2Var2.a.getValue()) == pwVar.D) {
            pwVar.C.a.setValue(null);
        }
        pwVar.C = jk2Var;
        jk2Var.a.setValue(pwVar.D);
    }

    public final String toString() {
        return "BackdropSourceElement(backdrop=" + this.a + ")";
    }
}
