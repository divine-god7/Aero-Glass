package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ug3 {
    public final long a;
    public final vy3 b;
    public final boolean c;

    public ug3(long j, vy3 vy3Var, boolean z) {
        this.a = j;
        this.b = vy3Var;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ug3)) {
            return false;
        }
        ug3 ug3Var = (ug3) obj;
        return this.a == ug3Var.a && this.b.equals(ug3Var.b) && this.c == ug3Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "OpenedFolder(id=" + this.a + ", from=" + this.b + ", renaming=" + this.c + ")";
    }
}
