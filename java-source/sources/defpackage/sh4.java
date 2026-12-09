package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class sh4 extends m53 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final boolean e;

    public sh4(float f, float f2, float f3, float f4, boolean z, int i) {
        this((i & 1) != 0 ? Float.NaN : f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh4)) {
            return false;
        }
        sh4 sh4Var = (sh4) obj;
        return ey0.b(this.a, sh4Var.a) && ey0.b(this.b, sh4Var.b) && ey0.b(this.c, sh4Var.c) && ey0.b(this.d, sh4Var.d) && this.e == sh4Var.e;
    }

    @Override // defpackage.m53
    public final f53 h() {
        uh4 uh4Var = new uh4();
        uh4Var.C = this.a;
        uh4Var.D = this.b;
        uh4Var.E = this.c;
        uh4Var.F = this.d;
        uh4Var.G = this.e;
        return uh4Var;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ge.c(this.d, ge.c(this.c, ge.c(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        uh4 uh4Var = (uh4) f53Var;
        uh4Var.C = this.a;
        uh4Var.D = this.b;
        uh4Var.E = this.c;
        uh4Var.F = this.d;
        uh4Var.G = this.e;
    }

    public sh4(float f, float f2, float f3, float f4, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = z;
    }
}
