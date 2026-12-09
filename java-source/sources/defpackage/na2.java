package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class na2 implements ra2 {
    public final sx0 a;
    public final Long b;

    public na2(sx0 sx0Var, Long l) {
        sx0Var.getClass();
        this.a = sx0Var;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof na2)) {
            return false;
        }
        na2 na2Var = (na2) obj;
        return x92.j(this.a, na2Var.a) && x92.j(this.b, na2Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Long l = this.b;
        return hashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Call(app=" + this.a + ", startedAt=" + this.b + ")";
    }
}
