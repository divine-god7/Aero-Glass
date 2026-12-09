package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class a62 extends m53 {
    public final gv0 a;
    public final boolean b;
    public final float c;
    public final iv0 d;

    public a62(gv0 gv0Var, boolean z, float f, iv0 iv0Var) {
        gv0Var.getClass();
        this.a = gv0Var;
        this.b = z;
        this.c = f;
        this.d = iv0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a62)) {
            return false;
        }
        a62 a62Var = (a62) obj;
        return a62Var.a == this.a && a62Var.b == this.b && a62Var.c == this.c && a62Var.d == this.d;
    }

    @Override // defpackage.m53
    public final f53 h() {
        iv0 iv0Var = this.d;
        if (iv0Var == null) {
            iv0Var = new iv0();
        }
        gv0 gv0Var = this.a;
        gv0Var.getClass();
        b62 b62Var = new b62();
        b62Var.C = gv0Var;
        b62Var.D = iv0Var;
        b62Var.E = vy3.e;
        iv0Var.b = this.b;
        iv0Var.c = this.c;
        return b62Var;
    }

    public final int hashCode() {
        return System.identityHashCode(this.d) + ge.c(this.c, yk2.c(System.identityHashCode(this.a) * 31, 31, this.b), 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        b62 b62Var = (b62) f53Var;
        b62Var.getClass();
        gv0 gv0Var = this.a;
        gv0Var.getClass();
        b62Var.C = gv0Var;
        iv0 iv0Var = this.d;
        if (iv0Var != null) {
            b62Var.D = iv0Var;
        }
        iv0 iv0Var2 = b62Var.D;
        iv0Var2.b = this.b;
        iv0Var2.c = this.c;
        o35.P(b62Var);
    }
}
