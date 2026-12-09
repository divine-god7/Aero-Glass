package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class nm4 implements p12 {
    public final long a;
    public final s52 b;
    public final int c;
    public final boolean d;

    public nm4(long j, s52 s52Var, int i, boolean z) {
        s52Var.getClass();
        this.a = j;
        this.b = s52Var;
        this.c = i;
        this.d = z;
    }

    @Override // defpackage.p12
    public final String a() {
        s52 s52Var = this.b;
        int i = this.c;
        return ((p12) ((i < 0 || i >= s52Var.size()) ? (p12) v70.v0(s52Var) : s52Var.get(i))).a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nm4)) {
            return false;
        }
        nm4 nm4Var = (nm4) obj;
        return this.a == nm4Var.a && x92.j(this.b, nm4Var.b) && this.c == nm4Var.c && this.d == nm4Var.d;
    }

    @Override // defpackage.p12
    public final long getId() {
        return this.a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ru3.c(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "StackTile(id=" + this.a + ", widgets=" + this.b + ", shown=" + this.c + ", behindSubject=" + this.d + ")";
    }
}
