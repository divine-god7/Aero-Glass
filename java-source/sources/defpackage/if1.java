package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class if1 {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;

    public if1(float f, float f2, float f3, int i, int i2) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof if1)) {
            return false;
        }
        if1 if1Var = (if1) obj;
        return this.a == if1Var.a && Float.compare(this.b, if1Var.b) == 0 && Float.compare(this.c, if1Var.c) == 0 && Float.compare(this.d, if1Var.d) == 0 && this.e == if1Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ge.c(this.d, ge.c(this.c, ge.c(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameSummary(fps=");
        sb.append(this.a);
        sb.append(", p50=");
        sb.append(this.b);
        sb.append(", p90=");
        ge.r(sb, this.c, ", p99=", this.d, ", jankPercent=");
        return nt4.b(this.e, ")", sb);
    }
}
