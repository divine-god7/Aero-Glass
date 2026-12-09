package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class gl5 extends m53 {
    public final mw0 a;
    public final boolean b;
    public final pg1 c;
    public final Object d;

    public gl5(mw0 mw0Var, boolean z, pg1 pg1Var, Object obj) {
        this.a = mw0Var;
        this.b = z;
        this.c = pg1Var;
        this.d = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gl5.class != obj.getClass()) {
            return false;
        }
        gl5 gl5Var = (gl5) obj;
        return this.a == gl5Var.a && this.b == gl5Var.b && this.d.equals(gl5Var.d);
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new hl5(this.a, this.b, this.c);
    }

    public final int hashCode() {
        return this.d.hashCode() + yk2.c(this.a.hashCode() * 31, 31, this.b);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        hl5 hl5Var = (hl5) f53Var;
        hl5Var.f1(this.a);
        hl5Var.g1(this.b);
        hl5Var.e1(this.c);
    }
}
