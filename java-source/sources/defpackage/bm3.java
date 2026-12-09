package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class bm3 extends m53 {
    public final am3 a;
    public final h4 b;
    public final be0 c;
    public final float d;
    public final d80 e;

    public bm3(am3 am3Var, h4 h4Var, be0 be0Var, float f, d80 d80Var) {
        this.a = am3Var;
        this.b = h4Var;
        this.c = be0Var;
        this.d = f;
        this.e = d80Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bm3)) {
            return false;
        }
        bm3 bm3Var = (bm3) obj;
        return x92.j(this.a, bm3Var.a) && x92.j(this.b, bm3Var.b) && x92.j(this.c, bm3Var.c) && Float.compare(this.d, bm3Var.d) == 0 && x92.j(this.e, bm3Var.e);
    }

    @Override // defpackage.m53
    public final f53 h() {
        cm3 cm3Var = new cm3();
        cm3Var.C = this.a;
        cm3Var.D = true;
        cm3Var.E = this.b;
        cm3Var.F = this.c;
        cm3Var.G = this.d;
        cm3Var.H = this.e;
        return cm3Var;
    }

    public final int hashCode() {
        int c = ge.c(this.d, (this.c.hashCode() + ((this.b.hashCode() + yk2.c(this.a.hashCode() * 31, 31, true)) * 31)) * 31, 31);
        d80 d80Var = this.e;
        return c + (d80Var == null ? 0 : d80Var.hashCode());
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        cm3 cm3Var = (cm3) f53Var;
        boolean z = cm3Var.D;
        am3 am3Var = this.a;
        boolean z2 = (z && rh4.a(cm3Var.C.e(), am3Var.e())) ? false : true;
        cm3Var.C = am3Var;
        cm3Var.D = true;
        cm3Var.E = this.b;
        cm3Var.F = this.c;
        cm3Var.G = this.d;
        cm3Var.H = this.e;
        if (z2) {
            x92.E(cm3Var);
        }
        o35.P(cm3Var);
    }

    public final String toString() {
        return "PainterElement(painter=" + this.a + ", sizeToIntrinsics=true, alignment=" + this.b + ", contentScale=" + this.c + ", alpha=" + this.d + ", colorFilter=" + this.e + ")";
    }
}
