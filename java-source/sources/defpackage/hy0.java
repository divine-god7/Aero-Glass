package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hy0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public hy0(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hy0)) {
            return false;
        }
        hy0 hy0Var = (hy0) obj;
        return ey0.b(this.a, hy0Var.a) && ey0.b(this.b, hy0Var.b) && ey0.b(this.c, hy0Var.c) && ey0.b(this.d, hy0Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ge.c(this.c, ge.c(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String c = ey0.c(this.a);
        String c2 = ey0.c(this.b);
        return ge.j(ru3.t("DpRect(left=", c, ", top=", c2, ", right="), ey0.c(this.c), ", bottom=", ey0.c(this.d), ")");
    }
}
