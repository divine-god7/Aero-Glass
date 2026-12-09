package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sn3 extends co3 {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public sn3(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = z;
        this.g = z2;
        this.h = f4;
        this.i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sn3)) {
            return false;
        }
        sn3 sn3Var = (sn3) obj;
        return Float.compare(this.c, sn3Var.c) == 0 && Float.compare(this.d, sn3Var.d) == 0 && Float.compare(this.e, sn3Var.e) == 0 && this.f == sn3Var.f && this.g == sn3Var.g && Float.compare(this.h, sn3Var.h) == 0 && Float.compare(this.i, sn3Var.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + ge.c(this.h, yk2.c(yk2.c(ge.c(this.e, ge.c(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder r = ru3.r("RelativeArcTo(horizontalEllipseRadius=", this.c, ", verticalEllipseRadius=", this.d, ", theta=");
        r.append(this.e);
        r.append(", isMoreThanHalf=");
        r.append(this.f);
        r.append(", isPositiveArc=");
        r.append(this.g);
        r.append(", arcStartDx=");
        r.append(this.h);
        r.append(", arcStartDy=");
        r.append(this.i);
        r.append(")");
        return r.toString();
    }
}
