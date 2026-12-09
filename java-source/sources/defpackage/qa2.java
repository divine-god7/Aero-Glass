package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qa2 implements ra2 {
    public final sx0 a;
    public final long b;

    public qa2(sx0 sx0Var, long j) {
        sx0Var.getClass();
        this.a = sx0Var;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qa2)) {
            return false;
        }
        qa2 qa2Var = (qa2) obj;
        return x92.j(this.a, qa2Var.a) && this.b == qa2Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Timer(app=" + this.a + ", endsAt=" + this.b + ")";
    }
}
