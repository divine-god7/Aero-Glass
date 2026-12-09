package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v85 {
    public final u85 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final boolean e;

    public /* synthetic */ v85() {
        this(u85.o, false, false, Long.MAX_VALUE, false);
    }

    public static v85 a(v85 v85Var, u85 u85Var, boolean z, boolean z2, long j, boolean z3, int i) {
        if ((i & 1) != 0) {
            u85Var = v85Var.a;
        }
        u85 u85Var2 = u85Var;
        if ((i & 2) != 0) {
            z = v85Var.b;
        }
        boolean z4 = z;
        if ((i & 4) != 0) {
            z2 = v85Var.c;
        }
        boolean z5 = z2;
        if ((i & 8) != 0) {
            j = v85Var.d;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            z3 = v85Var.e;
        }
        v85Var.getClass();
        u85Var2.getClass();
        return new v85(u85Var2, z4, z5, j2, z3);
    }

    public final u85 b() {
        return this.a;
    }

    public final v85 c(long j) {
        long j2;
        if (this.b || this.c) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j + (this.e ? 3000L : 800L);
        }
        return a(this, null, false, false, j2, false, 23);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v85)) {
            return false;
        }
        v85 v85Var = (v85) obj;
        return this.a == v85Var.a && this.b == v85Var.b && this.c == v85Var.c && this.d == v85Var.d && this.e == v85Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + yk2.b(yk2.c(yk2.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        return "VolumeHudState(phase=" + this.a + ", held=" + this.b + ", touched=" + this.c + ", due=" + this.d + ", lingers=" + this.e + ")";
    }

    public v85(u85 u85Var, boolean z, boolean z2, long j, boolean z3) {
        this.a = u85Var;
        this.b = z;
        this.c = z2;
        this.d = j;
        this.e = z3;
    }
}
