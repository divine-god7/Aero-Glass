package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class zu4 extends m53 {
    public final iw4 a;

    public zu4(iw4 iw4Var) {
        this.a = iw4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zu4)) {
            return false;
        }
        return x92.j(this.a, ((zu4) obj).a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new av4(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        av4 av4Var = (av4) f53Var;
        av4Var.getClass();
        iw4 f = tn4.f(this.a, x92.X(av4Var).N);
        av4Var.e1(f, (od1) x92.s(av4Var, qc0.k));
        yu4 yu4Var = av4Var.E;
        if (yu4Var == null) {
            throw ru3.A("Min size state is not set.");
        }
        yu4.a(yu4Var, null, null, f, 23);
        x92.E(av4Var);
    }
}
