package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ky5 {
    public static final ab0 a = new ab0(-1818353969, false, new db0(4));
    public static final ab0 b = new ab0(-1699528646, false, new db0(5));
    public static final ab0 c = new ab0(1790150808, false, new db0(6));

    public static final boolean a(xs3 xs3Var) {
        return (xs3Var.l() || xs3Var.h || !xs3Var.d) ? false : true;
    }

    public static final boolean b(xs3 xs3Var) {
        return !xs3Var.h && xs3Var.d;
    }

    public static final boolean c(xs3 xs3Var) {
        return (xs3Var.l() || !xs3Var.h || xs3Var.d) ? false : true;
    }

    public static final boolean d(xs3 xs3Var) {
        return xs3Var.h && !xs3Var.d;
    }

    public static final boolean e(long j, xs3 xs3Var) {
        long j2 = xs3Var.c;
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return (intBitsToFloat2 < 0.0f) | (intBitsToFloat > ((float) i)) | (intBitsToFloat < 0.0f) | (intBitsToFloat2 > ((float) i2));
    }

    public static final boolean f(xs3 xs3Var, long j, long j2) {
        int i = xs3Var.i == 1 ? 1 : 0;
        long j3 = xs3Var.c;
        float intBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float f = i;
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32)) * f;
        float f2 = ((int) (j >> 32)) + intBitsToFloat3;
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * f;
        return (intBitsToFloat > f2) | (intBitsToFloat < (-intBitsToFloat3)) | (intBitsToFloat2 < (-intBitsToFloat4)) | (intBitsToFloat2 > ((int) (j & 4294967295L)) + intBitsToFloat4);
    }

    public static final long g(xs3 xs3Var) {
        return i(xs3Var, false);
    }

    public static final long h(xs3 xs3Var) {
        return i(xs3Var, true);
    }

    public static final long i(xs3 xs3Var, boolean z) {
        long e = qc3.e(xs3Var.c, xs3Var.g);
        if (z || !xs3Var.l()) {
            return e;
        }
        return 0L;
    }

    public static final boolean j(xs3 xs3Var) {
        return !qc3.c(i(xs3Var, true), 0L);
    }
}
