package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mr2 {
    public final long a;
    public final jk4 b;

    public mr2(long j, jk4 jk4Var) {
        jk4Var.getClass();
        this.a = j;
        this.b = jk4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mr2)) {
            return false;
        }
        mr2 mr2Var = (mr2) obj;
        return qc3.c(this.a, mr2Var.a) && x92.j(this.b, mr2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Lifted(topLeft=" + qc3.h(this.a) + ", span=" + this.b + ")";
    }
}
