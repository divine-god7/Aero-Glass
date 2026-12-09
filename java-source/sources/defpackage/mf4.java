package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mf4 {
    public static final mf4 d = new mf4(7, 0);
    public final long a;
    public final long b;
    public final float c;

    public mf4(int i, long j) {
        this((i & 1) != 0 ? x92.c(4278190080L) : j, 0L, (i & 4) != 0 ? 0.0f : 24.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mf4)) {
            return false;
        }
        mf4 mf4Var = (mf4) obj;
        long j = mf4Var.a;
        int i = b80.m;
        return g45.a(this.a, j) && qc3.c(this.b, mf4Var.b) && this.c == mf4Var.c;
    }

    public final int hashCode() {
        int i = b80.m;
        return Float.hashCode(this.c) + yk2.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder t = ru3.t("Shadow(color=", b80.h(this.a), ", offset=", qc3.h(this.b), ", blurRadius=");
        t.append(this.c);
        t.append(")");
        return t.toString();
    }

    public mf4(long j, long j2, float f) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }
}
