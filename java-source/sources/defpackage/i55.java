package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class i55 extends m53 {
    public final float a;
    public final float b;

    public i55(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i55)) {
            return false;
        }
        i55 i55Var = (i55) obj;
        return ey0.b(this.a, i55Var.a) && ey0.b(this.b, i55Var.b);
    }

    @Override // defpackage.m53
    public final f53 h() {
        j55 j55Var = new j55();
        j55Var.C = this.a;
        j55Var.D = this.b;
        return j55Var;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        j55 j55Var = (j55) f53Var;
        j55Var.C = this.a;
        j55Var.D = this.b;
    }
}
