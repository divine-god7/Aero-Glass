package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ky4 {
    public static final jy4 Companion = new jy4();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ ky4(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            hy5.a(i, 1, iy4.a.c());
            throw null;
        }
        this.a = j;
        this.b = (i & 2) == 0 ? j * 1000 : j2;
        if ((i & 4) == 0) {
            this.c = j / 1000;
        } else {
            this.c = j3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ky4) && this.a == ((ky4) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public ky4(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
