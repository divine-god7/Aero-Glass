package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class bv6 {
    public static final long a(long j, long j2) {
        int d;
        int f = aw4.f(j);
        int e = aw4.e(j);
        if ((aw4.f(j2) < aw4.e(j)) && (aw4.f(j) < aw4.e(j2))) {
            if ((aw4.f(j2) <= aw4.f(j)) && (aw4.e(j) <= aw4.e(j2))) {
                f = aw4.f(j2);
                e = f;
            } else {
                if ((aw4.f(j) <= aw4.f(j2)) && (aw4.e(j2) <= aw4.e(j))) {
                    d = aw4.d(j2);
                } else {
                    int f2 = aw4.f(j2);
                    if (f >= aw4.e(j2) || f2 > f) {
                        e = aw4.f(j2);
                    } else {
                        f = aw4.f(j2);
                        d = aw4.d(j2);
                    }
                }
                e -= d;
            }
        } else if (e > aw4.f(j2)) {
            f -= aw4.d(j2);
            d = aw4.d(j2);
            e -= d;
        }
        return im4.a(f, e);
    }
}
