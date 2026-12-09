package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mi5 {
    public final long a;
    public final s52 b;

    public mi5(long j, s52 s52Var) {
        s52Var.getClass();
        this.a = j;
        this.b = s52Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mi5)) {
            return false;
        }
        mi5 mi5Var = (mi5) obj;
        return this.a == mi5Var.a && x92.j(this.b, mi5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "WorkspacePage(id=" + this.a + ", tiles=" + this.b + ")";
    }
}
