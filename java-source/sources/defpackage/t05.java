package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class t05 extends m53 {
    public final boolean a;
    public final boolean b;
    public final t34 c;
    public final ye0 d;

    public t05(boolean z, boolean z2, t34 t34Var, ye0 ye0Var) {
        this.a = z;
        this.b = z2;
        this.c = t34Var;
        this.d = ye0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t05.class != obj.getClass()) {
            return false;
        }
        t05 t05Var = (t05) obj;
        return this.a == t05Var.a && this.b == t05Var.b && this.c.equals(t05Var.c) && this.d == t05Var.d;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new u05(this.a, this.b, this.c, this.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ru3.c(this.c.a, yk2.c(yk2.c(Boolean.hashCode(this.a) * 29791, 31, true), 31, this.b), 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        u05 u05Var = (u05) f53Var;
        boolean z = u05Var.Z;
        boolean z2 = this.a;
        if (z != z2) {
            u05Var.Z = z2;
            b33.M(u05Var);
        }
        u05Var.a0 = this.d;
        u05Var.t1(null, true, this.b, null, this.c, u05Var.b0);
    }
}
