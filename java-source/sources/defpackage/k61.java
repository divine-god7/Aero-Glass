package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k61 {
    public final kf2 a;
    public final vy3 b;
    public final boolean c;
    public final boolean d;
    public final wd4 e;
    public final bz4 f;

    public k61(kf2 kf2Var, vy3 vy3Var, boolean z, boolean z2, wd4 wd4Var, bz4 bz4Var, int i) {
        z = (i & 4) != 0 ? false : z;
        wd4Var = (i & 16) != 0 ? null : wd4Var;
        bz4Var = (i & 32) != 0 ? null : bz4Var;
        kf2Var.getClass();
        this.a = kf2Var;
        this.b = vy3Var;
        this.c = z;
        this.d = z2;
        this.e = wd4Var;
        this.f = bz4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k61)) {
            return false;
        }
        k61 k61Var = (k61) obj;
        return this.a == k61Var.a && x92.j(this.b, k61Var.b) && this.c == k61Var.c && this.d == k61Var.d && this.e == k61Var.e && this.f == k61Var.f;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        vy3 vy3Var = this.b;
        int c = yk2.c(yk2.c((hashCode + (vy3Var == null ? 0 : vy3Var.hashCode())) * 31, 31, this.c), 31, this.d);
        wd4 wd4Var = this.e;
        int hashCode2 = (c + (wd4Var == null ? 0 : wd4Var.hashCode())) * 31;
        bz4 bz4Var = this.f;
        return hashCode2 + (bz4Var != null ? bz4Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureApp(feature=");
        sb.append(this.a);
        sb.append(", origin=");
        sb.append(this.b);
        sb.append(", fromFolder=");
        yk2.p(sb, this.c, ", icon=", this.d, ", page=");
        sb.append(this.e);
        sb.append(", tips=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
