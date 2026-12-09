package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gy0 {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof gy0) {
            return this.a == ((gy0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        long j = this.a;
        return j != 9205357640488583168L ? ru3.p("(", ey0.c(Float.intBitsToFloat((int) (j >> 32))), ", ", ey0.c(Float.intBitsToFloat((int) (4294967295L & j))), ")") : "DpOffset.Unspecified";
    }
}
