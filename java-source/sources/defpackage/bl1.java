package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class bl1 {
    public final long a;
    public final long b;
    public final float c;
    public final float d;

    public bl1(long j, long j2, float f, float f2) {
        this.a = j;
        this.b = j2;
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bl1)) {
            return false;
        }
        bl1 bl1Var = (bl1) obj;
        long j = bl1Var.a;
        int i = b80.m;
        return g45.a(this.a, j) && g45.a(this.b, bl1Var.b) && Float.compare(this.c, bl1Var.c) == 0 && Float.compare(this.d, bl1Var.d) == 0;
    }

    public final int hashCode() {
        int i = b80.m;
        return Float.hashCode(this.d) + ge.c(this.c, yk2.b(Long.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder t = ru3.t("GlassLegibility(contentColor=", b80.h(this.a), ", tint=", b80.h(this.b), ", tintStrength=");
        t.append(this.c);
        t.append(", contrast=");
        t.append(this.d);
        t.append(")");
        return t.toString();
    }
}
