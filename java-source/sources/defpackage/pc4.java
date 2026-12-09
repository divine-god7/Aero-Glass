package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pc4 {
    public static final oc4 Companion = new oc4();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ pc4(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            hy5.a(i, 15, nc4.a.c());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pc4)) {
            return false;
        }
        pc4 pc4Var = (pc4) obj;
        return x92.j(this.a, pc4Var.a) && x92.j(this.b, pc4Var.b) && this.c == pc4Var.c && this.d == pc4Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ru3.c(this.c, nt4.a(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public pc4(int i, long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
