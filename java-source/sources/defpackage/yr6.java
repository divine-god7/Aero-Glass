package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class yr6 {
    public static final List a(bi4 bi4Var) {
        boolean z = bi4Var.f;
        int[] iArr = bi4Var.b;
        if (z || bi4Var.c == 0) {
            return s31.o;
        }
        xx3 xx3Var = new xx3(bi4Var);
        int i = bi4Var.i;
        Object valueOf = Integer.valueOf(bi4Var.l - ei4.d(iArr, i));
        while (i >= 0) {
            xx3Var.j(bi4Var.i(i), bi4Var.k(i) ? bi4Var.p(iArr, i) : yb0.a, bi4Var.a.l(i), valueOf);
            valueOf = bi4Var.a(i);
            i = bi4Var.q(i);
        }
        return (ArrayList) xx3Var.o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [ur5, xx3] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [dh1] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
    public static final List b(fi4 fi4Var, Integer num, int i, Integer num2) {
        int i2;
        int r;
        h83 h83Var;
        if (fi4Var.w || fi4Var.o() == 0) {
            return s31.o;
        }
        ?? xx3Var = new xx3(fi4Var);
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = fi4Var.v;
            if (i2 < 0) {
                i2 = fi4Var.F(fi4Var.b, i);
            }
        }
        if (num == 0) {
            int O = fi4Var.i - fi4Var.O(fi4Var.b, fi4Var.q(i));
            s73 s73Var = fi4Var.s;
            num = Integer.valueOf(O + ((s73Var == null || (h83Var = (h83) s73Var.b(i)) == null) ? 0 : h83Var.b));
        }
        int q = fi4Var.q(i) * 5;
        int[] iArr = fi4Var.b;
        if (q < iArr.length) {
            r = fi4Var.r(i);
        } else {
            int F = i2 >= 0 ? fi4Var.F(iArr, i2) : i2;
            r = fi4Var.r(i2);
            int i3 = i2;
            i2 = F;
            i = i3;
        }
        while (i >= 0) {
            xx3Var.j(r, (fi4Var.b[(fi4Var.q(i) * 5) + 1] & 536870912) != 0 ? fi4Var.s(i) : yb0.a, fi4Var.P(i), num);
            num = fi4Var.b(i);
            if (i2 >= 0) {
                int F2 = fi4Var.F(fi4Var.b, i2);
                r = fi4Var.r(i2);
                int i4 = i2;
                i2 = F2;
                i = i4;
            } else {
                i = i2;
            }
        }
        return (ArrayList) xx3Var.o;
    }

    public static List c(fi4 fi4Var) {
        return b(fi4Var, null, fi4Var.t, null);
    }

    public static final Integer d(ci4 ci4Var, fc0 fc0Var) {
        bi4 h = ci4Var.h();
        try {
            return e(h, fc0Var, 0, h.c);
        } finally {
            h.c();
        }
    }

    public static final Integer e(bi4 bi4Var, fc0 fc0Var, int i, int i2) {
        Integer e;
        int[] iArr = bi4Var.b;
        while (true) {
            if (i >= i2) {
                return null;
            }
            int i3 = iArr[(i * 5) + 3] + i;
            if (bi4Var.j(i) && bi4Var.i(i) == 206 && x92.j(bi4Var.p(iArr, i), cc0.e)) {
                Object h = bi4Var.h(i, 0);
                nh1 nh1Var = h instanceof nh1 ? (nh1) h : null;
                Object obj = nh1Var != null ? nh1Var.a : null;
                fh1 fh1Var = obj instanceof fh1 ? (fh1) obj : null;
                if (fh1Var != null && fh1Var.o == fc0Var) {
                    return Integer.valueOf(i);
                }
            }
            if (bi4Var.d(i) && (e = e(bi4Var, fc0Var, i + 1, i3)) != null) {
                return Integer.valueOf(e.intValue());
            }
            i = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [ur5, xx3] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList f(bi4 bi4Var, int i, Integer num) {
        ?? xx3Var = new xx3(bi4Var);
        int q = bi4Var.q(i);
        dh1 a = bi4Var.a(i);
        while (i >= 0) {
            xx3Var.j(bi4Var.i(i), bi4Var.k(i) ? bi4Var.p(bi4Var.b, i) : yb0.a, bi4Var.a.l(i), num);
            if (q >= 0) {
                dh1 dh1Var = a;
                a = bi4Var.a(q);
                i = q;
                q = bi4Var.q(q);
                num = dh1Var;
            } else {
                i = q;
                num = a;
            }
        }
        return (ArrayList) xx3Var.o;
    }

    public static int g(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i != 3) {
            return i != 4 ? 0 : 5;
        }
        return 4;
    }
}
