package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class b4 extends m53 {
    public final dm2 a;

    public b4(dm2 dm2Var) {
        this.a = dm2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b4) {
            return this.a == ((b4) obj).a;
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        c4 c4Var = new c4();
        c4Var.E = this.a;
        w wVar = new w(c4Var, (byte) 2);
        a4 a4Var = new a4();
        a4Var.C = wVar;
        c4Var.e1(a4Var);
        return c4Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ((c4) f53Var).E = this.a;
    }
}
