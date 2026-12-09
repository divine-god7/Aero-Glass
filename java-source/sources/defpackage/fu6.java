package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class fu6 {
    public static final int a(long j, long j2) {
        boolean d = d(j);
        if (d != d(j2)) {
            return d ? -1 : 1;
        }
        return (Math.min(b(j), b(j2)) >= 0.0f && c(j) != c(j2)) ? c(j) ? -1 : 1 : (int) Math.signum(b(j) - b(j2));
    }

    public static final float b(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final boolean c(long j) {
        return (j & 2) != 0;
    }

    public static final boolean d(long j) {
        return (j & 1) != 0;
    }
}
