package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gk3 implements ek3 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public gk3(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (!((f >= 0.0f) & (f2 >= 0.0f) & (f3 >= 0.0f)) || !(f4 >= 0.0f)) {
            f72.a("Padding must be non-negative");
        }
    }

    @Override // defpackage.ek3
    public final float a(pk2 pk2Var) {
        return pk2Var == pk2.o ? this.a : this.c;
    }

    @Override // defpackage.ek3
    public final float b(pk2 pk2Var) {
        return pk2Var == pk2.o ? this.c : this.a;
    }

    @Override // defpackage.ek3
    public final float c() {
        return this.d;
    }

    @Override // defpackage.ek3
    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gk3)) {
            return false;
        }
        gk3 gk3Var = (gk3) obj;
        return ey0.b(this.a, gk3Var.a) && ey0.b(this.b, gk3Var.b) && ey0.b(this.c, gk3Var.c) && ey0.b(this.d, gk3Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ge.c(this.c, ge.c(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String c = ey0.c(this.a);
        String c2 = ey0.c(this.b);
        return ge.j(ru3.t("PaddingValues(start=", c, ", top=", c2, ", end="), ey0.c(this.c), ", bottom=", ey0.c(this.d), ")");
    }
}
