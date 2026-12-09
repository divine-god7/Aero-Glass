package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v91 {
    public final float a;
    public final float b;
    public final long c;

    public v91(float f, float f2, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
    }

    public final float a(long j) {
        long j2 = this.c;
        return Math.signum(this.a) * this.b * n8.b(j2 > 0 ? j / j2 : 1.0f).a;
    }

    public final float b(long j) {
        long j2 = this.c;
        return (((Math.signum(this.a) * n8.b(j2 > 0 ? j / j2 : 1.0f).b) * this.b) / j2) * 1000.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v91)) {
            return false;
        }
        v91 v91Var = (v91) obj;
        return Float.compare(this.a, v91Var.a) == 0 && Float.compare(this.b, v91Var.b) == 0 && this.c == v91Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ge.c(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder r = ru3.r("FlingInfo(initialVelocity=", this.a, ", distance=", this.b, ", duration=");
        r.append(this.c);
        r.append(")");
        return r.toString();
    }
}
