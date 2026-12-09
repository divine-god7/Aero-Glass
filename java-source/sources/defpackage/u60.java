package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class u60 extends m53 {
    public final u73 a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final t34 e;
    public final zf1 f;

    public u60(u73 u73Var, boolean z, boolean z2, String str, t34 t34Var, zf1 zf1Var) {
        this.a = u73Var;
        this.b = z;
        this.c = z2;
        this.d = str;
        this.e = t34Var;
        this.f = zf1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u60.class != obj.getClass()) {
            return false;
        }
        u60 u60Var = (u60) obj;
        return x92.j(this.a, u60Var.a) && this.b == u60Var.b && this.c == u60Var.c && x92.j(this.d, u60Var.d) && x92.j(this.e, u60Var.e) && this.f == u60Var.f;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new v60(this.a, this.b, this.c, this.d, this.e, this.f);
    }

    public final int hashCode() {
        u73 u73Var = this.a;
        int c = yk2.c(yk2.c((u73Var != null ? u73Var.hashCode() : 0) * 961, 31, this.b), 31, this.c);
        String str = this.d;
        int hashCode = (c + (str != null ? str.hashCode() : 0)) * 31;
        t34 t34Var = this.e;
        return this.f.hashCode() + ((hashCode + (t34Var != null ? Integer.hashCode(t34Var.a) : 0)) * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ((v60) f53Var).t1(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
