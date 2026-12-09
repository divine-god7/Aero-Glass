package defpackage;

import android.graphics.PointF;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class d07 {
    public static final int a(r63 r63Var, long j, x75 x75Var) {
        float g = x75Var != null ? x75Var.g() : 0.0f;
        int i = (int) (4294967295L & j);
        int e = r63Var.e(Float.intBitsToFloat(i));
        if (Float.intBitsToFloat(i) >= r63Var.f(e) - g && Float.intBitsToFloat(i) <= r63Var.b(e) + g) {
            int i2 = (int) (j >> 32);
            if (Float.intBitsToFloat(i2) >= (-g) && Float.intBitsToFloat(i2) <= r63Var.d + g) {
                return e;
            }
        }
        return -1;
    }

    public static final int b(vp2 vp2Var, long j, x75 x75Var) {
        r63 r63Var;
        ok2 c;
        long x;
        int a;
        rv4 d = vp2Var.d();
        if (d == null || (r63Var = d.a.b) == null || (c = vp2Var.c()) == null || (a = a(r63Var, (x = c.x(j)), x75Var)) == -1) {
            return -1;
        }
        return r63Var.g(qc3.a(x, (r63Var.b(a) + r63Var.f(a)) / 2.0f, 1));
    }

    public static final long c(vp2 vp2Var, vy3 vy3Var, int i) {
        g24 g24Var = t57.C;
        rv4 d = vp2Var.d();
        r63 r63Var = d != null ? d.a.b : null;
        ok2 c = vp2Var.c();
        return (r63Var == null || c == null) ? aw4.b : r63Var.h(vy3Var.k(c.x(0L)), i, g24Var);
    }

    public static final long d(vp2 vp2Var, vy3 vy3Var, vy3 vy3Var2, int i) {
        long c = c(vp2Var, vy3Var, i);
        if (aw4.c(c)) {
            return aw4.b;
        }
        long c2 = c(vp2Var, vy3Var2, i);
        if (aw4.c(c2)) {
            return aw4.b;
        }
        int i2 = (int) (c >> 32);
        int i3 = (int) (c2 & 4294967295L);
        return im4.a(Math.min(i2, i2), Math.max(i3, i3));
    }

    public static final boolean e(qv4 qv4Var, int i) {
        r63 r63Var = qv4Var.b;
        int d = r63Var.d(i);
        return i == qv4Var.h(d) || i == r63Var.c(d, false) ? qv4Var.i(i) != qv4Var.a(i) : qv4Var.a(i) != qv4Var.a(i - 1);
    }

    public static final boolean f(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean g(int i) {
        return Character.isWhitespace(i) || i == 160;
    }

    public static final boolean h(int i) {
        int type;
        return (!g(i) || (type = Character.getType(i)) == 14 || type == 13 || i == 10) ? false : true;
    }

    public static final long i(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
    }
}
