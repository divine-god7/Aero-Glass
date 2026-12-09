package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rv4 {
    public final qv4 a;
    public ok2 b = null;
    public ok2 c;

    public rv4(qv4 qv4Var, ok2 ok2Var) {
        this.a = qv4Var;
        this.c = ok2Var;
    }

    public final long a(long j) {
        vy3 vy3Var;
        ok2 ok2Var = this.b;
        vy3 vy3Var2 = vy3.e;
        if (ok2Var != null) {
            if (ok2Var.e0()) {
                ok2 ok2Var2 = this.c;
                vy3Var = ok2Var2 != null ? ok2Var2.N(ok2Var, true) : null;
            } else {
                vy3Var = vy3Var2;
            }
            if (vy3Var != null) {
                vy3Var2 = vy3Var;
            }
        }
        int i = (int) (j >> 32);
        float intBitsToFloat = Float.intBitsToFloat(i);
        float f = vy3Var2.a;
        if (intBitsToFloat >= f) {
            float intBitsToFloat2 = Float.intBitsToFloat(i);
            f = vy3Var2.c;
            if (intBitsToFloat2 <= f) {
                f = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float intBitsToFloat3 = Float.intBitsToFloat(i2);
        float f2 = vy3Var2.b;
        if (intBitsToFloat3 >= f2) {
            float intBitsToFloat4 = Float.intBitsToFloat(i2);
            f2 = vy3Var2.d;
            if (intBitsToFloat4 <= f2) {
                f2 = Float.intBitsToFloat(i2);
            }
        }
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
    }

    public final int b(boolean z, long j) {
        if (z) {
            j = a(j);
        }
        return this.a.b.g(d(j));
    }

    public final boolean c(long j) {
        long d = d(a(j));
        float intBitsToFloat = Float.intBitsToFloat((int) (4294967295L & d));
        qv4 qv4Var = this.a;
        int e = qv4Var.b.e(intBitsToFloat);
        int i = (int) (d >> 32);
        return Float.intBitsToFloat(i) >= qv4Var.f(e) && Float.intBitsToFloat(i) <= qv4Var.g(e);
    }

    public final long d(long j) {
        ok2 ok2Var;
        ok2 ok2Var2 = this.b;
        if (ok2Var2 != null) {
            if (!ok2Var2.e0()) {
                ok2Var2 = null;
            }
            if (ok2Var2 != null && (ok2Var = this.c) != null) {
                ok2 ok2Var3 = ok2Var.e0() ? ok2Var : null;
                if (ok2Var3 != null) {
                    return ok2Var2.t(ok2Var3, j);
                }
            }
        }
        return j;
    }

    public final long e(long j) {
        ok2 ok2Var;
        ok2 ok2Var2 = this.b;
        if (ok2Var2 != null) {
            if (!ok2Var2.e0()) {
                ok2Var2 = null;
            }
            if (ok2Var2 != null && (ok2Var = this.c) != null) {
                ok2 ok2Var3 = ok2Var.e0() ? ok2Var : null;
                if (ok2Var3 != null) {
                    return ok2Var3.t(ok2Var2, j);
                }
            }
        }
        return j;
    }
}
