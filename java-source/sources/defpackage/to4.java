package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class to4 extends ux5 {
    public final float k;
    public final float l;
    public final int m;
    public final int n;

    public to4(float f, float f2, int i, int i2, int i3) {
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        this.k = f;
        this.l = f2;
        this.m = i;
        this.n = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof to4)) {
            return false;
        }
        to4 to4Var = (to4) obj;
        return this.k == to4Var.k && this.l == to4Var.l && this.m == to4Var.m && this.n == to4Var.n;
    }

    public final int hashCode() {
        return ru3.c(this.n, ru3.c(this.m, ge.c(this.l, Float.hashCode(this.k) * 31, 31), 31), 31);
    }

    public final String toString() {
        String str = "Unknown";
        int i = this.m;
        String str2 = i == 0 ? "Butt" : i == 1 ? "Round" : i == 2 ? "Square" : "Unknown";
        int i2 = this.n;
        if (i2 == 0) {
            str = "Miter";
        } else if (i2 == 1) {
            str = "Round";
        } else if (i2 == 2) {
            str = "Bevel";
        }
        return ge.j(ru3.r("Stroke(width=", this.k, ", miter=", this.l, ", cap="), str2, ", join=", str, ", pathEffect=null)");
    }
}
