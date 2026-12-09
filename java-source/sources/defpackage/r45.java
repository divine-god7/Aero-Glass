package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class r45 extends m53 {
    public final qr2 a;

    public r45(qr2 qr2Var) {
        this.a = qr2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r45) {
            return ((r45) obj).a.equals(this.a);
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        s45 s45Var = new s45();
        s45Var.E = this.a;
        return s45Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        s45 s45Var = (s45) f53Var;
        qr2 qr2Var = s45Var.E;
        qr2 qr2Var2 = this.a;
        if (qr2Var2.equals(qr2Var)) {
            return;
        }
        s45Var.E = qr2Var2;
        s45Var.f1();
    }
}
