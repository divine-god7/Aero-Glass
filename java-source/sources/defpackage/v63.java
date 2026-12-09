package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class v63 {
    public static final long a = wn4.f(14);

    public static final long a(long j, long j2) {
        if (!lw4.d(j2)) {
            kp.q(ru3.o("The multiplier must be in em, but was ", lw4.e(j2), "."));
            return 0L;
        }
        if (lw4.d(j)) {
            kp.w(ru3.o("Cannot convert Em to Px when style.fontSize is Em (", lw4.e(j2), "). Please declare the style.fontSize with Sp units instead."));
            return 0L;
        }
        long j3 = j & 1095216660480L;
        if (j3 != 0) {
            float c = lw4.c(j2);
            wn4.a(j);
            return wn4.j(lw4.c(j) * c, j3);
        }
        float c2 = lw4.c(j2);
        long j4 = a;
        wn4.a(j4);
        return wn4.j(lw4.c(j4) * c2, 1095216660480L & j4);
    }
}
