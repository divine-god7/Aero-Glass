package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class aw3 {
    public final long a;
    public final fw3 b;
    public final boolean c;
    public final boolean d;

    public aw3(long j, fw3 fw3Var, boolean z, boolean z2) {
        this.a = j;
        this.b = fw3Var;
        this.c = z;
        this.d = z2;
    }

    public final boolean a() {
        return this.b != fw3.q || this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aw3)) {
            return false;
        }
        aw3 aw3Var = (aw3) obj;
        return this.a == aw3Var.a && this.b == aw3Var.b && this.c == aw3Var.c && this.d == aw3Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + yk2.c((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "Profile(id=" + this.a + ", kind=" + this.b + ", isAvailable=" + this.c + ", isEntryHidden=" + this.d + ")";
    }
}
