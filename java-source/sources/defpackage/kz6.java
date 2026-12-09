package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kz6 {
    public static final kz6 b;
    public final y52 a;

    static {
        int i = y52.t;
        b = new kz6(rz3.v);
    }

    public kz6(y52 y52Var) {
        this.a = y52Var;
    }

    public static kz6 a(lr5 lr5Var) {
        String str;
        long j;
        hz6 hz6Var;
        int F = lr5Var.F();
        if (F < 0) {
            g24.f("Negative number of flags");
            return null;
        }
        int i = y52.t;
        x52 x52Var = new x52(4);
        long j2 = 0;
        for (int i2 = 0; i2 < F; i2++) {
            long G = lr5Var.G();
            int i3 = (int) G;
            long j3 = G >>> 3;
            if (j3 == 0) {
                j = 0;
                str = lr5Var.v();
            } else {
                long j4 = j3 + j2;
                if (j4 > 2305843009213693951L) {
                    g24.f("Flag name larger than max size");
                    return null;
                }
                str = null;
                j = j4;
            }
            int i4 = i3 & 7;
            if (i4 == 0 || i4 == 1) {
                hz6Var = new hz6(j, str, i4, 0L, null);
            } else if (i4 == 2) {
                hz6Var = new hz6(j, str, i4, lr5Var.G(), null);
            } else if (i4 == 3) {
                hz6Var = new hz6(j, str, i4, Double.doubleToRawLongBits(lr5Var.n()), null);
            } else if (i4 == 4) {
                hz6Var = new hz6(j, str, i4, 0L, lr5Var.v());
            } else {
                if (i4 != 5) {
                    g24.f(ge.h(i4, "Unrecognized flag type ", new StringBuilder(String.valueOf(i4).length() + 23)));
                    return null;
                }
                hz6Var = new hz6(j, str, i4, 0L, lr5Var.y());
            }
            long j5 = hz6Var.o;
            if (j5 != 0) {
                j2 = j5;
            }
            x52Var.a(hz6Var);
        }
        return new kz6(x52Var.b());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kz6)) {
            return false;
        }
        return this.a.equals(((kz6) obj).a);
    }

    public final int hashCode() {
        y52 y52Var = this.a;
        y52Var.getClass();
        return m46.b(y52Var);
    }
}
