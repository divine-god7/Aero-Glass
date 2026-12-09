package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zl3 {
    public final float a;
    public final float b;
    public final float c;

    public zl3(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zl3)) {
            return false;
        }
        zl3 zl3Var = (zl3) obj;
        return ey0.b(this.a, zl3Var.a) && ey0.b(this.b, zl3Var.b) && ey0.b(this.c, zl3Var.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ge.c(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String c = ey0.c(this.a);
        String c2 = ey0.c(this.b);
        return ru3.q(ru3.t("PagesRoom(left=", c, ", top=", c2, ", right="), ey0.c(this.c), ")");
    }
}
