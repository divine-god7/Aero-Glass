package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class bw3 {
    public final long a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final int e;

    public bw3(long j, String str, boolean z, boolean z2, int i) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw3)) {
            return false;
        }
        bw3 bw3Var = (bw3) obj;
        return this.a == bw3Var.a && x92.j(this.b, bw3Var.b) && this.c == bw3Var.c && this.d == bw3Var.d && this.e == bw3Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + yk2.c(yk2.c(nt4.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        return "ProfileEntity(id=" + this.a + ", kind=" + this.b + ", isAvailable=" + this.c + ", isEntryHidden=" + this.d + ", position=" + this.e + ")";
    }
}
