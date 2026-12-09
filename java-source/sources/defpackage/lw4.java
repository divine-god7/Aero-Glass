package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lw4 {
    public static final mw4[] b = {new mw4(0), new mw4(4294967296L), new mw4(8589934592L)};
    public static final long c = wn4.j(Float.NaN, 0);
    public final long a;

    public /* synthetic */ lw4(long j) {
        this.a = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final long b(long j) {
        return b[(int) ((j & 1095216660480L) >>> 32)].a;
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static final boolean d(long j) {
        return (j & 1095216660480L) == 8589934592L;
    }

    public static String e(long j) {
        long b2 = b(j);
        if (mw4.a(b2, 0L)) {
            return "Unspecified";
        }
        if (mw4.a(b2, 4294967296L)) {
            return c(j) + ".sp";
        }
        if (!mw4.a(b2, 8589934592L)) {
            return "Invalid";
        }
        return c(j) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lw4) {
            return this.a == ((lw4) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return e(this.a);
    }
}
