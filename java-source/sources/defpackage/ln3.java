package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ln3 extends co3 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public ln3(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ln3)) {
            return false;
        }
        ln3 ln3Var = (ln3) obj;
        return Float.compare(this.c, ln3Var.c) == 0 && Float.compare(this.d, ln3Var.d) == 0 && Float.compare(this.e, ln3Var.e) == 0 && Float.compare(this.f, ln3Var.f) == 0 && Float.compare(this.g, ln3Var.g) == 0 && Float.compare(this.h, ln3Var.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + ge.c(this.g, ge.c(this.f, ge.c(this.e, ge.c(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder r = ru3.r("CurveTo(x1=", this.c, ", y1=", this.d, ", x2=");
        ge.r(r, this.e, ", y2=", this.f, ", x3=");
        r.append(this.g);
        r.append(", y3=");
        r.append(this.h);
        r.append(")");
        return r.toString();
    }
}
