package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class na4 {
    public final lu1 a;
    public final long b;
    public final ma4 c;
    public final boolean d;

    public na4(lu1 lu1Var, long j, ma4 ma4Var, boolean z) {
        this.a = lu1Var;
        this.b = j;
        this.c = ma4Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof na4)) {
            return false;
        }
        na4 na4Var = (na4) obj;
        return this.a == na4Var.a && qc3.c(this.b, na4Var.b) && this.c == na4Var.c && this.d == na4Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + yk2.b(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "SelectionHandleInfo(handle=" + this.a + ", position=" + qc3.h(this.b) + ", anchor=" + this.c + ", visible=" + this.d + ")";
    }
}
