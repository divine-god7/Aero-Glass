package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class bk3 extends m53 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public bk3(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        boolean z = true;
        boolean z2 = (f >= 0.0f || Float.isNaN(f)) & (f2 >= 0.0f || Float.isNaN(f2)) & (f3 >= 0.0f || Float.isNaN(f3));
        if (f4 < 0.0f && !Float.isNaN(f4)) {
            z = false;
        }
        if (!z2 || !z) {
            f72.a("Padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        bk3 bk3Var = obj instanceof bk3 ? (bk3) obj : null;
        return bk3Var != null && ey0.b(this.a, bk3Var.a) && ey0.b(this.b, bk3Var.b) && ey0.b(this.c, bk3Var.c) && ey0.b(this.d, bk3Var.d);
    }

    @Override // defpackage.m53
    public final f53 h() {
        ck3 ck3Var = new ck3();
        ck3Var.C = this.a;
        ck3Var.D = this.b;
        ck3Var.E = this.c;
        ck3Var.F = this.d;
        ck3Var.G = true;
        return ck3Var;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ge.c(this.d, ge.c(this.c, ge.c(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ck3 ck3Var = (ck3) f53Var;
        ck3Var.C = this.a;
        ck3Var.D = this.b;
        ck3Var.E = this.c;
        ck3Var.F = this.d;
        ck3Var.G = true;
    }
}
