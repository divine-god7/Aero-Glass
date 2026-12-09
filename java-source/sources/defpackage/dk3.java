package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dk3 implements ek3 {
    public final float a;
    public final float b;
    public final float c;

    public dk3(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        if (!((f >= 0.0f) & (f2 >= 0.0f)) || !(f3 >= 0.0f)) {
            f72.a("Padding must be non-negative");
        }
    }

    @Override // defpackage.ek3
    public final float a(pk2 pk2Var) {
        return this.a;
    }

    @Override // defpackage.ek3
    public final float b(pk2 pk2Var) {
        return this.c;
    }

    @Override // defpackage.ek3
    public final float c() {
        return 0.0f;
    }

    @Override // defpackage.ek3
    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dk3)) {
            return false;
        }
        dk3 dk3Var = (dk3) obj;
        return ey0.b(this.a, dk3Var.a) && ey0.b(this.b, dk3Var.b) && ey0.b(this.c, dk3Var.c) && ey0.b(0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + ge.c(this.c, ge.c(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String c = ey0.c(this.a);
        String c2 = ey0.c(this.b);
        return ge.j(ru3.t("PaddingValues.Absolute(left=", c, ", top=", c2, ", right="), ey0.c(this.c), ", bottom=", ey0.c(0.0f), ")");
    }
}
