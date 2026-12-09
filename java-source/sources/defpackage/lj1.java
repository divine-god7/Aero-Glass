package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lj1 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final zm1 f;

    public lj1(int i, boolean z, boolean z2, boolean z3, boolean z4, zm1 zm1Var) {
        zm1Var.getClass();
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = zm1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lj1)) {
            return false;
        }
        lj1 lj1Var = (lj1) obj;
        return this.a == lj1Var.a && this.b == lj1Var.b && this.c == lj1Var.c && this.d == lj1Var.d && this.e == lj1Var.e && this.f == lj1Var.f;
    }

    public final int hashCode() {
        return this.f.hashCode() + yk2.c(yk2.c(yk2.c(yk2.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GlassEnvironment(sdkInt=");
        sb.append(this.a);
        sb.append(", isPowerSaveMode=");
        sb.append(this.b);
        sb.append(", isLowRamDevice=");
        yk2.p(sb, this.c, ", reduceTransparency=", this.d, ", highContrast=");
        sb.append(this.e);
        sb.append(", preference=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
