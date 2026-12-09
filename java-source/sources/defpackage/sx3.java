package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class sx3 {
    public static final w0 o;

    static {
        Integer num = ub2.a;
        o = (num == null || num.intValue() >= 34) ? new zr3() : new f61();
    }

    public abstract int a(int i);

    public float b() {
        return a(24) / 1.6777216E7f;
    }

    public abstract int c();

    public int d(int i) {
        int c;
        int i2;
        nz5.b(i);
        if (i > 0 || i == Integer.MIN_VALUE) {
            if (((-i) & i) == i) {
                return a(nz5.f(i));
            }
            do {
                c = c() >>> 1;
                i2 = c % i;
            } while ((i - 1) + (c - i2) < 0);
            return i2;
        }
        while (true) {
            int c2 = c();
            if (c2 >= 0 && c2 < i) {
                return c2;
            }
        }
    }
}
