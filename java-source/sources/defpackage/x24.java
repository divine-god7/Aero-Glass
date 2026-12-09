package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x24 {
    public final long a;
    public final int b;
    public final long c;

    public x24(int i, long j, long j2) {
        this.a = j;
        this.b = i;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x24)) {
            return false;
        }
        x24 x24Var = (x24) obj;
        return this.a == x24Var.a && this.b == x24Var.b && this.c == x24Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ru3.c(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "ReviewAsk(since=" + this.a + ", visits=" + this.b + ", askedAt=" + this.c + ")";
    }
}
