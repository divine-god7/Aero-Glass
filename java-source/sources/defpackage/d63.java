package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d63 {
    public final long a;
    public final long b;
    public final boolean c;

    public d63(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final d63 a(d63 d63Var) {
        return new d63(qc3.f(this.a, d63Var.a), Math.max(this.b, d63Var.b), this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d63)) {
            return false;
        }
        d63 d63Var = (d63) obj;
        return qc3.c(this.a, d63Var.a) && this.b == d63Var.b && this.c == d63Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + yk2.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "MouseWheelScrollDelta(value=" + qc3.h(this.a) + ", timeMillis=" + this.b + ", shouldApplyImmediately=" + this.c + ")";
    }
}
