package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class s74 extends m53 {
    public final jk2 a;
    public final float b;
    public final float c;

    public s74(jk2 jk2Var, float f, float f2) {
        jk2Var.getClass();
        this.a = jk2Var;
        this.b = f;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s74)) {
            return false;
        }
        s74 s74Var = (s74) obj;
        return x92.j(this.a, s74Var.a) && ey0.b(this.b, s74Var.b) && ey0.b(48.0f, 48.0f) && ey0.b(this.c, s74Var.c);
    }

    @Override // defpackage.m53
    public final f53 h() {
        jk2 jk2Var = this.a;
        jk2Var.getClass();
        u74 u74Var = new u74();
        u74Var.C = jk2Var;
        u74Var.D = this.b;
        u74Var.E = 48.0f;
        u74Var.F = this.c;
        u74Var.H = Float.NaN;
        u74Var.I = 0L;
        return u74Var;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ge.c(48.0f, ge.c(this.b, this.a.hashCode() * 31, 31), 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        u74 u74Var = (u74) f53Var;
        u74Var.getClass();
        jk2 jk2Var = this.a;
        jk2Var.getClass();
        u74Var.C = jk2Var;
        u74Var.D = this.b;
        u74Var.E = 48.0f;
        u74Var.F = this.c;
        o35.P(u74Var);
    }

    public final String toString() {
        String c = ey0.c(this.b);
        String c2 = ey0.c(48.0f);
        String c3 = ey0.c(this.c);
        StringBuilder sb = new StringBuilder("ScrollEdgeBlurElement(backdrop=");
        sb.append(this.a);
        sb.append(", radius=");
        sb.append(c);
        sb.append(", solid=");
        return ge.j(sb, c2, ", clear=", c3, ")");
    }
}
