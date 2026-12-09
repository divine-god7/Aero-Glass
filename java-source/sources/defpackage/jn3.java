package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jn3 extends co3 {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public jn3(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = z;
        this.g = z2;
        this.h = f4;
        this.i = f5;
    }

    public final float a() {
        return this.h;
    }

    public final float b() {
        return this.i;
    }

    public final float c() {
        return this.c;
    }

    public final float d() {
        return this.e;
    }

    public final float e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jn3)) {
            return false;
        }
        jn3 jn3Var = (jn3) obj;
        return Float.compare(this.c, jn3Var.c) == 0 && Float.compare(this.d, jn3Var.d) == 0 && Float.compare(this.e, jn3Var.e) == 0 && this.f == jn3Var.f && this.g == jn3Var.g && Float.compare(this.h, jn3Var.h) == 0 && Float.compare(this.i, jn3Var.i) == 0;
    }

    public final boolean f() {
        return this.f;
    }

    public final boolean g() {
        return this.g;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + ge.c(this.h, yk2.c(yk2.c(ge.c(this.e, ge.c(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder r = ru3.r("ArcTo(horizontalEllipseRadius=", this.c, ", verticalEllipseRadius=", this.d, ", theta=");
        r.append(this.e);
        r.append(", isMoreThanHalf=");
        r.append(this.f);
        r.append(", isPositiveArc=");
        r.append(this.g);
        r.append(", arcStartX=");
        r.append(this.h);
        r.append(", arcStartY=");
        r.append(this.i);
        r.append(")");
        return r.toString();
    }
}
