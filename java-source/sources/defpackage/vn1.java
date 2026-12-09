package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vn1 implements xn1 {
    public final float a;
    public final float b;

    public vn1(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vn1)) {
            return false;
        }
        vn1 vn1Var = (vn1) obj;
        return ey0.b(this.a, vn1Var.a) && Float.compare(this.b, vn1Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Continuous(cornerRadius=" + ey0.c(this.a) + ", smoothing=" + this.b + ")";
    }

    public /* synthetic */ vn1(float f) {
        this(f, 0.6f);
    }
}
