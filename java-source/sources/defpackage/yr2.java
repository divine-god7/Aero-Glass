package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yr2 {
    public static final yr2 d = new yr2(vr2.c, 17, 0);
    public final float a;
    public final int b;
    public final int c;

    public yr2(float f, int i, int i2) {
        this.a = f;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yr2)) {
            return false;
        }
        yr2 yr2Var = (yr2) obj;
        float f = yr2Var.a;
        float f2 = vr2.b;
        return Float.compare(this.a, f) == 0 && this.b == yr2Var.b && this.c == yr2Var.c;
    }

    public final int hashCode() {
        float f = vr2.b;
        return Integer.hashCode(this.c) + ru3.c(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String b = vr2.b(this.a);
        String str = "Invalid";
        int i = this.b;
        String str2 = i == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i == 17 ? "LineHeightStyle.Trim.Both" : i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        int i2 = this.c;
        if (i2 == 0) {
            str = "LineHeightStyle.Mode.Fixed";
        } else if (i2 == 1) {
            str = "LineHeightStyle.Mode.Minimum";
        } else if (i2 == 2) {
            str = "LineHeightStyle.Mode.Tight";
        }
        return ru3.q(ru3.t("LineHeightStyle(alignment=", b, ", trim=", str2, ",mode="), str, ")");
    }
}
