package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qn3 extends co3 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public qn3(float f, float f2, float f3, float f4) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qn3)) {
            return false;
        }
        qn3 qn3Var = (qn3) obj;
        return Float.compare(this.c, qn3Var.c) == 0 && Float.compare(this.d, qn3Var.d) == 0 && Float.compare(this.e, qn3Var.e) == 0 && Float.compare(this.f, qn3Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + ge.c(this.e, ge.c(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder r = ru3.r("ReflectiveCurveTo(x1=", this.c, ", y1=", this.d, ", x2=");
        r.append(this.e);
        r.append(", y2=");
        r.append(this.f);
        r.append(")");
        return r.toString();
    }
}
