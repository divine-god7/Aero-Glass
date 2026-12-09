package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ce2 {
    public final long a;
    public final String b;
    public final long c;

    public ce2(long j, long j2, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
    }

    public final long a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final long c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ce2)) {
            return false;
        }
        ce2 ce2Var = (ce2) obj;
        return this.a == ce2Var.a && x92.j(this.b, ce2Var.b) && this.c == ce2Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + nt4.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "LaunchEntity(id=" + this.a + ", key=" + this.b + ", time=" + this.c + ")";
    }
}
